
package com.example.myapplication;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;

public class MyReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {

        String action = intent.getAction();

        if (action == null) {
            return;
        }

        String msg = "Unknown action";

        if (action.equals(Intent.ACTION_POWER_CONNECTED)) {

            msg = "Charger Connected!";

        } else if (action.equals(Intent.ACTION_POWER_DISCONNECTED)) {

            msg = "Charger Disconnected!";

        } else if (action.equals("ACTION_CUSTOM_BROADCAST")) {

            msg = "Custom Broadcast Received!";
        }

        Toast.makeText(
                context,msg, Toast.LENGTH_SHORT).show();
    }
}
