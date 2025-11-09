public class Dietitian implements Doctor {
    private String name;
    private int age;
    private boolean availablity = true;

    public Dietitian(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return this.name;
    }

    public int getAge() {
        return this.age;
    }

    @Override
    public boolean getAvailability() {
        return availablity;
    }


    public void doctorAvailable(){
        this.availablity = true;
    }

    public void doctorNotAvailable(){
        this.availablity = false;
    }

    public void printDoctor(Dietitian c){
        System.out.println(c);
    }

    @Override
    public String toString()
    {
        return ("Diettitian:-\n\tName: "+ name+ "\n\tAge: "+age+"\n\tAvailable:"+availablity);
    }

    /* Setter */
    public void setAvailability(boolean status)
    {
        availablity = status;
    }
}
