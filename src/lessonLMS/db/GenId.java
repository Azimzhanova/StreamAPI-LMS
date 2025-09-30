package lessonLMS.db;

public class GenId {
    private static Long phoneId = 0L;
    private static Long contactId = 0L;

    public static Long genPhoneId(){
        return ++phoneId;
    }
    public static Long genContactId(){
        return ++contactId;
    }
}
