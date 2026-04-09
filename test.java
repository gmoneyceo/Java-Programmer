public class test {
    public static void main(String[] args) {
        System.out.println("===== HW09: Hash Table Implementation =====\n");
        
        // Create hash table with initial size 5
        // Next prime >= 5 is 5
        hashtable ht = new hashtable(5);
        System.out.println("Hash table created with size: " + ht.getSize());
        
        // Insert accounts
        System.out.println("\n--- Inserting Accounts ---");
        ht.insert(new account(101, "Alice", 5000.0));
        System.out.println("Inserted: 101, Alice, 5000.0");
        
        ht.insert(new account(102, "Bob", 3000.0));
        System.out.println("Inserted: 102, Bob, 3000.0");
        
        ht.insert(new account(103, "Charlie", 7000.0));
        System.out.println("Inserted: 103, Charlie, 7000.0");
        
        ht.insert(new account(104, "David", 2000.0));
        System.out.println("Inserted: 104, David, 2000.0");
        
        ht.insert(new account(105, "Eve", 4500.0));
        System.out.println("Inserted: 105, Eve, 4500.0");
        
        // Display hash table
        ht.display();
        
        // Test search - Found case
        System.out.println("\n--- Search Test 1: Existing Account ---");
        account result = ht.search(102, "Bob");
        if (result != null) {
            System.out.println("✓ Found: Account #" + result.account_number + 
                            ", Name: " + result.name + 
                            ", Balance: $" + String.format("%.2f", result.balance));
        } else {
            System.out.println("✗ Account not found.");
        }
        
        // Test search - Not found case
        System.out.println("\n--- Search Test 2: Non-Existing Account ---");
        account result2 = ht.search(999, "John");
        if (result2 != null) {
            System.out.println("✓ Found: Account #" + result2.account_number + 
                            ", Name: " + result2.name + 
                            ", Balance: $" + String.format("%.2f", result2.balance));
        } else {
            System.out.println("✗ Account not found.");
        }
        
        // Test search - Case sensitivity
        System.out.println("\n--- Search Test 3: Case Insensitivity ---");
        account result3 = ht.search(103, "charlie");
        if (result3 != null) {
            System.out.println("✓ Found: Account #" + result3.account_number + 
                            ", Name: " + result3.name + 
                            ", Balance: $" + String.format("%.2f", result3.balance));
        } else {
            System.out.println("✗ Account not found.");
        }
        
        System.out.println("\n===== End of Test =====");
    }
}