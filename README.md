# CS320
Portfolio Reflection
How can I ensure that my code, program, or software is functional and secure?

I ensure my software is functional by translating requirements into testable behaviors and verifying them with automated tests at multiple levels. For this course, that primarily meant writing unit tests to validate expected outcomes, catch regressions when code changes, and confirm edge cases such as invalid inputs, boundary values, and duplicate or missing data. I also use consistent validation rules and defensive coding practices with clear preconditions, meaningful exceptions, and input checks so failures are handled predictably instead of causing silent errors.

To improve security, I treat user input as untrusted and focus on preventing common issues such as invalid state, unexpected nulls, and data integrity problems. I reduce risk by limiting what can be modified, validating data early, and keeping responsibilities separated, for example separating models from services. I also consider how a feature could be misused and add tests for negative scenarios, because many security problems start as unhandled bad input cases.
How do I interpret user needs and incorporate them into a program?

I interpret user needs by starting with the requirements and rewriting them into specific acceptance criteria, what the system must do, what it must not do, and what should happen when something goes wrong. From there, I map each requirement to a small set of features and tests. This keeps development focused on user outcomes rather than assumptions, and it helps confirm expectations through repeatable verification instead of subjective judgment.

As I implement, I incorporate user needs by iterating. I build a small piece, test it, and adjust based on gaps I find, especially around validation and edge cases. Writing tests alongside development helps clarify ambiguous requirements and makes it easier to prove the final behavior matches what the user or stakeholder asked for.
How do I approach designing software?

I approach software design by breaking the problem into smaller components with clear responsibilities and simple interfaces. I focus on maintainability by keeping classes cohesive, avoiding duplicated logic, and designing methods that are easy to test. In practice, that means separating data representation from business logic, such as keeping contact data in a model and enforcing rules in a service, and ensuring each requirement has an obvious place in the design.

I also design with testing in mind. I prefer predictable behavior, explicit validation, and clear error handling so automated tests can cover both normal workflows and failure cases. Overall, my design process emphasizes readability, correctness, and change tolerance so future updates can be made without breaking existing functionality.
