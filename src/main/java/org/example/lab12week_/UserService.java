package org.example.lab12week_;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class UserService {
    static String textFile = "user.txt";

    public static void user(String name, String password, String email) throws IOException {
        BufferedWriter file = new BufferedWriter(new FileWriter(textFile, true));
        file.write(name + " | " + password + " | " + email);
        file.newLine();
        file.close();
    }

    public static List<String[]> getUsers() throws IOException{
        List<String[]> users = new ArrayList<>();
        File file = new File(textFile);
        if(!file.exists()) return users;

        BufferedReader reader = new BufferedReader(new FileReader(textFile));
        String line;

        while((line = reader.readLine()) != null){
            users.add(line.split("\\|"));
        }
        reader.close();
        return users;
    }


    public static boolean ifUserExistsAndCorrect(String username, String password, String email) throws IOException{
        List<String[]> users = getUsers();
        for(int i = 0; i < users.size(); i++){
            String[] user = users.get(i);
            if(user[0].equals(username) && user[1].equals(password) && user[2].equals(email)){
                return true;
            }
        }
        return false;
    }

}

