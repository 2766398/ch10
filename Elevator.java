public class Elevator{

	private int topFloor, currentFloor;
	
	public Elevator(int topFloor){
		if(topFloor>=1){
			this.topFloor = topFloor;
			currenFloor = 1;
		}
	}
	
	public int getCurrentFloor(){
		return currentFloor;
	}
	
	public int getFloorsTravelled(){
	
	public boolean goTo(int Floor){
		return(topFloor<=Floor);
		if(topFloor<=Floor&&currentFloor!=Floor){
			currentFloor = Floor;
	}
	
	public ge
