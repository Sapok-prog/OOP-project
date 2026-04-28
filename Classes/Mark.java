public class Mark {
    private double att1;
    private double att2;
    private double finalExam;
    private double total;

    public Mark(double att1, double att2, double finalExam) {
        this.att1 = att1;
        this.att2 = att2;
        this.finalExam = finalExam;
        calculateTotal();
    }

    public double calculateTotal() {
        this.total = att1 * 0.2 + att2 * 0.3 + finalExam * 0.5;
        return total;
    }

    public String getLetterGrade() {
        if (total >= 90) {
            return "A";
        }
        if (total >= 80) {
            return "B";
        }
        if (total >= 70) {
            return "C";
        }
        if (total >= 60) {
            return "D";
        }
        return "F";
    }

    public double getAtt1() {
        return att1;
    }

    public void setAtt1(double att1) {
        this.att1 = att1;
        calculateTotal();
    }

    public double getAtt2() {
        return att2;
    }

    public void setAtt2(double att2) {
        this.att2 = att2;
        calculateTotal();
    }

    public double getFinalExam() {
        return finalExam;
    }

    public void setFinalExam(double finalExam) {
        this.finalExam = finalExam;
        calculateTotal();
    }

    public double getTotal() {
        return total;
    }

    @Override
    public String toString() {
        return "Mark{" +
                "att1=" + att1 +
                ", att2=" + att2 +
                ", finalExam=" + finalExam +
                ", total=" + total +
                ", grade='" + getLetterGrade() + '\'' +
                '}';
    }
}
