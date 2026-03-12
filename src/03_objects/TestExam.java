public class TestExam {
    private int mark;

    public TestExam() {
        mark = 0;
    }

    public TestExam(int m) {
        mark = m;
    }

    public int getMark() {
        return mark;
    }

    public void setMark(int m) {
        mark = m;
    }

    public void setRandomMark() {
        mark = (int) (java.lang.Math.random() * 60) + 1;
    }

    public String getQualification() {
        switch (mark < 10 ? 0 : mark >= 50 ? 5 : mark / 10) {
            case 0:
                return "very poor";
            case 1:
                return "poor";
            case 2:
                return "insufficient";
            case 3:
                return "sufficient";
            case 4:
                return "good";
            default:
                return "very good";
        }
    }
}
