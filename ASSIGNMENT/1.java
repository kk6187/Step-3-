Problem 1: Write a program to find and replace all occurrences of a
substring in a text without using the replace() method
Hint =>
a. Take user input using the Scanner nextLine() method for the main text and the substring
to find and replace
b. Create a method to find all occurrences of the substring using indexOf() method in a loop
and store the starting positions in an array
c. Create a method to replace the substring manually by:
● i. Building a new string character by character using charAt() method
● ii. Skip the characters of the original substring and insert the replacement substring
d. Create a method to compare the result with the built-in replace() method and return a
boolean
e. The main function calls all user-defined methods and displays both results along with the
comparison