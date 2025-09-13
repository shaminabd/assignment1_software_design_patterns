public class SimpleSandwichBuilder implements SandwichBuilder {
    private Sandwich.Builder builder = new Sandwich.Builder();

    @Override
    public void setCookingHours(int cookingHours) {
        builder.setCookingHours(cookingHours);
    }

    @Override
    public void setIsTasty(boolean isTasty) {
        builder.setIsTasty(isTasty);
    }

    @Override
    public void setBreadType(String breadType) {
        builder.setBreadType(breadType);
    }

    @Override
    public void setCucumberType(String cucumberType) {
        builder.setCucumberType(cucumberType);
    }

    @Override
    public void setMeatType(String meatType) {
        builder.setMeatType(meatType);
    }

    @Override
    public void setSauceType(String sauceType) {
        builder.setSauceType(sauceType);
    }

    @Override
    public void setSaladType(String saladType) {
        builder.setSaladType(saladType);
    }

    @Override
    public Sandwich build() {
        return builder.build();
    }
}
