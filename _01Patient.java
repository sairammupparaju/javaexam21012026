class Patient{
    double computeBMI(String name,double height,double weight){
        return weight/height*height;
    }
    public static void main(String args[]){
        String name="sai";
        double height=197.0;
        double weight=63.2;
        Patient obj=new Patient();
        System.out.println(obj.computeBMI(name,height,weight));
    }
}

/*Design a class that can be used by a health care professional to keep track of a patient’s vital statistics. 
The following are the details. Name of the class – Patient 
Member Variables – Patient (Name (String), height(double), weight(double) 
Member Function – double computeBMI() The above method should compute the BMI and return the result.
 The formula for computation of BMI is weight (in kg) ÷ height*height (in metres). 
 Create an object of the Patient class and check the results. */