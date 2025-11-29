package com.mh.webappStart.util;

import android.app.Activity;
import android.net.Uri;

public class TransferUtil {
    public static String getRealPathFromURI(Activity activity, Uri uri) {
        String str = "_data";
        activity = activity.managedQuery(uri, new String[]{str}, null, null, null);
        uri = activity.getColumnIndexOrThrow(str);
        activity.moveToFirst();
        return activity.getString(uri);
    }

    public static int getIntFromDouble(Object obj) {
        return Integer.parseInt(String.valueOf(Math.round(((Double) obj).doubleValue())));
    }

    public static float getFloatFromDouble(Object obj) {
        return Float.parseFloat(String.valueOf(obj));
    }
}
