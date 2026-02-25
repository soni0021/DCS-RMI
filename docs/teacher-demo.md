# Teacher Demo Script (Single Device)

This script is designed for a classroom/lab presentation on one machine.

## Goal

Show that the RMI system can:
- create server directories
- upload files to server
- list server contents
- download files back to client
- remove files/directories

## Demo Setup

- Open **Terminal A** for server
- Open **Terminal B** for client commands
- Run all commands from project root (`DCS-RMI`)

## 1) Compile

Run once before demo:

```bash
javac *.java
```

Expected result: `.class` files are generated without errors.

## 2) Start Server (Terminal A)

```bash
java RMIServer start 2000
```

Expected output includes:
- `Server is ready.`
- `2000`

Leave this terminal running.

## 3) Configure Client (Terminal B)

macOS/Linux:

```bash
export SERVER_PORT=127.0.0.1:2000
```

Windows CMD:

```cmd
set SERVER_PORT=127.0.0.1:2000
```

## 4) Teacher Demo Flow

### Step A - Create demo directory on server

```bash
java RMIClient mkdir ServerStorage/demo
```

Expected: `directory created :true` (or false if already present).

### Step B - Upload a sample test file

```bash
java RMIClient upload test/test1.txt ServerStorage/demo/test1.txt
```

Expected:
- client prints `uploading to server...`
- server prints `Done writing data...`

### Step C - List server directory

```bash
java RMIClient dir ServerStorage/demo
```

Expected output includes `test1.txt`.

### Step D - Download file back to client

```bash
mkdir -p downloads
java RMIClient download ServerStorage/demo/test1.txt downloads/test1-copy.txt
```

Expected:
- client prints `downloading...`
- local file `downloads/test1-copy.txt` is created

### Step E - Remove uploaded file and directory

```bash
java RMIClient rm ServerStorage/demo/test1.txt
java RMIClient rmdir ServerStorage/demo
```

Expected: deletion message is printed.

## 5) Quick Verification for Teacher

- Server starts correctly and stays active.
- Upload command transfers `test/test1.txt` to server.
- Directory listing shows uploaded file.
- Download creates a local copy in `downloads/`.
- Cleanup commands remove demo artifacts.

## Optional Extra Demo (2 minutes)

- Repeat upload using `test/test2.txt`
- Show listing again and remove file

This proves command repeatability and basic reliability.

## Common Issues and Fast Fixes

- **Issue:** `error with connection or command`
  - **Fix:** verify `SERVER_PORT` in the same terminal where client runs.

- **Issue:** `NotBoundException`
  - **Fix:** restart server (`java RMIServer start 2000`) and retry.

- **Issue:** `FileNotFoundException`
  - **Fix:** check exact relative paths (`test/test1.txt`, `ServerStorage/...`).
