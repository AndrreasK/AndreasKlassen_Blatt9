package h2;

import java.util.ArrayList;

public class Bus {
	
	public ArrayList<Passenger> passengers;
	
	public Bus() {
		passengers = new ArrayList<>();
	}
	
	public void enterBus(Passenger p) {
		passengers.add(p);
	}
	
	private void exitBus() {
		int i = 0;
		while (i < passengers.size()) {
			Passenger p = passengers.get(i);
			if (p.visited == p.planned) {
				passengers.remove(i);
			} else {
				i++;
			}
		}
	}
	
	public void nextStop(Passenger[] boarding) {
		for (Passenger p : passengers) {
			p.visited++;
		}
		
		exitBus();
		if (boarding != null) {
			for (Passenger p : boarding) {
				passengers.add(p);
			}
		}
	}
	
	public void nextStop() {
		for (Passenger p : passengers) {
			p.visited++;
		}
		exitBus();
	}
	
	public ArrayList<Passenger> findPassengersWithoutTickets() {
		ArrayList<Passenger> removed = new ArrayList<>();
		
		int i = 0;
		while (i < passengers.size()) {
			Passenger p = passengers.get(i);
			if (!p.ticket) {
				removed.add(p);
				passengers.remove(i);
			} else {
				i++;
			}
		}
		return removed;
	}
	public void transferPassengers(Bus otherBus, String[] passengerName) {
		for (String name : passengerName) {
			int i = 0;
			while (i < passengers.size()) {
				Passenger p = passengers.get(i);
				if (p.name.equals(name)) {
					passengers.remove(i);
					otherBus.enterBus(p);
					break;
				} else {
					i++;
				
			
				}
			}
		}
	}

}
