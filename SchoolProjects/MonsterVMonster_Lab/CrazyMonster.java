// Implement a CrazyMonster class
// CrazyMonster must implement the Monster interface
public class CrazyMonster implements Monster {
	private int health;
	private int attackStrength;
	private int damageCount;
	
	public CrazyMonster(int health) {
		this.health = health;
	}

	@Override
	public String getName() {
		// TODO Auto-generated method stub
		int nameLength = 5;
		String name = "";
		String[] choices = new String[9];
		for (int i = 0; i < nameLength; i++) {
			int chance = (int) (Math.random() * 8 + 1);
			name += choices[chance];
		}
		return name;
	}

	@Override
	public int getHealth() {
		// TODO Auto-generated method stub
		return this.health;
	}

	@Override
	public String attack(Monster other) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void takeDamage(int damage) {
		// TODO Auto-generated method stub
		this.damageCount += damage;
		if (this.damageCount % 2 == 0) this.attackStrength += damage;
		this.health -= damage;
	}
	
}
