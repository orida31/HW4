package il.ac.tau.cs.software1.riddles.third;

public class B3 extends A3{
    public String str;
	public B3(String s){
        super(s);
        this.str = s;
    }

    public void foo(String str) throws Exception{
        throw this;
    }
    @Override
    public String getMessage(){
        return str;
    }
}