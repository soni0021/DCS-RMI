# DCS-RMI Architecture Notes

This document explains how the client and server communicate and how each command is executed.

## High-Level Components

- `RmiInterface`: remote contract exposed by the server
- `RmiImplementation`: concrete implementation of that contract
- `RMIServer`: creates registry and binds implementation as `remoteObject`
- `RMIClient`: reads command-line input and invokes remote methods

## Runtime Flow

```mermaid
sequenceDiagram
  participant User
  participant Client as RMIClient
  participant Registry as RMIRegistry
  participant Server as RmiImplementation
  participant Disk as ServerStorage

  User->>Client: run command (upload/download/dir/mkdir/rm/rmdir)
  Client->>Registry: lookup("remoteObject")
  Registry-->>Client: remote stub
  Client->>Server: invoke remote method
  Server->>Disk: read/write/list/delete
  Server-->>Client: return result
  Client-->>User: print status/output
```

## Command Mapping

- `upload <clientpath> <serverpath>`
  - Client reads local file bytes
  - Calls `uploadFileToServer(...)`
  - Server writes bytes to `serverpath`

- `download <serverpath> <clientpath>`
  - Client calls `downloadFileFromServer(...)`
  - Server reads bytes from `serverpath`
  - Client writes bytes to local `clientpath`

- `dir <server_directory>`
  - Calls `listFiles(...)`
  - Server returns names from `File.list()`

- `mkdir <server_directory>`
  - Calls `createDirectory(...)`
  - Server uses `mkdirs()` so nested folders are supported

- `rm <server_path>` / `rmdir <server_path>`
  - Both route to `removeDirectoryOrFile(...)`
  - Server recursively deletes file/directory tree

## Environment Contract

`RMIClient` expects `SERVER_PORT` to be set:

- format: `<hostname>:<port>`
- example: `127.0.0.1:2000`

If missing or malformed, connection setup fails before command execution.

## Storage Model

`RMIServer` builds storage path from current working directory:

- `<project_root>/ServerStorage`

`RmiImplementation` constructor ensures this directory exists. Server methods can still operate on any supplied path, so demo commands should stay inside `ServerStorage` for safe usage.

## Important Behavior Notes

- No authentication/authorization is implemented.
- Data transfer is byte-array based; large files are loaded fully into memory.
- Errors are mostly printed to console (`printStackTrace`) rather than converted into user-friendly status codes.

## Suggested Demo Narrative

1. Show startup (`RMIServer start 2000`)
2. Explain `SERVER_PORT` variable and remote lookup
3. Demonstrate upload/list/download
4. Demonstrate delete operation
5. Mention limitations and possible future improvements
