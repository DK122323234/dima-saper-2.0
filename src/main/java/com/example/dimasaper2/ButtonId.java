package com.example.dimasaper2;

public class ButtonId {
    public static String sendingId(String source){
        String[] separation = source.split("id=");
        String[] id = separation[1].split(",") ;
        return id[0];
    }
}
