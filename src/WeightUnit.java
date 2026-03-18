public enum WeightUnit {
    GR(1.), KG(1000.), TN(1_000_000.), LBS(453.592);


    double gramAmount;
    int count;


    private WeightUnit(double gramAmount) {
        this.gramAmount = gramAmount;
    }


    private WeightUnit(double gramAmount, int count) {
        this.gramAmount = gramAmount;
        this.count = count;
    }


    public double convert(WeightUnit other) {
        return gramAmount / other.gramAmount;
    }


    public double getGramAmount() {
        return gramAmount;
    }


    static Double convertAmount(double amount, WeightUnit from, WeightUnit to) {
        return amount * from.gramAmount / to.gramAmount;
    }
}
