package com.pluralsight;

import com.pluralsight.loops.Person;

import java.util.ArrayList;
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
            new Person("Asuma", "Toki", 16),
            new Person("Kisaki", "Ryuuge", 17),
            new Person("Hina", "Sorasaki", 17));

    static void main()
    {
        System.out.println();
        System.out.println("Program");
        System.out.println("----------------------------------------------------------------");
        System.out.println("Please enter a first or last name");
        System.out.print("Enter here: ");
        String selection = userInput.nextLine().toLowerCase().trim();



    }
}
