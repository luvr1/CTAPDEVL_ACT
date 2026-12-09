# TODO 12 · Test Log and Reflection

Name: Reyes, Lovely Joy P.  Section: COM242  Date: December 9, 2026

Device or emulator used (name and API level): Medium Phone API 37.0
Does it have a map app? (yes / no / tested both): Yes

## Self-check result

LabSelfCheckTest: 8 / 8 passed. If any failed, write the test name and what you think caused it:

## Manual tests

| # | Test | Input or change | Expected result | Actual result | Pass? |
|---|------|-----------------|-----------------|---------------|-------|
| 1 | Valid input | Campus Tech Expo, 40 | Details: Campus Tech Expo · Seats: 40 · National University Manila |Y|Y|
| 2 | Zero seats | Campus Tech Expo, 0 | Seats: 0 |Y|Y|
| 3 | Blank title | (spaces), 40 | Error on title, stays on form |Y|Y|
| 4 | Blank seats | Campus Tech Expo, (blank) | Error on seats, stays on form |Y|Y|
| 5 | Too large | Campus Tech Expo, 2147483648 | Error on seats, stays on form |Y|Y|
| 6 | Missing data | SEATS and VENUE putExtra lines commented out | Seats unavailable · Venue unavailable · map button disabled |Y|Y|
| 7 | Map handoff | Tap Open venue in Maps | Map app opens, or "No map app available." and the screen stays open |Y|Y|

Screenshots attached (file names): selfcheck.png, mainform.png, details.png, maps.png.

## Reflection (3–5 sentences)

Explain:
1. Why does opening Event Details use an **explicit** Intent?
2. Why does opening the venue use an **implicit** Intent?
3. How does the receiver tell **0 seats** apart from **missing** seat data? 

Explicit Intent is the used to open the Event Details because it is being opened within the application and doesn't need Android to look for other application. Showing a location or place within the application requires Implicit since it needs a map to navigate the location. Lastly, the main differences between 0 seatings and missing is the logic fall that in this kind of events the seats can never be negative. Therefore, writing or asking for 0 returns as is. While, missing value gives -1 or seats unavailable. 
> 
