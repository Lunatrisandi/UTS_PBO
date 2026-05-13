// Entry Point: Arena Guild
public class GuildMain {
    public static void main(String[] args) {
        try {
            // Upcasting: Array bertipe Agent[]
            Agent[] guild = new Agent[2];
            guild[0] = new Hacker("ZeroByte", 100);
            guild[1] = new Cyborg("SteelFist", 200);

            // Polymorphism: eksekusi ultimateSkill()
            for (Agent agent : guild) {
                agent.ultimateSkill();

                // instanceof untuk filter downcasting
                if (agent instanceof Hackable) {
                    Hackable h = (Hackable) agent; // Komentar kritis: Downcasting
                    h.bypassFirewall();
                }
            }

            // Uji Setter HP: serang sampai minus
            guild[1].setHp(-50); // Komentar kritis: akan throw DeadAgentException

        } catch (DeadAgentException e) {
            // Komentar kritis: tangkap exception agar terminal tidak crash
            System.out.println("ERROR: " + e.getMessage());
        }
    }
}