public class GuildMain {
    public static void main(String[] args) {
        // 1. Upcasting & Polymorphism menggunakan Array
        Agent[] guildMembers = {
            new Hacker("ZeroOne", 100),
            new Cyborg("Unit-77", 150)
        };

        System.out.println("--- MEMULAI MISI ---");

        // 2. Loop dan Instanceof (Downcasting)
        for (Agent member : guildMembers) {
            member.ultimateSkill();

            if (member instanceof Hackable) {
                // Downcasting ke Interface
                Hackable h = (Hackable) member;
                h.bypassFirewall();
            }
            System.out.println("--------------------");
        }

        // 3. Uji Coba Setter HP & Custom Exception
        System.out.println("\n--- STATUS DARURAT ---");
        try {
            System.out.println("Menyerang " + guildMembers[1].name + "...");
            guildMembers[1].setHp(-10); // Ini akan memicu exception
        } catch (DeadAgentException e) {
            // Menangkap pesan dari custom exception
            System.err.println("ALARM: " + e.getMessage());
        } finally {
            System.out.println("Sistem Guild ditutup.");
        }
    }
}