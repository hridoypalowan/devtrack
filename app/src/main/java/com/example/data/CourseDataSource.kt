package com.example.data

import com.example.model.CourseModule
import com.example.model.CourseVideo
import com.example.model.Priority

object CourseDataSource {

    private fun module(
        id: String,
        orderNumber: Int,
        milestoneNumber: Int,
        moduleNumber: Double,
        milestoneLabel: String,
        moduleNumberLabel: String,
        title: String,
        priority: Priority,
        videos: List<Pair<String, String>>
    ): CourseModule {
        return CourseModule(
            id = id,
            orderNumber = orderNumber,
            milestoneNumber = milestoneNumber,
            moduleNumber = moduleNumber,
            milestoneLabel = milestoneLabel,
            moduleNumberLabel = moduleNumberLabel,
            title = title,
            priority = priority,
            videos = videos.mapIndexed { index, (code, videoTitle) ->
                CourseVideo(
                    id = "${id}_$code",
                    code = code,
                    title = videoTitle,
                    moduleId = id,
                    milestoneLabel = milestoneLabel,
                    moduleTitle = "$moduleNumberLabel: $title",
                    priority = priority
                )
            }
        )
    }

    val syllabus: List<CourseModule> = listOf(
        // ==========================================
        // PRIORITY 1: CORE ENGINE (19 Modules)
        // ==========================================
        module(
            id = "mod_0",
            orderNumber = 1,
            milestoneNumber = 0,
            moduleNumber = 0.0,
            milestoneLabel = "M0",
            moduleNumberLabel = "Module 0",
            title = "Orientation - Install Necessary Tools",
            priority = Priority.PRIORITY_1,
            videos = listOf(
                "0-5" to "Install Visual Studio Code, Node, Git, GitHub"
            )
        ),
        module(
            id = "mod_3",
            orderNumber = 2,
            milestoneNumber = 1,
            moduleNumber = 3.0,
            milestoneLabel = "M1",
            moduleNumberLabel = "Module 3",
            title = "Git, source control, GitHub, and hosting",
            priority = Priority.PRIORITY_1,
            videos = listOf(
                "3-1" to "What is version control system, Git vs GitHub",
                "3-2" to "Create a GitHub repository and explore GitHub",
                "3-3" to "Introduction to basic commands: git init, git add, git commit",
                "3-4" to "VS Code terminal to set basic GitHub",
                "3-5" to "Three commands needed to Push incremental changes to github",
                "3-6" to "Common GitHub-related issues for beginners",
                "3-9" to "[advanced] git branch, pull request, merge"
            )
        ),
        module(
            id = "mod_11",
            orderNumber = 3,
            milestoneNumber = 2,
            moduleNumber = 11.0,
            milestoneLabel = "M2",
            moduleNumberLabel = "Module 11",
            title = "CSS Design Techniques, class and Tailwind Intro",
            priority = Priority.PRIORITY_1,
            videos = listOf(
                "11-2" to "Getting Started with Tailwind [ What , Why , How ] and Extension setup",
                "11-3" to "Tailwind Typography, background, text and border",
                "11-4" to "Tailwind Spacing, Box model Properties",
                "11-5" to "Tailwind Flex layout and responsive flex",
                "11-6" to "Explore Grid layout and responsive grid"
            )
        ),
        module(
            id = "mod_26",
            orderNumber = 4,
            milestoneNumber = 5,
            moduleNumber = 26.0,
            milestoneLabel = "M5",
            moduleNumberLabel = "Module 26",
            title = "JS Recap and Basic ES6",
            priority = Priority.PRIORITY_1,
            videos = listOf(
                "26-1" to "ES6 intro: difference between var, let, and const",
                "26-3" to "Template string, multiline string, dynamic string",
                "26-4" to "Arrow function syntax, params, return",
                "26-5" to "Spread operator, array max, copy arrays",
                "26-6" to "(Advanced) Object and array destructuring",
                "26-8" to "Accessing object data: nested object, dot vs bracket and optional chaining"
            )
        ),
        module(
            id = "mod_28",
            orderNumber = 5,
            milestoneNumber = 5,
            moduleNumber = 28.0,
            milestoneLabel = "M5",
            moduleNumberLabel = "Module 28",
            title = "API, JSON, Data load, dynamic website",
            priority = Priority.PRIORITY_1,
            videos = listOf(
                "28-1" to "How does Internet work, HTTP Vs HTTPs and What is an API",
                "28-2" to "Recap API Concept , Intro to JSON",
                "28-3" to "Load Json Data using Fetch Function",
                "28-8" to "API in a nutshell & GET, POST , PUT, PATCH , Delete",
                "28-9" to "Summary , Debugger & Async Await"
            )
        ),
        module(
            id = "mod_31",
            orderNumber = 6,
            milestoneNumber = 6,
            moduleNumber = 31.0,
            milestoneLabel = "M6",
            moduleNumberLabel = "Module 31",
            title = "React Core Concept (part 1)",
            priority = Priority.PRIORITY_1,
            videos = listOf(
                "31-2" to "What is component, component types, build your first component",
                "31-3" to "JSX Basics, Rules, and Adding Dynamic Content in Your First React Component",
                "31-4" to "Explore JSX and Props basics",
                "31-7" to "Six ways to do Conditional Rendering: If, Ternary and AND OR",
                "31-8" to "(advanced) Rendering lists of users using map"
            )
        ),
        module(
            id = "mod_32",
            orderNumber = 7,
            milestoneNumber = 6,
            moduleNumber = 32.0,
            milestoneLabel = "M6",
            moduleNumberLabel = "Module 32",
            title = "React Core Concept (part 2)",
            priority = Priority.PRIORITY_1,
            videos = listOf(
                "32-2" to "Different ways to handle events in React",
                "32-3" to "A simple Introduction to State change in React",
                "32-4" to "Understand the concept of useState and react hooks",
                "32-8" to "(Optional) Load data using useEffect hook"
            )
        ),
        module(
            id = "mod_40",
            orderNumber = 8,
            milestoneNumber = 7,
            moduleNumber = 40.0,
            milestoneLabel = "M7",
            moduleNumberLabel = "Module 40",
            title = "Next.js Foundation and Routing",
            priority = Priority.PRIORITY_1,
            videos = listOf(
                "40-2" to "Creating a Next.js App and Understanding Project Structure",
                "40-3" to "Create pages, routing in Next.js, and navigation in Next.js",
                "40-5" to "Dynamic Routing in Next.js and Dynamic Route Segments",
                "40-6" to "Creating Multiple Layouts in Next.js"
            )
        ),
        module(
            id = "mod_41",
            orderNumber = 9,
            milestoneNumber = 7,
            moduleNumber = 41.0,
            milestoneLabel = "M7",
            moduleNumberLabel = "Module 41",
            title = "Next.js Rendering Basics",
            priority = Priority.PRIORITY_1,
            videos = listOf(
                "41-1" to "What is Rendering? What is CSR and SSR?",
                "41-3" to "Client Components vs. Server Components",
                "41-4" to "Loading Data Using Client Component",
                "41-7" to "Use Loading, Handling Error and Route-Specific Data Load"
            )
        ),
        module(
            id = "mod_49",
            orderNumber = 10,
            milestoneNumber = 9,
            moduleNumber = 49.0,
            milestoneLabel = "M9",
            moduleNumberLabel = "Module 49",
            title = "Getting Started with Node, Express & API",
            priority = Priority.PRIORITY_1,
            videos = listOf(
                "49-1" to "Introduction to Server, Client-Server Architecture API, Request & Response Cycle",
                "49-4" to "Environment Setup Installing Node server",
                "49-5" to "Install Express and Creating your first API GET method",
                "49-8" to "Access client data in POST API to save Data to Server"
            )
        ),
        module(
            id = "mod_50",
            orderNumber = 11,
            milestoneNumber = 9,
            moduleNumber = 50.0,
            milestoneLabel = "M9",
            moduleNumberLabel = "Module 50",
            title = "Node Express with MongoDB And Basic CRUD",
            priority = Priority.PRIORITY_1,
            videos = listOf(
                "50-1" to "Database setup, creating a MongoDB Atlas account",
                "50-2" to "Connection logic, async await and try catch block",
                "50-3" to "Query MongoDB to get user data",
                "50-6" to "Create delete method, delete confirm dialog and delete action user",
                "50-8" to "Create operation and set POST operation",
                "50-10" to "Update route on server and send user data to the server"
            )
        ),
        module(
            id = "mod_53",
            orderNumber = 12,
            milestoneNumber = 9,
            moduleNumber = 53.0,
            milestoneLabel = "M9",
            moduleNumberLabel = "Module 53",
            title = "Booking System & Authentication",
            priority = Priority.PRIORITY_1,
            videos = listOf(
                "53-1" to "BetterAuth implementation initialization",
                "53-2" to "Sign up page and functionalities implementation",
                "53-3" to "Implementing login page and showing user data on navbar",
                "53-4" to "Logout functionality and Google sign in"
            )
        ),
        module(
            id = "mod_54",
            orderNumber = 13,
            milestoneNumber = 9,
            moduleNumber = 54.0,
            milestoneLabel = "M9",
            moduleNumberLabel = "Module 54",
            title = "JWT, Security And Deployment",
            priority = Priority.PRIORITY_1,
            videos = listOf(
                "54-1" to "Securing client side, protect pages with proxy JS",
                "54-3" to "Intro to JWT and where to store it",
                "54-4" to "Store JWT token on the client with BetterAuth",
                "54-5" to "Verify JWT token on backend",
                "54-7" to "Deploying backend on Vercel",
                "54-8" to "Deploying client side on Vercel and fixing issues"
            )
        ),
        module(
            id = "mod_59",
            orderNumber = 14,
            milestoneNumber = 10,
            moduleNumber = 59.0,
            milestoneLabel = "M10",
            moduleNumberLabel = "Module 59",
            title = "Final Project Part-4",
            priority = Priority.PRIORITY_1,
            videos = listOf(
                "59-6" to "Create Stripe account and setup Stripe checkout session",
                "59-7" to "Setup Stripe subscription plan and integrate subscription with Pro plan",
                "59-8" to "Complete transaction for different types of plans for recruiter and job seeker"
            )
        ),
        module(
            id = "mod_64",
            orderNumber = 15,
            milestoneNumber = 11,
            moduleNumber = 64.0,
            milestoneLabel = "M11",
            moduleNumberLabel = "Module 64",
            title = "AI Assisted Coding Foundations & Mindset",
            priority = Priority.PRIORITY_1,
            videos = listOf(
                "64-1" to "What is Vibe Coding in 2026 Origin, Mindset & Vision",
                "64-2" to "The Modern Vibe Coding Workflow PRD → Spec → Prompt → Review",
                "64-4" to "Prompt Engineering to Context Engineering",
                "64-5" to "Practical Prompt Patterns for AI Coding (Conceptual Patterns)",
                "64-6" to "Writing a Product Requirements Document (PRD) with AI — Concept & Principles"
            )
        ),
        module(
            id = "mod_65",
            orderNumber = 16,
            milestoneNumber = 11,
            moduleNumber = 65.0,
            milestoneLabel = "M11",
            moduleNumberLabel = "Module 65",
            title = "Design-to-Code, Figma MCP, Lovable & Copilot Pro",
            priority = Priority.PRIORITY_1,
            videos = listOf(
                "65-1" to "Software requirements analysis, user stories and AI prompt generation",
                "65-2" to "Generate PRD using ChatPRD and Notion AI",
                "65-3" to "Importing design to Figma using Google Stitch",
                "65-4" to "Intro to Lovable",
                "65-5" to "Creating student task manager dashboard with Lovable",
                "65-6" to "Download codebase on the local machine (VS Code)",
                "65-7" to "Refactor code and feature implementation with GitHub Copilot",
                "65-8" to "Add new feature and deploy on Vercel"
            )
        ),
        module(
            id = "mod_66",
            orderNumber = 17,
            milestoneNumber = 11,
            moduleNumber = 66.0,
            milestoneLabel = "M11",
            moduleNumberLabel = "Module 66",
            title = "Cursor AI — Fullstack Agentic Development Mastery",
            priority = Priority.PRIORITY_1,
            videos = listOf(
                "66-1" to "Cursor Deep Dive Rules Files, Codebase Indexing & Agent Mode",
                "66-2" to "Planning the Restaurant Management System AI-Generated Architecture Docs",
                "66-4" to "Build the basic project connect with mongodb and run bug test with Cursor",
                "66-5" to "Build Better auth and related tasks",
                "66-6" to "Parallel Agents Customer App + Admin Dashboard",
                "66-7" to "Simple introduction to MCP server and its purpose",
                "66-8" to "Conect Stripe MCP and create prodcut and price using MCP",
                "66-9" to "Manual test and Fix bug using cursor",
                "66-10" to "vercel deploy"
            )
        ),
        module(
            id = "mod_67",
            orderNumber = 18,
            milestoneNumber = 11,
            moduleNumber = 67.0,
            milestoneLabel = "M11",
            moduleNumberLabel = "Module 67",
            title = "Terminal-Based Agentic Development",
            priority = Priority.PRIORITY_1,
            videos = listOf(
                "67-1" to "Getting started, installation, setup and your first run",
                "67-2" to "Introduction to Claude Code, what it is and why it matters",
                "67-3" to "Create a plan using Claude",
                "67-4" to "Create plan and Claude.md file",
                "67-5" to "Start executing plan",
                "67-7" to "Run a few tasks in parallel",
                "67-8" to "Review tasks and run tests"
            )
        ),
        module(
            id = "mod_68",
            orderNumber = 19,
            milestoneNumber = 11,
            moduleNumber = 68.0,
            milestoneLabel = "M11",
            moduleNumberLabel = "Module 68",
            title = "Code Quality — Testing, Review, Refactoring and Security",
            priority = Priority.PRIORITY_1,
            videos = listOf(
                "68-1" to "Initialize an existing project in Claude",
                "68-2" to "Introduction to Superpower plugin",
                "68-3" to "Caveman plugin installation",
                "68-4" to "Use Playwright to open browser",
                "68-5" to "Build a custom skill"
            )
        ),

        // ==========================================
        // PRIORITY 2: OPTIONAL BONUS (4 Modules)
        // ==========================================
        module(
            id = "mod_27",
            orderNumber = 20,
            milestoneNumber = 5,
            moduleNumber = 27.0,
            milestoneLabel = "M5",
            moduleNumberLabel = "Module 27",
            title = "(advanced) More ES6",
            priority = Priority.PRIORITY_2,
            videos = listOf(
                "27-8" to "map, forEach",
                "27-9" to "filter, find, reduce"
            )
        ),
        module(
            id = "mod_38",
            orderNumber = 21,
            milestoneNumber = 7,
            moduleNumber = 38.0,
            milestoneLabel = "M7",
            moduleNumberLabel = "Module 38",
            title = "Context API and Custom Hook",
            priority = Priority.PRIORITY_2,
            videos = listOf(
                "38-8" to "Context API"
            )
        ),
        module(
            id = "mod_51",
            orderNumber = 22,
            milestoneNumber = 9,
            moduleNumber = 51.0,
            milestoneLabel = "M9",
            moduleNumberLabel = "Module 51",
            title = "Deep Dive into MongoDB operators and queries",
            priority = Priority.PRIORITY_2,
            videos = listOf(
                "51-3" to "MongoDB Search & Filter",
                "51-4" to "MongoDB Sorting",
                "51-8" to "MongoDB Query Operators"
            )
        ),
        module(
            id = "mod_60",
            orderNumber = 23,
            milestoneNumber = 10,
            moduleNumber = 60.0,
            milestoneLabel = "M10",
            moduleNumberLabel = "Module 60",
            title = "Final Project Part-5",
            priority = Priority.PRIORITY_2,
            videos = listOf(
                "60-1" to "Implementing dynamic dashboard route based on user role",
                "60-2" to "Implementing role based protected route segments"
            )
        ),

        // ==========================================
        // PRIORITY 3: BASIC RECAP (9 Modules)
        // ==========================================
        module(
            id = "mod_1",
            orderNumber = 24,
            milestoneNumber = 1,
            moduleNumber = 1.0,
            milestoneLabel = "M1",
            moduleNumberLabel = "Module 1",
            title = "Learn and Explore HTML",
            priority = Priority.PRIORITY_3,
            videos = listOf(
                "1-0" to "Roadmap of Milestone 1",
                "1-1" to "[HTML] Explore VSCode and what is HTML",
                "1-2" to "HTML Text: Creating paragraphs, Text formatting (b,i, strong, em)",
                "1-3" to "HTML Text: Headings, small, and inline vs block (div, span)",
                "1-4" to "HTML List: Container tag, list tags (ol, ul, li), line break, button",
                "1-5" to "HTML Link: Creating links with the anchor tag and its attributes (href, target)",
                "1-6" to "HTML Image: Display online image, local image, folder image",
                "1-7" to "HTML Form: input types, buttons, select, option, login form",
                "1-8" to "HTML Structure: Doctype, html, head, meta, title, body",
                "1-9" to "HTML Overview: Basic HTML concepts and practice task",
                "1-10" to "HTML Lists"
            )
        ),
        module(
            id = "mod_2",
            orderNumber = 25,
            milestoneNumber = 1,
            moduleNumber = 2.0,
            milestoneLabel = "M1",
            moduleNumberLabel = "Module 2",
            title = "Learn and Explore CSS",
            priority = Priority.PRIORITY_3,
            videos = listOf(
                "2-1" to "Introduction to CSS and CSS types (inline, internal, external)",
                "2-2" to "CSS Text: text color, inline and embedded style, CSS measuring units",
                "2-3" to "CSS Selectors (basic) id, class, universal, tags, grouping, attribute, id vs class",
                "2-4" to "Mixed Selectors: multiple classes, combined selectors, attribute, div, span",
                "2-5" to "CSS Sizing: Border, border-radius, Margin, and different ways to set margin",
                "2-6" to "CSS Box model: Padding, border, content, height, width",
                "2-7" to "CSS Display: none, hidden, inline, block, inline-block, box-shadow",
                "2-8" to "CSS Background: color, image, repeat, position, size, relative image path",
                "2-9" to "CSS Overview: Module Summary and practice task",
                "2-10" to "CSS Selector (Animated)"
            )
        ),
        module(
            id = "mod_7",
            orderNumber = 26,
            milestoneNumber = 2,
            moduleNumber = 7.0,
            milestoneLabel = "M2",
            moduleNumberLabel = "Module 7",
            title = "Responsive Website Layout",
            priority = Priority.PRIORITY_3,
            videos = listOf(
                "7-0" to "Roadmap of milestone 2",
                "7-1" to "CSS measuring units and responsive design explanation",
                "7-2" to "Flexbox, flex direction justify content align items",
                "7-3" to "Create login form and flexible nav using flexbox",
                "7-4" to "CSS Grid layout template columns grid gap",
                "7-5" to "Create calendar using css grid and flex box",
                "7-6" to "Explore Basic Responsiveness using Simple Media query",
                "7-7" to "Responsive Media Query for small, medium and large devices",
                "7-8" to "Seven things you need to do to make a website responsive",
                "7-9" to "Module Summary and Practice"
            )
        ),
        module(
            id = "mod_8",
            orderNumber = 27,
            milestoneNumber = 2,
            moduleNumber = 8.0,
            milestoneLabel = "M2",
            moduleNumberLabel = "Module 8",
            title = "More responsive layout and Responsive portfolio",
            priority = Priority.PRIORITY_3,
            videos = listOf(
                "8-1" to "Recap Flex, Responsiveness & media query",
                "8-2" to "Analyse Complex layout for grid & learn how to think",
                "8-3" to "Design grid gallery and responsive grid gallery",
                "8-4" to "Recap Grid span with Simple Grid Layout",
                "8-5" to "Create complex Layout using grid area",
                "8-6" to "Responsive Complex layout for tablet and mobile device",
                "8-7" to "Clone portfolio code and intro with browser dev tool",
                "8-8" to "Responsive Skills and About us Section",
                "8-9" to "Responsive Footer, Resume & Nav up to 576px",
                "8-10" to "Responsive Banner Section and hide multiple background",
                "8-11" to "Module Summary and Practice challenges"
            )
        ),
        module(
            id = "mod_13",
            orderNumber = 28,
            milestoneNumber = 3,
            moduleNumber = 13.0,
            milestoneLabel = "M3",
            moduleNumberLabel = "Module 13",
            title = "Introduction to JavaScript",
            priority = Priority.PRIORITY_3,
            videos = listOf(
                "13-0" to "How To Utilize Time Properly In Our Course",
                "13-1" to "Roadmap of milestone 3",
                "13-2" to "Introduction to JavaScript, Run JavaScript in VSCode",
                "13-3" to "Maths Needed to start learning Programming Language",
                "13-4" to "What is a variable, five things you need to declare a variable",
                "13-5" to "Variable Animated Video",
                "13-6" to "Variable data types, Numeric, String, Boolean",
                "13-7" to "JavaScript Keyword, Variable name naming convention",
                "13-8" to "Know the fundamentals of JS Numbers",
                "13-9" to "Introduction to arithmetic operators",
                "13-10" to "(advanced) Mathematical operation shorthand",
                "13-11" to "Module Summary and Practice Task"
            )
        ),
        module(
            id = "mod_14",
            orderNumber = 29,
            milestoneNumber = 3,
            moduleNumber = 14.0,
            milestoneLabel = "M3",
            moduleNumberLabel = "Module 14",
            title = "Fundamental Concepts of Conditionals",
            priority = Priority.PRIORITY_3,
            videos = listOf(
                "14-1" to "Compare variables and Comparison operator",
                "14-2" to "Introduction to Conditionals",
                "14-3" to "If_else statement (visualization)",
                "14-4" to "Conditional branching if Else Condition",
                "14-5" to "Multiple condition Logical Operators(&&, ||)",
                "14-6" to "Multi level If, Else If and Else condition",
                "14-7" to "(optional) Nested if-else condition",
                "14-8" to "(advanced) If-else shorthand Ternary Operator",
                "14-9" to "(advanced) Logical Not Operator",
                "14-10" to "Homework and Making Decisions in your code"
            )
        ),
        module(
            id = "mod_15",
            orderNumber = 30,
            milestoneNumber = 3,
            moduleNumber = 15.0,
            milestoneLabel = "M3",
            moduleNumberLabel = "Module 15",
            title = "Fundamental Concepts of Loops",
            priority = Priority.PRIORITY_3,
            videos = listOf(
                "15-1" to "What is a Loop, explore for loop",
                "15-2" to "Introduction to While Loop",
                "15-3" to "Problem solving with While Loop",
                "15-4" to "Introduction to For Loop",
                "15-5" to "Problem solving with For Loop",
                "15-6" to "Different ways to use loop",
                "15-7" to "When to use a break and continue",
                "15-8" to "(optional) Introduction to Do While Loop",
                "15-9" to "Difference between types of loops Module Summary"
            )
        ),
        module(
            id = "mod_16",
            orderNumber = 31,
            milestoneNumber = 3,
            moduleNumber = 16.0,
            milestoneLabel = "M3",
            moduleNumberLabel = "Module 16",
            title = "Fundamentals of String & Objects",
            priority = Priority.PRIORITY_3,
            videos = listOf(
                "16-1" to "Introduction to string and string vs array",
                "16-2" to "String Comparison lowercase uppercase and trim",
                "16-3" to "String Slice, Join, Concat and includes",
                "16-4" to "Reverse a String in Three different ways",
                "16-5" to "Introduction to Objects properties and values",
                "16-6" to "What is Object Animated video",
                "16-7" to "Multiple ways to get & set object properties",
                "16-8" to "Keys, Values, nested objects and delete",
                "16-9" to "Loop an object and Ways to declare an Object",
                "16-10" to "Module Summary and Practice Tasks"
            )
        ),
        module(
            id = "mod_17",
            orderNumber = 32,
            milestoneNumber = 3,
            moduleNumber = 17.0,
            milestoneLabel = "M3",
            moduleNumberLabel = "Module 17",
            title = "Fundamentals of Functions",
            priority = Priority.PRIORITY_3,
            videos = listOf(
                "17-1" to "What are function and function syntax",
                "17-2" to "Understand the concept of function with visual effects",
                "17-3" to "Function parameter, handle multiple parameters",
                "17-4" to "How Function works and argument vs parameters",
                "17-5" to "Function return and set return value to a variable",
                "17-6" to "Recap and conditional return of odd and even",
                "17-7" to "Different types of parameters for a function",
                "17-8" to "Sum of all numbers in an array using function",
                "17-9" to "Return all the even numbers of an array",
                "17-10" to "Function Summary and Practice Tasks"
            )
        ),

        // ==========================================
        // PRIORITY 4: SKIPPED / EXTRA MODULES (39 Modules)
        // ==========================================
        module(
            id = "m_minus1_mod0",
            orderNumber = 33,
            milestoneNumber = -1,
            moduleNumber = -1.0,
            milestoneLabel = "M-1",
            moduleNumberLabel = "Module 0",
            title = "Welcome to the Course",
            priority = Priority.PRIORITY_4,
            videos = listOf(
                "0-1" to "Welcome Message"
            )
        ),
        module(
            id = "mod_4",
            orderNumber = 34,
            milestoneNumber = 1,
            moduleNumber = 4.0,
            milestoneLabel = "M1",
            moduleNumberLabel = "Module 4",
            title = "More about HTML & CSS",
            priority = Priority.PRIORITY_4,
            videos = listOf(
                "4-1" to "HTML5 vs HTML, Audio, video, youtube video, embed iframe",
                "4-2" to "Explore HTML5: nav, main, header, footer, section, article",
                "4-3" to "HTML Form: label fieldset legend radio checkbox textarea reset submit",
                "4-4" to "HTML Table: Table, tr, th, td, caption, colspan, thead, tbody, tfoot",
                "4-5" to "CSS Flex Layout Basic Overview",
                "4-6" to "Horizontal and vertical center using Flex and Margin 0 auto",
                "4-7" to "Navigation: Simple navbar and internal navigation among files",
                "4-8" to "Hero: Create a Simple Banner with flexbox",
                "4-9" to "Card: Create Some Card sections and style",
                "4-10" to "HTML Overview: Summary, practice task"
            )
        ),
        module(
            id = "mod_5",
            orderNumber = 35,
            milestoneNumber = 1,
            moduleNumber = 5.0,
            milestoneLabel = "M1",
            moduleNumberLabel = "Module 5",
            title = "Build a beautiful portfolio website",
            priority = Priority.PRIORITY_4,
            videos = listOf(
                "5-1" to "Module Introduction, project overview, and git setup",
                "5-2" to "Set Google fonts and set navbar and primary color",
                "5-3" to "Banner content and portfolio image using flex",
                "5-4" to "Simple image background, and about section",
                "5-5" to "Use Flexbox for about info and start what I am section",
                "5-6" to "Technical skills, flex gap, and how to apply flex",
                "5-7" to "Resume section Education and Experience area",
                "5-8" to "Design Footer and Form using Flex as figma",
                "5-9" to "Integrate Font Awesome and Deploy to Github",
                "5-10" to "Module Summary, Practice Project and Image generation"
            )
        ),
        module(
            id = "mod_6_5",
            orderNumber = 36,
            milestoneNumber = 1,
            moduleNumber = 6.5,
            milestoneLabel = "M1",
            moduleNumberLabel = "Module 6.5",
            title = "[Bonus] Pseudo class, elements, position",
            priority = Priority.PRIORITY_4,
            videos = listOf(
                "6.5-1" to "Pseudo class, CSS Nth child, last child etc",
                "6.5-2" to "Position static relative absolute fixed sticky",
                "6.5-3" to "stack elements z-index and pseudo element"
            )
        ),
        module(
            id = "mod_9",
            orderNumber = 37,
            milestoneNumber = 2,
            moduleNumber = 9.0,
            milestoneLabel = "M2",
            moduleNumberLabel = "Module 9",
            title = "HTML CSS only Landing Page - G3 Architects",
            priority = Priority.PRIORITY_4,
            videos = listOf(
                "9-1" to "G3 Architects Project and Google Fonts setup",
                "9-2" to "Add banner content and styles",
                "9-3" to "Responsive Banner for mobile and medium devices",
                "9-4" to "Set Teams sections with flex and grid layout",
                "9-5" to "Make Teams section responsive and shared CSS class",
                "9-6" to "Add Facts contents and apply flex",
                "9-7" to "Make Facts and sponsors responsive",
                "9-8" to "Create features section content and badge",
                "9-9" to "Module Summary and GitHub pages deploy"
            )
        ),
        module(
            id = "mod_10",
            orderNumber = 38,
            milestoneNumber = 2,
            moduleNumber = 10.0,
            milestoneLabel = "M2",
            moduleNumberLabel = "Module 10",
            title = "More CSS, Animation and Image Optimization",
            priority = Priority.PRIORITY_4,
            videos = listOf(
                "10-1" to "Rules to follow and things to avoid while designing a website",
                "10-2" to "Websites and resources to find pictures & more for your website",
                "10-3" to "CSS3 features and CSS overflow, text-overflow, ellipsis",
                "10-4" to "Transform element using rotate scale translate",
                "10-5" to "Introduction to CSS animation Transition",
                "10-6" to "(optional) Cricket match animation transform, translate, transition",
                "10-7" to "(optional) CSS animation and bounce effect with balls",
                "10-8" to "(advanced) CSS Custom property and use var, calc",
                "10-9" to "Module Summary and Optimize and resize images",
                "10-10" to "Practice Responsive Influencer Gear"
            )
        ),
        module(
            id = "mod_12_5",
            orderNumber = 39,
            milestoneNumber = 2,
            moduleNumber = 12.5,
            milestoneLabel = "M2",
            moduleNumberLabel = "Module 12.5",
            title = "[Bonus] UI UX, future strategy about HTML, CSS",
            priority = Priority.PRIORITY_4,
            videos = listOf(
                "12.5-1" to "CSS specificity, style, priority, !important",
                "12.5-2" to "All CSS properties, everything you need to know about css",
                "12.5-3" to "Your Future strategy for HTML(HTML5) and CSS(CSS3)"
            )
        ),
        module(
            id = "mod_14_5",
            orderNumber = 40,
            milestoneNumber = 3,
            moduleNumber = 14.5,
            milestoneLabel = "M3",
            moduleNumberLabel = "Module 14.5",
            title = "Fundamental Concepts of Array [part-1]",
            priority = Priority.PRIORITY_4,
            videos = listOf(
                "14.5-1" to "Store more than one value in a variable using Array",
                "14.5-2" to "Array Animated video",
                "14.5-3" to "Array length, index, Get and set by index",
                "14.5-4" to "Add/remove elements from arrays using push, pop shift & unshift",
                "14.5-5" to "All about basic array methods, isArray"
            )
        ),
        module(
            id = "mod_16_5",
            orderNumber = 41,
            milestoneNumber = 3,
            moduleNumber = 16.5,
            milestoneLabel = "M3",
            moduleNumberLabel = "Module 16.5",
            title = "Fundamental Concepts of Array [part-2]",
            priority = Priority.PRIORITY_4,
            videos = listOf(
                "16.5-1" to "Array Traversal using for and while Loop",
                "16.5-2" to "Reversing an array with/without reverse method",
                "16.5-3" to "Sort an array problems and solution",
                "16.5-4" to "Module Summary and Practice Tasks"
            )
        ),
        module(
            id = "mod_18",
            orderNumber = 42,
            milestoneNumber = 3,
            moduleNumber = 18.0,
            milestoneLabel = "M3",
            moduleNumberLabel = "Module 18",
            title = "JavaScript Simple Coding Problems (Part-1)",
            priority = Priority.PRIORITY_4,
            videos = listOf(
                "18-1" to "JS Concepts recap and var, let, and const",
                "18-2" to "Unit Convert Inch to Feet, miles to kilometre",
                "18-3" to "Check whether a year is a Leap Year or not",
                "18-4" to "Calculate the average of the odd numbers in an array",
                "18-5" to "Remove duplicate items from an array",
                "18-6" to "Math, abs, round, ceil, floor, and random number",
                "18-7" to "A Simple introduction to JS Date and time",
                "18-8" to "Swap variable, swap without temp, destructing",
                "18-9" to "Module Summary and where you need to focus"
            )
        ),
        module(
            id = "mod_19",
            orderNumber = 43,
            milestoneNumber = 3,
            moduleNumber = 19.0,
            milestoneLabel = "M3",
            moduleNumberLabel = "Module 19",
            title = "JavaScript Simple Coding Problems (Part 2)",
            priority = Priority.PRIORITY_4,
            videos = listOf(
                "19-1" to "Can you find out who will get the Strawberry?",
                "19-2" to "Who is the tallest? Find the max number in an array",
                "19-3" to "Use add and multiplication to calculate wood requirements",
                "19-4" to "Find the cheapest phone from an array of phone objects",
                "19-5" to "Calculate the total cost of the products in a shopping cart",
                "19-6" to "(advanced) Multi-layer discount price calculation",
                "19-7" to "Simple calculator to call function inside a function",
                "19-8" to "Handle unexpected function input parameter error",
                "19-9" to "Module Summary and Practice Tasks"
            )
        ),
        module(
            id = "mod_20_5",
            orderNumber = 44,
            milestoneNumber = 3,
            moduleNumber = 20.5,
            milestoneLabel = "M3",
            moduleNumberLabel = "Module 20.5",
            title = "Basic JavaScript Bonus Module",
            priority = Priority.PRIORITY_4,
            videos = listOf(
                "20.5-1" to "(optional) Explore what you can do with JavaScript Object",
                "20.5-2" to "(advanced) Find the matching product by searching products",
                "20.5-3" to "Problem solving priority and get best out of this course"
            )
        ),
        module(
            id = "mod_21",
            orderNumber = 45,
            milestoneNumber = 4,
            moduleNumber = 21.0,
            milestoneLabel = "M4",
            moduleNumberLabel = "Module 21",
            title = "Recap - Web Design, Tailwind & Responsiveness",
            priority = Priority.PRIORITY_4,
            videos = listOf(
                "21-0" to "Milestone 4 Intro",
                "21-1" to "Tea house project overview and project setup",
                "21-2" to "Set Banner with rating badge and layout",
                "21-3" to "Create a featured section for tea positions",
                "21-4" to "Create Green tea and basic grid layout",
                "21-5" to "Implement grid layout with gradient",
                "21-6" to "Create Customer review and relative positions",
                "21-7" to "Relative and absolute positioning of reviews",
                "21-8" to "Combine multiple footer styles",
                "21-9" to "Module Summary and button gradient"
            )
        ),
        module(
            id = "mod_22",
            orderNumber = 46,
            milestoneNumber = 4,
            moduleNumber = 22.0,
            milestoneLabel = "M4",
            moduleNumberLabel = "Module 22",
            title = "Tour of DOM (Document Object Model)",
            priority = Priority.PRIORITY_4,
            videos = listOf(
                "22-1" to "What is dom, Connect your JS file with HTML file",
                "22-2" to "Traversing dom - getElementsByTagName",
                "22-3" to "Traversing dom - getElementsByClass VS getElementById",
                "22-4" to "Traversing dom - getElementByQuerySelector, querySelectorAll",
                "22-5" to "Dynamic style, getAttribute, setAttribute, innerText, innerHTML",
                "22-6" to "Styling dom properties, add and remove CSS class using JS",
                "22-7" to "NodeList, htmlcollection, parentNode, childnodes, createElement",
                "22-8" to "Create HTML elements using Javascript and appendChild",
                "22-9" to "Module summary (DOM Review)"
            )
        ),
        module(
            id = "mod_23",
            orderNumber = 47,
            milestoneNumber = 4,
            moduleNumber = 23.0,
            milestoneLabel = "M4",
            moduleNumberLabel = "Module 23",
            title = "Event, addEventListener, Event bubble",
            priority = Priority.PRIORITY_4,
            videos = listOf(
                "23-0" to "Basic of DOM all in one",
                "23-1" to "What is Event, different types of event in web",
                "23-2" to "Add onclick handler directly or via javascript",
                "23-3" to "Different ways to use addEventListener on a button",
                "23-4" to "Create a comment box and display comment",
                "23-5" to "Simple github like delete confirmation button",
                "23-6" to "(advanced) Event bubble and Stop propagating",
                "23-7" to "(advanced) Event delegate and benefit of Event bubble",
                "23-8" to "Event summary and practice tasks",
                "23-9" to "All about Events (Module Summary)",
                "23-10" to "Basic JS Events all in One"
            )
        ),
        module(
            id = "mod_24",
            orderNumber = 48,
            milestoneNumber = 4,
            moduleNumber = 24.0,
            milestoneLabel = "M4",
            moduleNumberLabel = "Module 24",
            title = "Let’s Create Payooo Mobile Bank",
            priority = Priority.PRIORITY_4,
            videos = listOf(
                "24-1" to "Project Setup, overview & Say Hello to DaisyUI",
                "24-2" to "Login Form Design using DaisyUI as Figma",
                "24-3" to "Design Login Form (part-2) and add event listener",
                "24-4" to "Login Functionality & Redirect to Home",
                "24-5" to "Design Home Page Layout - I",
                "24-6" to "Design Home Page Layout - II",
                "24-7" to "Let's create Add Money Feature with DOM",
                "24-8" to "Recap Add Money Feature and implement Pin",
                "24-9" to "Understand & Implement Toggle Feature",
                "24-10" to "Implement Cashout Feature and Summary",
                "24-11" to "Recap common function And design Add Money form",
                "24-12" to "Implement Add Money feature And template literals",
                "24-13" to "Show and hide features based on click event",
                "24-14" to "Add transactions in 4 steps, summary and practice task"
            )
        ),
        module(
            id = "mod_25_5",
            orderNumber = 49,
            milestoneNumber = 4,
            moduleNumber = 25.5,
            milestoneLabel = "M4",
            moduleNumberLabel = "Module 25.5",
            title = "Integrate Javascript Bonus Content",
            priority = Priority.PRIORITY_4,
            videos = listOf(
                "25.5-1" to "When to use getElementById and querySelector",
                "25.5-2" to "(advanced) Get confused by isNaN"
            )
        ),
        module(
            id = "mod_29",
            orderNumber = 50,
            milestoneNumber = 5,
            moduleNumber = 29.0,
            milestoneLabel = "M5",
            moduleNumberLabel = "Module 29",
            title = "API Recap with English Janala",
            priority = Priority.PRIORITY_4,
            videos = listOf(
                "29-1" to "Project Set Up, API Overview and Font+Icon+DaisyUI integration",
                "29-2" to "Design Responsive Navbar and Banner using DaisyUI",
                "29-3" to "Load and Display All Lessons with API as Figma",
                "29-4" to "Load Words by Level and Display Cards",
                "29-5" to "Design & Display Dynamic cards and Recap Everything",
                "29-6" to "Handle Errors, empty lessons for Better UX",
                "29-7" to "Highlight Active Lesson and Integrate DaisyUI Modal",
                "29-8" to "Display Details using DaisyUI Modal",
                "29-9" to "Show Synonyms using function and Manage Spinner",
                "29-10" to "Recap All Functionality and Implement Search",
                "29-11" to "Module Summary & Speak your vocabulary & Practice Task"
            )
        ),
        module(
            id = "mod_30_5",
            orderNumber = 51,
            milestoneNumber = 5,
            moduleNumber = 30.5,
            milestoneLabel = "M5",
            moduleNumberLabel = "Module 30.5",
            title = "Bonus - Local Storage",
            priority = Priority.PRIORITY_4,
            videos = listOf(
                "30.5-1" to "Set and read Simple values from local storage",
                "30.5-2" to "How to set and get objects to local storage",
                "30.5-3" to "A simple shopping cart to add product and quantity",
                "30.5-4" to "(advanced) Local Storage Interactions for a shopping Cart",
                "30.5-5" to "React JS Installation"
            )
        ),
        module(
            id = "mod_33",
            orderNumber = 52,
            milestoneNumber = 6,
            moduleNumber = 33.0,
            milestoneLabel = "M6",
            moduleNumberLabel = "Module 33",
            title = "Simple React Rest Countries",
            priority = Priority.PRIORITY_4,
            videos = listOf(
                "33-0" to "An important message you all should watch",
                "33-1" to "Module Introduction, project setup and react extension pack",
                "33-2" to "Display countries in a simple way",
                "33-3" to "Show flags, and handle data error",
                "33-4" to "Use style in react and 3 columns layout and conditional text",
                "33-5" to "Conditional CSS and Toggle state based on click",
                "33-6" to "Lift up state and Pass handler as props",
                "33-7" to "(advanced) Lift up state in arrays by comparing reference",
                "33-8" to "(Recap) Lift up state for flags and handle immutable array",
                "33-9" to "Deploy rest countries project to surge or netlify",
                "33-10" to "Let AI Guide You about React"
            )
        ),
        module(
            id = "mod_34",
            orderNumber = 53,
            milestoneNumber = 6,
            moduleNumber = 34.0,
            milestoneLabel = "M6",
            moduleNumberLabel = "Module 34",
            title = "React Ecosystem (NPM, Tailwind & Recharts)",
            priority = Priority.PRIORITY_4,
            videos = listOf(
                "34-1" to "Setup DaisyUI + Tailwind with Vite- React Application",
                "34-2" to "Start a custom navigation and install lucide icons",
                "34-3" to "Dynamic menu button toggle and menu toggle",
                "34-4" to "Toggle Menu Items and create pricing data",
                "34-5" to "Display Pricing options in Pricing Card",
                "34-6" to "Use Daisy UI pricing card to modify for the component",
                "34-7" to "Add charts to your react app",
                "34-8" to "Explore Axios JS chart data processing and bar chart",
                "34-9" to "Explore React awesome components and module summary"
            )
        ),
        module(
            id = "mod_35",
            orderNumber = 54,
            milestoneNumber = 6,
            moduleNumber = 35.0,
            milestoneLabel = "M6",
            moduleNumberLabel = "Module 35",
            title = "Simple React SPA with BPL-DREAM",
            priority = Priority.PRIORITY_4,
            videos = listOf(
                "35-1" to "BPL Dream project setup and include Tailwind and daisyUI",
                "35-2" to "Create navbar and Create Fake Data for the players and load data",
                "35-3" to "Building Player Card Component",
                "35-4" to "State Management & Toggle Functionality",
                "35-5" to "Implement Player Selection and Reduce Coins",
                "35-6" to "Lifting state up for sharing data",
                "35-7" to "Selected Players Component & Remove Functionality",
                "35-8" to "React Toastify Integration and deploy to Surge/netlify"
            )
        ),
        module(
            id = "mod_36_5",
            orderNumber = 55,
            milestoneNumber = 6,
            moduleNumber = 36.5,
            milestoneLabel = "M6",
            moduleNumberLabel = "Module 36.5",
            title = "Simple React Bonus",
            priority = Priority.PRIORITY_4,
            videos = listOf(
                "36.5-1" to "How React works, render, virtual dom, diff algorithm",
                "36.5-2" to "Client side rendering and server side rendering"
            )
        ),
        module(
            id = "mod_37",
            orderNumber = 56,
            milestoneNumber = 7,
            moduleNumber = 37.0,
            milestoneLabel = "M7",
            moduleNumberLabel = "Module 37",
            title = "React Router Dom (Advanced)",
            priority = Priority.PRIORITY_4,
            videos = listOf(
                "37-0" to "Milestone 7 Intro",
                "37-1" to "Introduction to SPA",
                "37-2" to "Understand The Concept of Routing",
                "37-3" to "Understand Nested Routing, Outlet, Link and NavLink",
                "37-4" to "Multiple ways to load data using loader and useLoaderData",
                "37-5" to "params, create dynamic path and render Dynamic Route",
                "37-6" to "Explore Dynamic Route, Params & load Data based on dynamic route",
                "37-7" to "Explore hooks useNavigate and useNavigator for router spinner",
                "37-8" to "Load data in the component without route and Not Found 404 route",
                "37-9" to "Navigate useLocation and Module Summary"
            )
        ),
        module(
            id = "mod_39",
            orderNumber = 57,
            milestoneNumber = 7,
            moduleNumber = 39.0,
            milestoneLabel = "M7",
            moduleNumberLabel = "Module 39",
            title = "React Final Project - Book Vibe",
            priority = Priority.PRIORITY_4,
            videos = listOf(
                "39-1" to "Project Setup with React Router, Tailwind and Daisy UI",
                "39-2" to "Create Navbar and Banner for Book Vibe",
                "39-3" to "Load books data and show all the books",
                "39-4" to "Load the book details page and display",
                "39-5" to "Store read books in the Context",
                "39-6" to "Store wishlist books in the Context and show toast alert",
                "39-7" to "Nested layout setup with React tabs and show all the books on the read list and wishlist",
                "39-8" to "[Optional] Implement sort functionality",
                "39-9" to "[Optional] Add read list to Local Storage",
                "39-10" to "Homework and deploy on Netlify"
            )
        ),
        module(
            id = "mod_42_5",
            orderNumber = 58,
            milestoneNumber = 7,
            moduleNumber = 42.5,
            milestoneLabel = "M7",
            moduleNumberLabel = "Module 42.5",
            title = "Bonus Module (Searching, Filtering, URL Manipulation)",
            priority = Priority.PRIORITY_4,
            videos = listOf(
                "42.5-1" to "Searching and Filtering In Client Component",
                "42.5-2" to "Searching, Filtering And URL Manipulation In Server Component (Advanced)"
            )
        ),
        module(
            id = "mod_43",
            orderNumber = 59,
            milestoneNumber = 8,
            moduleNumber = 43.0,
            milestoneLabel = "M8",
            moduleNumberLabel = "Module 43",
            title = "Advanced Data Fetching",
            priority = Priority.PRIORITY_4,
            videos = listOf(
                "43-0" to "Milestone 8 Intro",
                "43-1" to "Recap: Data Fetching Flow in Next.js",
                "43-2" to "Fetching Data in Server Components",
                "43-3" to "Set JSON server with temporary data server",
                "43-4" to "Understanding force cache and cache checking",
                "43-5" to "Dynamic Data Fetching cache no-store and revalidate",
                "43-6" to "(recap) ISR with revalidate and SSG Vs ISR",
                "43-7" to "(advanced) generateStaticParams (Dynamic Pages Optimization)",
                "43-8" to "Check generate static params",
                "43-9" to "Module Summary"
            )
        ),
        module(
            id = "mod_44",
            orderNumber = 60,
            milestoneNumber = 8,
            moduleNumber = 44.0,
            milestoneLabel = "M8",
            moduleNumberLabel = "Module 44",
            title = "Hero UI + Server Actions And Optimization",
            priority = Priority.PRIORITY_4,
            videos = listOf(
                "44-1" to "Setting up HeroUI in Next.js",
                "44-2" to "Using HeroUI components with fetched data (cards, lists)",
                "44-3" to "Navigation bar and set theme on the website",
                "44-4" to "Explore switch theme toggle and modal",
                "44-5" to "Introduction to server actions",
                "44-6" to "Creating first server action and send form data to the server action",
                "44-7" to "Revalidation after server action to display form data",
                "44-8" to "Error handling in server actions",
                "44-9" to "Module summary"
            )
        ),
        module(
            id = "mod_45",
            orderNumber = 61,
            milestoneNumber = 8,
            moduleNumber = 45.0,
            milestoneLabel = "M8",
            moduleNumberLabel = "Module 45",
            title = "Authentication in Next.js (BetterAuth)",
            priority = Priority.PRIORITY_4,
            videos = listOf(
                "45-1" to "Intro to BetterAuth, architecture and project setup",
                "45-2" to "Configure BetterAuth with MongoDB adapter",
                "45-3" to "Create MongoDB account and MongoDB client",
                "45-4" to "Setup auth route, HeroUI and Gravity UI icons",
                "45-5" to "Implement sign up form and sign up user",
                "45-6" to "Build login page and handle credentials sign in",
                "45-7" to "Access session data in server and client components and logout",
                "45-8" to "(Recap) How to set BetterAuth with MongoDB for sign up",
                "45-9" to "Module summary and access session in server components"
            )
        ),
        module(
            id = "mod_46",
            orderNumber = 62,
            milestoneNumber = 8,
            moduleNumber = 46.0,
            milestoneLabel = "M8",
            moduleNumberLabel = "Module 46",
            title = "Next.js Project with Authentication (Part 1)",
            priority = Priority.PRIORITY_4,
            videos = listOf(
                "46-1" to "Project Overview, Setup",
                "46-2" to "Routing Group, Not-Found Page, Font, Date-Fns Integration",
                "46-3" to "Implement Marquee & Design Navbar",
                "46-4" to "Recap & Design Grid Layout, Fetch Categories",
                "46-5" to "Display Categories & Design Sidebar",
                "46-6" to "Load News Data & Filter News Based On Category",
                "46-7" to "Display News Card And Handle Loading",
                "46-8" to "Show Dynamic News",
                "46-9" to "Metadata and module summary"
            )
        ),
        module(
            id = "mod_47",
            orderNumber = 63,
            milestoneNumber = 8,
            moduleNumber = 47.0,
            milestoneLabel = "M8",
            moduleNumberLabel = "Module 47",
            title = "Next.js Project with Authentication (Part 2)",
            priority = Priority.PRIORITY_4,
            videos = listOf(
                "47-1" to "Project Review, Git Clone And Origin Setup",
                "47-2" to "Design Login & Register Page With React Hook Form",
                "47-3" to "Auth Client & Provider Setup With Betterauth",
                "47-4" to "Register User With Email & Password And Signin",
                "47-5" to "Logged In User, Signout, Password Toggle",
                "47-6" to "Social Sign-In (Google And Github)",
                "47-7" to "Proxy In News Details Page And Redirect Handling",
                "47-8" to "Deployment (Vercel Setup in Dashboard)",
                "47-9" to "(optional) Json Server Deploy"
            )
        ),
        module(
            id = "mod_52",
            orderNumber = 64,
            milestoneNumber = 9,
            moduleNumber = 52.0,
            milestoneLabel = "M9",
            moduleNumberLabel = "Module 52",
            title = "Project Setup & Destination CRUD",
            priority = Priority.PRIORITY_4,
            videos = listOf(
                "52-1" to "Project Initialization & Dependencies Setup",
                "52-2" to "Database Connection & Server Design",
                "52-3" to "Add Destination Form and create Post API",
                "52-4" to "GET All Destinations & Display",
                "52-5" to "Destination Details Page",
                "52-6" to "Edit Destination",
                "52-7" to "Delete Destination",
                "52-8" to "Module Summary"
            )
        ),
        module(
            id = "mod_55_5",
            orderNumber = 65,
            milestoneNumber = 9,
            moduleNumber = 55.5,
            milestoneLabel = "M9",
            moduleNumberLabel = "Module 55.5",
            title = "Bonus Module",
            priority = Priority.PRIORITY_4,
            videos = listOf(
                "55.5-1" to "Lazy Loading (next/dynamic)",
                "55.5-2" to "Script Optimization"
            )
        ),
        module(
            id = "mod_56",
            orderNumber = 66,
            milestoneNumber = 10,
            moduleNumber = 56.0,
            milestoneLabel = "M10",
            moduleNumberLabel = "Module 56",
            title = "Final Project Part-1",
            priority = Priority.PRIORITY_4,
            videos = listOf(
                "56-1" to "Project overview and requirement analysis",
                "56-2" to "Initial setup, navbar creation [AI generated] and layouting",
                "56-3" to "Add footer [AI generated]",
                "56-4" to "Banner section [AI generated]",
                "56-5" to "Setup BetterAuth",
                "56-6" to "User signup via [AI generated]",
                "56-7" to "Create the sign in page",
                "56-8" to "Navbar state for authenticated users",
                "56-9" to "A simple introduction to Motion for animation"
            )
        ),
        module(
            id = "mod_57",
            orderNumber = 67,
            milestoneNumber = 10,
            moduleNumber = 57.0,
            milestoneLabel = "M10",
            moduleNumberLabel = "Module 57",
            title = "Final Project Part-2",
            priority = Priority.PRIORITY_4,
            videos = listOf(
                "57-1" to "Project Overview and config role during signup from betterAuth",
                "57-2" to "Implementing role based authentication system on Sign up page",
                "57-3" to "Setup Dashboard layout and sidebar toggle for recruiter",
                "57-4" to "Create Reusable Dashboard stats using Gemini [AI Generated]",
                "57-5" to "Recruiter Job Post page and Add Job [Ai generated]",
                "57-6" to "Fix Ai generated code to submit the form and set validation",
                "57-7" to "Hireloop Backend setup and creating the server",
                "57-8" to "Save Jobs Post in the server using server action",
                "57-9" to "Display created and active jobs",
                "57-10" to "Module summary"
            )
        ),
        module(
            id = "mod_58",
            orderNumber = 68,
            milestoneNumber = 10,
            moduleNumber = 58.0,
            milestoneLabel = "M10",
            moduleNumberLabel = "Module 58",
            title = "Final Project Part-3",
            priority = Priority.PRIORITY_4,
            videos = listOf(
                "58-1" to "Recruiter My Company Page and Add Company Modal",
                "58-2" to "Uploading company logoimage with imgbb",
                "58-3" to "Save company data and create shared api code",
                "58-4" to "Save Recruiter Id with the company data",
                "58-5" to "Refactor Company Profile and Post a job to get company info",
                "58-6" to "Save Jobs with company Id and show logged in recruiter jobs",
                "58-6-5" to "(Optional) Generate multi layer connected Fake Data using AI",
                "58-7" to "Creating Browse Jobs page and showing jobs data",
                "58-8" to "Implementing Filter on Browse Jobs page",
                "58-9" to "Added Job Details page and Module Summary"
            )
        ),
        module(
            id = "mod_61",
            orderNumber = 69,
            milestoneNumber = 10,
            moduleNumber = 61.0,
            milestoneLabel = "M10",
            moduleNumberLabel = "Module 61",
            title = "Final Project Part-6",
            priority = Priority.PRIORITY_4,
            videos = listOf(
                "61-1" to "Module Introduction and relate with JWT authorization",
                "61-2" to "Get Token on client side",
                "61-3" to "Send token to backend Server using middleware",
                "61-4" to "Creating middleware and token verify token",
                "61-5" to "Creating middleware and token verifying seeker role",
                "61-6" to "Creating middleware and token verifying recruiter role and admin role",
                "61-7" to "Thunder client Handle unauthorized access on the client",
                "61-8" to "Final Review and Better Auth Admin plugin",
                "61-9" to "Update User Role"
            )
        ),
        module(
            id = "mod_62",
            orderNumber = 70,
            milestoneNumber = 10,
            moduleNumber = 62.0,
            milestoneLabel = "M10",
            moduleNumberLabel = "Module 62",
            title = "Final Project Part-7",
            priority = Priority.PRIORITY_4,
            videos = listOf(
                "62-1" to "Project Overview",
                "62-2" to "Pagination Concept & Strategy",
                "62-3" to "Refactor Code to build Shareable URL for jobs",
                "62-4" to "Keep Job search URL persistent",
                "62-5" to "Filter data using regular expression",
                "62-6" to "Load paginated data in the ui",
                "62-7" to "Implement pagination with Common Function",
                "62-8" to "Deploy the server to vercel",
                "62-9" to "Deploy the client side to the vercel"
            )
        ),
        module(
            id = "mod_63_5",
            orderNumber = 71,
            milestoneNumber = 10,
            moduleNumber = 63.5,
            milestoneLabel = "M10",
            moduleNumberLabel = "Module 63.5",
            title = "Email Sending (Bonus)",
            priority = Priority.PRIORITY_4,
            videos = listOf(
                "63.5-1" to "Email Sending (Part-01)",
                "63.5-2" to "Email Sending (Part-02)"
            )
        ),

        // ==========================================
        // PRIORITY 5: ASSIGNMENTS (11 Modules)
        // ==========================================
        module(
            id = "mod_6",
            orderNumber = 72,
            milestoneNumber = 1,
            moduleNumber = 6.0,
            milestoneLabel = "M1",
            moduleNumberLabel = "Module 6",
            title = "Assignment 1",
            priority = Priority.PRIORITY_5,
            videos = listOf(
                "6-1" to "A1 QNA and instructions",
                "6-2" to "A1 Requirement Explanation",
                "6-3" to "A1 Submission Deploy Deadline",
                "6-4" to "Understanding Life and How We Use It",
                "A-1" to "Submit Assignment 1"
            )
        ),
        module(
            id = "mod_12",
            orderNumber = 73,
            milestoneNumber = 2,
            moduleNumber = 12.0,
            milestoneLabel = "M2",
            moduleNumberLabel = "Module 12",
            title = "Assignment 2",
            priority = Priority.PRIORITY_5,
            videos = listOf(
                "12-1" to "Assignment seriousness",
                "12-2" to "Assignment 2 Requirement Explanation",
                "12-3" to "Assignment Responsive And Deploy",
                "A-2" to "Submit Assignment 2"
            )
        ),
        module(
            id = "mod_20",
            orderNumber = 74,
            milestoneNumber = 3,
            moduleNumber = 20.0,
            milestoneLabel = "M3",
            moduleNumberLabel = "Module 20",
            title = "Assignment 3",
            priority = Priority.PRIORITY_5,
            videos = listOf(
                "20-1" to "Assignment 3 Requirements",
                "20-2" to "Submission Deadline",
                "20-3" to "Assignment Submission Tools",
                "A-3" to "Submit Assignment 3"
            )
        ),
        module(
            id = "mod_25",
            orderNumber = 75,
            milestoneNumber = 4,
            moduleNumber = 25.0,
            milestoneLabel = "M4",
            moduleNumberLabel = "Module 25",
            title = "Assignment - DOM & Event-Based Application",
            priority = Priority.PRIORITY_5,
            videos = listOf(
                "25-1" to "Requirements Of Assignment 4",
                "A-4" to "Submit Assignment 4"
            )
        ),
        module(
            id = "mod_30",
            orderNumber = 76,
            milestoneNumber = 5,
            moduleNumber = 30.0,
            milestoneLabel = "M5",
            moduleNumberLabel = "Module 30",
            title = "Assignment - DOM & Event-Based Application",
            priority = Priority.PRIORITY_5,
            videos = listOf(
                "30-1" to "Requirements of Assignment 5",
                "30-2" to "Deploy to Netlify",
                "A-5" to "Submit Assignment 5"
            )
        ),
        module(
            id = "mod_36",
            orderNumber = 77,
            milestoneNumber = 6,
            moduleNumber = 36.0,
            milestoneLabel = "M6",
            moduleNumberLabel = "Module 36",
            title = "Assignment 6 - React Single Page Application",
            priority = Priority.PRIORITY_5,
            videos = listOf(
                "36-1" to "Assignment Briefing: React Single Page Application",
                "36-2" to "Install Tailwind With Vite 8 And Deploying In Netlify",
                "A-6" to "Submit Assignment 6"
            )
        ),
        module(
            id = "mod_42",
            orderNumber = 78,
            milestoneNumber = 7,
            moduleNumber = 42.0,
            milestoneLabel = "M7",
            moduleNumberLabel = "Module 42",
            title = "Assignment 7",
            priority = Priority.PRIORITY_5,
            videos = listOf(
                "42-1" to "Assignment Requirements Briefing",
                "42-2" to "Deploy React And Next.Js Project On Vercel Or Cloudflare Pages",
                "A-7" to "Submit Assignment 7"
            )
        ),
        module(
            id = "mod_48",
            orderNumber = 79,
            milestoneNumber = 8,
            moduleNumber = 48.0,
            milestoneLabel = "M8",
            moduleNumberLabel = "Module 48",
            title = "Assignment 8",
            priority = Priority.PRIORITY_5,
            videos = listOf(
                "48-1" to "Assignment Explanation",
                "A-8" to "Submit Assignment 8"
            )
        ),
        module(
            id = "mod_55",
            orderNumber = 80,
            milestoneNumber = 9,
            moduleNumber = 55.0,
            milestoneLabel = "M9",
            moduleNumberLabel = "Module 55",
            title = "Assignment 9",
            priority = Priority.PRIORITY_5,
            videos = listOf(
                "55-1" to "Assignment Briefing: Full Stack Application",
                "A-9" to "Submit Assignment 9"
            )
        ),
        module(
            id = "mod_63",
            orderNumber = 81,
            milestoneNumber = 10,
            moduleNumber = 63.0,
            milestoneLabel = "M10",
            moduleNumberLabel = "Module 63",
            title = "Assignment 10",
            priority = Priority.PRIORITY_5,
            videos = listOf(
                "63-1" to "Assignment Briefing",
                "A-10" to "Submit Assignment 10"
            )
        ),
        module(
            id = "mod_69",
            orderNumber = 82,
            milestoneNumber = 11,
            moduleNumber = 69.0,
            milestoneLabel = "M11",
            moduleNumberLabel = "Module 69",
            title = "Assignment 11",
            priority = Priority.PRIORITY_5,
            videos = listOf(
                "A-11" to "Assignment 11 Requirements & Submission"
            )
        )
    )
}
