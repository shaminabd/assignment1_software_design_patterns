public class SandwichDirector {
    public Sandwich contruct(SandwichBuilder builder){
        return builder.build();
    }

    /*
    public Sandwich constructClassic() {
        return new Sandwich.Builder()
                .setCookingHours(2)
                .setIsTasty(true)
                .setBreadType("Bun")
                .setCucumberType("Pickles")
                .setMeatType("Beef Farsh")
                .setSauceType("Ketchup")
                .setSaladType("Iceberg")
                .build();
    }

    public Sandwich constructKazakhSandwich() {
        return new Sandwich.Builder()
                .setCookingHours(1)
                .setIsTasty(true)
                .setBreadType("Lepeshka")
                .setCucumberType("Fresh Cucumber")
                .setMeatType("Kazy")
                .setSauceType("Adjiga")
                .setSaladType("Kapusta")
                .build();
    }

    public Sandwich constructFrenchSandwich() {
        return new Sandwich.Builder()
                .setCookingHours(3)
                .setIsTasty(true)
                .setBreadType("Ciabatta")
                .setCucumberType("Spicy Pickles")
                .setMeatType("Beef Farsh")
                .setSauceType("Hot Sauce")
                .setSaladType("Iceberg + Onion")
                .build();
    }
    */
}
