import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class DataProcessor {

    Path logs = Paths.get("Log.txt");
    Path users = Paths.get("Users.txt");

    public void failedAttempt(String reason, int count) throws IOException {
        if (!Files.exists(logs)){
            Files.createFile(logs);
        }
        Files.writeString(logs,
                "Failed attempt("+ count +") in "
                + LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm"))
                + " Reason:" + reason, StandardOpenOption.APPEND);
        Files.writeString(logs, "\n", StandardOpenOption.APPEND);
    }

    public void addUser(String name, int age, String email, String phoneNumber) throws IOException {
        if (!Files.exists(users)){
            Files.createFile(users);
        }
        Files.write(users,
                (name + " " + age + " " + email + " " + phoneNumber).getBytes(), StandardOpenOption.APPEND);
        Files.writeString(users, "\n", StandardOpenOption.APPEND);
    }

}




