# API Testing Output Report

**Student:** Anandita Ojha  
**Roll No.:** 24100030009  
**Project:** Hospital Appointment Management System

> The supplied 20-page PDF contains illustrative JSON output examples following the test summary. These are not screenshots captured from a live application.

| # | Test scenario | Endpoint | Recorded result |
|---:|---|---|---|
| 1 | Create Patient | POST /api/patients | 201 Created |
| 2 | Get Patient by ID | GET /api/patients/1 | 200 OK |
| 3 | Patient Not Found | GET /api/patients/999 | 404 Not Found |
| 4 | Get All Doctors | GET /api/doctors | 200 OK |
| 5 | Doctor Not Found | GET /api/doctors/999 | 404 Not Found |
| 6 | Book Appointment | POST /api/appointments/book | 201 Created |
| 7 | Get All Appointments | GET /api/appointments | 200 OK |
| 8 | Get Appointment by ID | GET /api/appointments/1 | 200 OK |
| 9 | Get Appointments by Patient | GET /api/appointments/patient/1 | 200 OK |
| 10 | Get Doctor Appointments by Date | GET /api/appointments/doctor/1?date=2027-01-10 | 200 OK |
| 11 | Cancel Appointment | PATCH /api/appointments/1/cancel | 200 OK |
| 12 | Verify Cancelled Appointment | GET /api/appointments/1 | 200 OK |
| 13 | Appointment Not Found | GET /api/appointments/999 | 404 Not Found |
| 14 | Patient Appointments: Invalid Patient | GET /api/appointments/patient/999 | 404 Not Found |
| 15 | Book Appointment with Invalid Doctor | POST /api/appointments/book | 500 Internal Server Error (observed) |
| 16 | Book Follow-up Appointment | POST /api/appointments/book | 201 Created |
| 17 | Confirm Follow-up Booking Response | POST /api/appointments/book | 201 Created |
| 18 | Reject Past Appointment Date | POST /api/appointments/book | 400 Bad Request |
| 19 | Reject Missing Appointment Time | POST /api/appointments/book | 400 Bad Request |
| 20 | Appointment Booking Validation | POST /api/appointments/book | 400 Bad Request |

## Finding
Test 15 records a 500 Internal Server Error for an invalid doctor ID. This is a negative test finding; a controlled 4xx client response would generally be preferable and the server-side handling should be reviewed.
