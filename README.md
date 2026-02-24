# SpringEndpointDoc

SpringEndpointDoc is a lightweight Java tool that scans Spring controller classes, parses mapping annotations, and automatically generates a structured, clickable README containing all API endpoints.

It reads application configuration to detect the server port and builds accurate base URLs for each endpoint, making your API documentation instantly usable.

---

## 🎯 Motivation

In many backend frameworks (such as Express.js, FastAPI, or Django), routes are typically defined inside a dedicated **routes folder**. This makes it easy to view all endpoints in one centralized place.

However, in Spring-based projects:

- Endpoints are distributed across multiple controller classes.
- There is no dedicated "routes" directory.
- To view all routes, you must manually open and inspect multiple files.
- Large projects make this process time-consuming and inefficient.

This project was built to solve that problem.

The idea was simple:

> What if we scan the entire Spring project and automatically generate a single structured file listing all routes?

SpringEndpointDoc centralizes all endpoints into one automatically generated README file, eliminating the need to manually search across controllers.

---

## 🚀 What This Project Does

- Scans Spring controller classes
- Extracts:
  - HTTP methods (@GetMapping, @PostMapping, @RequestMapping, etc.)
  - Class-level and method-level endpoints
  - Corresponding function names
- Reads `application.properties`
- Extracts `server.port`
- Builds base URL (`http://localhost:<port>`)
- Generates a clean, clickable `README.md`
- Organizes endpoints class-wise
- Automatically calculates total endpoints

This removes the need for manually maintaining API documentation.

---

## 🧠 How It Works

1. Scans the controller directory.
2. Parses mapping annotations using regex.
3. Merges parent and child paths.
4. Extracts server port from:
