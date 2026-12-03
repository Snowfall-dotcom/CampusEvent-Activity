# TODO 12 · Test Log and Reflection

    Name: Rivera, Lyle Tristan M.  Section: COM242  Date: Dec 3, 2026

Device or emulator used (name and API level): Android 16, Pixel 8 | API 36.0
Does it have a map app? (yes / no / tested both): Yes, tested both

## Self-check result

LabSelfCheckTest: 8 / 8 passed. If any failed, write the test name and what you think caused it:

## Manual tests

| # | Test | Input or change | Expected result | Actual result | Pass? |
|---|------|-----------------|-----------------|---------------|-------|
| 1 | Valid input | Campus Tech Expo, 40 | Details: Campus Tech Expo · Seats: 40 · National University Manila | Details screen showed the title, Seats: 40, and National University Manila; map button enabled | yes |
| 2 | Zero seats | Campus Tech Expo, 0 | Seats: 0 | Details screen showed Seats: 0 (0 accepted as valid | yes |
| 3 | Blank title | (spaces), 40 | Error on title, stays on form | Red error "Enter an event title" appeared and the form stayed open (blank title behaved the same) | yes |
| 4 | Blank seats | Campus Tech Expo, (blank) | Error on seats, stays on form | Error on seats, stays on form	Red error "Enter a whole number of 0 or more" appeared and the form stayed open | yes |
| 5 | Too large | Campus Tech Expo, 2147483648 | Error on seats, stays on form | Red error "Enter a whole number of 0 or more" appeared and the form stayed open | yes |
| 6 | Missing data | SEATS and VENUE putExtra lines commented out | Seats unavailable · Venue unavailable · map button disabled | Showed the title, Seats unavailable, Venue unavailable, and a greyed-out map button; both lines restored afterwards | yes |
| 7 | Map handoff | Tap Open venue in Maps | Map app opens, or "No map app available." and the screen stays open | With Google Play/Maps: the map app opened on National University Manila. Without a map app: the toast "No map app available." appeared and the screen stayed open | yes |

Screenshots attached (file names): Screenshots on the screenshot folder

## Reflection (3–5 sentences)

Explain:
1. Why does opening Event Details use an **explicit** Intent?
2. Why does opening the venue use an **implicit** Intent?
3. How does the receiver tell **0 seats** apart from **missing** seat data?

> Opening Event Details uses an explicit intent because the app knows exactly which class it needs. EventDetailsActivity, and that screen belongs to this app only; naming it directly is the most reliable way to reach and to carry the title, seats, venue as typed extras. 
> Opening the venue uses an implicit Intent because the app does not know or care which map app will respond; it only describes the action (ACTION_VIEW) and the data (a geo: URI), and Android finds an app that can handle it. 
> Since no app may be available, the call sits inside a try/catch for ActivityNotFoundException, so the app shows "No map app available." and stays usable instead of crashing. 
> The receiver tells 0 seats apart from missing seat data by using -1 as the default in getIntExtra; 0 is a valid seat count and displays as Seats: 0, while -1 can only mean the extra was never sent, which displays Seats unavailable.