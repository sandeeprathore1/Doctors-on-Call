public interface Doctor {

    /* Abstract getters */
    public String getName();
    public int getAge();
    public boolean getAvailability();

    /* Abstract printing */
    public String toString();

    /* Abstract availability setting */
    public void setAvailability(boolean status);
}
