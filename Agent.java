// Kelas induk yang mendefinisikan identitas dasar agen
public abstract class Agent {
    protected String name;
    private int hp; // Encapsulation

    public Agent(String name, int hp) {
        this.name = name;
        this.hp = hp;
    }

    public int getHp() {
        return this.hp;
    }

    // Validasi Setter dengan Exception
    public void setHp(int hp) throws DeadAgentException {
        if (hp <= 0) {
            this.hp = 0;
            throw new DeadAgentException("AGEN KRITIS! " + this.name + " telah gugur dalam tugas!");
        }
        this.hp = hp;
    }

    public abstract void ultimateSkill();
}