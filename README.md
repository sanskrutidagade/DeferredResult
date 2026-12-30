# Moody API

A small Spring Boot API that is deliberately unreliable. It helps test how an app handles slow responses and errors.

## Endpoint

`GET /moody` returns a random mood.

| mood | Status | Response |
|---|---|---|
| 0 | 200 | Happy: here is your data |
| 1 | 200 (after 3 seconds) | Lazy: here it is... finally |
| 2 | 500 | Angry: not today |
| 3 | 404 | Confused |

To pick a mood yourself: `GET /moody?mood=2`

## Run

1. Run the Spring Boot application from your IDE.
2. Open `http://localhost:8091/moody`

## What I learned

- Building a REST endpoint
- Sending different HTTP status codes
- Using an optional request parameter
- Simulating a slow server
