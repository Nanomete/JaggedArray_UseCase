public class ProductOfParts {
    public static void main(String[] args) {
        String[] parts = {"food", "Toy", "Electronics"};
        String [][] product = new String[3][];
        product[0] = new String[]{"Pizza", "Burger", "Hotdog"};
        product[1] = new String[]{"Lego", "Doll", "Puzzle"};
        product[2] = new String[]{"TV", "Laptop", "Phone"};

        String str = ""; // Initialize an empty string to build the output
        for (int i = 0; i < parts.length; i++) {
            str += parts[i] + ": ";
            for (int j = 0; j < product.length; j++) {
                if (j > 0) { str += ", "; }// Add a comma before all but the first item
                str += product[i][j];
            }
            str += "\n"; 
        }
        System.out.println(str); 
        /*
         * Expected Output:
         * food: Pizza, Burger, Hotdog
         * Toy: Lego, Doll, Puzzle
         * Electronics: TV, Laptop, Phone
         */
    }
}