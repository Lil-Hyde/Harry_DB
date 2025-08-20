package com.example.harry_db;

import android.app.AlertDialog;
import android.content.Context;
import android.text.InputType;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.*;
import java.util.List;

public class SubmitRequestAdapter extends ArrayAdapter<SubmitRequest> {

    private Context context;

    private List<SubmitRequest> requestList;
    private DB_AccessMod db;

    public SubmitRequestAdapter(Context context, List<SubmitRequest> requestList, DB_AccessMod db) {
        super(context, 0, requestList);
        this.context = context;
        this.requestList = requestList;
        this.db = db;
    }

    @Override
    //the getView() method is responsible for creating and populating each list item in the ListView. also inflates the layout for each item.
    public View getView(int position, View convertView, ViewGroup parent) {
        // Get the SubmitRequest object at the current position
        SubmitRequest request = getItem(position);

        if (convertView == null) {
            // Inflate the layout for each item
            convertView = LayoutInflater.from(context).inflate(R.layout.list_item_submit_request, parent, false);
        }

        TextView textViewDetails = convertView.findViewById(R.id.textViewDetails);
        Button btnUpdate = convertView.findViewById(R.id.btnUpdate);
        Button btnDelete = convertView.findViewById(R.id.btnDelete);

        // Set the text for the details and binds the update and delete buttons to their respective actions using the request object.also displays the details of the request via toString()
        textViewDetails.setText(request.toString());


        //delete button
        //attaches click listener to the delete button.
        btnDelete.setOnClickListener(v -> {
            boolean deleted = db.deleteOne(request);
            if (deleted) {
                // Remove the item from the list and notify the adapter if deletion is successful
                requestList.remove(position); //remove the item from the list
                notifyDataSetChanged(); //notify the adapter that the data has changed and refreshes the list
                Toast.makeText(context, "Successfully deleted", Toast.LENGTH_SHORT).show();
            }
        });

        //update button
        //attaches click listener to the update button.
        btnUpdate.setOnClickListener(v -> showUpdateDialog(request, textViewDetails));

        return convertView;
    }

    //showUpdateDialog  Creates and shows the update dialog
    private void showUpdateDialog(SubmitRequest request, TextView textViewDetails) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle("Update Your form");

        // Inflate the layout for the update dialog
        View dialogView = LayoutInflater.from(context).inflate(R.layout.dialog_update_request, null);
        builder.setView(dialogView);


        EditText inputFname = dialogView.findViewById(R.id.editFname);
        EditText inputLname = dialogView.findViewById(R.id.editLname);
        EditText inputEmail = dialogView.findViewById(R.id.editEmail);
        EditText inputMob = dialogView.findViewById(R.id.editMobile);
        EditText inputSubject = dialogView.findViewById(R.id.editSubject);
        EditText inputMessage = dialogView.findViewById(R.id.editMessage);
        RatingBar ratingBar = dialogView.findViewById(R.id.editRatingBar);

        //pre-populate the fields with the current request details
        inputFname.setText(request.getF_name());
        inputLname.setText(request.getL_name());
        inputEmail.setText(request.getEmail());
        inputMob.setText(String.valueOf(request.getMob_Num()));
        inputSubject.setText(request.getsubject());
        inputMessage.setText(request.getmessage());
        ratingBar.setRating(request.getRatingBar());


        //saves changes made to the database on save button click
        builder.setPositiveButton("Save", (dialog, which) -> {
            request.setF_name(inputFname.getText().toString());
            request.setL_name(inputLname.getText().toString());
            request.setEmail(inputEmail.getText().toString());
            request.setMob_Num(Integer.parseInt(inputMob.getText().toString()));
            request.setsubject(inputSubject.getText().toString());
            request.setMessage(inputMessage.getText().toString());
            request.setRatingBar(ratingBar.getRating());

            //update the database record with new values
            db.updateOne(request);
            notifyDataSetChanged();

            textViewDetails.setText(request.toString());//update the text in the details view

            Toast.makeText(context, "Updated successfully", Toast.LENGTH_SHORT).show();
        });

        builder.setNegativeButton("Cancel", null);
        builder.show();
    }
}

//Inflating layout refers to the process of converting an xml layout file (like list_item_submit_request.xml) into a hierarchy of actual View objects that your app can use programmatically.
//Why Is Inflation Needed?
//XML layout files are just static definitions (like a blueprint).
//
//To display them on screen or modify them in code, Android must convert them into live View objects.
//
//This process is called inflation.