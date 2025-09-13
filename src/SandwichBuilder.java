public interface SandwichBuilder {
    void setCookingHours(int cookingHours);
    void setIsTasty(boolean isTasty);
    void setBreadType(String breadType);
    void setCucumberType(String cucumberType);
    void setMeatType(String meatType);
    void setSauceType(String sauceType);
    void setSaladType(String saladType);
    Sandwich build();
}
