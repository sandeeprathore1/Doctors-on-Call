public class Cardiologist implements Doctor{

    private String name;
    private int age;
    private boolean availablity = true;

    public Cardiologist(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    @Override
    public int getAge() {
        return age;
    }

    @Override
    public boolean getAvailability() {
        return this.availablity;
    }

    public void doctorAvailable(){
        this.availablity = true;
    }

    public void doctorNotAvailable(){
        this.availablity = false;
    }
    public void printDoctor(Cardiologist cardiologist){
        System.out.println(cardiologist);
    }

    @Override
    public String toString() {
         return ("Cardiologist:-\n\tName: "+ name+ "\n\tAge: "+age+"\n\tAvailable:"+availablity);
    }

    /* Setter */
    public void setAvailability(boolean status)
    {
        availablity = status;
    }
}
