<h3>
Student Name: Richie Orji
  
Student Name: Daniel Vincent 
</h3>

# Equality & Hashing Rationale 
In this project we added equality and hashing, this was added just to make sure duplicate teams
are not added to the system. The  TeamRecords class overrides both the equals() and the hashCode(),
this has to happen only because the program uses Hashset to detect any duplicate entries 
when reading the CSV file and if two objects represent the same team, 
they should always be treated as one team basically and without good equality and hashing, 
the Hashset would basically allow duplicates and act weird and unpredictable, teamName and League are our unique identifiers, 
they don't change at all during execution because two teams with the same name and league should be seen as the same. 
We would not be able to use matches played or the win rate or anything like that mainly because these are values that change overtime. 
All in all the equality and hashing prevents pointless duplication and keeps consistent behaviour when keeping objects in hashed collections.
This ensures that even if the CSV file contains repeated rows (in my case, 1000 rows based on the same 10 teams), 
the HashSet prevents duplicates from being added more than once.

# Testing Summary
Our testing focused on three key areas. Our intial tests focuseed primarily on data integrity, using methods such as testDuplicateTeams to validate that the equals() and hashCode() methods worked as attended which was necessary for ashset to identify identical Teams objects. We later then went onto test methods such as getWins() and getLosses() to ensure it was mathematically accurate. Then we had testValidation_ThrowExceptions, which helped cofnfirm that all setters and constructors correctly enforced data constraints by throwing an IIlegalArgumentException wherever possible when processing invalid inputs.

# Defensive Coding

![img.png](images/img.png)

![img_1.png](images/img_1.png)

![img_2.png](images/img_2.png)

![img_3.png](images/img_3.png)

Here we have examples of defensive coding throughout our project to ensure data integrity 
and to prevent crashes by validating inputs at the point of entry. Here in our first example is our setTeamName, which uses a ternary operator to handle a null input by converting it into an empty string allowing for value.length() == 0 to validate against both null and blank strings before throwing an IllegalArguementException which helps maintain our equals() and hashcode(). Second example we have setMatchesPlayed which ensures that the matches played aren't negative, preventing logic errors, similar to our third example setWinRate validates that the value is mathematically correct, , lying between 0.0 and 1.0, keeping our data consistent and our logic is sound. For our identifier fields as in our example setFoundDate, a simple null check is perfromed to guarantee the feld is never missing, which guards against possible NullPointerException errors that could crash the application later when accessing the objects properties.

# Reflections
This project was a very good project for improving our understanding and skills with object oriented programming. We now have a much better understanding of why equals() and hashCode() matter when we seen the HashSet adding duplicates without the equals() and hashCode() it made a lot of things click for us. File handling was a little harder than we expected it to be and it actually took a while for us to get it working because Java was not looking in the right places for the CSV file but the fix was not as hard as we were expecting it to be which was very good. Commiting to the github taught us how to talk better and we also made sure to always push to the github after every change so we would never be in the dark on what was going on with our project. Our menu went through a couple of redesigns and changes until it felt perfect. There was small moments of miscommunication with work and accidentally getting rid of someone's work but this taught us how we really needed to rely and approve on our communication. Main takeaways from this project: test early and make sure everything works before moving on, commit to the repo, communication can prevent so many issues and the user experience matters a lot no matter the app or project.  

# Contributions
We split this evenly as best we could. Daniel focused primarily on equals() and hashCode() methods in TeamRecords,
defining the object's based on teamName and League> We both worked to on 
Defensive Coding, we both played apart in adding input validation across setters
and constructors. The JUnit was mostly done by me, which help check back our previous methods
Daniel was then responsible for the Comparator logic.


# Harvard Referencing 
Baeldung (2021) Java Objects.hash() vs Objects.hashCode()
URL:https://www.baeldung.com/java-objects-hash-vs-objects-hashcode (Accessed December 3rd, 2025)

(2025)equals() and hashCode() methods in Java 
URL: https://www.geeksforgeeks.org/java/equals-hashcode-methods-java/ (Accessed December 3rd, 2025)

(2025) Writing a CSV file in Java using OpenCSV
URL: https://www.geeksforgeeks.org/java/writing-a-csv-file-in-java-using-opencsv/ (Accesse December 4th, 2025)

## 7. Implementation Matrix (Y/N)
| Component | Implemented? | Notes |
| :--- | :---: | :--- |
| Extended Dataset (1000 rows) | Y | |
| Entity Enhancements | Y | |
| Collections & Lookup | Y | |
| Equality & Hashing | Y | |
| Advanced Queries | Y | |
| CSV Export | Y | |
| Testing (JUnit + Coverage) | Y | |
| Defensive Coding | Y | |













