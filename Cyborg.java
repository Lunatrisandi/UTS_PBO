// Subclass Cyborg: hanya Extends Agent
public class Cyborg extends Agent {

    public Cyborg(String name, int hp) throws DeadAgentException {
        super(name, hp);
    }

    @Override
    public void ultimateSkill() {
        System.out.println(name + " -> Menembakkan Laser Plasma!");
    }
}