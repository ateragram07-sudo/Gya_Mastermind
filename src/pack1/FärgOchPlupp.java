package pack1;

public class FärgOchPlupp {
    private final String färg; // färg på pluppen
    private final int position; // pluppens plats i sekvensen

    public FärgOchPlupp(String färg, int position) {
        this.färg = färg;
        this.position = position;
    }

    public String getFärg() {
        return färg;
    }

    public int getPosition() {
        return position;
    }

    public String toString(){
        return "Position " + (position+1) + " = " + färg;
    }
}
