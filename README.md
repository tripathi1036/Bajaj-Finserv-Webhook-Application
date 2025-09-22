Bajaj Finserv Webhook App 🚀

This is a simple Java program that automatically solves coding challenges for Bajaj Finserv Health.
What does this app do?

When you start this app, it automatically:

    Talks to Bajaj Finserv - Sends your details and gets a special code
    Picks a question - Looks at your registration number to choose which SQL question to solve
    Submits the answer - Sends the SQL solution back to get points

That's it! No buttons to click, no forms to fill. Just start and it works!
How to run this app
Step 1: Make sure you have Java

    You need Java 11 or newer on your computer
    Type java -version in your terminal to check

Step 2: Start the app

Open your terminal and type:

mvn spring-boot:run

Step 3: Watch it work!

You'll see messages like this:

============================================
Starting Bajaj Finserv Webhook Application
============================================
Sending request to generate webhook...
Webhook generated successfully
Registration number: REG12347
Last two digits: 47
Assigned Question 1 (Odd)
Solution submitted successfully
============================================
Application flow completed successfully!
============================================

How does it pick questions?

It's simple math:

    Your registration number: REG12347
    Take the last 2 numbers: 47
    Is 47 odd or even? It's odd
    Odd = Question 1, Even = Question 2

Want to change your details?

Open the file src/main/resources/application.properties and change:

app.user.name=Your Name Here
app.user.regNo=YOUR_REG_NUMBER
app.user.email=your.email@example.com

Files in this project

📁 Project Files
├── 📄 pom.xml (tells Java what libraries to use)
├── 📄 README.md (this file you're reading)
└── 📁 src/main/java/
    ├── 📄 WebhookApplication.java (starts the app)
    ├── 📄 StartupRunner.java (runs everything automatically)
    ├── 📄 WebhookService.java (does the main work)
    └── 📁 model/ (data structures)

What happens when it runs?

1. App Starts 🎯
    ↓
2. Send your info to Bajaj Finserv 📤
    ↓
3. Get back a special code 🔑
    ↓
4. Figure out which question to solve 🤔
    ↓
5. Send the SQL answer 📝
    ↓
6. Get success message! ✅

Common problems and fixes

Problem: "401 Unauthorized" Fix: The app got a bad security code. Just run it again.

Problem: "Connection timeout"
Fix: Check your internet connection.

Problem: Java not found Fix: Install Java 11 or newer from oracle.com
Need help?

    Make sure you have Java installed
    Make sure you have internet connection
    Try running the command again
    Check that all files are in the right place

For developers

If you want to see more details about what's happening, change this line in application.properties:

logging.level.org.springframework.web.client=DEBUG

Build a JAR file (optional)

To create a single file you can run anywhere:

mvn clean package

Then run it with:

java -jar target/webhook-app.jar

That's it! This app is designed to be simple and automatic. Just run it and let it do the work for you! 🎉
