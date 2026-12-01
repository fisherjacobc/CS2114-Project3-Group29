# Indiviudal Reflection - Aishwarya Shah

## What changes from our specification

As we worked on Queue Ride, some parts changes from our original specification. We made Node and Queue generic so we could reuse the same queue ode for the waiting passengers and the passengers inside each car. We also decided that trying to remove a passenger from an empty car would return null instead of throwing an exception. This made it easier for the controller to display a message. Another addition was storing dropped off passengers in RideShareModel so we could keep track of completed rides.

## What separation of concerns means to me now

In Week 10, I mostly understood separation of concerns as putting parts of the program into different classes. Now I understand that each class needs a clear responsibility. The model stores information and handles the rideshare rules. The view displays informaiton and reads input. The controller connects them. For example, adding someone to the waiting queue belongs in the model, while displaying a message that they were added belongs in the view.

## Where MVC helped and where it got in the way

MVC helped us divide the work because I could work on one part of the project such as the model while my partner could work on another like the view or controller. It also helped with testsing. I could test adding passengers, assigning them to cars, and dropping them off without going through the menu each time. When we added drop off history, keeping it in the model made it available to the controller without mixing it with console output.

MVC also took extra coordination. We. had to make sure our method names, parameters, and return values matched so our parts of the project could connect.

## What the change feature taught me

Planning clock driven drop offs showed me that tracking time is more complicated than increasing a number. Each car needs to track its next stop, and one time change could cause several passengers to be dropped off. If we were to do this again, I would plan each car's timer earlier and show how completed rides move form the model to the controller in our system diagram.