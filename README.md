# DCS-RMI

File transfer and directory operations using Java Remote Method Invocation (RMI).

This project provides:
- an RMI server (`RMIServer`) hosting file operations
- an RMI client (`RMIClient`) that calls those operations
- a shared remote contract (`RmiInterface`)
- an implementation class (`RmiImplementation`) that reads/writes files

## Architecture

```mermaid
flowchart LR
  client[RMIClient] -->|lookup remoteObject| registry[RMIRegistry]
  registry -->|bind/resolve| server[RMIServer]
  server --> impl[RmiImplementation]
  impl --> storage[ServerStorage]
```

## Prerequisites

- Java JDK 8 or newer
- Terminal access (macOS/Linux/Windows)

## Project Structure

- `RmiInterface.java` - remote methods shared by client and server
- `RmiImplementation.java` - server-side implementation of remote methods
- `RMIServer.java` - starts RMI registry, binds remote object
- `RMIClient.java` - command-line client for upload/download/file operations
- `test/` - sample files for demo operations
- `ServerStorage/` - server-side storage folder (created/used during execution)

## Build

Compile all Java files from project root:

```bash
javac *.java
```

## Run Server (Single Device)

Choose a free port (example: `2000`) and start server:

```bash
java RMIServer start 2000
```

In another terminal, set the server address in environment variable:

macOS/Linux:

```bash
export SERVER_PORT=127.0.0.1:2000
```

Windows CMD:

```cmd
set SERVER_PORT=127.0.0.1:2000
```

## Client Commands

All commands are run from project root after setting `SERVER_PORT`.

- Upload file:

```bash
java RMIClient upload <path_on_client> <server_path>
```

- Download file:

```bash
java RMIClient download <server_path> <path_on_client>
```

- List directory:

```bash
java RMIClient dir <server_directory_path>
```

- Create directory:

```bash
java RMIClient mkdir <server_directory_path>
```

- Remove directory or file:

```bash
java RMIClient rmdir <server_path>
java RMIClient rm <server_path>
```

- Exit client process:

```bash
java RMIClient shutdown
```

## Single-Device Quick Test (Teacher Demo)

Use one machine only. Keep two terminals open:
- Terminal A: server
- Terminal B: client commands

1. Compile:
   ```bash
   javac *.java
   ```
2. Start server in Terminal A:
   ```bash
   java RMIServer start 2000
   ```
3. Set env in Terminal B:
   ```bash
   export SERVER_PORT=127.0.0.1:2000
   ```
4. Create demo directory on server:
   ```bash
   java RMIClient mkdir ServerStorage/demo
   ```
5. Upload sample file:
   ```bash
   java RMIClient upload test/test1.txt ServerStorage/demo/test1.txt
   ```
6. Show server directory listing:
   ```bash
   java RMIClient dir ServerStorage/demo
   ```
7. Download same file back to client:
   ```bash
   mkdir -p downloads
   java RMIClient download ServerStorage/demo/test1.txt downloads/test1-copy.txt
   ```
8. Clean up test file or folder:
   ```bash
   java RMIClient rm ServerStorage/demo/test1.txt
   java RMIClient rmdir ServerStorage/demo
   ```

## Demo Success Checklist

- Server starts and prints `Server is ready.`
- `mkdir` returns `directory created :true` (or already exists)
- `dir` output includes uploaded file name
- Downloaded file exists on client side (`downloads/test1-copy.txt`)

## Troubleshooting

- `error with connection or command`:
  - verify `SERVER_PORT` is set in the current terminal session
  - ensure server is running on the same host/port
- `NotBoundException`:
  - server did not bind object yet; restart server
- `FileNotFoundException`:
  - verify upload/download path is correct
- Permission/path issues:
  - run commands from project root and use relative paths shown above

## Additional Documentation

- `docs/teacher-demo.md` - detailed class presentation script
- `docs/architecture.md` - method-level architecture and flow explanation
