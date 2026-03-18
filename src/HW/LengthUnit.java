package HW;

public enum LengthUnit {
    MM(1),CM(10),M(1000);
    private double mmAmount;

    LengthUnit(double mmAmount) {
        this.mmAmount = mmAmount;
    }
    public static double convert(double value, LengthUnit from, LengthUnit to){
        return  value* from.mmAmount/to.mmAmount;
    }
    public double between(Length l1, Length l2) {
        double v1 = convert(l1.getValue(), l1.getUnit(), this);
        double v2 = convert(l2.getValue(), l2.getUnit(), this);
        return v2 - v1;
    }
}
