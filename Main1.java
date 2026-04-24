import java.util.Scanner;
class ShoppingCart
 {
    String cartOwnerName;
    class Item
	{
        String itemName;
        int quantity;
        double[] priceHistory;
        double latestPrice;
        double totalBill;
        void addItem(Scanner sc)
		{
            System.out.print("Enter Cart Owner Name: ");
            cartOwnerName = sc.nextLine();
            System.out.print("Enter Item Name: ");
            itemName = sc.nextLine();
            System.out.print("Enter Quantity: ");
            quantity = sc.nextInt();
            System.out.print("Enter Number of Price Updates: ");
            int n = sc.nextInt();
            priceHistory = new double[n];
        }
        void addPriceHistory(Scanner sc)
		{
            if (priceHistory == null)
				{
                System.out.println("Please add item first!");
                return;
            }
            System.out.println("Enter Prices:");
            for (int i=0; i<priceHistory.length;i++)
				{
                priceHistory[i] = sc.nextDouble();
            }
        }
        void calculateBill()
		{
            if (priceHistory == null || priceHistory.length == 0) 
			{
                System.out.println("No price data available!");
                return;
            }
            latestPrice = priceHistory[priceHistory.length - 1];
            totalBill = latestPrice * quantity;
        }
        void display()
		{
            System.out.println("\nCart Owner: " + cartOwnerName);
            System.out.println("Item Name: " + itemName);
            System.out.println("Quantity: " + quantity);
            System.out.print("Price History: ");
            for (double p : priceHistory)
				{
                System.out.print(p + " ");
            }
            System.out.println("\nLatest Price: " + latestPrice);
            System.out.println("Total Bill: " + totalBill);
        }
    }
}
class Main1
{
    public static void main(String[] args)
	{
        Scanner sc = new Scanner(System.in);
        ShoppingCart cart = new ShoppingCart();
        ShoppingCart.Item item = cart.new Item();
        int choice;
        do 
		{
            System.out.println(" MENU ");
            System.out.println("1. Add Item");
            System.out.println("2. Add Price History");
            System.out.println("3. Calculate Total Bill");
            System.out.println("4. Display Cart Details");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice)
			{
                case 1:
                    item.addItem(sc);
                    break;
                case 2:
                    item.addPriceHistory(sc);
                    break;
                case 3:
                    item.calculateBill();
                    break;
                case 4:
                    item.display();
                    break;
                case 5:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while(choice != 5);
    }
}