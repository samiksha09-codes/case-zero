package miniproject;

public class Evidence {
    String itemName;
    String relevance;
    String description;

    public Evidence(String itemName, String relevance, String description) {
        this.itemName = itemName;
        this.relevance = relevance;
        this.description = description;
    }

    public void displayClue() {
        System.out.println("🔍 [" + relevance + "] " + itemName + ": " + description);
    }
}