public class Main {
    public static void main(String[] args) throws IllegalAccessException{
        UserProfileClass firstUserProfile = new UserProfileClass();
        firstUserProfile.getFields();
        firstUserProfile.setUseId(1);
        firstUserProfile.getFields();
    }
}
