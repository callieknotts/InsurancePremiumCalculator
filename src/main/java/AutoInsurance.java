import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;

public class AutoInsurance extends Insurance {
    String policyNumber;
    String vinNum;  //vin number attribute
    int licenseNum;  //driver's license number attribute
    String vehicleMake;
    String model;
    int vehicleYear;

    //no-Arg constructor
    public AutoInsurance(){
        super();
        policyNumber = "";
        vinNum = "";
        licenseNum = 0;
        vehicleMake = "";
        model = "";
        vehicleYear = 0;
    }

    //Parameterized constructor
    public AutoInsurance(String policyNumber, String vinNum, int licenseNum, String vehicleMake, String model, int vehicleYear){
        this.policyNumber = policyNumber;
        this.vinNum = vinNum;
        this.licenseNum = licenseNum;
        this.vehicleMake = vehicleMake;
        this.model = model;
        this.vehicleYear = vehicleYear;
    }

    //Mutator (setter) methods
    public void setPolicyNumber(String policyNumber){
        this.policyNumber = policyNumber;
    }
    public void setVinNum(String vinNum){
        this.vinNum = vinNum;
    }
    public void setLicenseNum(int licenseNum){
        this.licenseNum = licenseNum;
    }
    public void setVehicleMake(String vehicleMake){
        this.vehicleMake = vehicleMake;
    }
    public void setModel(String model){
        this.model = model;
    }
    public void setVehicleYear(int vehicleYear){
        this.vehicleYear = vehicleYear;
    }

    //Accessor (getter) methods
    public String getPolicyNumber(){
        return policyNumber;
    }
    public String getVinNum(){
        return vinNum;
    }
    public int getLicenseNum(){
        return licenseNum;
    }
    public String getVehicleMake(){
        return vehicleMake;
    }
    public String getModel(){
        return model;
    }
    public int getVehicleYear(){
        return vehicleYear;
    }

    //generate policy number for autoInsurance policy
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
        this.policyNumber = ranNum1 + initials2 + ranNum2 + "a";
    }

    //to-String
    public void printPolicyData(){
        System.out.println("\n\t[Auto Insurance]");
        super.printPolicyData();
        System.out.println("\tPolicy Number: " + policyNumber + "\n\tVin Number: " + vinNum + "\n\tLicense Number: " + licenseNum + "\n\tVehicle Make: " + vehicleMake + "\n\tVehicle Model: " + model + "\n\tVehicle Year: " + vehicleYear);
    }
}
