
/**
 * Write a description of class PersonalPlan here.
 *
 * @author (Arsan Acharya)
 * @version (a version number or a date)
 */
public class PersonalPlan extends AIModel {

    private int remainingPrompts;

    public PersonalPlan(String modelName, double price,
                        int parameterCount, int contextWindow,
                        int remainingPrompts) {
        super(modelName, price, parameterCount, contextWindow);
        this.remainingPrompts = remainingPrompts;
    }

    public int getRemainingPrompts() {
        return remainingPrompts;
    }

    public String purchasePrompts(int amount) {
        if (amount <= 0) {
            return "Invalid amount. Value must be positive or upgrade to Pro Plan.";
        }
        remainingPrompts += amount;
        return amount + " prompts purchased. Total remaining: " + remainingPrompts;
    }

    public String usePrompt(String prompt, int outputTokens) {

        if (remainingPrompts <= 0) {
            return "Monthly limit reached. Please purchase more prompts.";
        }

        if (!calculateTokenUsage(prompt, outputTokens)) {
            return "Request failed. Context window limit exceeded.";
        }

        remainingPrompts--;
        return "Request successful. Prompts left: " + remainingPrompts;
    }

    @Override
    public String display() {
        return "Model: "            + getModelName()
             + "\nPrice: NPR "      + getPrice()
             + "\nParameters: "     + getParameterCount() + "B"
             + "\nContext Window: " + getContextWindow()
             + "\nPrompts Left: "   + remainingPrompts;
    }
}

