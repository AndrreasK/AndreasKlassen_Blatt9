package h2;

public class H2_main {
	
	public static void main(String[] args) {
		Bus busA = new Bus();
		Bus busB = new Bus();
		
		busA.enterBus(new Passenger("Anna", 2, true));
		busA.enterBus(new Passenger("Ben", 3, true));
		busA.enterBus(new Passenger("Clara", 1, false));
		
		busA.nextStop();
		
		String[] umsteiger = {"Anna", "Clara"};
		busA.transferPassengers(busB,  umsteiger);;
	}

}
