package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

public abstract class myBattleShip extends mySpaceship {

    protected List<Weapon> weapons;

    public myBattleShip(String name, int commissionYear, float maximalSpeed,
    Set<? extends CrewMember> crew, List<Weapon> weapons){
        super(name, commissionYear, maximalSpeed, crew);
        this.weapons = List.copyOf(weapons);
    }

    public int getFirePower(){
        int sum = INITIAL_FIRE_POWER;
        for (Weapon w : getWeapon()) {
            sum += w.getFirePower();
        }
    return sum;
    }

    public List<Weapon> getWeapon(){
        return List.copyOf(this.weapons);
    }

    public int getWeaponsCost(){
    int sum = 0;
    for (Weapon w : getWeapon()) {
        sum += w.getAnnualMaintenanceCost();
    }
    return sum;
    }

    
    @Override
	public String toString(){
		String re = super.toString() + "\n"
		+"\tWeaponArray=[";
        for(int i = 0; i < weapons.size(); i++){
            re += weapons.get(i).toString();
            if (i != weapons.size() - 1){
                re += ", ";
            }
        }

        return re + "]";
	}
}
    
