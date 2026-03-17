import java.util.ArrayList;

public class QualityDimension {
    private String name;
    private String isoCode;
    private double weight;
    private ArrayList<Criterion> criteria;

    public QualityDimension(String name, String isoCode, double weight) {
        this.name = name;
        this.isoCode = isoCode;
        this.weight = weight;
        this.criteria = new ArrayList<>();
    }

    public void addCriterion(Criterion c) {
        criteria.add(c);
    }

    public double calculateDimensionScore() {
        if (criteria.isEmpty())
            return 0;

        double totalWeightedScore = 0;
        double totalWeights = 0;
        for (Criterion c : criteria) {
            if (!c.isMeasured()) {
                continue;
            }
            totalWeightedScore += c.calculateScore() * c.getWeight();
            totalWeights += c.getWeight();
        }
        return totalWeights == 0 ? 0 : totalWeightedScore / totalWeights;
    }

    public String getQualityLabel() {
        double score = calculateDimensionScore();
        if (score >= 4.5)
            return "Excellent Quality";
        if (score >= 3.5)
            return "Good Quality";
        if (score >= 2.5)
            return "Needs Improvement";

        return "Poor Quality";
    }

    public String getName() {

        return name;
    }
    public String getIsoCode() {

        return isoCode;
    }
    public double getWeight() {

        return weight;
    }
    public ArrayList<Criterion> getCriteria() {
        return criteria;
    }

    public Criterion findCriterionByName(String criterionName) {
        if (criterionName == null) return null;
        for (Criterion c : criteria) {
            if (criterionName.equalsIgnoreCase(c.getName())) {
                return c;
            }
        }
        return null;
    }
}