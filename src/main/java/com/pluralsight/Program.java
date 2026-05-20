package com.pluralsight;

import com.pluralsight.loops.Person;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Program
{
    static Scanner userInput = new Scanner(System.in);
    static List<Person> people = Arrays.asList(
            new Person("Ichika", "Nakamasa", 17),
            new Person("Wakamo", "Kosaka", 18),
            new Person("Asuna", "Ichinose", 17),
            new Person("Karin", "Kakudate", 16),
            new Person("Yuuka", "Hayase", 16),
            new Person("Noa", "Ushio", 16),
            new Person("Mika", "Misono", 17),
            new Person("Toki", "Asuma", 16),
            new Person("Kisaki", "Ryuuge", 17),
            new Person("Hina", "Sorasaki", 17));

    static void main()
    {
        System.out.println();
        System.out.println("Program");
        System.out.println("----------------------------------------------------------------");
        System.out.println("Enter (F) for first name search");
        System.out.println("Enter (L) for last name search");
        System.out.println("Enter (A) to calculate the average age of the listed people");
        System.out.print("Enter selection here: ");
        String selection = userInput.nextLine().toUpperCase().strip();

        switch (selection)
        {
            case "F":
                System.out.println();
                System.out.print("Enter first name you want to search: ");
                findPersonByFirstName(userInput.nextLine());
                System.out.println();
            break;

            case "L":
                System.out.println();
                System.out.print("Enter last name you want to search: ");
                findPersonByLastName(userInput.nextLine());
                System.out.println();
            break;

            case "A":
                System.out.println();
                calculateAverageAge();
                System.out.println();
            break;

            default:
                System.out.println();
                System.out.println("Error, please try again");
                main();
        }

    }



    public static void findPersonByFirstName(String firstName)
    {
        for  (Person person : people)
        {
            if(person.getFirstName().toLowerCase().contains(firstName.toLowerCase()))
            {
                System.out.println(person.getFirstName() + " " + person.getLastName());
            }
        }

    }


    public static void findPersonByLastName(String lastName)
    {
        for  (Person person : people)
        {
            if(person.getLastName().toLowerCase().contains(lastName.toLowerCase()))
            {
                System.out.println(person.getLastName() + ", " + person.getFirstName());
            }
        }
    }

    public static void calculateAverageAge()
    {
        double total = 0;
        for (Person person : people)
        {
            total += person.getAge();
        }
        // finds the average
        double average =  total / people.size();
        System.out.println("Average age of people: " + average + " years old");
    }
}
