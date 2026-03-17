import java.util.ArrayList;

public class SWSystem {
    private String name;
    private String category;
    private String version;
    private ArrayList<QualityDimension> dimensions;

    public SWSystem(String name, String category, String version) {
        this.name = name;
        this.category = category;
        this.version = version;
        this.dimensions = new ArrayList<>();
    }

    public void addDimension(QualityDimension qd) {
        dimensions.add(qd);
    }

    public String getName() {

        return name;
    }

    public ArrayList<QualityDimension> getDimensions() {
        return dimensions;
    }

    public QualityDimension findDimensionByIsoCode(String isoCode) {
        if (isoCode == null) return null;
        for (QualityDimension qd : dimensions) {
            if (isoCode.equalsIgnoreCase(qd.getIsoCode())) {
                return qd;
            }
        }
        return null;
    }


    public double calculateOverallScore() {
        double totalWeightedScore = 0;
        double totalWeights = 0;
        for (QualityDimension qd : dimensions) {
            totalWeightedScore += qd.calculateDimensionScore() * qd.getWeight();
            totalWeights += qd.getWeight();
        }
        return totalWeights == 0 ? 0 : totalWeightedScore / totalWeights;
    }


    public QualityDimension findWeakestDimension() {
        if (dimensions.isEmpty()) return null;
        QualityDimension weakest = dimensions.get(0);
        for (QualityDimension qd : dimensions) {
            if (qd.calculateDimensionScore() < weakest.calculateDimensionScore()) {
                weakest = qd;
            }
        }
        return weakest;
    }


    public void printReport() {
        System.out.println("===");
        System.out.println("SOFTWARE QUALITY EVALUATION REPORT (ISO/IEC 25010)");
        System.out.printf("System: %s v%s (%s)\n", name, version, category);

        for (QualityDimension qd : dimensions) {
            System.out.printf("--- %s [%s] (Weight: %.0f) ---\n", qd.getName(), qd.getIsoCode(), qd.getWeight());
            for (Criterion c : qd.getCriteria()) {
                System.out.println(c.toString());
            }
            System.out.printf(">> Dimension Score: %.1f/5 [%s]\n\n", qd.calculateDimensionScore(), qd.getQualityLabel());
        }

        double overall = calculateOverallScore();
        System.out.printf("OVERALL QUALITY SCORE: %.1f/5 [%s]\n", overall, getLabelForScore(overall));

        QualityDimension weakest = findWeakestDimension();
        if (weakest != null) {
            double gap = 5.0 - weakest.calculateDimensionScore();
            System.out.println("GAP ANALYSIS (ISO/IEC 25010)");
            System.out.printf("Weakest Characteristic: %s [%s]\n", weakest.getName(), weakest.getIsoCode());
            System.out.printf("Score: %.1f/5  Gap: %.1f\n", weakest.calculateDimensionScore(), gap);
            System.out.println(">> This characteristic requires the most improvement.");
        }
    }


    private String getLabelForScore(double score) {
        if (score >= 4.5) return "Excellent Quality";
        if (score >= 3.5) return "Good Quality";
        if (score >= 2.5) return "Needs Improvement";
        return "Poor Quality";
    }
}