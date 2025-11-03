/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Server;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;



/**
 *
 * @author Bhaz
 */

public class CustomerTest {
     public static void main(String[] args) {
        try (Socket socket = new Socket("localhost", 1012);
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {

            out.println("Bonjour, je suis etudiante !");
            out.println("Bonjour, je viens vous demander de l'aide !");
            out.println("Bonjour, je veux qu'on discute !");

            String response = in.readLine();
            System.out.println("Réponse reçue : " + response);

        } catch (IOException e) {
            System.out.println("Erreur de connexion : " + e.getMessage());
        }
    }

}
