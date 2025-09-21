
    import java.util.ArrayList;

    public class PolicyHolder implements PremiumAmount {
        String name;
        String address;
        int zipCode;
        final int YEAR = 2025;

        //no-Arg constructor
        public PolicyHolder() {
            name = "";
            address = "";
            zipCode = 0;
        }

        //Parameterized constructor
        public PolicyHolder(String name, String address, int zipCode) {
            this.name = name;
            this.address = address;
            this.zipCode = zipCode;
        }

        //Mutator (setter) methods
        public void setName(String name) {
            this.name = name;
        }

        public void setAddress(String address) {
            this.address = address;
        }

        public void setZipCode(int zipCode) {
            this.zipCode = zipCode;
        }

        //Accessor (getter) methods
        public String getName() {
            return name;
        }

        public String getAddress() {
            return address;
        }

        public int getZipCode() {
            return zipCode;
        }

        public int getYEAR() {
            return YEAR;
        }

        private AutoInsurance autoInsurance;

        //return AutoInsurance policy data
        public AutoInsurance getAutoInsurance() {
            return autoInsurance;
        }

        //set AutoInsurance policy data
        public void addAutoInsurance(String startDate, String term, String vinNum, int licenseNum, String vehicleMake, String model, int vehicleYear) {
            autoInsurance = new AutoInsurance();
            autoInsurance.generatePolicyNumber(name);
            autoInsurance.setStartDate(startDate);
            autoInsurance.setTerm(term);
            autoInsurance.setVinNum(vinNum);
            autoInsurance.setLicenseNum(licenseNum);
            autoInsurance.setVehicleMake(vehicleMake);
            autoInsurance.setModel(model);
            autoInsurance.setVehicleYear(vehicleYear);
        }


        private HomeownersInsurance homeownersInsurance;

        //return HomeownersInsurance policy data
        public HomeownersInsurance getHomeownersInsurance() {
            return homeownersInsurance;
        }

        //set HomeownersInsurance policy data
        public void addHomeownersInsurance(String startDate, String term, int sqFootage, int yearBuilt, boolean pool) {
            homeownersInsurance = new HomeownersInsurance();
            homeownersInsurance.generatePolicyNumber(name);
            homeownersInsurance.setStartDate(startDate);
            homeownersInsurance.setTerm(term);
            homeownersInsurance.setSqFootage(sqFootage);
            homeownersInsurance.setYearBuilt(yearBuilt);
            homeownersInsurance.setPool(pool);
        }


        private LifeInsurance lifeInsurance;

        //return LifeInsurance policy data
        public LifeInsurance getLifeInsurance() {
            return lifeInsurance;
        }

        //set LifeInsurance policy data
        public void addLifeInsurance(String startDate, String term, String SSNumber, int licenseNumber, int age, String coverageAmt) {
            lifeInsurance = new LifeInsurance();
            lifeInsurance.generatePolicyNumber(name);
            lifeInsurance.setStartDate(startDate);
            lifeInsurance.setTerm(term);
            lifeInsurance.setSSNumber(SSNumber);
            lifeInsurance.setLicenseNumber(licenseNumber);
            lifeInsurance.setAge(age);
            lifeInsurance.setCoverageAmt(coverageAmt);
        }

        //calculate premium amount for policies
        public void calcPremiumAmount() {
            double autoInsuranceCost = 0;
            double homeownersInsuranceCost = 0;
            double lifeInsuranceCost = 0;
            double homeownersAndAuto = 0;
            double yearlyPremium = 0;
            double monthlyPayment = 0;

            if(this.autoInsurance != null) {
                if (2025 - autoInsurance.vehicleYear >= 20) {
                    autoInsuranceCost = 500;
                } else {
                    autoInsuranceCost = 1000;
                }
            }

            if(this.homeownersInsurance != null) {
                if (homeownersInsurance.sqFootage <= 2000) {
                    homeownersInsuranceCost = 4000;
                } else {
                    homeownersInsuranceCost = 5000;
                }
                if (homeownersInsurance.pool == true) {
                    homeownersInsuranceCost += 1500;
                }
            }

            if(this.lifeInsurance != null) {
                if (Integer.parseInt(lifeInsurance.coverageAmt) <= 500000) {
                    lifeInsuranceCost = 2400;
                } else {
                    lifeInsuranceCost = 4000;
                }
            }

            if(homeownersInsuranceCost != 0 && autoInsuranceCost != 0){
                System.out.println("\n20% discount for bundling Homeowners and Auto Insurance.");
                homeownersAndAuto = (homeownersInsuranceCost + autoInsuranceCost) * .8;
            }

            if(homeownersAndAuto != 0){
                yearlyPremium = homeownersAndAuto + lifeInsuranceCost;
                System.out.printf("The yearly premium is $%,.2f", yearlyPremium);
            }
            else{
                yearlyPremium = homeownersInsuranceCost + autoInsuranceCost + lifeInsuranceCost;
                System.out.printf("The yearly premium is $%,.2f", yearlyPremium);
            }

            monthlyPayment = .08333333333 * yearlyPremium;
            System.out.printf("\nMonthly payment of $%.2f\n", monthlyPayment);
            System.out.println("-----------------------------------");
        }

        //add policy holder's number of policies
        public void numOfPolicies(){
            int numOfPolicies = 0;

            if(autoInsurance != null){
                numOfPolicies += 1;
            }
            if(homeownersInsurance != null){
                numOfPolicies += 1;
            }
            if(lifeInsurance != null){
                numOfPolicies += 1;
            }

            System.out.println("\nNumber of policies: " + numOfPolicies + "\n");
        }

        //to-String
        public void printPolicyData() {
            System.out.println("\nName: " + name + "\nAddress: " + address + "\nZip Code: " + zipCode);
        }
    }