package com.success.wtsecret.wtsecret;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.widget.Toast;

/* loaded from: classes5.dex */
public class NetState extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager != null) {
            NetworkInfo networkInfo = connectivityManager.getNetworkInfo(0);
            NetworkInfo networkInfo2 = connectivityManager.getNetworkInfo(1);
            if (networkInfo2.isAvailable()) {
                Toast.makeText(context, "WIFI可用", 0).show();
            } else {
                Toast.makeText(context, "WIFI不可用", 0).show();
            }
            if (networkInfo.isConnected() || networkInfo2.isConnected()) {
                Toast.makeText(context, "网络连接成功", 0).show();
            } else {
                Toast.makeText(context, "网络连接断开，请检查网络", 0).show();
            }
        }
    }
}
