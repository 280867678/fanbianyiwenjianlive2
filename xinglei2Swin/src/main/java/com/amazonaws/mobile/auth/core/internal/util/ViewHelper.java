package com.amazonaws.mobile.auth.core.internal.util;

import android.app.Activity;
import android.app.AlertDialog.Builder;
import android.content.DialogInterface.OnClickListener;

public final class ViewHelper {
    public static void showDialog(Activity activity, String str, String str2) {
        if (activity != null) {
            Builder builder = new Builder(activity);
            builder.setTitle(str);
            builder.setMessage(str2);
            builder.setNeutralButton(17039370, null);
            builder.show();
        }
    }

    public static void showDialog(Activity activity, String str, String str2, String str3, OnClickListener onClickListener, String str4, OnClickListener onClickListener2) {
        if (activity != null) {
            Builder builder = new Builder(activity);
            builder.setTitle(str);
            builder.setMessage(str2);
            builder.setPositiveButton(str3, onClickListener);
            builder.setNegativeButton(str4, onClickListener2);
            builder.show();
        }
    }
}
