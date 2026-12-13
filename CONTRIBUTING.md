# Contributing to FTC India Resources

Thank you for helping. This repository is for every FTC team in India, and it gets better each time a team shares a fix, a test result or a new design.

## Contents

1. [Ways to help](#ways-to-help)
2. [Ground rules](#ground-rules)
3. [Folder layout](#folder-layout)
4. [How to send a change](#how-to-send-a-change)
5. [Writing style](#writing-style)
6. [Code](#code)
7. [3D print files](#3d-print-files)
8. [Large files](#large-files)

## Ways to help

| You have | Do this |
|---|---|
| A question | Read the [Help Forum](./08-Help-Forum/README.md), then use the [question form](https://forms.gle/SyWnmo3xL4crevMCA) or open a **Question** issue |
| Found a mistake (wrong number, broken link, code that does not compile) | Open a **Bug or mistake** issue, or fix it in a pull request |
| Tested one of our designs on a real robot | Open a **Test result** issue with photos, video and numbers. This is the most useful help of all |
| A design, guide or code to share | Open a **New resource** issue first, then a pull request |

## Ground rules

- Be kind. Follow our [Code of Conduct](./CODE_OF_CONDUCT.md) and FIRST's Gracious Professionalism.
- **Say clearly what is tested and what is not.** Mark guesses as "(assumed)", CAD numbers as "from CAD", and values to change as `TUNE`.
- **Share only what you have the right to share.** Your own work, or work with a licence that allows it. Credit every source with a link. Do not paste other people's guides or the Competition Manual into this repository. Link to them instead.
- The official [Competition Manual](https://ftc-resources.firstinspires.org/ftc/game/manual) is the source of truth for rules. If anything here disagrees with it, the manual wins.
- Everything you contribute is shared under the [MIT License](./LICENSE).

## Folder layout

Put files in the matching numbered folder and add them to that folder's `README.md` table.

| Folder | For |
|---|---|
| `02-Chassis` | Drive bases |
| `03-Intake` | Intake designs and print files |
| `04-Shooter` | Shooter designs, print files, test photos |
| `05-Vision-AprilTag` | Cameras and vision code |
| `06-Upgrade-Kits` | Complete kits with assembly guides and parts lists |
| `07-Docs-and-Calculations` | Strategy and maths |
| `08-Help-Forum` | FAQs, troubleshooting, glossary |
| `09-Mechanisms` | Design guides and starter code for other mechanisms |

A new mechanism page in `09-Mechanisms` should use the same sections as the others: status box, when to use it, design choices, the maths, starter code, build and test checklist, common mistakes, sources.

## How to send a change

1. Fork this repository and create a branch, for example `fix-shooter-link` or `add-hang-mechanism`.
2. Make your change. Keep one topic per pull request.
3. Check every link you added opens the right file.
4. Open a pull request. The template asks what you changed, why, and what is tested.

Small fixes such as a typo or a broken link can be a pull request straight away, without an issue.

## Writing style

- Simple English. Short sentences. Many readers use English as a second language.
- Use metric units first (mm, kg, N·m). Add inches only where the field or manual uses them.
- Use tables for comparisons and numbered steps for build instructions.
- Name game elements the way the manual does: POLLEN, NECTAR, HIVE, CELL, FLOWER, GARDEN.

## Code

- Java OpModes target the current FTC SDK (v12.0 for 2026-27) and should compile in `TeamCode` with no extra libraries unless the README says so.
- Put the robot configuration names at the top of the file in a comment.
- Mark every value a team must change with `// TUNE`.
- Say in the file header whether it is robot tested.
- Use `gamepad2` for mechanisms so `gamepad1` stays free for driving, unless there is a good reason.
- Python tools should run on Python 3.8 or newer with no extra libraries where possible.

## 3D print files

- Export STL in millimetres.
- In the folder README, give the part size, print orientation, infill, supports, and a fit-check list.
- Add a render or photo in an `Images` folder.

## Large files

GitHub warns above 50 MB and blocks files above 100 MB. Compress videos before you add them, or upload them to YouTube or Google Drive and link them.
