<h3>
Student Name: Richie Orji
  
Student Name: Daniel Vincent 
</h3>

<h2> Equality & Hashing Rationale </h2>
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

<h2>Testing Summary</h2>
Our testing first focused on data integrity, we used testDuplicateTeams method, which validated the equals()
and hashCode() methods. Which was essential for the Hashset to correctly
identify if two Teams were identical based on their identifiers (teamName and League)
Our next test on utility methods like getWins() amd getLosses(), ensuring the accuracy of the data
Additionally sorting by name, win rate and founding date.
Defensive coding was validated by testValidation_ThrowsExceptions. This set of tests confirms that setters and constructors
correctly throw an IllegalArgumentException when processing invalid input, which includes cases such as negative matches 
played or null/blank field values. This helps maintain the TeamRecords overall stability 

<h2> Defensive Coding </h2>

Checking for Null/Blanks Strings (Team Name)
Essential for maintaining the contract of equals()
and hashCode() by ensuring the identifier is never blank/null
![img.png](img.png)



Prevents simple logical errors, such as matches played cannot be
negative 
![img_1.png](img_1.png)


Ensures the winrate is mathematically correct (between 0.0 and 1.0),
keeps it consistent. 
![img_2.png](img_2.png)
Ensures the winrate is mathematically correct (between 0.0 and 1.0),
keeps it consistent. 

Crucial to prevent crashes later due to a NullPointExceptions 
errors later when methods like getAge() for example attempt to access fields
![img_3.png](img_3.png)


<h2>Contributions<h2>
We split this evenly as best we could. Daniel focused primarily on equals() and hashCode() methods in TeamRecords,
defining the object's based on teamName and League> We both worked to on 
Defensive Coding, we both played apart in adding input validation across setters
and constructors. The JUnit was mostly done by me, which help check back our previous methods
Daniel was then responsible for the Comparator logic.




<h2>Harvard Referencing </h2>
Baeldung (2021) Java Objects.hash() vs Objects.hashCode()
URL:https://www.baeldung.com/java-objects-hash-vs-objects-hashcode (Accessed December 3rd, 2025)

(2025)equals() and hashCode() methods in Java 
URL: https://www.geeksforgeeks.org/java/equals-hashcode-methods-java/ (Accessed December 3rd, 2025)

<h2>Implementation Matrix</h2>
Component	                        Implemented?	                    Notes
Extended Dataset (1000 rows)		    Y
Entity Enhancements		              Y                               
Collections & Lookup		            Y
Equality & Hashing		              Y
Advanced Queries		                Y
CSV Export		                      Y
Testing (JUnit + Coverage)		      Y
Defensive Coding                    Y






