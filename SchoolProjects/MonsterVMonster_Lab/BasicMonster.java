// Implement a BasicMonster class
// BasicMonster must implement the Monster interface
public class BasicMonster implements Monster {
	private String name;
	private int health;
	private Weapon weapon;
	
	public BasicMonster(String name, int health, Weapon weapon) {
		this.name = name;
		this.health = health;
		this.weapon = weapon;
	}

	@Override
	public String getName() {
		// TODO Auto-generated method stub
		return this.name;
	}

	@Override
	public int getHealth() {
		// TODO Auto-generated method stub
		return this.health;
	}

	@Override
	public String attack(Monster other) {
		// TODO Auto-generated method stub
		int damage = (int) Math.random() * weapon.getMaxDamage();
		other.takeDamage(damage);
		String result = String.format("%s attacks %s with %s doing %d\n", this.name, other.getName(), weapon.getName(), damage);
		return result;
	}

	@Override
	public void takeDamage(int damage) {
		// TODO Auto-generated method stub
		this.health -= damage;
	}
	
}