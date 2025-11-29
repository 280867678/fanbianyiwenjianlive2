package cn.jpush.android.p137a;

import android.content.Context;
import android.content.SharedPreferences;

/* renamed from: cn.jpush.android.a.a */
/* loaded from: classes.dex */
public abstract class AbstractC1300a {

    /* renamed from: a */
    private static SharedPreferences f6458a;

    /* renamed from: a */
    public static void m18793a(Context context) {
        if (f6458a == null) {
            f6458a = context.getSharedPreferences("asus_push_sdk_preferences", 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static void m18792a(String str, String str2) {
        SharedPreferences sharedPreferences = f6458a;
        if (sharedPreferences != null) {
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.putString(str, str2);
            edit.apply();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static void m18791a(String str, boolean z) {
        SharedPreferences sharedPreferences = f6458a;
        if (sharedPreferences != null) {
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.putBoolean(str, false);
            edit.apply();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public static Boolean m18789b(String str, boolean z) {
        SharedPreferences sharedPreferences = f6458a;
        if (sharedPreferences != null) {
            return Boolean.valueOf(sharedPreferences.getBoolean(str, true));
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public static String m18790b(String str, String str2) {
        SharedPreferences sharedPreferences = f6458a;
        return sharedPreferences != null ? sharedPreferences.getString(str, str2) : str2;
    }
}
