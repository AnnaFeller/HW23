package HW;

public class Length {
    private double value;
    private LengthUnit unit;

    public Length(double value, LengthUnit unit) {
        this.value = value;
        this.unit = unit;
    }

    public double getValue() {
        return value;
    }

    public void setValue(double value) {
        this.value = value;
    }

    public LengthUnit getUnit() {
        return unit;
    }

    public void setUnit(LengthUnit unit) {
        this.unit = unit;
    }

    @Override
    public String toString() {
        return (int)value + unit.name();
    }

    public Length plus(Length other){
        double len = LengthUnit.convert(other.value,other.unit,this.unit);
        return new Length(this.value+len,this.unit);
    }
    public Length minus(Length other){
        double len = LengthUnit.convert(other.value,other.unit,this.unit);
        return new Length(this.value - len,this.unit);
    }

    public Length convert(LengthUnit targetUnit) {
        double newValue = LengthUnit.convert(this.value, this.unit, targetUnit);
        return new Length(newValue, targetUnit);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;}
        if (!(obj instanceof Length)) {
            return false;}
        Length other = (Length) obj;
        double thisValue = LengthUnit.convert(this.value, this.unit, LengthUnit.MM);
        double otherValue = LengthUnit.convert(other.value, other.unit, LengthUnit.MM);
        return Math.abs(thisValue - otherValue) < 0.00001;
    }
}
