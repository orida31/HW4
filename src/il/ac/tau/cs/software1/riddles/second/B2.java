package il.ac.tau.cs.software1.riddles.second;

public class B2 extends A2 {
    private int multiply;
	public A2 getA(int a){
        this.multiply = a;
        return this;
    }

    @Override
    public String foo(String str){
        int len = str.length()/(multiply + 1);

        return str.substring(0,len);
    }
}
