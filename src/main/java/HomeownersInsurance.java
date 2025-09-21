import java.util.Random;

public class HomeownersInsurance extends Insurance {
    String policyNumber;
    int sqFootage; //attribute for square footage of the home
    int yearBuilt; //attribute for the year the home was built
    boolean pool; //attribute for swimming pool

    PolicyHolder object = new PolicyHolder();

    //no-Arg method
    public HomeownersInsurance(){
        policyNumber = "";
        sqFootage = 0;
        yearBuilt = 0;
        pool = false;
    }

    //parameterized constructor
    public HomeownersInsurance(String policyNumber, int sqFootage, int yearBuilt, boolean pool){
        this.policyNumber = policyNumber;
        this.sqFootage = sqFootage;
        this.yearBuilt = yearBuilt;
        this.pool = pool;
    }

    //Mutator (setter) methods
    public void setPolicyNumber(String policyNumber){
        this.policyNumber = policyNumber;
    }
    public void setSqFootage(int sqFootage){
        this.sqFootage = sqFootage;
    }
    public void setYearBuilt(int yearBuilt){
        this.yearBuilt = yearBuilt;
    }
    public void setPool(boolean pool){
        this.pool = pool;
    }

    //Accessor (getter) methods
    public String getPolicyNumber(){
        return policyNumber;
    }
    public int getSqFootage(){
        return sqFootage;
    }
    public int getYearBuilt(){
        return yearBuilt;
    }
    public boolean getPool(){
        return pool;
    }

    //generate policy number for homeownersInsurance policy
    @Override
    public void generatePolicyNumber(String name) {
        Random rand = new Random();

        int ranNum1 = rand.nextInt(900) + 100;
        int ranNum2 = rand.nextInt(9000) + 1000;

        String name2 = String.valueOf(name);
        StringBuilder initials = new StringBuilder();

        for(int i = 0; i < name2.length(); i++){
            char currentChar = name2.charAt(i);

            if(Character.isUpperCase(currentChar)){
                initials.append(Character.toLowerCase(currentChar));
            }
        }
        String initials2 = String.valueOf(initials);
        this.policyNumber = ranNum1 + initials2 + ranNum2 + "h";
    }

    public void printPolicyData(){
        System.out.println("\n\t[Homeowners Insurance]");
        super.printPolicyData();
        System.out.println("\tPolicy Number: " + policyNumber + "\n\tSquare Footage: " + sqFootage + "\n\tYear Built: " + yearBuilt + "\n\tPool: " + pool);
    }
}

