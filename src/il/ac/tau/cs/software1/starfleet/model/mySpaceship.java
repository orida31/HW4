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
   
}

