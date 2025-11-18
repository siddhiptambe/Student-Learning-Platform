public class Quiz {
    private int id;
    private String title;
    private Integer courseId;

    public Quiz() 
    {}
    public Quiz(int id, String title, Integer courseId) 
    { 
        this.id = id; 
        this.title = title; 
        this.courseId = courseId; 
    }
    public Quiz(String title, Integer courseId) 
    { 
        this.title = title; 
        this.courseId = courseId; 
    }

    public int getId() 
    { 
        return id; 
    } 
    
    public void setId(int id) 
    { 
        this.id = id; 
    }
    public String getTitle() 
    { 
        return title; 
    } 
    public void setTitle(String title) 
    { 
        this.title = title; 
    }
    public Integer getCourseId() 
    { 
        return courseId; 
    } 
    public void setCourseId(Integer courseId) 
    { 
        this.courseId = courseId; 
    }
}