
/**
 * Write a description of class main here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {
        PersonalPlan mistralBasic = new PersonalPlan(
                "Mistral 7B",
                1800,
                7,
                500,
                2
        );
        ProPlan qwenPro = new ProPlan(
                "Qwen 2.5",
                6500,
                32,
                1000,
                2
        );
        ArrayList<AIModel> plans = new ArrayList<>();
        plans.add(mistralBasic);
        plans.add(qwenPro);
        // TEST 1: Compile and Run - Display All Plans
        System.out.println("===== TEST 1: COMPILE AND RUN =====\n");

        for (int i = 0; i < plans.size(); i++) {
            System.out.println("Index " + i + ":");
            System.out.println(plans.get(i).display());
            System.out.println();
        }
        // TEST 2: Add Personal and Pro Plan
        System.out.println("===== TEST 2: PLANS IN ARRAYLIST =====\n");

        System.out.println("Total plans in list: " + plans.size());
        System.out.println("Plan 0 type check: " + (plans.get(0) instanceof PersonalPlan ? "PersonalPlan" : "ProPlan"));
        System.out.println("Plan 1 type check: " + (plans.get(1) instanceof ProPlan ? "ProPlan" : "PersonalPlan"));
        // TEST 3: Make a Prompt
        System.out.println("\n===== TEST 3: MAKE A PROMPT =====\n");

        System.out.println(mistralBasic.usePrompt("Hello world", 100));
        System.out.println(mistralBasic.usePrompt("Second prompt", 100));
        System.out.println(mistralBasic.usePrompt("This should fail - no quota", 100));

        System.out.println("\nRecharging...");
        System.out.println(mistralBasic.purchasePrompts(3));
        System.out.println(mistralBasic.usePrompt("After recharge", 100));

        System.out.println("\n" + qwenPro.usePrompt("Pro request", 200));
        System.out.println(qwenPro.usePrompt("Limit test", 5000));
        // TEST 4: Add Team Member
        System.out.println("\n===== TEST 4: TEAM MANAGEMENT =====\n");

        System.out.println(qwenPro.addTeamMember("Sagar"));
        System.out.println(qwenPro.addTeamMember("Pooja"));
        System.out.println(qwenPro.addTeamMember("Niraj"));

        System.out.println("\nRemoving a member...");
        System.out.println(qwenPro.removeTeamMember("Pooja"));
        System.out.println(qwenPro.addTeamMember("Niraj"));
    }
}
