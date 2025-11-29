package com.wasai.apk.p436j;

import android.content.Context;
import android.widget.Toast;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.log.C6080Ls;

/* renamed from: com.wasai.apk.j.t */
/* loaded from: classes2.dex */
public class ToastUtil {
    /* renamed from: a */
    public static void m3820a(String str) {
        try {
            C6080Ls.logStack(1, str, new Object[0]);
            Toast.makeText(AppManager.m4489h(), str, 0).show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public static void m3823a(int i) {
        try {
            C6080Ls.logStack(1, "toast", AppManager.m4489h().getResources().getText(i));
            Toast.makeText(AppManager.m4489h(), i, 0).show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public static void m3821a(Context context, String str) {
        try {
            C6080Ls.logStack(1, str, new Object[0]);
            Toast.makeText(context.getApplicationContext(), str, 0).show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public static void m3822a(Context context, int i) {
        try {
            C6080Ls.logStack(1, "toast", AppManager.m4489h().getResources().getText(i));
            Toast.makeText(context.getApplicationContext(), i, 0).show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: b */
    public static void m3819b(Context context, int i) {
        try {
            C6080Ls.logStack(1, "toast", AppManager.m4489h().getResources().getText(i));
            Toast.makeText(context.getApplicationContext(), i, 1).show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
