<p align="center">
  <img src="assets/banner.svg" alt="FTC India Resources banner" width="100%">
</p>

<p align="center">
  <img src="https://img.shields.io/badge/FTC-2026--27%20BIOBUZZ-orange" alt="FTC 2026-27 BIOBUZZ">
  <img src="https://img.shields.io/badge/FTC%20SDK-v12.0-blue" alt="FTC SDK v12.0">
  <img src="https://img.shields.io/badge/Made%20in-India-green" alt="Made in India">
  <a href="./LICENSE"><img src="https://img.shields.io/badge/License-MIT-blue" alt="MIT License"></a>
  <a href="./CONTRIBUTING.md"><img src="https://img.shields.io/badge/Contributions-Welcome-brightgreen" alt="Contributions Welcome"></a>
</p>

<p align="center">
  <a href="https://github.com/Aarav-111/FTC-India-Resources/stargazers"><img src="https://img.shields.io/github/stars/Aarav-111/FTC-India-Resources?style=social" alt="GitHub stars"></a>
  <a href="https://github.com/Aarav-111/FTC-India-Resources/commits/main"><img src="https://img.shields.io/github/last-commit/Aarav-111/FTC-India-Resources" alt="Last commit"></a>
  <a href="https://github.com/Aarav-111/FTC-India-Resources/issues"><img src="https://img.shields.io/github/issues/Aarav-111/FTC-India-Resources" alt="Open issues"></a>
</p>

# FTC India Resources

Open designs, guides, code and maths to help FTC teams in India build a better robot, faster.

We started this in Bengaluru, but it is for every FTC team in India. We are students too, so please check our work and tell us when something is wrong. Every guide says clearly what is tested and what is not.

## Contents

- [Quick start for new teams](#quick-start-for-new-teams)
- [What is in this repository](#what-is-in-this-repository)
- [Get a copy](#get-a-copy)
- [02 Chassis](#02-chassis)
- [03 Intake](#03-intake)
- [04 Shooter](#04-shooter)
- [05 Vision and AprilTag](#05-vision-and-apriltag)
- [06 Upgrade Kits](#06-upgrade-kits)
- [07 Docs and Calculations](#07-docs-and-calculations)
- [08 Help Forum](#08-help-forum)
- [09 Mechanisms](#09-mechanisms)
- [Tips for Indian FTC teams](#tips-for-indian-ftc-teams)
- [Test status at a glance](#test-status-at-a-glance)
- [Contributing](#contributing)
- [Roadmap](#roadmap)
- [Credits](#credits)
- [Cite this repository](#cite-this-repository)
- [License](#license)

---

## Quick start for new teams

| Step | What to do | Open |
|---|---|---|
| 1 | Build a drive base | [Mecanum Chassis Guide](./02-Chassis/Mecanum%20Chassis%20Guide.pdf) |
| 2 | Learn how mecanum wheels move | [Mecanum Wheels Presentation](./02-Chassis/Mecanum%20Wheels%20Presentation.pdf) (23 slides) |
| 3 | Add the V3 shooter | [V3 Shooting Assembly Guide](./06-Upgrade-Kits/Shooter-Upgrade-Kit/V3%20Shooting%20Assembly%20Guide.pdf) |
| 4 | Add the intake | [Intake Assembly Guide](./06-Upgrade-Kits/Intake-Upgrade-Kit/Intake%20Assembly%20Guide.pdf) |
| 5 | Add a camera and AprilTags | [Camera buying Guide](./05-Vision-AprilTag/Camera%20buying%20Guide.md), then the [Camera Integration Plan](./05-Vision-AprilTag/Camera%20Integration%20Plan.md) |
| 6 | Understand the shooter maths | [Shooter Trajectory Calculations](./07-Docs-and-Calculations/Shooter%20Trajectory%20Calculations.md) |
| 7 | Plan more mechanisms | [09-Mechanisms](./09-Mechanisms) |
| 8 | Stuck? | [Help Forum](./08-Help-Forum/README.md), or ask us with the [question form](https://forms.gle/SyWnmo3xL4crevMCA) |

A few habits that help:

- Read a guide fully before you cut metal or print parts.
- Print every part at 100% infill.
- Treat our designs as a starting point. Change sizes, motors and materials to match what your team has.
- Check the official [Competition Manual](https://ftc-resources.firstinspires.org/ftc/game/manual) for rules. If anything here disagrees with it, the manual wins.

---

## What is in this repository

| Folder | What's inside | Start here |
|---|---|---|
| [02-Chassis](./02-Chassis) | Mecanum chassis guide and the Mecanum Wheels Presentation | [Mecanum Chassis Guide.pdf](./02-Chassis/Mecanum%20Chassis%20Guide.pdf) |
| [03-Intake](./03-Intake) | Intake roller STL files, printing guide and calculations | [v1 by Aarav Jaisingh.md](./03-Intake/v1%20by%20Aarav%20Jaisingh.md) |
| [04-Shooter](./04-Shooter) | V3 shooter print files, theory PDF, build photos and video | [V3-Shooter-3D-Files](./04-Shooter/V3-Shooter-3D-Files) |
| [05-Vision-AprilTag](./05-Vision-AprilTag) | Camera buying guide, Java AprilTag plan and starter code, Python app | [Camera Integration Plan.md](./05-Vision-AprilTag/Camera%20Integration%20Plan.md) |
| [06-Upgrade-Kits](./06-Upgrade-Kits) | Shooter and intake upgrade kits with assembly guides and parts lists | [README](./06-Upgrade-Kits/README.md) |
| [07-Docs-and-Calculations](./07-Docs-and-Calculations) | Strategy guide and full shooter trajectory maths | [Shooter Trajectory Calculations.md](./07-Docs-and-Calculations/Shooter%20Trajectory%20Calculations.md) |
| [08-Help-Forum](./08-Help-Forum) | FAQs, basics, common mistakes, troubleshooting and a glossary | [README](./08-Help-Forum/README.md) |
| [09-Mechanisms](./09-Mechanisms) | Guides and starter Java code for slides, arm, claw, indexer, flywheel, hood, turret, odometry, plus a calculator | [README](./09-Mechanisms/README.md) |
| [assets](./assets) | Images used in this README | [banner.svg](./assets/banner.svg) |

Community files: [CONTRIBUTING.md](./CONTRIBUTING.md), [CODE_OF_CONDUCT.md](./CODE_OF_CONDUCT.md), [CHANGELOG.md](./CHANGELOG.md), [CITATION.cff](./CITATION.cff), [LICENSE](./LICENSE).

### Repository layout

```mermaid
flowchart LR
    R[FTC-India-Resources] --> B[02-Chassis]
    R --> C[03-Intake]
    R --> D[04-Shooter]
    R --> E[05-Vision-AprilTag]
    R --> F[06-Upgrade-Kits]
    R --> G[07-Docs-and-Calculations]
    R --> H[08-Help-Forum]
    R --> M[09-Mechanisms]
    B --> B1[Mecanum Chassis Guide]
    B --> B2[Mecanum Wheels Presentation]
    C --> C1[Intake STL files]
    D --> D1[V3-Shooter-3D-Files]
    D --> D2[Testing-Photos-and-Videos]
    F --> F1[Shooter-Upgrade-Kit]
    F --> F2[Intake-Upgrade-Kit]
    M --> M1[Slides, Arm, Claw]
    M --> M2[Indexer, Flywheel, Hood, Turret]
    M --> M3[Odometry Pods, Tools]
    C1 -. printed for .-> F2
    D1 -. printed for .-> F1

    classDef build fill:#ffd166,stroke:#b8860b,color:#000
    classDef info fill:#e0e0e0,stroke:#777,color:#000
    classDef mech fill:#12BBF2,stroke:#0b7fa6,color:#000
    class B,C,D,E,F build
    class G,H info
    class M mech
```

---

## Get a copy

You can read every file on GitHub. To get a local copy:

```bash
git clone https://github.com/Aarav-111/FTC-India-Resources.git
cd FTC-India-Resources
```

If you do not use Git, click the green **Code** button on GitHub and choose **Download ZIP**. The repository has large videos and guides, so the download is large (about 200 MB).

---

## 02 Chassis

The chassis is the base for everything else. We use a mecanum drive.

| Chassis type | Strength | Best for |
|---|---|---|
| Mecanum drive | Moves in every direction | Precise alignment and scoring |
| Tank drive | Strong pushing power, simple build | Rookie teams and defence |
| Hybrid or custom | Mix of speed and control | Teams with experience |

- **[Mecanum Chassis Guide](./02-Chassis/Mecanum%20Chassis%20Guide.pdf)** (15 pages, [summary](./02-Chassis/Mecanum%20Chassis%20Guide.md)). A goBILDA style build with a U-channel frame, 4 x 104 mm GripForce mecanum wheels and 312 RPM Yellow Jacket motors. It covers the parts list, the X roller pattern, wiring, configuration names, motor directions, robot-centric and field-centric Java code, and a first drive checklist. We have not built and tested this exact chassis yet.

### Mecanum Wheels Presentation

A 23 slide deck by Aarav J. on what mecanum wheels are, why they help in FTC, and how to program them. It has animated examples that compare tank drive and mecanum drive. The times in those examples are illustrative, not measured.

| Format | Link |
|---|---|
| Google Slides | [Open the deck](https://docs.google.com/presentation/d/10t6m5lrtCYghSzNBLcLgv_6zWi-kxssT0vhTHXqJd7Y/edit) |
| PDF | [Mecanum Wheels Presentation.pdf](./02-Chassis/Mecanum%20Wheels%20Presentation.pdf) |
| PowerPoint | [Mecanum Wheels Presentation.pptx](./02-Chassis/Mecanum%20Wheels%20Presentation.pptx) |

---

## 03 Intake

The v1 intake roller is 180 mm long, about 30 mm across, with a 7 mm hex hole through its length. Start with [v1 by Aarav Jaisingh](./03-Intake/v1%20by%20Aarav%20Jaisingh.md). The [Printing Guide](./03-Intake/Printing%20Guide.md) has the print settings, and [Intake Calculations](./03-Intake/Intake%20Calculations.md) explains the sizes. The intake is not tested on a robot yet.

---

## 04 Shooter

The V3 shooter is designed for repeatable shots. A shooter that scores 9 out of 10 times is worth more than a fast one that scores 5 out of 10.

| # | File | Part | Size |
|---|---|---|---|
| 1 | `FTC Shooter V3 Rail Guard.stl` | V3 rail guard (main shooter) | about 217 x 88 x 116 mm |
| 2 | `prolabs_plain_sheet_0p2.stl` | OP2 (flex) sheet, print 2 | 88 x 104 x 0.2 mm |
| 3 | `plate_368_cut_5x5.stl` | Plate 368 replacement | 40 x 40 x 1.5 mm |

All three are in [04-Shooter/V3-Shooter-3D-Files](./04-Shooter/V3-Shooter-3D-Files). Print the rail guard sideways with no supports, so the shooter curve stays smooth. Print the sheet and plate flat. Photos and a walkaround video are in [Testing-Photos-and-Videos](./04-Shooter/Testing-Photos-and-Videos).

> Built on a robot. Our first short shooting test clip shows 10 of 11 shots from one spot landing in the target box. This is a self-test, not full test data. Fit numbers are from CAD.

There is also an [interactive shooter simulator](https://ftc-shooter-interactive-guide.netlify.app/) that compares V3 with the older V2.

---

## 05 Vision and AprilTag

A camera can find the AprilTags on the field and tell the robot where it is. This helps most in Autonomous.

- Pick a webcam with the [Camera buying Guide](./05-Vision-AprilTag/Camera%20buying%20Guide.md).
- Move to Java on FTC SDK v12.0 with the [Camera Integration Plan](./05-Vision-AprilTag/Camera%20Integration%20Plan.md) and the starter OpMode [CameraAimTeleOp.java](./05-Vision-AprilTag/CameraAimTeleOp.java). Not robot tested yet.
- Try ideas on a laptop with [FTC-camera(v1).py](./05-Vision-AprilTag/FTC-camera%28v1%29.py).

---

## 06 Upgrade Kits

| Kit | What is in the kit | Guide |
|---|---|---|
| [Shooter-Upgrade-Kit](./06-Upgrade-Kits/Shooter-Upgrade-Kit) | 1 V3 shooter, 2 Plate 368 (1 spare), 2 OP2 sheets, electrical tape, zip ties, a small bottle of super glue | [V3 Shooting Assembly Guide](./06-Upgrade-Kits/Shooter-Upgrade-Kit/V3%20Shooting%20Assembly%20Guide.pdf) (27 pages, 15 steps) |
| [Intake-Upgrade-Kit](./06-Upgrade-Kits/Intake-Upgrade-Kit) | 1 FTC intake attachment, foam, zip ties | [Intake Assembly Guide](./06-Upgrade-Kits/Intake-Upgrade-Kit/Intake%20Assembly%20Guide.pdf) (13 pages, 7 steps) |

For the intake kit, we mount the attachment on the intake hex shaft, then wrap the foam around it, layer by layer, until it reaches the POLLEN.

---

## 07 Docs and Calculations

- [FTC_Shooting_and_Intake_Mechanism.pdf](./07-Docs-and-Calculations/FTC_Shooting_and_Intake_Mechanism.pdf): strategy guide for the shooter and intake.
- [Shooter Trajectory Calculations](./07-Docs-and-Calculations/Shooter%20Trajectory%20Calculations.md): projectile motion, hood angle and launch speed, the CELL error window, flywheel RPM recovery, air drag and backspin, and shooting while moving, with a worked example and Python.

Key ideas: design the full cycle (pick up, transfer, aim, shoot), cut cycle time, and make it reliable first.

---

## 08 Help Forum

The [Help Forum](./08-Help-Forum/README.md) has FAQs, basics, common mistakes, troubleshooting and a glossary.

Have a question that is not answered there? Please ask us with the **[question form](https://forms.gle/SyWnmo3xL4crevMCA)**. It helps if you include:

- What you are trying to build
- What you have tried so far
- Photos or code snippets if possible

---

## 09 Mechanisms

Design guides for the mechanisms most FTC robots need after the chassis. Each page has design choices, worked maths, a starter Java OpMode, a build and test checklist, common mistakes and sources.

| Mechanism | Helps with | Starter code |
|---|---|---|
| [Linear Slides](./09-Mechanisms/Linear-Slides) | Reaching higher scoring spots | [LinearSlideTeleOp.java](./09-Mechanisms/Linear-Slides/LinearSlideTeleOp.java) |
| [Arm and Wrist](./09-Mechanisms/Arm-and-Wrist) | Picking up and placing in one move | [ArmTeleOp.java](./09-Mechanisms/Arm-and-Wrist/ArmTeleOp.java) |
| [Claw and Gripper](./09-Mechanisms/Claw-and-Gripper) | Placing an element exactly | [ClawTeleOp.java](./09-Mechanisms/Claw-and-Gripper/ClawTeleOp.java) |
| [Transfer and Indexer](./09-Mechanisms/Transfer-and-Indexer) | Feeding one ball at a time into the shooter | [IndexerTeleOp.java](./09-Mechanisms/Transfer-and-Indexer/IndexerTeleOp.java) |
| [Flywheel Launcher](./09-Mechanisms/Flywheel-Launcher) | Steady, closed-loop flywheel speed | [FlywheelTeleOp.java](./09-Mechanisms/Flywheel-Launcher/FlywheelTeleOp.java) |
| [Adjustable Hood](./09-Mechanisms/Adjustable-Hood) | Shooting from more than one spot | [HoodTeleOp.java](./09-Mechanisms/Adjustable-Hood/HoodTeleOp.java) |
| [Turret](./09-Mechanisms/Turret) | Aiming while driving | [TurretTeleOp.java](./09-Mechanisms/Turret/TurretTeleOp.java) |
| [Odometry Pods](./09-Mechanisms/Odometry-Pods) | Accurate Autonomous paths | [ThreeWheelOdometryTest.java](./09-Mechanisms/Odometry-Pods/ThreeWheelOdometryTest.java) |

The [mechanism calculator](./09-Mechanisms/Tools/mechanism_calc.py) checks torque, speed and encoder ticks for a slide, arm, turret or flywheel:

```bash
python3 09-Mechanisms/Tools/mechanism_calc.py slide --motor 312 --motors 2 --load-kg 1.5 --spool-mm 38
```

> Design guides only. We have not built these mechanisms yet. The Java compiles against FTC SDK 12.0.0, but it is not robot tested.

---

## Tips for Indian FTC teams

| Challenge | Practical tip |
|---|---|
| Parts take long to ship | Order key parts early and keep spares of motors and servos |
| Limited budget | Use 3D printed parts and aluminium sheet where possible |
| No experienced mentor | Use this repository and the Help Forum, and connect with nearby teams |
| Hot and humid conditions | Check batteries and wiring often. Heat affects performance |
| Limited field access | Build a partial practice field with the key scoring zones |

---

## Test status at a glance

| Resource | Status |
|---|---|
| V3 shooter | Built on a robot. First self-test clip: 10 of 11 shots from one spot landed in the box. No full test data yet. Fit numbers from CAD |
| Intake upgrade | Not tested on a robot yet |
| Mecanum chassis guide | Not built and tested by us yet |
| Camera Java code | Compiled against SDK v12.0. Not robot tested yet |
| 09-Mechanisms guides and code | Design only. Code compiles against SDK 12.0.0. Not robot tested |

Tested something from this repository? Please share your results with a [Test result issue](https://github.com/Aarav-111/FTC-India-Resources/issues/new/choose).

---

## Contributing

Found a mistake or have a better design? We would be glad to have your help. Please read [CONTRIBUTING.md](./CONTRIBUTING.md) first. In short:

1. Fork this repository and create a branch.
2. Put your files in the matching numbered folder, and add them to that folder's README.
3. Say clearly what is tested and what is not, and credit every source.
4. Open a pull request. The template will guide you.

Please follow our [Code of Conduct](./CODE_OF_CONDUCT.md). Questions go to the [question form](https://forms.gle/SyWnmo3xL4crevMCA) or a [Question issue](https://github.com/Aarav-111/FTC-India-Resources/issues/new/choose).

---

## Roadmap

| Planned addition | Status |
|---|---|
| Mecanum chassis guide | Done. Not built and tested by us yet |
| V3 shooter files, BOM and assembly guide | Done. First test clip online, full shooting test data planned |
| Intake Upgrade Kit and assembly guide | Done. Not tested on a robot yet |
| AprilTag camera buying guide and Java plan | Done. Java not robot tested yet |
| Mechanism design guides and starter code (09-Mechanisms) | Done. Not built or robot tested yet |
| Robot test results for the 09-Mechanisms code | Planned |
| More chassis CAD files | Planned |
| Improved AprilTag code (v2) | Planned |
| Autonomous path examples | Planned |
| Video build guides | Planned |

See [CHANGELOG.md](./CHANGELOG.md) for what changed and when.

---

## Credits

| Role | Name |
|---|---|
| Created by | Aarav J. |
| In collaboration with | Team R- Factor (FRC), led by Nilesh Shah |

Thank you to every team and mentor who shares knowledge openly. The 09-Mechanisms guides build on [Game Manual 0 (gm0)](https://gm0.org/), and every page links its sources.

---

## Cite this repository

Using these resources in an engineering portfolio, paper or presentation? GitHub's **Cite this repository** button (from [CITATION.cff](./CITATION.cff)) gives a ready citation.

---

## License

This project is under the MIT License. See the [LICENSE](./LICENSE) file for details.
