# Indiviudal Reflection - Jacob Fisher

## What changed from the spec, and why?

Some things related to our queue/node operations were updated to become Generic so we could test them with simple Strings for the unit tests instead of the full Passenger class. Additionally, we made empty operations return null so the controller can display an error message to the user.

## What does “separation of concerns” mean to you after this project?

Separation of concerns means to me now that each class needs a single, well-defined purpose. Before in week 10, to me it was just separating some parts, although a class may have served more than one purpose.

## Where did keeping the model and view apart pay off?

Keeping the model and view apart paid off because it allowed us to much more easily divide the work, streamline unit testing. More importantly, we can add, change, and remove features while keeping certain areas separated and unaffected by changes. 

## What did adding your D4 feature reveal about your design — and what would you draw differently if you started over?

Adding the D4 feature revealed about the design that the MVC was a great criterion for the assignment, as it allowed for much more easily adding the feature than if the project didn't have an MVC structure. I don't know if I would do anything different.

## Where did MVC feel like overhead, and how did you handle it?

The MVC felt like overhead in some aspects where extra code seemed unnecessary, but overall, I felt that it resulted in a stronger project.