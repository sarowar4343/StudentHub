public class Assignment {
    private final String title;
    private final double pointEarned;
    private double pointsPossible;

    public Assignment(String title, double pointEarned, double pointsPossible) {
        if (title == null || title.isBlank()){
            throw new IllegalArgumentException("title is required");
        }
        if (pointEarned < 0 || pointEarned > pointsPossible){
            throw new IllegalArgumentException("pointEarned must be between 0 and " + this.pointsPossible);
        }
        if(pointsPossible <= 0){
            throw new IllegalArgumentException("pointsPossible must be greater than 0");
        }
        this.title = title;
        this.pointEarned = pointEarned;
        this.pointsPossible = pointsPossible;
    }

    public String getTitle() {
        return this.title;
    }

    public double getPointEarned() {
        return this.pointEarned;
    }

    public double getPointsPossible() {
        return this.pointsPossible;
    }

    public double getPercent(){
        return this.pointEarned / this.pointsPossible * 100;
    }

    public String getLabel(){
        return String.format("$s: %.1f/%.1f (%.1f%%)",
                this.pointEarned, this.pointsPossible, getPercent());
    }
}
