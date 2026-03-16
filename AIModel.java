
/**
 * Write a description of class AIModel here.
 *
 * @author (Arsan Acharya)
 * @version (--1)
 */public abstract class AIModel {
        // Attributes
    private String modelName;
    private double price;
    private int parameterCount;
    private int contextWindow;
//constructor
    public AIModel(String modelName, double price, int parameterCount, int contextWindow) {
        this.modelName      = modelName;
        this.price          = price;
        this.parameterCount = parameterCount;
        this.contextWindow  = contextWindow;
    }

    
//getter method
    public String getModelName(){ 
        return modelName; 
    }
    public double getPrice(){
         return price;
         }
    public int getParameterCount(){ 


        return parameterCount;
     }
    public int getContextWindow(){
         return contextWindow;
         }

    public boolean calculateTokenUsage(String prompt, int outputTokens) {
        int inputTokens  = prompt.length();
        int systemTokens = 50;
        int total        = inputTokens + outputTokens + systemTokens;
        return total <= contextWindow;
    }

    public abstract String display();
}
