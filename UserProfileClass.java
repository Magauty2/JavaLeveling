import java.lang.reflect.Field;

public class UserProfileClass {
    private int userId;
    private String userName;
    private String userClass;
    private int userLevel;
    private String userRank;
    private int userTotalExp;
    private int userCurrentExp;
    private String userCreatedAt;

    public boolean setUseId(int id){
        this.userId = id;
        System.out.println("ID успешно обновлён");
        return true;
    }

    public String getFields() throws IllegalAccessException {
        Field[] fields = this.getClass().getDeclaredFields();
        for (Field field : fields) {
            field.setAccessible(true);
            String name = field.getName();
            Object value = field.get(this);

            System.out.println(name + " " + value);
        } 
        return "Success";
    }
}


