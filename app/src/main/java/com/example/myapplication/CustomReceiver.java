package com.example.myapplication;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;

public class CustomReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {

        String action = intent.getAction();

        if (Intent.ACTION_POWER_CONNECTED.equals(action)) {

            Toast.makeText(context,
                    "POWER CONNECTED",
                    Toast.LENGTH_SHORT).show();

        } else if (Intent.ACTION_POWER_DISCONNECTED.equals(action)) {

            Toast.makeText(context,
                    "POWER DISCONNECTED",
                    Toast.LENGTH_SHORT).show();

        } else if ("ACTION_CUSTOM_BROADCAST".equals(action)) {

            Toast.makeText(context,
                    "CUSTOM BROADCAST RECEIVED",
                    Toast.LENGTH_SHORT).show();
        }
    }
}