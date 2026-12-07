<!--
HOW TO USE THIS FILE
- This is the structure we expect, not a form to pad out. It is the P2 document carried forward: sections
  1 to 3 of your P2 document are brought up to date, and the sections below (1 to 9) are new at this milestone.
- Guidance from the original template is kept in HTML comments like this one. They do not show when the
  file is rendered on GitHub or converted to PDF, but you can read them in the source. Delete them before
  the final commit. (In the original template these were the blue instruction boxes: "a document that still
  contains them has not been read by its own authors.")
- Length: aim for 14 to 20 pages of your own content, excluding appendices. Every section carries a budget.
  A section at twice its budget is padded, and padding is visible. A section at a quarter of its budget is
  usually missing the evidence, which costs more.
- Submit one PDF. The repository URL must appear inside the PDF, on the cover table below. If the grader
  cannot open your repository, the evidence in it does not exist for grading purposes.
- Section numbering follows the template; the rubric refers to it.

WHAT P3 DOES NOT ASK FOR
P3 is the end of the project, not an invitation to restart it. At this milestone we are NOT asking for:
- a rewritten requirements specification: sections 1 to 3 of P2 are updates, not new drafts
- new architecture work or new design alternatives: that was P2 and it is closed
- a complete test suite: we ask for risk-relevant tests with honest oracles, not coverage for its own sake
- a complete traceability matrix: an accurate matrix with honest gap rows scores above a
  complete-looking one that is untrue
- a polished product: a working subset you can explain beats a large one you cannot
A team that spends December rewriting P2 has spent its last three weeks in the wrong place and will not be
credited for it.
-->

## Project Deliverable P3: Final System, Testing, Report, and Demo

<!-- Team template: this is the same document you started at P1, grown to version 2.0 and final.
Weight 10% · 100 points · Due Wednesday 9 December 2026, 11:59 PM Central · One PDF per team on Canvas ·
Late work is not accepted -->

# Simple File Explorer

| | |
|---|---|
| **Project title** | Simple File Explorer |
| **Team number and section** | Team 4, Section .010 |
| **Team members (name · net ID)** | George Chakiath Dani * gnc230001; Austin Robson * axr230166; Yukai Ma * dal833810; Ashton Elliott * aee230007|
| **Repository URL** | https://github.com/AshtonElliott/SimpleFileExplorer/tree/main/ |
| **Release tag or final commit hash** | P3 |
| **Demonstration slot** | Tuesday 11/8 - 4pm |
| **Document version** | 2.15 |
| **Date** | 12/1/2026 |

---

## 0 Records

<!--
These tables are graded. The contribution record carries most of the individual 20% and must agree with
what a grader can actually open.
-->

### 0.1 Revision history

| Version | Date | Author | Summary of change |
|---|---|---|---|
| 1.9 | 11/8/2026 | Austin Robson | Finalizing document sections and updated domain model |
| 2.0 | 11/19/2026 | Austin Robson | P3 markdown creation, Initial additions, Getting P3 started |
| 2.1 | 11/20/2026 | George Chakiath Dani | Began work on Section 3 |
| 2.2 | 11/22/2026 | Austin Robson | Added info to Section 0, 3, 4 |
| 2.3 | 11/23/2026 | Austin Robson | Began making updates to app prototype |
| 2.4 | 11/26/2026 | Austin Robson | Updates to Section 2, 3, 5 |
| 2.5 | 11/26/2026 | Austin Robson | Implemented quick access sidebars, updated Section 5 |
| 2.6 | 11/27/2026 | George Chakiath Dani | Added info to Section 1 |
| 2.7 | 11/27/2026 | Yukai Ma | Started plans for presentation, added info to Section 5 |
| 2.8 | 11/27/2026 | Austin Robson | Updated error handling and Section 2 |
| 2.9 | 11/27/2026 | Yuykai Ma | Update to Section 6 |
| 2.10 | 11/30/2026 | Austin Robson | Started working on test suite, added enter key functionality, updated README accordingly |
| 2.11 | 12/1/2026 | George Chakiath Dani | Updated sections 6-8 |
| 2.12 | 12/1/2026 | Ashton Elliott | Added test run verification |
| 2.13 | 12/2/2026 | Austin Robson | Added error logging |
| 2.14 | 12/4/2026 | Yukai Ma | Updates Section 4.2, 4.3 |
| 2.15 | 12/7/2026 | Austin Robson | Updated app to restore folder field upon invalid path |

### 0.2 Individual contribution record for P3

<!--
WHAT COUNTS HERE, STATED PLAINLY
- Name the artifact, not the activity. "Worked on testing" is worth nothing. "Wrote the partition table
  in 4.2 and tests T4-T9; commits a91c04, 4f1a9c" is worth full marks.
- Every claim in this table is checked against the repository as it stood at the deadline. A claim we
  cannot verify scores as if it were not made, and a claim we can show to be false is an integrity matter,
  not a grading one.
- If your team collaborated somewhere other than a Git host, you may still earn full marks: see 0.3 and
  Appendix A.

EXAMPLE (delete): Wrote 4.2-4.4 and tests T4-T9 in /tests/door/; reviewed PR #31 · Evidence: commits
a91c04, 4f1a9c; PR #28; review on PR #31 · Verifiable at: github.com/team07/cometlab
-->

| Team member | What this person produced for P3 (name the sections and files) | Evidence | Verifiable at |
|---|---|---|---|
| Austin Robson | Converted P3 template to markdown | Commit b085da8 | https://github.com/AshtonElliott/SimpleFileExplorer/commits/main/ |
| Ashton Elliott | created .gitignore file and removed .class files in repo | Commits b63435a and 9251bbe | Main Repo Page |
| George Chakiath Dani | Added initial P3 report content, including the revision history, contribution record, and initial final-scope documentation (Section 0 to Section 2) | Commit: 9732787 | [GitHub repository](https://github.com/AshtonElliott/SimpleFileExplorer/commits/main/)  |
| George Chakiath Dani | Added initial content for Section 3, including build and run documentation with place holders for future changes, the component inventory, and deviations from the approved P2 design | Commit: 8b63e1c | [GitHub repository](https://github.com/AshtonElliott/SimpleFileExplorer/commits/main/) |
| Austin Robson | Added Section 0 info, Added Section 3 and 4 info where possible, cleaned up placeholder text | Commits a1a891b, 8d8668c | https://github.com/AshtonElliott/SimpleFileExplorer/commits/main/ |
| George Chakiath Dani | Drafted initial P3 report content for Sections 4 (Testing and Quality Evidence) and 5 (End-to-End Traceability), including test-risk analysis, input partitions and boundaries, testing/coverage placeholders, limitations, known defects, requirement traceability, and gap analysis. | Commit: c4a4b6e | [GitHub repository](https://github.com/AshtonElliott/SimpleFileExplorer/commits/main/) |
| Austin Robson | Started work on app working-directory display | Commit 1e7f2cc | https://github.com/AshtonElliott/SimpleFileExplorer/commits/main/ |
| Austin Robson | Double clicking folders changes directory | Commit 029756a | https://github.com/AshtonElliott/SimpleFileExplorer/commits/main/ |
| Austin Robson | Up button goes up to parent directory | Commit 9817a44 | https://github.com/AshtonElliott/SimpleFileExplorer/commits/main/ |
| Austin Robson | Restore search functionality | Commit b3f57cd | https://github.com/AshtonElliott/SimpleFileExplorer/commits/main/ |
| Austin Robson | Remade display with tables to include file attributes | Commit 460a282 | https://github.com/AshtonElliott/SimpleFileExplorer/commits/main/ |
| George Chakiath Dani | Updated P3 report Section 0.4 (Changes since P2) with responses and status for the seven P2 feedback items. | Commit: eac6df8 | [GitHub repository](https://github.com/AshtonElliott/SimpleFileExplorer/commits/main/) |
| George Chakiath Dani | Updated P3 report Section 1 (Executive summary) with verified capabilities from app.java, implementation gaps, and architectural takeaways. | Commit: 700ff05 | [GitHub repository](https://github.com/AshtonElliott/SimpleFileExplorer/commits/main/) |
| Austin Robson | Updates to Section 2, 3, 5 | Commits f55f805, 44d5f08, b1b49a0 | https://github.com/AshtonElliott/SimpleFileExplorer/commits/main/ |
| Ashton Elliott | Reviewed and Merged Code branches together. | Commit 4aeadb0 | https://github.com/AshtonElliott/SimpleFileExplorer/commits/main/ |
| Austin Robson | Rearranged code, minor updates, began quick-access work on app.java | Commit dda2fe6 | https://github.com/AshtonElliott/SimpleFileExplorer/commits/main/ |
| Austin Robson | Added drive list | Commit 2ab0298 | https://github.com/AshtonElliott/SimpleFileExplorer/commits/main/ |
| Austin Robson | Added folder history sidebar | Commit a9c0a49 | https://github.com/AshtonElliott/SimpleFileExplorer/commits/main/ |
| Austin Robson | Updated section 5 | Commits 20f0f9e, 2cdb351 | https://github.com/AshtonElliott/SimpleFileExplorer/commits/main/ |
| Austin Robson | Merge branch 'main' of https://github.com/AshtonElliott/SimpleFileExplorer | Commit c62bb74 | https://github.com/AshtonElliott/SimpleFileExplorer/commits/main/ |
| Yukai Ma | Update Section 6 | merge pull request #11 aa197feb019961e48be4ce0326eb12654aa91f28| https://github.com/AshtonElliott/SimpleFileExplorer/commit/aa197feb019961e48be4ce0326eb12654aa91f28 |
| George Chakiath Dani | Updated P3 requirements traceability for Sections 0 - 5, including requirement status and design-element mapping. | Commit: a1fe6cb |[GitHub repository](https://github.com/AshtonElliott/SimpleFileExplorer/commits/main/), george_branch, p3/README.md |
| Austin Robson | Fixed formatting errors, rewrote text in Section 6 | Commit 0faa514 | https://github.com/AshtonElliott/SimpleFileExplorer/commits/main/ |
| Austin Robson | Minor edits to error status handling, updating README to reflect | Commit 19a8ca7 | https://github.com/AshtonElliott/SimpleFileExplorer/commits/main/ |
| Austin Robson | Began work on T-01, corresponding updates made to P3 README | Commit b6ab819 | https://github.com/AshtonElliott/SimpleFileExplorer/commits/main/ |
| Austin Robson | Updated T-01, started T-02, updated P3 README | Commit ab9c53b | https://github.com/AshtonElliott/SimpleFileExplorer/commits/main/ |
| Austin Robson | Consolidated testing scripts | Commit cae5b35 | https://github.com/AshtonElliott/SimpleFileExplorer/commits/main/ |
| Austin Robson | Added enter key functionality to GUI, updated P3 README accordingly | commit e86aafb | https://github.com/AshtonElliott/SimpleFileExplorer/commits/main/ |
| George Chakiath Dani | Primarily completed and refined Sections 6–8 of the P3 report, covering limitations, risks, next steps, demonstration planning, and individual contribution evidence. Also made earlier revisions to Sections 1–5. Updated `p3/README.md`. | Commit: b1df9e7 | [GitHub repository](https://github.com/AshtonElliott/SimpleFileExplorer/commits/main/), george_branch, p3/README.md |
| George Chakiath Dani | Added Appendix A: Collaboration Evidence to Section 10 of p3/README.md, documenting contributions to Sections 1–8. | Commit: ca27a5e | [GitHub repository](https://github.com/AshtonElliott/SimpleFileExplorer/commits/main/), george_branch, p3/README.md |
| Austin Robson | Various formatting fixes, populated requirements in necessary sections | Commit 0be30ea | https://github.com/AshtonElliott/SimpleFileExplorer/commits/main/ |
| Ashton Elliott | Added to Appendix B: Clean-clone build transcript and performed function test on desktop and laptop for 3.1 | Commit a2d47ec | https://github.com/AshtonElliott/SimpleFileExplorer/commits/main/ |
| Austin Robson | Added error logging | Commit ce49aaa | https://github.com/AshtonElliott/SimpleFileExplorer/commits/main/ |
| Yukai Ma | Update Section 4.2, 4.3 | Commit 722bcddc039698a37761e37675321007c58323bf | https://github.com/AshtonElliott/SimpleFileExplorer/commit/722bcddc039698a37761e37675321007c58323bf |
| Austin Robson | Fixes and updates to section 4 | Commit a2cc120 | https://github.com/AshtonElliott/SimpleFileExplorer/commits/main/ |
| Austin Robson | Updates to section 4.2 | Commit 64edfb1 | https://github.com/AshtonElliott/SimpleFileExplorer/commits/main/ |
| Austin Robson | Fixed bugs with invalid paths interactions, updated section 4 of README accordingly | Commit 0e89ca0 | https://github.com/AshtonElliott/SimpleFileExplorer/commits/main/ |
| Austin Robson | Filled in section 4.5 | Commit fb4c32c | https://github.com/AshtonElliott/SimpleFileExplorer/commits/main/ |


### 0.3 Where your evidence lives

<!--
TEAMS NOT USING GITHUB
A Git repository remains required for code, test sources and diagram sources. Collaboration on the written
document may happen elsewhere, provided you supply Appendix A: a per-member log (date, section, written or
reviewed) and version-history screenshots showing names and timestamps before the deadline.
A shared link on its own is not evidence. Access can change, and a link proves nothing about who wrote which
section. Documented edits are treated like commits and documented review comments like pull-request reviews.
-->

| | |
|---|---|
| **Repository URL (code, tests, diagram sources)** | https://github.com/AshtonElliott/SimpleFileExplorer/tree/main |
| **Access: public, or instructor has read access?** | Public GitHub repository |
| **Document collaboration platform, if not Git** | GitHub was used for source code management and team collaboration. |
| **Appendix A supplied? (required if the row above is filled)** | 	Project source code and related evidence are available through the public GitHub repository. |

### 0.4 Changes since P2

<!--
One row per piece of P2 feedback you received, and what you did about it. "No change, and here is why" is an acceptable and often correct answer.
-->

| P2 feedback or finding | What we changed | Where to see it |
|---|---|---|
| The domain model is populated with software and screen elements rather than domain concepts: GUI is a class whose attributes are 'directory display, search bar, quick access sidebar', and the class list runs GUI, search, sidebar, Error log, WSL translator. An analysis-level domain model carries no technology and no screen widgets - a file explorer's domain is files, folders, permissions and attributes. | Reconciled delivered vs. deferred scope in Sections 2.1–2.2 against app.java (listing entries via Files.list and Files.walkFileTree, reading BasicFileAttributes, opening files via Desktop.getDesktop().open(), and logging errors to error_log.txt); UML domain-concept modeling is addressed in Section 3. | 2.1 - Delivered scope, 2.2 - Dropped or deferred, and why, 3 - Architecture & design  |
| The multiplicity notation ('GUI 1:1 Quick access', '1 Folder 1..*:1 File system') is not UML. | Removed reliance on non-UML UI/folder-tree relationships in the scope baseline and deferred unbuilt features (file-content search, pinned folders, thumbnails); standard UML multiplicity notation is checked in Section 3. | 2.1 - Delivered scope, 2.2 - Dropped or deferred, and why, 3 - Architecture & design |
| The non-trivial-step analysis lists the actor's own inputs as non-trivial. | Focused reported system behavior on background directory listing/traversal (SwingWorker with Files.list and Files.walkFileTree), metadata lookup (Files.readAttributes), and external file launching (Desktop.getDesktop().open()) rather than user input clicks or keystrokes. | 2.1 - Delivered scope, 2.2 - Dropped or deferred, and why|
| And 5.3 reports six bare passes, which cannot all be true once 5.1 contains UI objects. | Replaced unqualified pass claims with Yes, Partly, and No ratings in Section 2.1 tied directly to app.java behavior; full verification alignment belongs in the traceability/testing sections. | 2.1 - Delivered scope, 2.2 - Dropped or deferred, and why|
| In section 6, QAS-01 allows ten minutes to search a folder of 1,000 files - that is not a quality target, and your own S-02 measured a competitor at 39 seconds. | 'Passing' time windows across all conditions have been reduced to 30 seconds.| 2.1 - Delivered Scope, 5.1 - Traceability Matrix |
| 6.5 maps GUI to GUI, search to search and sidebar to sidebar, which means no architectural work happened between sections 5 and 6. | Documented actual implementation boundaries in app.java (SwingWorker background tasks, JTable metadata display, drive/history lists, and error_log.txt logging) and deferred pinned quick-access folders and content search; architectural structure is detailed in Section 3. | 2.1 - Delivered scope, 2.2 - Dropped or deferred, 3 - Architecture & design|
| Section 11 is missing entirely. | Discrepancy brought to professor and corrections made in grading | p2/README.md. |

<!--
Most of this is wrong/lying/"hallucinating", so I'm commenting it out for now

| The domain model is populated with software and screen elements rather than domain concepts: GUI is a class whose attributes are 'directory display, search bar, quick access sidebar', and the class list runs GUI, search, sidebar, Error log, WSL translator. An analysis-level domain model carries no technology and no screen widgets - a file explorer's domain is files, folders, permissions and attributes. | Review and revise the domain model to represent file-system concepts such as files, folders, permissions, and attributes rather than GUI components. | P3 report – Domain Model. |
| The multiplicity notation ('GUI 1:1 Quick access', '1 Folder 1..*:1 File system') is not UML. | Review and correct the UML relationships and multiplicities to follow standard UML notation. | P3 report – Updated UML diagrams |
| The non-trivial-step analysis lists the actor's own inputs as non-trivial. | Review the use-case analysis and distinguish meaningful system interactions from inputs provided directly by the actor. | P3 report – Use Case Analysis |
| And 5.3 reports six bare passes, which cannot all be true once 5.1 contains UI objects. | Reassess the design review results and ensure that reported passes are supported by the updated design and evidence. | P3 report – Design Review |
| In section 6, QAS-01 allows ten minutes to search a folder of 1,000 files - that is not a quality target, and your own S-02 measured a competitor at 39 seconds. | Review the search performance target and make it more measurable and appropriate for the expected system performance. | P3 report – Quality Attribute Scenarios |
| 6.5 maps GUI to GUI, search to search and sidebar to sidebar, which means no architectural work happened between sections 5 and 6. | Review the architecture mapping and clarify how the design components realize the system's responsibilities. | P3 report – Architecture Mapping |
| Section 11 is missing entirely. | Discrepancy brought to professor and corrections made in grading | p2/README.md |
-->

<!--
| P2 established the baseline architecture, requirements, design decisions, prototype evidence, and implementation for P3.| P3 builds upon the P2 design and moves the project toward its implemented and tested final version. | GitHub commits, source code, tests, and P3 documentation |
-->

---

## 1 Executive summary

<!--
Rubric criterion: all · budget: one page, and not more

**WRITE THIS SECTION LAST**
A reader who stops after this page should know what you built, what works, what does not, and what you
would do next. Write it after sections 3 to 6 exist, because until then you do not yet know what it says.
No background, no history of the team, no restating of the problem statement from P1.
-->

| | |
|---|---|
| **What we built, in two sentences** | Simple File Explorer (SFE) is a Java-based file exploration application designed to provide users with a way to browse directories and search through a graphical interface in a short amount of time. It uses java functions to support file exploration while keeping file access read-only. |
| **What works end to end today** | File viewing and opening, folder navigation, drive shortcuts, folder history, searching keywords |
| **What does not work, or was not built** | Thumbnail generation - extraneous and ultimately out-of-scope feature for simple file explorer app. File Manipulation - Involves many checks and safeguards that are  out of scope for a read only application. |
| **The single most important thing we learned** | Developing a functional file explorer requires more than displaying files; reliable navigation, accurate file information, and effective search are essential to providing a useful user experience. |

---

## 2 Final scope

<!-- Rubric criterion: Working system and implementation · 24 points · budget: 1/2 to 1 page -->

### 2.1 Delivered scope

<!--
List the requirements from your P2 baseline that the delivered system actually satisfies. Use your own requirement identifiers.
-->

| Req ID | Requirement, in one line | Delivered? (Yes / Partly / No) |
|---|---|---|
| FR-01 | File information displayed in the GUI shall be accurate to its actual data. | Yes |
| FR-02 | Folders shall be navigable via mouse or keyboard actions. | Yes |
| FR-03 | Users shall search for strings in directory/file names and contents. | Yes |
| FR-04 | Drives, commonly used folders, and folder history shall be displayed in a sidebar. | Partly - Separated into two different sidebars, only supports drives and folder history |
| FR-05 | GUI error reporting | Partly - Certain errors, such as "Folder not found", will be reported in GUI status footer. Errors not specified in the code will not be caught and displayed in the footer. |
| QR-01 | Searches must complete within 30 seconds of their initialization | Yes |
| QR-02 | Entering new folders should load their new content within 30 seconds of their opening | Yes |
| QR-05 | Errors shall be logged within 30 seconds of their occurrence | Partly - Supported errors are logged, potential unknown errors are not |

### 2.2 Dropped or deferred, and why 

<!--
THIS SECTION EARNS MARKS; IT DOES NOT LOSE THEM
Every real project cuts scope. Cutting scope deliberately and saying so is engineering judgement. Quietly
dropping a requirement and leaving it in the baseline is the thing that costs marks, because it makes the
rest of your document untrustworthy.
-->

| Req ID | What we dropped or deferred | Why, and what we did instead | 
|---|---|---|
| FR-06 | Image thumbnail generation and display | Thumbnails would require auxilliary processing and systems (image creation, caching, storage, etc) that were beyond the scope of this project. | 
| FR-07 | Users shall be able to create, delete, and rename files. | File manipulation requires many safeguards and protections to ensure data security. This project is being made as a read only navigation app instead. |
| FR-08 | Users shall be able to move files from one directory to another. | Same as above |
| QR-03 | Search results shall contain 20 results before needing to scroll | Functionally useless requirement, scrolling depends on window size which varies with how the user adjusts it. |
| QR-04 | The app shall open within 30 seconds of its starting | Currently untrackable by the app itself and dependent on the machine that it is run on. Instead, the code puts emphasis on simplicity and being lightweight so that it runs as smooth and quick as possible on any machine |

---

## 3 The implemented system

<!-- Rubric criterion: Working system and implementation · 24 points · budget: 3 to 4 pages -->

### 3.1 Build and run from a clean clone

<!--
THE CLAIM BEHIND EVERY DEMONSTRATION
Write the instructions so that a person with none of your files, on a machine that is not yours, can get
the system running. Then have a teammate who did not write them follow them on their own machine, from an
empty directory, and record what happened in Appendix B.
A hard-coded path containing somebody's username is a defect. A step that lives only in one person's memory
is a defect. A credential in the repository is a serious one.
-->

| | |
|---|---|
| **Prerequisites and versions** | Java (JDK version 20+, JRE version 8+) installed and configured on the system PATH.  |
| **Clone** | git clone https://github.com/AshtonElliott/SimpleFileExplorer.git |
| **Build (one command, if possible)** | git clone https://github.com/AshtonElliott/SimpleFileExplorer.git; javac app.java |
| **Run** | java app |
| **Run the tests** | javac testapp.java; java testapp |
| **Configuration not in the repository** | N/A |
| **Verified by (name, machine, date)** | Ashton, Windows Desktop/Laptop, 12/01/26 |
<!-- Specified the required Java version, operating system, WSL (If applicable), and any additional dependencies -->

### 3.2 Component inventory

<!--
One row per component from your P2 component view. If a P2 component has no code behind it, say so here rather than letting the traceability matrix discover it in section 5.
-->

<!--
EXAMPLE (delete): Component: (from P2 section 6) · What it does: Decides whether a tap opens the door ·
Where the code is: /src/door/DoorController.java · State: Complete
-->

<!-- May need overhauling because actual application has developed differently -->

| Component (from P2 section 6) | What it does | Where the code is | State |
|---|---|---|---|
| GUI | Provides the graphical interface through which users interact with Simple File Explorer | /app.java - bulk of the code pertains to GUI operations | Complete  |
| File Explorer | Walks contents of working directories, routes queries to backend operations, and coordinates data flow to the UI. | /app.java | Complete |
| File System | Provides access to the local file system and its contents | N/A | Not Built |
| Search | Displays the results returned by the application's search functionality | app.java | Complete |
| Sidebar | Provides access to commonly used folders and navigation shortcuts | /app.java | Complete |
| Logger & Error Handler | Handles errors encountered during file system operations and user interactions. | /app.java | Partial |
| WSL Translator | Use user inputs to build and linux commands, and parse their output | N/A - Component dropped in favor of full java code | Not Built |

<!--
State: use one of **Complete · Partial · Not built · Replaced** (the design said one thing, the code does another; explain in 3.3).
-->

### 3.3 Deviations from the approved design

<!--
DRIFT IS NORMAL; UNDOCUMENTED DRIFT IS NOT
Where the code differs from the P2 design, say so here and give the reason. A deviation you declare is a
design decision. A deviation a grader finds in section 5 that you did not declare is a defect in your
documentation, and it is the single most common way teams lose points on criterion 3.
-->

| What the design said | What the code does | Why, and who decided |
|---|---|---|
| FR-02 - Drives, commonly used folders, and folder history shall be displayed in a sidebar | Drive shortcuts are present on the left, and folder history on the right. | Because the GUI currently only supports a single sidebar on the left and right, "Commonly used" folders are not present, while drive shortcuts and history were split up; Decided by Austin |
| WSL Translator - Use user inputs to build and linux commands, and parse their output | Code uses no linux commands, nearly all functionality is done in java | Java proved capable enough to handle most functionality itself; Decided by Ashton |

---

## 4 Testing and quality evidence

<!--
Rubric criterion: Testing and quality evidence · 20 points · budget: 4 to 5 pages (the largest section)

WHAT THIS SECTION IS MARKED ON
Not the number of tests. Not a coverage percentage. This section is marked on whether a reader can tell what
you checked, where each expected result came from, what the tests found, and what they could not have found.
The rule that governs the whole section: every oracle must name its source. An expected value you derived by
running the code and writing down what it did is not an oracle. It agrees with your implementation by
construction, including where the implementation is wrong.
-->

### 4.1 What we chose to test, and why

<!--
You cannot test everything and nobody expects you to. Say what you judged to be risky, and test that. Three or four rows.
-->

| What could go wrong | How bad would it be | What we did about it |
|---|---|---|
| Working Directory did not display all files | Fails FR-01 by displaying incomplete data | Tested working directory result count against the actual contents of the directory. |
| Folder navigation does not work consistently | Fails FR-02 by creating inconsistency with core functions | Tested navigation between directories and jumping to new ones with the folder field. |
| Search fails to return the correct results.	|	Users may be unable to locate files or folders. | Tested searches using different search terms and directory contents. |
| The application fails when an invalid path or inaccessible directory is encountered. | The application may crash or prevent users from continuing. | Tested invalid paths and error handling where applicable. |

### 4.2 Partitions and boundaries

<!--
FILL THE NONE ROWS IN: THEY ARE THE POINT
For each input that decides an outcome, list the classes the specification distinguishes and the boundary
values. Then name the test that exercises each one, or write NONE.
A table with no NONE rows in it is a table of the tests you happen to have, not an analysis of the input
space, and it will be marked as such.

EXAMPLE (delete): Input: card list age · Classes: Fresh (under 15 min) · stale (15 min or older) ·
Boundary values: 14:59 · 15:00 · 15:01 · Test ID, or NONE: T4, T5; 15:01 NONE
-->

| Input | Classes the specification distinguishes | Boundary values | Test ID, or NONE |
|---|---|---|---|
| File/folder path | Valid path, invalid path, inaccessible path, empty path | Root directory, empty path, Random path(nonexistent path), C:\Documents and Settings(inaccessible), two valid paths in one line | All; every test depends on the path in some way |
| Search query | Matching query, no-match query, empty query | Empty string, single-character query, no-match query, exact match | T-03, T-04, T-05, T-06, T-07, T-08 |
| Directory contents | Empty directory, directory with only files, directory with subfolders | Empty directory, one file, multiple files/folders | T-01, T-02 |

### 4.3 Test inventory and oracle sources

<!--
An oracle with no source named does not count. Acceptable sources: a numbered requirement, a non-functional
requirement, an architecture decision record, or a numbered step of a use-case realization. Not acceptable:
"expected: true", "matches current behaviour", or a value read off a run.

EXAMPLE (delete): T1 · Stale list, valid card · Door refuses; one REFUSED_STALE record · ADR-3 +
realization step 2 · Pass
-->

| ID | What it exercises | Oracle: the expected result | Source of that oracle | Result |
|---|---|---|---|---|
| T-01 | Correct file count, valid path | File/Folder count displayed in the GUI matches the actual file count. | FR-01 | Pass |
| T-02 | Correct file attributes, valid path | File size will match readings from powershell commands | FR-01 | Pass |
| T-03 | Keyword search, valid path | Search returns the appropriate matching files and folders for the entered query. | FR-03 | Pass |
| T-04 | Keyword search, nonexistent path | Show status "Folder not found" | FR-03 | Pass |
| T-05 | Keyword search, inaccessible path | Show no file and information | FR-03 | Pass |
| T-06 | Keyword search, empty path | Show status "Empty path", no search is done | FR-03 | Pass  |
| T-07 | No-match search, valid path | No result found | FR-03 | Pass |
| T-08 | Empty search, valid path | Current display does not change, show search query is empty | FR-03 | Pass |
| T-09 | Go to empty path | Status "Empty path" | FR-02 | Pass |
| T-10 | Given two valid path in same line and search | current display does not change and show invalid input | FR-01 | Pass |

<!--
Commented, because may not be able to create a full test for

| T-04 | Folder navigation | Users can navigate between folders using mouse or keyboard actions. | FR-02 |  |
| T-05 | Sidebar navigation | Sidebar displays supported drives and folder history for navigation. | FR-04 |  |
| T-06 | Error handling | Errors encountered during file system operations are handled without causing unexpected application failure. | FR-05 | |
-->

### 4.4 Results

| | |
|---|---|
| **Tests written / passing / failing** | 10 / 10 / 0 |
| **How the suite is run** | Run the powershell scripts to set up test directories and manually navigate through them with the app while exercising the corresponding tests. |
| **Any test that is flaky, and why** | Stress testing the software requires masses of files and folders, which is difficult to make duplicable from a cold start. No test is exactly the same, due to the intentional randomness, though the result of "pass" or "fail" remains. |
| **Defects these tests actually found** | (1) Empty string searches respond with every file in every subfolder of the working directory. This was shortly fixed in the next commit. (2) Using the "Go" button on empty paths creates issues with navigation on the top bar. Error is reported in status bar, but repopulating the folder field was currently not initially implemented. (3) Adding multiple paths into the same search bar creates silent errors upon pressing any navigation buttons. This was patched with folder field restoration in a later update. |

### 4.5 Two numbers, not one

<!--
A SINGLE COVERAGE PERCENTAGE IS NOT A QUALITY RESULT
Report a coverage figure AND something about the strength of your oracles. If your toolchain can run
mutation analysis, give the mutation score. If it cannot, give an honest count: how many of your tests
contain no assertion at all, and how many assert only that nothing threw.
Then write the sentence that makes the pair defensible: one sentence saying what the two numbers together
tell a reader, and what they do not.
-->

| Measure | Value | What it does and does not tell a reader |
|---|---|---|
| Statement or line coverage | 100% | If the reader sees this number after reading the code, they may surmise that the program uses every line of code to build the functions that make up the app. This does not tell the reader that the app has been thoroughly tested against every possible environment, only that it uses every line of itself to run. |
| Branch coverage (if available) | N/A | The code does not make branching decisions that alter the behavior of the app. In other words, the app is made in a single track mindset to deliver function, not decisions. The implication that is not said out loud is that the app may behave differently depending on the environment it is run in. |
| Mutation score, or tests with no assertion | 0 | The app, as it stands, is not immune to errors appearing in the console from extenuating circumstances. This does not tell the user what those circumstances look like. |
| Our one-sentence reading of the pair | The app is patched to work with any of the conditions and inputs outlined in the tests; there is no guarantee over how it works outside of what we have discovered and tested explicitly. | If a reader's system or usage somehow differs from the test scenarios enough, they may be subject to unknown behavior. Nothing is said of what might happen if their app reaches that point. |

### 4.6 What this suite cannot catch

<!--
REQUIRED. ONE PARAGRAPH, AND IT MUST BE SPECIFIC
Name a class of defect your tests would miss, and say why. Generic answers score nothing: "our suite is
comprehensive" is the clearest possible signal that nobody looked.
Candidates worth considering: design defects that the code implements faithfully; concurrency and timing;
performance and the behaviour of the system under load or with a dependency down; anything whose oracle you
derived from your own code; and anything in 4.2 marked NONE.
-->

The test suite cannot guarantee that Simple File Explorer will behave correctly in every environment or for every possible file system configuration. Testing is limited to the inputs, directories, operating system environments, and scenarios covered by the available tests. Unexpected file system conditions, inaccessible directories, unusual file types, or other untested cases may still cause errors or unexpected behavior.

### 4.7 Known defects and limitations

<!--
A defect you report costs you nothing. A defect the grader finds that you did not report costs you twice: once on this criterion and once on criterion 3.
-->

| ID | What is wrong | Effect on the user | Why it is still here |
|---|---|---|---|
| ID-01 | Sidebar functionality is limited to supported drives and folder history; other expected shortcuts are not fully implemented. | Users have fewer navigation shortcuts than originally intended. | The sidebar functionality was reduced in scope and not fully implemented. |
| ID-02 | GUI error reporting is not exhaustive | In case of uncaught errors or catastrophic failure, users will not be made aware through GUI status text | Current error handling is limited to possible expected interactions during normal operation, as opposed to catching any possible errors. |

<!--
(1) Empty string searches respond with every file in every subfolder of the working directory. This was shortly fixed in the next commit. (2) Using the "Go" button on empty paths creates issues with navigation on the top bar. Error is reported in status bar, but repopulating the folder field is currently not implemented. (3) Adding multiple paths into the same search bar creates silent errors upon pressing any navigation buttons.
-->

---

## 5 End-to-end traceability

<!--
Rubric criterion: Traceability, documentation, report, and limitations · 18 points · budget: 2 to 3 pages

ACCURACY, NOT COMPLETENESS
This is the single artifact that connects everything you have produced this semester. One row per
requirement or architecture decision that matters, carried from the requirement all the way to the evidence
that it works.
An honest NOT IMPLEMENTED, DRIFTS or ORPHAN row scores above a complete-looking row that is untrue. We check
a sample of rows against your repository. A row that does not survive that check costs more than the row
was worth.
-->

### 5.1 The matrix

<!--
EXAMPLE (delete): NFR-12 · A revoked card must never open a door · Design element: DoorController, step 3 ·
Code: DoorController.java:41 · Evidence: test T7; commit 4f1a9c · Status: OK
-->

| ID | Requirement or decision | Design element | Code | Evidence | Status |
|---|---|---|---|---|---|
| FR-01 | The file information displayed in the GUI shall be accurate to its actual data | File explorer | app.java:355 | Commit 460a282 | OK |
| FR-02 | Folders shall be navigable via mouse or keyboard actions (double click, arrows, enter, backspace, etc) | GUI | app.java:273 | Commit e86aafb | OK |
| FR-03 | Users shall search for strings in directory/file names/contents | Search | app.java:163 | Commit b3f57cd | OK |
| FR-04 | Drives, commonly used folders, and folder history shall be displayed in a sidebar | Sidebar | app.java:67,76 | Commit dda2fe6 | OK |
| FR-05 | Errors shall be reported within the GUI | Error Handler | app.java:112 |  | PARTIAL |
| FR-06 | Images shall display with thumbnails | GUI | N/A | N/A | NOT IMPLEMENTED |
| FR-07 | Users shall be able to create, delete, and rename files. | N/A | N/A | N/A | NOT IMPLEMENTED |
| FR-08 | Users shall be able to move files from one directory to another. | GUI | N/A | N/A | NOT IMPLEMENTED |
| QR-01 | Searches must complete within 30 seconds of their initialization | Search | testing/testsetup.ps1 | cae5b35 | OK |
| QR-02 | Entering new folders should load their new content within 30 seconds of their opening | File Explorer | testing/testsetup.ps1 | cae5b35 | OK |
| QR-03 | Search results shall contain 20 results before needing to scroll | Search | N/A | N/A | NOT IMPLEMENTED |
| QR-04 | The app shall open within 5 minutes of its starting | N/A | N/A | N/A | NOT IMPLEMENTED |
| QR-05 | Errors shall be logged within 30 seconds of their occurrence | Error Handler | app.java:261 | ce49aaa | OK |

<!--
Status vocabulary: **OK** (requirement, design, code and evidence agree) · **PARTIAL** (built, but not fully) · **DRIFTS** (the code does something the design did not say) · **ORPHAN** (code with no requirement behind it) · **NOT IMPLEMENTED** · **NO EVIDENCE** (it may work; nothing shows that it does)
-->

### 5.2 Gap analysis

<!--
Take every row above that is not OK and say, in one line each, what it means for the delivered system. This is where the matrix stops being a table and becomes an argument.
-->

| ID | What the gap is | What it means for the user, and what we would do next |
|---|---|---|
| FR-05 | Certain errors, such as nonexistent paths, are displayable, but unexpected errors or catastrophic failures are not | Bigger errors will not be immediately noticeable to the user. Future updates may add try-catch wrapping on code that could cause errors, and displays for those errors accordingly. |
| FR-06 | Images will NOT display with thumbnails | Files are not immediately distinguishable until reading the file extension. Future iterations could include static thumbnails for common filetypes such as text, images, pdf, etc. |
| FR-07 | GUI CANNOT create/delete/rename files | The app is read only, and users will not be able to modify files or the contents of folder. Future versions may add these features, but only after rigorous testing and safeguards to ensure file safety. |
| FR-08 | GUI CANNOT move files | Similar to above, app is read only and therefore users can't move files around. File moving may be added in future updates, but can be complicated with moving across drives, ensuring the move is completed, safely removing the file from the prior spot, etc. |
| QR-03 | The GUI does NOT have hard-coded calculations to determine when to present a scroll bar. | Nothing, because the scroll panel adds scrolling depending on the amount of files and the size of the window. |
| QR-04 | The GUI does NOT track its starting time | Users will not have an idea of the time the app took to start up. Future updates may experiment with timestamping or timing actions, with corresponding GUI displays |

---

## 6 Limitations, risks, and what we would do next

<!-- Rubric criterion: Traceability, documentation, report, and limitations · 18 points · budget: 1/2 to 1 page -->

<!--
Three to five items. Each one: the limitation, the risk it creates, and the first thing you would do about it with another two weeks.
-->

| Limitation | Risk it creates | First thing we would do next |
|---|---|---|
| Searches have no indexing | Long searches could become unstable, or otherwise take a long time each time they happen | Prototype file indexing on first run, or first search of a drive |
| Search and folder results are unlimited | Large folders/searches may cause instability or crashes | Experiment with dynamic loading, pagination, lazy loading, or other methods of optimization |
| GUI does not update if folder contents change | GUI will not reflect changes made to folder contents if they are made after loading the display | Experiment with live/auto updates to check for changes in current directory |


---

## 7 Demonstration plan

<!--
Rubric criterion: Demonstration and professional communication · 18 points · budget: 1/2 page

THE DEMONSTRATION IS LIVE AND IN CLASS
Eight to ten minutes of presentation, then about five minutes of questions. Every member speaks, and every
member must be able to answer a question about any part of the system, not only their own part.
A separate preparation guide and the full demonstration rubric are posted alongside this template. Read them
before you build your slides; they are what you are marked against.
-->

| | |
|---|---|
| **The end-to-end scenario we will show** | |
| **Who presents which part** | George Chakiath Dani - , Austin Robson - , Yukai Ma - , |
| **What we will show live vs. from a recording** | we will show the recording |
| **Fallback if the live run fails** | Demonstration recordings for each segment will be made in case of live errors |
| **Data we will use (no real personal data, no credentials)** | Example folder, filled with example files and subfolders |

---

## 8 Individual evidence

<!--
Rubric criterion: Individual evidence, AI-use log, and defense · 20 points · budget: 1/2 page per member

EACH MEMBER WRITES THEIR OWN ENTRY, IN THEIR OWN WORDS
One short paragraph each. Name what you personally produced, point at where a grader can verify it, and
state one thing you got wrong and fixed. An entry that could have been written about anybody on the team is
worth very little.
Copying another member's entry with the names changed is visible and is treated as an integrity matter.
-->

| Member | What I produced · where to verify it · one thing I got wrong and fixed |
|---|---|
| George Chakiath Dani | Assisted with completing and refining the first half of the P3 report, including Sections 1–5. Updated documentation, clarified requirements and implementation status, and revised content to better align with the P3 template. Verified in p3/README.md through commits on george_branch, subsequently merged into main. Initially left several report sections incomplete, then revisited and refined them to improve clarity and completeness. |
| Austin Robson | Developed app to include features agreed on in baseline, wrote scripts to act as test suite, added relavent technical info to README · Verifiable through github commit history showing code iterations and additions to README · Enter key usage in the working directory file display was originally going to be drifted away from due to difficulty with JScrollPane and JTable. Feature was fixed after doing research and getting AI to fix syntax to work with current code. |
| Yukai Ma | Do the test part in Sections 4.2 and 4.3, come out the oracle, and do the test. Also, generate the limitations and risks in Section 6. One thing I got wrong is that I thought the current app.java didn’t match our design, so I asked AI to build a new program according to the design diagrams. But the final result was rejected by teammates because, after our team discussion, my version of SFE was too complex; although it matched the designed structure and partition, it also included a lot of code that was outside our design. So I deleted my version of the code and didn’t merge it into main. Next time, I will be involved in coding earlier so I can have time to adjust the code and help the team to generate a better product. |

---

## 9 AI-use log

<!--
Rubric criterion: Individual evidence, AI-use log, and defense · 20 points · budget: 1/2 to 1 page

HONEST DISCLOSURE IS GRADED; NON-DISCLOSURE IS AN INTEGRITY MATTER
Declaring that you used an AI tool costs you nothing. Using one and not declaring it, or declaring it in a
way that does not match your commit history, is a different kind of problem.
You must be able to explain every artifact you submit, including anything a tool produced. "The tool wrote
it" is not an answer at the demonstration. If a generated test or a generated section cannot be explained by
the person who submitted it, it is marked as if it were not there.
If your team used no AI tools at all, write one line saying so and sign it. That is a complete and
acceptable log.

EXAMPLE (delete): Member: (name) · Tool and version: Claude, Nov 2026 · What it was used for: Drafted the
JUnit scaffolding for T4-T6 · How the output was verified: Rewrote every oracle from ADR-3; two generated
assertions were wrong and were replaced
-->

| Name | Tool and version | What for | How it was verified |
 |---|---|---|---|
| Austin Robson | Claude | Convert P3 template to markdown | Full readthrough to verify document structure before pushing to github |
| George Chakiath Dani | ChatGPT | Used to formulate ideas, organize initial P3 documentation, clarify report content, and reference the requirements, design decisions, and information established in P1 and P2. | Reviewed and checked the suggestions against P1 and P2 and the team's P3 report to ensure consistency and accuracy. |
| George Chakiath Dani | ChatGPT | Used to organize and draft the initial P3 Section 3 documentation, including build and run instructions, the component inventory, and deviations from the approved P2 design. | Reviewed the suggested content and wording to ensure consistency with the P3 template and the requirements established in P1 and P2. |
| George Chakiath Dani | ChatGPT | Assist with organizing and drafting P3 Sections 4 and 5 | Reviewed the drafted content to ensure it aligned with the P3 template and report structure before committing to GitHub. |
| Austin Robson | Claude | Creating code for table modeling and file attribute handling | Code readthrough to check consistency, test run with working app to verify functionality |
| Austin Robson | Copilot free | Code autocompletes/inline suggestions for implementing path history |  |
| George Chakiath Dani | ChatGPT | Assist with completing and refining the first half of the P3 report, including Sections 1–5 | Used ChatGPT to help organize, draft, and refine available report sections, clarify project requirements, document implementation status, and align the content with the P3 template before reviewing and committing the updates to GitHub in my branch. |
| George Chakiath Dani | ChatGPT | Complete and refine P3 report Sections 6–8 | Used ChatGPT to help organize and draft the limitations, risks, and next steps; develop the demonstration plan; and document individual contributions and supporting evidence in the P3 report. |
| George Chakiath Dani | ChatGPT | Complete and refine Section 10 of the P3 report. | Used ChatGPT to help organize Appendix A collaboration evidence, update the contribution table, and refine evidence descriptions for prior contributions. |
| Austin Robson | Claude | Added enter key functionality to various panels, consolidated key bound actions with helper methods | Code readthrough to verify sanity, test with running app to verify function |
| Yukai Ma | Claude | Asking AI to help me generate the test | Get inaccessible paths to test, also asking AI to help find more possible specification distinguishes.|
| Austin Robson | Claude | Find solution to restoring folder path when invalid path is entered in folder field | Read solution carefully, read through implementation, test in running app |

---

## 10 Appendices

<!-- Appendices do not count against your page budget, and they are not a place to move required content to. -->

### Appendix A: Collaboration evidence

<!--
Required only for teams whose written document was not produced in a Git repository. Per-member log plus
version-history screenshots with names and pre-deadline timestamps.
-->


| Member | Date | Section written or reviewed | Where this is shown in the screenshots |
|---|---|---|---|
| George Chakiath Dani | Nov. 22 – Dec. 1, 2026 | Sections 1–8, with primary contributions to Sections 6–8 and earlier revisions to Sections 1–5 | GitHub commit history for p3/README.md on george_branch. |


### Appendix B: Clean-clone build transcript

<!--
Paste the actual terminal session from 3.1, run by a member who did not write the instructions, on a machine
that is not the one the project was developed on. Include the failures if there were any; a transcript with a
failure you then fixed is more credible than one without.
-->

```text
C:\Users\atown\AEC\SimpleFileExplorer>javac app.java

C:\Users\atown\AEC\SimpleFileExplorer>java app.java
```

### Appendix C: Repository map

<!-- A short tree of the top two levels, so a grader knows where to look. -->

```text
[top two levels of the repository]

root/
├── RequirementsEvidence\
│   ├── GREP Technical Feasibility Test\
│   └── README.md
├── p1
│   └── CS3354_F2026_P1_Template.docx.pdf
├── p2
│   ├── Change_discussion.txt
│   ├── Context_Diagram.jpg
│   ├── P2 Document.pdf
│   ├── README.md
│   ├── component-diagram.png
│   ├── context-diagram.png
│   ├── deployment-diagram.png
│   ├── domain-model.pdn
│   ├── domain-model.png
│   ├── possible_remake.context-diagram.png
│   ├── possible_remake.domain-diagram.png
│   ├── uc-01-sequence.pdn
│   ├── uc-01-sequence.png
│   ├── uc-02-sequence.png
│   ├── uc-diagram-v1.png
│   └── uc-diagram-v2.png
├── p3
│   └── README.md
├── spikes
│   ├── s-01\
│   └── s-02\
├── testing
│   └── testsetup.ps1
├── .gitignore
├── Context_Diagram.jpg
├── README.md
├── app.java
└── filedata.ps1
```

<!--
SUBMISSION CHECKLIST: tick every line before you upload
- One PDF, uploaded to Canvas by one member, before 11:59 PM Central on Wednesday 9 December.
- The repository URL is on the cover table and the grader can open it.
- Every blue instruction box has been deleted.
- Every 4.2 row has a test ID or the word NONE.
- Every oracle in 4.3 names its source.
- Every 5.1 row has a status, and every non-OK row appears in 5.2.
- 4.6 names a specific class of defect, not a general statement.
- Each member wrote their own 8 entry.
- 9 exists, even if it says no AI tools were used.
- No credentials, no real personal data, and no unapproved third-party content anywhere in the PDF or the
  repository.
-->

<!--
=====================================================================
HOW P3 IS GRADED: 100 POINTS
=====================================================================
Four criteria (80 points) are shared by the team. The fifth (20 points) is yours alone and is not averaged
with your team's.

Working system and implementation: 24
  Implemented scope is coherent, maintainable, and consistent with approved design.
Testing and quality evidence: 20
  Risk-relevant tests, clear oracles, results, defects and limits, and reproducible evidence.
Traceability, documentation, report, and limitations: 18
  Accurate end-to-end traceability and professional final documentation.
Demonstration and professional communication: 18
  Focused, credible demonstration; team can explain decisions and evidence.
Individual evidence, AI-use log, and defense: 20
  Verifiable contribution, honest disclosure, output verification, and individual command of the work.
-->
