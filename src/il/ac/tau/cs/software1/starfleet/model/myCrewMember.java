package il.ac.tau.cs.software1.starfleet.model;
abstract class myCrewMember{
    protected String name;
    protected int age;
    protected int yearsInService;
    public myCrewMember(String name , int age, int yearsInService){
        this.name = name;
        this.age = age;
        this.yearsInService = yearsInService;
    }

	public String getName() {
		return this.name;
	}

	public int getAge() {
		return this.age;
	}

	public int getYearsInService() {
		return this.yearsInService;
	}
    @Override
    public boolean equals(Object obj){
        if(!(obj instanceof myCrewMember) || obj == null){
            return false;
        }
        myCrewMember other = (myCrewMember) obj;
        return java.util.Objects.equals(this.name, other.getName());
    }

    @Override
    public int hashCode(){
        return java.util.Objects.hash(this.name);
    }

}