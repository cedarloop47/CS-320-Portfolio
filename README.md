# CS 320 Portfolio

For Project One I wrote a [contact class](Contact.java) and a [contact service](ContactService.java) in Java. I wrote 16 JUnit tests in [ContactTest.java](ContactTest.java) and [ContactServiceTest.java](ContactServiceTest.java).

My [Project Two report](CS320_ProjectTwo_Report.docx) covers all three services. I explain how I tested contacts, tasks and appointments and what I learned from running all 45 tests.

## How can I ensure that my code, program, or software is functional and secure?

I check what happens to the data after an error. For example, my test for a duplicate ID passed when the service threw an exception. In a copy of the project I made it replace John with Jane before throwing the exception. The test still passed. When I added a check for John's name in that copy, the test caught the mistake.

This project has no user accounts. If I added them, I would check who owns a contact before allowing anyone to read or change it. I would test this with two accounts and make sure one user cannot change the other user's phone number.

## How do I interpret user needs and incorporate them into a program?

I take a requirement and turn it into a few examples. A phone number must have exactly 10 digits. I used "603555abcd" in one test because it has 10 characters and still breaks the rule. If a user types "603-555-1234", I would ask if the app should remove the dashes or ask them to enter the number again. For this project I followed the rule as written and accepted only 10 digits.

## How do I approach designing software?

I start by asking what information I need to check each rule. A contact can check the length of its own ID, but it cannot tell if another contact already has that ID. So I put the length check in Contact and the duplicate check in ContactService. The service keeps the contacts in a HashMap with the ID as the key. This way I can find a contact directly when I need to update or delete it.
