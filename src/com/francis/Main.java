package com.francis;
//import netscape.javascript.JSObject;

import java.util.Date;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        String chatBotAi = "Chatbot: ";
        String you = "You: ";
        var scanner = new Scanner (System.in);
        System.out.println(chatBotAi + "Hello and welcome to the Chatbot AI, how can I assist you today?");
        while(true){
            System.out.print(you);
            String userInput = scanner.nextLine();
            String response = chatBotAi + generateResponse(userInput);
            System.out.println(response);
        }
    }
    private static String generateResponse(String input){
        input = input.toLowerCase();
        Date date = new Date();
        if(input.contains("hello") || input.contains("hi")){
            return "Hello, how can I assist you? ";
        } else if (input.contains("today") && input.contains("date")) {
            return "Today's date is: "+ date;
        }else if (input.contains("chimdi")) {
            return "Chimdi is a boy with sharp ogo he is playing with Chizi and Ebuka";
        }
        else if (input.contains("the time")) {
            String hour = "" + date.getHours() ;
            String minute =  "" + date.getMinutes();
            String am = "AM";
            if(hour.length() == 1){
                hour = "0" + hour;
            }
            if (minute.length() == 1){
                minute = "0" + minute;
            }
            if(date.getHours() >= 12){
                am = "PM";
            }

            return "The time is " + hour + ':' + minute + " " + am;
        }
        else {
            return "I didn't quite get your question can you rephrase it?";
        }
    }}
