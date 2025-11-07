package h3;

public class H3_main {

	public static void main(String[] args) {
		int max=10, fix=7, wartend=5 , freiePlaetze=max -fix, neueFixplaetze=Math.min(wartend, freiePlaetze);		
		boolean istVoll;
		if(fix<max && wartend>0) {
			fix+=neueFixplaetze;
			wartend-=neueFixplaetze;
		}
		istVoll=(fix==max);
		
		System.out.println("nachher:");
		System.out.println("Fix:"+fix);
		System.out.println("Wartend:"+wartend);
		System.out.println("istVoll:"+istVoll);
		

	}

}
