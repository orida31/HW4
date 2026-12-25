package il.ac.tau.cs.software1.starfleet.model;

import java.util.Set;

public abstract class mySpaceship implements Spaceship{

    public static final int INITIAL_FIRE_POWER = 10;
    protected final String name;
    protected final int commissionYear;
    protected final float maximalSpeed;
    protected final Set<? extends CrewMember> crew;    
    
    public mySpaceship(String name, int commissionYear, float maximalSpeed,
         Set<? extends CrewMember> crew){
            this.name = name;
            this.commissionYear = commissionYear;
            this.maximalSpeed = maximalSpeed;
            this.crew =  Set.copyOf(crew);
         }
        
    public String getName() {
        return this.name;
    }

    public int getCommissionYear() {
        return this.commissionYear;
    }

    public float getMaximalSpeed() {
        return this.maximalSpeed;
    }

    public Set< ? extends CrewMember> getCrewMembers() {
        return Set.copyOf(crew);
    }

    public int getFirePower() {
        return INITIAL_FIRE_POWER;
    }

    @Override
    public boolean equals(Object obj){
        if(obj == null || !(obj instanceof Spaceship)){
            return false;
        }
        Spaceship other = (Spaceship) obj;
        return java.util.Objects.equals(name, other.getName());
    }

    @Override
    public int hashCode(){
        return java.util.Objects.hash(name);
    }

    @Override
    public String toString(){
       return this.getClass().getSimpleName() + "\n"
        + "\tName=" + name + "\n"
        + "\tCommissionYear=" + commissionYear + "\n"
        + "\tMaximalSpeed=" + maximalSpeed + "\n"
        + "\tFirePower=" + this.getFirePower() + "\n"
        + "\tCrewMembers=" + crew.size() + "\n"
        + "\tAnnualMaintenanceCost=" + this.getAnnualMaintenanceCost();
    }
   
}

