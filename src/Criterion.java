public class Criterion {
    private String name;
    private double weight;
    private String direction;
    private double minValue;
    private double maxValue;
    private double measuredValue;
    private String unit;

    public Criterion(String name, double weight, String direction, double minValue, double maxValue, String unit) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("name cannot be blank");
        if (direction == null) throw new IllegalArgumentException("direction cannot be null");
        if (unit == null) throw new IllegalArgumentException("unit cannot be null");
        if (maxValue < minValue) throw new IllegalArgumentException("maxValue must be >= minValue");
        if (weight < 0) throw new IllegalArgumentException("weight must be >= 0");
        if (!direction.equalsIgnoreCase("higher") && !direction.equalsIgnoreCase("lower")) {
            throw new IllegalArgumentException("Invalid direction: " + direction + " (expected 'higher' or 'lower')");
        }

        this.name = name;
        this.weight = weight;
        this.direction = direction;
        this.minValue = minValue;
        this.maxValue = maxValue;
        this.unit = unit;
        this.measuredValue = Double.NaN; // explicitly "unset"
    }

    public double calculateScore() {
        if (Double.isNaN(measuredValue)) {
            return 0.0;
        }
        double score;
        double range = (maxValue - minValue);
        if (range == 0) {
            return 0;
        }
        if (direction.equalsIgnoreCase("higher")) {
            score= 1 + ((measuredValue-minValue)/range) * 4;
        }
        else{
            score= 5 - ((measuredValue-minValue)/range) * 4;
        }

        if(score>5.0) {
            score = 5.0;
        }

        else if(score<1.0) {
            score = 1.0;
        }

        return Math.round(score * 2) /2.0;

    }

    public  void setMeasuredValue(double measuredValue) {
        this.measuredValue = measuredValue;
    }

    public boolean isMeasured() {
        return !Double.isNaN(measuredValue);
    }

    public double getMeasuredValue() {
        return measuredValue;
    }

    public String getName() {
        return name;}

    public double getWeight() {
        return weight;}

    public String getDirection() {
        return direction;}

    public String getUnit() {
        return unit;}

    @Override
    public String toString() {
        if (Double.isNaN(measuredValue)) {
            return String.format("%s: N/A %s -> Score: N/A (%s is better)",
                    name, unit, direction);
        }
        return String.format("%s: %.1f %s -> Score: %.1f (%s is better)",
                name, measuredValue, unit, calculateScore(), direction);
    }
}