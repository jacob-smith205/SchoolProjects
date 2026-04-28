import java.util.ArrayList;

public class MonsterFight {
	public static void main(String[] args) {
		
		ArrayList<Monster> monsters = new ArrayList<>();
		Weapon basic = new Weapon("basic", 100);
		Weapon multi = new Weapon("mulit", 30);
		BasicMonster basicB = new BasicMonster("BasicB", 100, basic);
		CrazyMonster crayCray = new CrazyMonster(100);
		MultiAttackMonster fastBoy = new MultiAttackMonster("fastBoy", 100, multi, 5);
		monsters.add(basicB);
		monsters.add(crayCray);
		monsters.add(fastBoy);
		
		while (monsters.size() > 1) {
			for (int i = 0; i < monsters.size(); i++) {
				int attackedMonster = i;
				// this while loop is causing an error. need to get it fixed. 
				while (attackedMonster == i) {
					attackedMonster = (int) Math.round(Math.random() * (monsters.size() - 1));
				}
				monsters.get(i).attack(monsters.get(attackedMonster));
				if (monsters.get(attackedMonster).getHealth() <= 0) {
					monsters.remove(attackedMonster);
				}
			}
		}
		System.out.println(monsters.get(0).getName() + " is the winner!");
		
	}
}
