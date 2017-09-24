package vendingmachine;

import java.util.List;

public interface MoneyInterface {

	List<Integer> howManyMoney();
	
	void addOneCent(int num);
	
	void addTwoCent(int num);
	
	void addFiveCent(int num);
	
	void addTenCent(int num);
	
	void addTwentyCent(int num);
	
	void addFiftyCent(int num);
	
	void addOne(int num);
	
	void addTwo(int num);
	
	void addFive(int num);
	
	void addTen(int num);
	
	void addTwenty(int num);
	
	void addFifty(int num);
	
	void addOneHundred(int num);
	
	void addTwoHundred(int num);
	
	void addFiveHundred(int num);
}
