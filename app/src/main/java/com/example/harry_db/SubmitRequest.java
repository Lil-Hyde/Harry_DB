package com.example.harry_db;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SubmitRequest {
    //constructors
         int id;
        String F_name, L_name, email;
        int Mob_Num;
        String subject, message;
        float ratingBar;
//This is an all-arguments constructor that initializes all fields of a SubmitRequest object when created.
    public SubmitRequest
                (
                        int id, String F_name, String L_name, String email,
                        int Mob_Num, String subject, String message,
                        float ratingBar
                )
        {
            //Used to distinguish between class fields (this.id) and constructor parameters (id).
            this.id = id;
            this.F_name = F_name;
            this.L_name = L_name;
            this.email = email;
            this.Mob_Num = Mob_Num;
            this.subject = subject;
            this.message = message;
            this.ratingBar = ratingBar;
        }

    @Override
    public String toString() {
        return F_name + " " + L_name + " - " + email + "\n" +
                "Subject: " + subject + "\n" +
                "Message: " + message + "\n" +
                "Mobile: " + Mob_Num + ", Rating: " + ratingBar;
    }

    public int getId(){return id;}
        public void setId(int id) {this.id = id;}

        public String getF_name(){return F_name;}
        public void setF_name(String F_name){this.F_name = F_name;}

        public String getL_name(){return L_name;}
        public void setL_name(String L_name){this.L_name = L_name;}

        public String getEmail(){return  email;}
        public void setEmail(String email){this.email = email;}

        public String  getsubject(){return subject;}
        public void setsubject(String subject){this.subject = subject;}

        public String  getmessage(){return message;}
        public void setMessage(String message){this.message = message;}

        public float  getRatingBar(){return ratingBar;}
        public void setRatingBar(float ratingBar){this.ratingBar = ratingBar;}

        public int  getMob_Num(){return Mob_Num;}
        public void setMob_Num(int Mob_Num){this.Mob_Num = Mob_Num;}




}