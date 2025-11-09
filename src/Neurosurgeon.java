public class Neurosurgeon implements Doctor{
    private String name;
    private int age;
    private boolean availablity = true;

    public Neurosurgeon(String name, int age) {
        this.name = name;
        this.age = age ;
    }

    public String getName() {
        return this.name;
    }

    public int getAge() {
        return this.age;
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
    public void printDoctor(Neurosurgeon neurosurgeon){
        System.out.println(neurosurgeon);
    }

    @Override
    /* Overriding toString method */
    public String toString()
    {
        return ("Neurosurgeon:-\n\tName: "+ name+ "\n\tAge: "+age+"\n\tAvailable:"+availablity);
    }

    /* Setter */
    public void setAvailability(boolean status)
    {
        availablity = status;
    }
}
