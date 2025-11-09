import java.util.ArrayList;
import java.util.List;

public class Hospital {
    private String name;


    private List<Cardiologist> cardiologists;
    private List<Neurosurgeon> neurosurgeons;
    private  List<Dietitian> dietitians;

    public Hospital(String name) {
        this.name = name;
        this.cardiologists = new ArrayList<>();
        this.neurosurgeons = new ArrayList<>();
        this.dietitians = new ArrayList<>();
    }

    public void addDoctor(String name, int age, String dept){

        if(dept.equals("cardio")){
            this.cardiologists.add(new Cardiologist(name, age));
        }else if(dept.equals("neuro")){
            this.neurosurgeons.add(new Neurosurgeon(name,age));
        }else if(dept.equals("diet")){
            this.dietitians.add(new Dietitian(name, age));
        }else{
            System.out.println("Wrong Department name");
        }
    }

    public void bookAppointment(String name, int age, String docType){
        String doctorName ="";
        if(docType.equals("neurosurgeon")){
            Neurosurgeon neurosurgeon = this.neurosurgeons.get((int) (Math.random()*this.neurosurgeons.size()));
            doctorName = neurosurgeon.getName();
        }else if (docType.equals("dietitian")){
            Dietitian dietitian = this.dietitians.get((int)(Math.random()*this.dietitians.size()));
            doctorName = dietitian.getName();
        } else if(docType.equals("cardiologist")){
            Cardiologist cardiologist = this.cardiologists.get((int)(Math.random()*this.dietitians.size()));
            doctorName = cardiologist.getName();
        }else {
            System.out.println("Invalid Doctor type");
        }
        System.out.println("Appointment scheduled with "+doctorName+".");
    }

    public void printAllCardiologists(){
        if(this.cardiologists.isEmpty()){
            System.out.println("No cardiologist hired");
        }else{
            this.cardiologists.forEach((c)-> c.printDoctor(c));
        }
    }

    public void printAllNeurosurgeons(){
        if(this.neurosurgeons.isEmpty()){
            System.out.println("No neurosurgeon hired");
        }else{
            this.neurosurgeons.forEach((n)-> n.printDoctor(n));
        }
    }

    public void printAllDietitians(){
        if(this.dietitians.isEmpty()){
            System.out.println("No dietitian hired");
        }else {
            this.dietitians.forEach(d-> d.printDoctor(d));
        }
    }

//    public void sendPatient(Doctor doctor){
//        if(doctor.equals("Neuro")){
//
//        }
//    }


    public String getName() {
        return name;
    }

    public List<Cardiologist> getCardiologists() {
        return cardiologists;
    }

    public List<Neurosurgeon> getNeurosurgeons() {
        return neurosurgeons;
    }

    public List<Dietitian> getDieticians() {
        return dietitians;
    }

    /* Send in a patient - overloaded methods */
    public void sendPatient(Cardiologist c)
    {
        if(c.getAvailability() == true)
        {
            System.out.println("It's your turn, please go inside.");
            c.setAvailability(false);
        }
        else
        {
            System.out.println("Sorry for the delay. Please wait for your turn.");
        }
    }

    public void sendPatient(Neurosurgeon ne)
    {
        if(ne.getAvailability() == true)
        {
            System.out.println("It's your turn, please go inside.");
            ne.setAvailability(false);
        }
        else
        {
            System.out.println("Sorry for the delay. Please wait for your turn.");
        }
    }

    public void sendPatient(Dietitian d)
    {
        if(d.getAvailability() == true)
        {
            System.out.println("It's your turn, please go inside.");
            d.setAvailability(false);
        }
        else
        {
            System.out.println("Sorry for the delay. Please wait for your turn.");
        }
    }
}
