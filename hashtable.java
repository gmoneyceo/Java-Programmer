public class hashtable {
    private account[] table;
    private int size;

    public hashtable(int n) {
        if (n < 2) n = 2;
        size = nextPrime(n);
        table = new account[size];
        for (int i = 0; i < size; i++) {
            table[i] = null;
        }
    }

    private int nextPrime(int n) {
        // Find the next prime number >= n
        while (!isPrime(n)) {
            n++;
        }
        return n;
    }

    private boolean isPrime(int num) {
        if (num <= 1) return false;
        if (num == 2) return true;
        if (num % 2 == 0) return false;
        
        for (int i = 3; i * i <= num; i += 2) {
            if (num % i == 0) return false;
        }
        return true;
    }

    // Hash function: account_number + sum of ASCII values of name
    // Then compress to table size using modulo
    private int hash(int account_number, String name) {
        int hashCode = account_number;
        
        // Add ASCII values of each character in name
        String trimmedName = name.trim();
        for (int i = 0; i < trimmedName.length(); i++) {
            hashCode += (int) trimmedName.charAt(i);
        }
        
        // Compression map: ensure positive index
        return Math.abs(hashCode) % size;
    }

    public void insert(account acc) {
        if (acc == null) return;
        
        int index = hash(acc.account_number, acc.name);
        
        // Insert at the front of the chain (unsorted linked list)
        acc.next = table[index];
        table[index] = acc;
    }

    public account search(int account_number, String name) {
        int index = hash(account_number, name);
        account current = table[index];
        
        String searchName = name.trim();
        
        // Traverse the chain
        while (current != null) {
            if (current.account_number == account_number && 
                current.name.trim().equals(searchName)) {
                return current;
            }
            current = current.next;
        }
        
        return null;
    }

    public void display() {
        System.out.println("\n========== HASH TABLE CONTENTS ==========");
        for (int i = 0; i < size; i++) {
            System.out.print("Index " + i + ": ");
            account current = table[i];
            
            if (current == null) {
                System.out.println("null");
            } else {
                while (current != null) {
                    System.out.print("[" + current.account_number + ", " +
                            current.name + ", $" +
                            String.format("%.2f", current.balance) + "]");
                    if (current.next != null) {
                        System.out.print(" -> ");
                    }
                    current = current.next;
                }
                System.out.println();
            }
        }
        System.out.println("=========================================");
    }

    public int getSize() {
        return size;
    }
}