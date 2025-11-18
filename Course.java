public class Course 
{
    private int id;
    private String name;
    private String api;

    public Course(int id, String name, String api) 
    {
        this.id = id;
        this.name = name;
        this.api = api;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getApi() { return api; }

    @Override
    public String toString() 
    {
        return name;
    }
}
