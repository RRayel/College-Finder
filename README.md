<h1>CollegeFinder Android App</h1>

CollegeFinder is an Android-based application designed to help students identify compatible colleges based on their academic credentials, specifically GPA and SAT scores. The app allows users to input their data, view a list of potential schools, and swipe through detailed information for each institution. This app is still very bare-bones and is very far from being fully deployed. 


## **🚀 Features**
* Profile Management: Users can enter their name, GPA, and SAT score through a dedicated input screen.

* Persistent Storage: Student data is saved locally using SharedPreferences for retrieval during the session.


* Dynamic College Loading: The application parses college data (Name, GPA requirements, and SAT requirements) from a structured text file.


* Compatibility Matching: Built-in logic filters colleges by comparing a student's stats against institutional minimums.

* Advanced Navigation: Features a dual-view system where users can select a college from a ListView and swipe through detailed fragments using a ViewPager2.

## 🛠️ Logic & Validation
### Academic Constraints
The application enforces strict ranges for academic data to ensure consistency:


* GPA: Must be between 0.0 and 5.0; otherwise, it defaults to 2.5.


* SAT: Must be between 100 and 1600; otherwise, it defaults to 800.

### Selection Logic
A college is considered a match if the student's GPA and SAT score are both greater than or equal to the college's minimum requirements.

## 📝 Setup

* Data File: Ensure College.txt is located in a directory accessible by the Scanner in College.java.

* Dependencies: This project requires androidx.viewpager2:viewpager2 and standard AndroidX AppCompat libraries.

* Layouts: Ensure layout files activity_main.xml, collegelistview.xml, and item_view_pager.xml are present in your res/layout folder.
