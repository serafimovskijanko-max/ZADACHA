package ZADACHA;
public class SrednaVrednost {

public static double doubleSrednaV(double n1,double n2,double n3,double sreden){
	sreden= n1+n2+n3;
	sreden/=3;
	return sreden;
}
public static void main(String[]args) {
	System.out.println("Sredanavrednost: " + doubleSrednaV(10,5,8,0));

}
}
