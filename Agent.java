// Abstract Class: induk semua agen
public abstract class Agent {
    protected String name; // Abstraction: bisa diakses subclass
    private int hp;        // Encapsulation: private agar aman

    // Constructor
    public Agent(String name, int hp) throws DeadAgentException {
        this.name = name;
        setHp(hp); // gunakan setter agar validasi tetap berlaku
    }

    // Getter
    public int getHp() {
        return hp;
    }

    // Setter dengan validasi
    public void setHp(int hp) throws DeadAgentException {
        if (hp <= 0) {
            // Komentar kritis: throw exception saat HP <= 0
            throw new DeadAgentException("Agent " + name + " telah mati!");
        } else {
            this.hp = hp;
        }
    }

    // Method abstrak: wajib dioverride oleh subclass
    public abstract void ultimateSkill();
}