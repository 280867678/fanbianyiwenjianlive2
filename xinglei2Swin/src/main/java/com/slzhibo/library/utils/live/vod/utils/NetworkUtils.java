package com.slzhibo.library.utils.live.vod.utils;

import android.content.Context;
import android.net.ConnectivityManager;

public class NetworkUtils {
    public static int getNetworkType(Context context) {
        context = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        if (context == null) {
            return null;
        }
        if (!context.isConnected()) {
            return 1;
        }
        if (context.getType() == 9) {
            return 2;
        }
        if (context.getType() == 1) {
            return 3;
        }
        if (context.getType() == 0) {
            switch (context.getSubtype()) {
                case 1:
                case 2:
                case 4:
                case 7:
                case 11:
                    return 4;
                case 3:
                case 5:
                case 6:
                case 8:
                case 9:
                case 10:
                case 12:
                case 14:
                case 15:
                    return 5;
                case 13:
                    return 6;
                default:
                    break;
            }
        }
        return -1;
    }
}
