public class Main {
    public static void main(String[] args) {
        SandwichDirector director = new SandwichDirector();
        SandwichBuilder builder = new SimpleSandwichBuilder();

        Sandwich sandwich = director.contruct(builder);
        System.out.println(sandwich);

        /*
        Sandwich classic = director.constructClassic();
        System.out.println(classic);

        Sandwich kazakhSandwich = director.constructKazakhSandwich();
        System.out.println(kazakhSandwich);

        Sandwich frenchSandwich = director.constructFrenchSandwich();
        System.out.println(frenchSandwich);
         */
    }
}