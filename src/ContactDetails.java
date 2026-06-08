import java.util.HashMap;
import java.util.Map;

public class ContactDetails {
    static void main(String[] args) {
        Map<Long, String> contacts = new HashMap<>();
        contacts.put(9867456710L, "BE Compueer HOD");
        contacts.put(9845621309L, "BCA HOD");
        contacts.put(9845214328L, "BBA HOD");
        contacts.put(9800981123L, " BE Civil HOD");

        for(Map.Entry<Long, String> entry: contacts.entrySet()){
            System.out.println(entry.getKey() +": "+entry.getValue());
        }
        contacts.put(9845675010L, "Principal Office");
        System.out.println(contacts.size());
        contacts.remove(9800981123L);
        System.out.println(contacts.containsKey(9867456710L));
        System.out.println(contacts.get(9867456710L));



    }
}
