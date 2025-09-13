public class Sandwich
{
    private int cookingHours;
    private boolean isTasty;
    private String breadType;
    private String cucumberType;
    private String meatType;
    private String sauceType;
    private String saladType;

    public Sandwich(int cookingHours, boolean isTasty,
                    String breadType, String cucumberType,
                    String meatType, String saladType,
                    String sauceType) {
        this.cookingHours = cookingHours;
        this.isTasty = isTasty;
        this.breadType = breadType;
        this.cucumberType = cucumberType;
        this.meatType = meatType;
        this.saladType = saladType;
        this.sauceType = sauceType;
    }

    @Override
    public String toString() {
        return "Sandwich{" +
                "cookingHours=" + cookingHours +
                ", isTasty=" + isTasty +
                ", breadType='" + breadType + '\'' +
                ", cucumberType='" + cucumberType + '\'' +
                ", meatType='" + meatType + '\'' +
                ", sauceType='" + sauceType + '\'' +
                ", saladType='" + saladType + '\'' +
                '}';
    }

    public static class Builder{
        private int cookingHours;
        private boolean isTasty;
        private String breadType;
        private String cucumberType;
        private String meatType;
        private String sauceType;
        private String saladType;

        public Builder setCookingHours(int cookingHours) {
            this.cookingHours = cookingHours;
            return this;
        }

        public Builder setIsTasty(boolean isTasty) {
            this.isTasty = isTasty;
            return this;
        }

        public Builder setBreadType(String breadType) {
            this.breadType = breadType;
            return this;
        }

        public Builder setCucumberType(String cucumberType) {
            this.cucumberType = cucumberType;
            return this;
        }

        public Builder setMeatType(String meatType) {
            this.meatType = meatType;
            return this;
        }

        public Builder setSauceType(String sauceType) {
            this.sauceType = sauceType;
            return this;
        }

        public Builder setSaladType(String saladType) {
            this.saladType = saladType;
            return this;
        }

        public Sandwich build() {
            return new Sandwich(cookingHours,isTasty, breadType, cucumberType, meatType, sauceType, saladType);
        }
    }
}
