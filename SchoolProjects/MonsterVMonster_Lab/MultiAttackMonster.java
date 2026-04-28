// Implement a MultiAttackMonster class
// MultiAttackMonster must implement the Monster interface
public class MultiAttackMonster implements Monster {
	private String name; 
	private int health;
	private Weapon weapon;
	private int numberOfAttacks;
	
	public MultiAttackMonster(String name, int health, Weapon weapon, int attacks) {
		this.name = name;
		this.health = health;
		this.weapon = weapon;
		this.numberOfAttacks = attacks;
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
		String result = "";
		for (int i = 0; i < this.numberOfAttacks; i++) {
			int damage = (int) Math.random() * weapon.getMaxDamage();
			other.takeDamage(damage);
			result += String.format("%s attacks %s with %s doing %d\n", this.name, other.getName(), weapon.getName(), damage);
		}
		return result;
	}

	@Override
	public void takeDamage(int damage) {
		// TODO Auto-generated method stub
		this.health -= damage;
		
	}
	
}