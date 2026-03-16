
/**
 * Write a description of class ProPlan here.
 *
 * @author Arsan Acharya
 * @version (--1)
 */
public class ProPlan extends AIModel {

    private int availableSlots;

    public ProPlan(String modelName, double price,
                   int parameterCount, int contextWindow,
                   int availableSlots) {
        super(modelName, price, parameterCount, contextWindow);
        this.availableSlots = availableSlots;
    }

    public int getAvailableSlots() {
        return availableSlots;
    }

    public String addTeamMember(String name) {
        if (availableSlots <= 0) {
            return "Unable to add " + name + ". No slots available.";
        }
        availableSlots--;
        return name + " added to team. Slots left: " + availableSlots;
    }

    public String removeTeamMember(String name) {
        availableSlots++;
        return name + " removed from team. Slots left: " + availableSlots;
    }

    public String usePrompt(String prompt, int outputTokens) {
        if (!calculateTokenUsage(prompt, outputTokens)) {
            return "Request failed. Context window limit exceeded.";
        }
        return "Request successful (Pro - unlimited).";
    }

    @Override
    public String display() {
        return "Model: "            + getModelName()
             + "\nPrice: NPR "      + getPrice()
             + "\nParameters: "     + getParameterCount() + "B"
             + "\nContext Window: " + getContextWindow()
             + "\nAvailable Slots: "+ availableSlots;
    }
}
