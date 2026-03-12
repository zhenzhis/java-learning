# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

A foundational Java learning project — exercises from a CNPI Java course (2021). **No build system, no framework, no packages.** Each class is a standalone exercise.

## Build & Run

No Maven/Gradle. Compile with JDK 21 directly:

```bash
# From the file's directory
cd src/01_basics
javac Test.java
java Test

# Or from project root
javac src/01_basics/Test.java
java -cp src/01_basics Test
```

## Structure

```
src/
├── 01_basics/      Test.java              — arithmetic, type conversion, modulo demos (has main())
├── 02_geometry/    Rectangle.java         — 3D rect, overloaded constructors
│                   Rectangle2.java        — side-swapping exercises
├── 03_objects/     Calculator.java        — stateful calculator with op count
│                   Calculator2.java       — stub/draft (single field only)
│                   Voiture.java           — car class (French naming)
│                   Compte.java            — bank account (renamed from compte.java)
│                   TestExam.java          — exam marks + qualification via switch
├── 04_logic/       BuyingHelp.java        — price range validation
│                   MathUtils.java         — renamed from Math.java (avoided java.lang.Math conflict)
└── 05_cistern/     CisternDraft.java      — first attempt, has known bugs (see comments)
                    Cistern.java           — corrected version (was ex12.java)

notes/              learn.java             — syntax snippets, NOT compilable
docs/               *.pdf                  — course PDFs and exercise sheets
```

## Known Issues in Existing Code

- `CisternDraft.java` `add()`: resets `currentVolume = 0` before adding — water always lost.
- `notes/learn.java`: bare statements outside any method — intentionally kept as raw notes.
- `Rectangle2.java` `swap3Sides()`: uses stale `length` after overwriting it — third value lost.
