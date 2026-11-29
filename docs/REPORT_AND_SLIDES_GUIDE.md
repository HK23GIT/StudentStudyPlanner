# Report and slides guide — fill with your own tested evidence

The assignment requires **report and slides as PDF**, a working demo, source code on GitHub, and an AI declaration. Do not claim tests passed until you have personally verified them in NetBeans.

## Report structure (required sections)
1. **Introduction & SDG Background** — SDG 4 is Quality Education. Explain how planning tools can support student organisation.
2. **Problem Statement** — Students may miss deadlines, struggle to prioritise exams and assignments, and find it difficult to monitor progress.
3. **System Objectives** — Track academic tasks; identify approaching/overdue deadlines; calculate completion; give study reminders; preserve data.
4. **OOP Design (UML Class Diagram)** — Insert diagram from UML_Class_Diagram.md. Explain the abstract Task hierarchy, private fields/getters/setters, overriding, ArrayList, and file saving.
5. **Implementation Details** — Java 21, Swing, Java Collections, LocalDate date calculations, data file `tasks.txt`. Include relevant **screenshots from your own running program**.
6. **Testing & Sample Outputs** — Create a results table after testing: add assignment; add exam; overdue detection; completion progress; restart/reload; delete task; reminders.
7. **Discussion & Limitations** — Strengths: offline app, automatic status, task prioritisation. Limitations: single-computer/local data, no account login, simple date-only calendar, no notification pop-ups outside app.
8. **Conclusion** — Summarise what the working application demonstrates and how it supports SDG 4.

Also add a cover page with **every group member's full name, student ID, class code, and programme**, project title, lecturer, and submission date. Include GitHub repo URL and the required signed AI declaration table.

## Suggested 15-minute presentation (all 4–5 members participate)
1. Title, SDG 4, and team members (1 min)
2. Problem and objectives (2 min)
3. Features and user flow (2 min)
4. UML design and OOP principles (3 min)
5. **Live demo:** add assignment, add exam, due dates, progress, close/reopen (5 min)
6. Testing, limitations, conclusion (2 min)

## Testing table template
| Test | Action | Expected result | Actual result | Pass/Fail |
|---|---|---|---|---|
| T1 | Add assignment | Task appears in list | [verify] | [verify] |
| T2 | Add exam | Exam appears in list | [verify] | [verify] |
| T3 | Add past deadline | Shows Overdue | [verify] | [verify] |
| T4 | Complete 1 of 2 tasks | Progress becomes 50% | [verify] | [verify] |
| T5 | Close and reopen | Task data persists | [verify] | [verify] |
| T6 | Select task and View Reminder | Task-specific message | [verify] | [verify] |

Be ready to explain each class in your own words and edit the project based on your group's decisions.
