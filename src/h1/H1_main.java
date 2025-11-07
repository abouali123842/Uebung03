package h1;

public class H1_main {

	public static void main(String[] args) {
		double guthaben=-100.0 , monEingang=200.0;
		int rating=-2 ;
		boolean warnhinweis;
		boolean negativ ;
		if (guthaben < 0) {
			negativ = true;
		}else {
			negativ=false;
		}
			if(guthaben>0) {
				rating+=3;
		}else if(guthaben==0){
			rating+=2;
		}else if(guthaben<0 &&Math.abs(monEingang)>= Math.abs(guthaben)){
			rating+=1;
		}
		if(guthaben<0 && Math.abs(monEingang)<= Math.abs(guthaben)&& rating<0){
			warnhinweis=true;
		}else {
				warnhinweis=false;
			}
		System.out.println("Guthaben: "+guthaben);
		System.out.println("monEingang: "+monEingang);
		System.out.println("Negativ: "+negativ);
		System.out.println("Warnhinweis: "+warnhinweis);
		System.out.println("Rating: "+rating);
		}}
		
		
	
		
	
		

		

	

