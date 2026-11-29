
public class PlayerMovement {
	
	private GameMap map;
	
	public PlayerMovement(GameMap map) {
		this.map = map;
	}
	
	public boolean move(String direction) {
		direction = direction.toLowerCase();
		
		if (map.validatemove(direction)) {
			System.out.println("You moved " + direction + ".");
			// (description is printed by Game so the dark/spotlight rule can be applied)
			
			return true;
		}
		
		System.out.println("You can't go that way.");
		return false;
	}

}
