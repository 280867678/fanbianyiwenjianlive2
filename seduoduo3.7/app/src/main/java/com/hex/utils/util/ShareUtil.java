package com.hex.utils.util;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Environment;
import android.preference.PreferenceManager;

/* loaded from: classes2.dex */
public class ShareUtil {

    /* renamed from: a */
    public static String f28524a = Environment.getExternalStorageDirectory() + "/Android/hex";

    /* renamed from: b */
    public static String f28525b = Environment.getExternalStorageDirectory() + "/Download";

    /* renamed from: c */
    public static String f28526c = Environment.getExternalStorageDirectory() + "/Android";

    /* renamed from: a */
    public static String m14979a(Context context, String str, String str2) {
        return context == null ? "" : PreferenceManager.getDefaultSharedPreferences(context).getString(str, str2);
    }

    /* renamed from: b */
    public static void m14978b(Context context, String str, String str2) {
        SharedPreferences.Editor edit = PreferenceManager.getDefaultSharedPreferences(context).edit();
        edit.putString(str, str2);
        edit.commit();
    }
}
