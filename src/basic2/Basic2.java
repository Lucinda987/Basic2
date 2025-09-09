package basic2;

public class Basic2 {

	int i = 0;
	int j = 0;

	void fun1() {
		int i = 0;
		i = 25;
		j = 35;

		System.out.println("inside fun1");
		System.out.println(i);
		System.out.println(j);
		System.out.println("end of fun1");

	}

	public static void main(String[] args) {

		Basic2 b2 = new Basic2();

		b2.fun1();

		// now i and j refer to class variable, i was redeclared in fun()
		// any change in i is confined only to function()
		// j was affected as it is accessed through the object
		System.out.println(b2.i);
		System.out.println(b2.j);

	}

}
