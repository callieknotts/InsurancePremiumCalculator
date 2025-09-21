import java.util.Random;

public class LifeInsurance extends Insurance {

    String policyNumber;
    String SSNumber;
    int licenseNumber; //attribute for driver's license number
    int age;   //attribute for the age of the holder
    String coverageAmt;  //attribute for the policies coverage amount

    PolicyHolder object = new PolicyHolder();

    //no-arg method
    public LifeInsurance(){
        policyNumber = "";
        SSNumber = "";
        licenseNumber = 0;
        age = 0;
        coverageAmt = "";
    }

    //Parameterized method
    public LifeInsurance(String policyNumber, String SSNumber, int licenseNumber, int age, String coverageAmt){
        this.policyNumber = policyNumber;
        this.SSNumber = SSNumber;
        this.licenseNumber = licenseNumber;
        this.age = age;
        this.coverageAmt = coverageAmt;
    }

    //Mutator (setter) methods
    public void setPolicyNumber(String policyNumber){
        this.policyNumber = policyNumber;
    }
    public void setSSNumber(String SSNumber){
        this.SSNumber = SSNumber;
    }
    public void setLicenseNumber(int licenseNumber){
        this.licenseNumber = licenseNumber;
    }
    public void setAge(int age){
        this.age = age;
    }
    public void setCoverageAmt(String coverageAmt){
        this.coverageAmt = coverageAmt;
    }

    //Accessor (getter) methods
    public String getPolicyNumber(){
        return policyNumber;
    }
    public String getSSNumber(){
        return SSNumber;
    }
    public int getLicenseNumber(){
        return licenseNumber;
    }
    public int getAge(){
        return age;
    }
    public String getCoverageAmt(){
        return coverageAmt;
    }

    //generate policy number for lifeInsurance policy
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
        this.policyNumber = ranNum1 + initials2 + ranNum2 + "l";
    }

    public void printPolicyData(){
        System.out.println("\n\t[Life Insurance]");
        super.printPolicyData();
        System.out.println("\tPolicy Number: " + policyNumber + "\n\tSocial Security Number: " + SSNumber + "\n\tDriver's License Number: " + licenseNumber + "\n\tAge of Holder: " + age + "\n\tPolicy Coverage Amount: " + coverageAmt);
    }

}
