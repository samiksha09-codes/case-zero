package miniproject;

public class Suspect {
    String name;
    String role;
    String motive;
    String dialogue;

    public Suspect(String name, String role, String motive, String dialogue) {
        this.name = name;
        this.role = role;
        this.motive = motive;
        this.dialogue = dialogue;
    }

    public void interrogate() {
        System.out.println("\n--------------------------------------------------");
        System.out.println("INTERROGATING: " + name + " [" + role + "]");
        System.out.println("MOTIVE: " + motive);
        System.out.println("STATEMENT: " + dialogue);
        System.out.println("--------------------------------------------------");
    }
}