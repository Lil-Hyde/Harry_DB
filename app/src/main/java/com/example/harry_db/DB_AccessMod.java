package com.example.harry_db;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

import androidx.annotation.Nullable;

import java.util.ArrayList;
import java.util.List;

public class DB_AccessMod extends SQLiteOpenHelper {

    //where the database and schema of the table are first defined
    public static final String F_name = "F_name";
    public static final String L_name = "L_name";
    public static final String email = "email";
    public static final String Mob_Num = "Mob_Num";
    public static final String subject = "subject";
    public static final String message = "message";
    public static final String ratingBar = "ratingBar";
    public static final String id = "id";

    public static final String SubmitRequest = "SubmitRequest";

    public DB_AccessMod(@Nullable Context context) {
        super(context, "submitrequest.db", null, 1);
    }

    @Override
    //onCreate() - Creates the database table with appropriate columns, schema, and constraints are also defined inside this method.
    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE " + SubmitRequest + " (" +
                id + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                F_name + " TEXT, " +
                L_name + " TEXT, " +
                email + " TEXT, " +
                Mob_Num + " INTEGER, " +
                subject + " TEXT, " +
                message + " TEXT, " +
                ratingBar + " FLOAT)";
        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Upgrade logic if needed
    }

    //addOne() - Inserts a new SubmitRequest into the database
    public boolean addOne(SubmitRequest submitrequest) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(F_name, submitrequest.getF_name());
        cv.put(L_name, submitrequest.getL_name());
        cv.put(email, submitrequest.getEmail());
        cv.put(Mob_Num, submitrequest.getMob_Num());
        cv.put(subject, submitrequest.getsubject());
        cv.put(message, submitrequest.getmessage());
        cv.put(ratingBar, submitrequest.getRatingBar());

        long result = db.insert(SubmitRequest, null, cv);
        return result != -1;
    }

    //deleteOne() - Removes a SubmitRequest from the database
    public boolean deleteOne(SubmitRequest submitrequest) {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.delete(SubmitRequest, id + "=?", new String[]{String.valueOf(submitrequest.getId())}) > 0;
    }

    //updateOne() - Modifies an existing SubmitRequest
    public void updateOne(SubmitRequest request) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(F_name, request.getF_name());
        cv.put(L_name, request.getL_name());
        cv.put(email, request.getEmail());
        cv.put(Mob_Num, request.getMob_Num());
        cv.put(subject, request.getsubject());
        cv.put(message, request.getmessage());
        cv.put(ratingBar, request.getRatingBar());

        db.update(SubmitRequest, cv, id + "=?", new String[]{String.valueOf(request.getId())});
    }


    //getResultList() - Retrieves all records from the database
    public List<SubmitRequest> getResultList() {
        List<SubmitRequest> resultset = new ArrayList<>();
        String queryAll = "SELECT * FROM " + SubmitRequest;
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(queryAll, null);
        SubmitRequest submitRequest = null;

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow("id"));
                String F_name = cursor.getString(cursor.getColumnIndexOrThrow("F_name"));
                String L_name = cursor.getString(cursor.getColumnIndexOrThrow("L_name"));
                String email = cursor.getString(cursor.getColumnIndexOrThrow("email"));
                int Mob_Num = cursor.getInt(cursor.getColumnIndexOrThrow("Mob_Num"));
                String subject = cursor.getString(cursor.getColumnIndexOrThrow("subject"));
                String message = cursor.getString(cursor.getColumnIndexOrThrow("message"));
                float ratingBar = cursor.getFloat(cursor.getColumnIndexOrThrow("ratingBar"));

                submitRequest = new SubmitRequest(
                        id, F_name, L_name,
                        email, Mob_Num, subject,
                        message, ratingBar
                );
                resultset.add(submitRequest);
                Log.d("DB_RESULT", "Added" + submitRequest.toString());


            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return resultset;

    }
}