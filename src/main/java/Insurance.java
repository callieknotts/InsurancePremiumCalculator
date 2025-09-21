
public abstract class Insurance {

    private String startDate;
    private String term;

    public Insurance(){
        startDate = "";
        term = "";
    }

    public void setStartDate(String sDate) {
        startDate = sDate;
    }

    public void setTerm(String term) {
        this.term = term;
    }

    public String getStartDate() {
        return startDate;
    }

    public String getTerm() {
        return term;
    }

    public abstract void generatePolicyNumber(String name);

    public void printPolicyData() {
        System.out.printf("\tStart date: %s \t term: %s\n", startDate, term);
    }

}
