package com.matrimony;

import java.util.Scanner;

public class MatrimonyApplication {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Welcome to Happy Matrimony! May I know your name?");
		System.out.println("My name is:");
		String fullName = sc.nextLine();
		System.out.println("Hii" + fullName + "!Nice to meet you.Let's continue");
		System.out.println("May I know your age?");
		System.out.println("My age is:");
		int age = sc.nextInt();
		if (age >= 25 && age <= 32) {
			System.out.println("Oh,that's asuitable age.Let's move forward");
			System.out.println("What is your height and weight");
			System.out.println("Enter your height :");
			double height = sc.nextDouble();
			System.out.println("Enter your weight:");
			double weight = sc.nextDouble();
			if (height >= 5.6 && weight >= 60 && weight <= 75) {
				System.out.println("Okay,that's good.You seem to maintain a healthy lifestyle.");
				System.out.println("Enter your assests:");
				double assests = sc.nextDouble();
				if (assests >= 5000000) {
					System.out.println("Oh,that's greate!That's good to know");
					System.out.println("Do you have your own house ?");
					String ownHouse = sc.next();
					if (ownHouse.equalsIgnoreCase("yes")) {
						System.out.println("That's nice!Having your own house is a good thing.");
						System.out.println("Enter your salary");
						double sal = sc.nextDouble();
						if (sal >= 700000) {
							System.out.println("that's good package!Happy to hear that.");
							System.out.println("Do you have any siblings:");
							String sib = sc.next();
							if (sib.equalsIgnoreCase("no")) {
								System.out.println("Oh,thats nice.");
								System.out.println("What are your expectations from your future wife?");
								System.out.println("Would you be comfortable if she continues working after marriage?");
								String ans = sc.next();
								if (ans.equalsIgnoreCase("yes")) {
									System.out.println("She should be educated, understanding and supportive.");
									System.out.println(
											"That's wonderful! We are happy to know about you. We will discuss with our family and get back to you.");

								} else {
									System.out.println(
											"Oh, our daughter is interested in continuing her career after marriage. It might be difficult to proceed.");
								}
							} else {
								System.out.println("Oh,that's a big family!Sorry...We want a small family");
							}
						} else {
							System.out.println("I understand.We were expecting a slightly higher salary.");
						}
					} else {
						System.out.println("Oh,I see.we will let you back");
					}
				} else {
					System.out.println(
							"Okay,no problem.Financial stability is something we would like to discuss further");
				}
			} else {
				System.out.println("Okay,thank you for sharing.we are not interested.");
			}
		} else {
			System.out.println("Oh,we are looking for someone in a slightly different age group");
		}

	}

}
