package il.ac.tau.cs.software1.starfleet.model;

import java.util.Comparator;

public class myCompertorForShip  implements Comparator<Spaceship>{
    public int compare(Spaceship a, Spaceship b){
        if (a.getFirePower() != b.getFirePower()){
            return Integer.compare(b.getFirePower(), a.getFirePower());
        }
        else if(a.getCommissionYear() != b.getCommissionYear()){
            return Integer.compare(b.getCommissionYear(), a.getCommissionYear());
        }
        else{
            return a.getName().compareTo(b.getName());
        }
    }
}
