public class Patient {
    private String name;
    private int age;
    private int code=0;
    public static int totalPatients;

    public Patient(String name, int age, int code){
        this.name = name;
        this.age = age ;
        this.code = code;
        totalPatients++;
    }

    public String getName() {
        return this.name;
    }

    public int getAge() {
        return this.age;
    }

    public int getCode() {
        return this.code;
    }

    public void printPatient(Patient p){
        System.out.println(p);
    }

    public static int getTotalPatients() {
        return totalPatients;
    }
}
