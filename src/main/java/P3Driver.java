/*
Name: Callie Knotts
Current Date: 4/4/2025
Sources Consulted: I was tutored by Deen Knotts.

By submitting this work, I attest that it is my original work and that I did
not violate the University of Mississippi academic policies set forth in the
M book.
*/

import java.lang.reflect.Array;
import java.time.Year;
import java.util.*;
import java.io.*;
import java.util.Scanner;
import java.util.concurrent.Callable;

public class P3Driver {
    public static void main(String[] args) throws FileNotFoundException {

        //tokenizing the policyRecords.txt
        File file = new File("policyRecords.txt");
        Scanner scan = new Scanner(file);
        ArrayList<String[]> tokenList = new ArrayList<>();
        String[] tokens = new String[0];
        while (scan.hasNextLine()) {
                String line = scan.nextLine();
                tokens = line.trim().split("[;#]");
                //splitTokens.addAll(Arrays.asList(splitTokens));

            tokenList.add((tokens));
        }


        //PolicyHolder objects
        PolicyHolder JenniferPaden = new PolicyHolder(tokenList.get(0)[0], tokenList.get(0)[1], Integer.parseInt(tokenList.get(0)[2]));
        PolicyHolder MaryJaneSmith = new PolicyHolder(tokenList.get(3)[0], tokenList.get(3)[1], Integer.parseInt(tokenList.get(3)[2]));
        PolicyHolder NancyWade = new PolicyHolder(tokenList.get(6)[0], tokenList.get(6)[1], Integer.parseInt(tokenList.get(6)[2]));
        PolicyHolder PatrickAbbot = new PolicyHolder(tokenList.get(8)[0], tokenList.get(8)[1], Integer.parseInt(tokenList.get(8)[2]));
        PolicyHolder HeatherNewcomb = new PolicyHolder(tokenList.get(10)[0], tokenList.get(10)[1], Integer.parseInt(tokenList.get(10)[2]));
        PolicyHolder FrankWelton = new PolicyHolder(tokenList.get(14)[0], tokenList.get(14)[1], Integer.parseInt(tokenList.get(14)[2]));
        PolicyHolder CarolUber = new PolicyHolder(tokenList.get(16)[0], tokenList.get(16)[1], Integer.parseInt(tokenList.get(16)[2]));
        PolicyHolder LarryCollins = new PolicyHolder(tokenList.get(18)[0], tokenList.get(18)[1], Integer.parseInt(tokenList.get(18)[2]));
        PolicyHolder JacquelineKilmer = new PolicyHolder(tokenList.get(21)[0], tokenList.get(21)[1], Integer.parseInt(tokenList.get(21)[2]));
        PolicyHolder MaryElizabethTurner = new PolicyHolder(tokenList.get(24)[0], tokenList.get(24)[1], Integer.parseInt(tokenList.get(24)[2]));

        //Welcoming message
        System.out.println("\n\tIguana Policy Records\n\tCurrent Fiscal Year: " + JenniferPaden.YEAR + "\n-----------------------------------");

        //JenniferPaden information and policy data
        JenniferPaden.printPolicyData();
        JenniferPaden.addAutoInsurance(tokenList.get(1)[0], tokenList.get(1)[1], tokenList.get(1)[2], Integer.parseInt(tokenList.get(1)[3]), tokenList.get(1)[4], tokenList.get(1)[5], Integer.parseInt(tokenList.get(1)[6]));
        JenniferPaden.getAutoInsurance().printPolicyData();
        JenniferPaden.addHomeownersInsurance(tokenList.get(2)[0], tokenList.get(2)[1], Integer.parseInt(tokenList.get(2)[2]), Integer.parseInt(tokenList.get(2)[3]), Boolean.parseBoolean(tokenList.get(2)[4]));
        JenniferPaden.getHomeownersInsurance().printPolicyData();
        JenniferPaden.numOfPolicies();
        JenniferPaden.calcPremiumAmount();

        //MaryJaneSmith information and policy data
        MaryJaneSmith.printPolicyData();
        MaryJaneSmith.addHomeownersInsurance(tokenList.get(4)[0], tokenList.get(4)[1], Integer.parseInt(tokenList.get(4)[2]), Integer.parseInt(tokenList.get(4)[3]), Boolean.parseBoolean(tokenList.get(4)[4]));
        MaryJaneSmith.getHomeownersInsurance().printPolicyData();
        MaryJaneSmith.addLifeInsurance(tokenList.get(5)[0], tokenList.get(5)[1], tokenList.get(5)[2], Integer.parseInt(tokenList.get(5)[3]), Integer.parseInt(tokenList.get(5)[4]), tokenList.get(5)[5]);
        MaryJaneSmith.getLifeInsurance().printPolicyData();
        MaryJaneSmith.numOfPolicies();
        MaryJaneSmith.calcPremiumAmount();

        //NancyWade information and policy data
        NancyWade.printPolicyData();
        NancyWade.addAutoInsurance(tokenList.get(7)[0], tokenList.get(7)[1], tokenList.get(7)[2], Integer.parseInt(tokenList.get(7)[3]), tokenList.get(7)[4], tokenList.get(7)[5], Integer.parseInt(tokenList.get(7)[6]));
        NancyWade.getAutoInsurance().printPolicyData();
        NancyWade.numOfPolicies();
        NancyWade.calcPremiumAmount();

        //PatrickAbbot information and policy data
        PatrickAbbot.printPolicyData();
        PatrickAbbot.addLifeInsurance(tokenList.get(9)[0], tokenList.get(9)[1], tokenList.get(9)[2], Integer.parseInt(tokenList.get(9)[3]), Integer.parseInt(tokenList.get(9)[4]), tokenList.get(9)[5]);
        PatrickAbbot.getLifeInsurance().printPolicyData();
        PatrickAbbot.numOfPolicies();
        PatrickAbbot.calcPremiumAmount();

        //HeatherNewcomb information and policy data
        HeatherNewcomb.printPolicyData();
        HeatherNewcomb.addAutoInsurance(tokenList.get(11)[0], tokenList.get(11)[1], tokenList.get(11)[2], Integer.parseInt(tokenList.get(11)[3]), tokenList.get(11)[4], tokenList.get(11)[5], Integer.parseInt(tokenList.get(11)[6]));
        HeatherNewcomb.getAutoInsurance().printPolicyData();
        HeatherNewcomb.addHomeownersInsurance(tokenList.get(12)[0], tokenList.get(12)[1], Integer.parseInt(tokenList.get(12)[2]), Integer.parseInt(tokenList.get(12)[3]), Boolean.parseBoolean(tokenList.get(12)[4]));
        HeatherNewcomb.getHomeownersInsurance().printPolicyData();
        HeatherNewcomb.addLifeInsurance(tokenList.get(13)[0], tokenList.get(13)[1], tokenList.get(13)[2], Integer.parseInt(tokenList.get(13)[3]), Integer.parseInt(tokenList.get(13)[4]), tokenList.get(13)[5]);
        HeatherNewcomb.getLifeInsurance().printPolicyData();
        HeatherNewcomb.numOfPolicies();
        HeatherNewcomb.calcPremiumAmount();

        //FrankWelton information and policy data
        FrankWelton.printPolicyData();
        FrankWelton.addAutoInsurance(tokenList.get(15)[0], tokenList.get(15)[1], tokenList.get(15)[2], Integer.parseInt(tokenList.get(15)[3]), tokenList.get(15)[4], tokenList.get(15)[5], Integer.parseInt(tokenList.get(15)[6]));
        FrankWelton.getAutoInsurance().printPolicyData();
        FrankWelton.numOfPolicies();
        FrankWelton.calcPremiumAmount();

        //CarolUber information and policy data
        CarolUber.printPolicyData();
        CarolUber.addHomeownersInsurance(tokenList.get(17)[0], tokenList.get(17)[1], Integer.parseInt(tokenList.get(17)[2]), Integer.parseInt(tokenList.get(17)[3]), Boolean.parseBoolean(tokenList.get(17)[4]));
        CarolUber.getHomeownersInsurance().printPolicyData();
        CarolUber.numOfPolicies();
        CarolUber.calcPremiumAmount();

        //LarryCollins information and policy data
        LarryCollins.printPolicyData();
        LarryCollins.addLifeInsurance(tokenList.get(19)[0], tokenList.get(19)[1], tokenList.get(19)[2], Integer.parseInt(tokenList.get(19)[3]), Integer.parseInt(tokenList.get(19)[4]), tokenList.get(19)[5]);
        LarryCollins.getLifeInsurance().printPolicyData();
        LarryCollins.addAutoInsurance(tokenList.get(20)[0], tokenList.get(20)[1], tokenList.get(20)[2], Integer.parseInt(tokenList.get(20)[3]), tokenList.get(20)[4], tokenList.get(20)[5], Integer.parseInt(tokenList.get(20)[6]));
        LarryCollins.getAutoInsurance().printPolicyData();
        LarryCollins.numOfPolicies();
        LarryCollins.calcPremiumAmount();

        //JacquelineKilmer information and policy data
        JacquelineKilmer.printPolicyData();
        JacquelineKilmer.addAutoInsurance(tokenList.get(22)[0], tokenList.get(22)[1], tokenList.get(22)[2], Integer.parseInt(tokenList.get(22)[3]), tokenList.get(22)[4], tokenList.get(22)[5], Integer.parseInt(tokenList.get(22)[6]));
        JacquelineKilmer.getAutoInsurance().printPolicyData();
        JacquelineKilmer.addHomeownersInsurance(tokenList.get(23)[0], tokenList.get(23)[1], Integer.parseInt(tokenList.get(23)[2]), Integer.parseInt(tokenList.get(23)[3]), Boolean.parseBoolean(tokenList.get(23)[4]));
        JacquelineKilmer.getHomeownersInsurance().printPolicyData();
        JacquelineKilmer.numOfPolicies();
        JacquelineKilmer.calcPremiumAmount();

        //MaryElizabethTurner information and policy data
        MaryElizabethTurner.printPolicyData();
        MaryElizabethTurner.addLifeInsurance(tokenList.get(25)[0], tokenList.get(25)[1], tokenList.get(25)[2], Integer.parseInt(tokenList.get(25)[3]), Integer.parseInt(tokenList.get(25)[4]), tokenList.get(25)[5]);
        MaryElizabethTurner.getLifeInsurance().printPolicyData();
        MaryElizabethTurner.numOfPolicies();
        MaryElizabethTurner.calcPremiumAmount();

        //Goodbye message
        System.out.println("\nThank you for using Iguana's Policy Records.");
    }
}
