package com.kuaishou.weapon.p0;

import android.content.Context;
import android.os.Process;

/* renamed from: com.kuaishou.weapon.p0.ʻי  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0077 {

    /* renamed from: ʻ  reason: contains not printable characters */
    public static final String f45 = "android.permission.READ_EXTERNAL_STORAGE";

    /* renamed from: ʻ  reason: contains not printable characters */
    public static int m1493(Context context, String str) {
        if (context == null || str == null) {
            return -1;
        }
        return context.checkPermission(str, Process.myPid(), Process.myUid());
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public static boolean m1494(Context context, String[] strArr) {
        if (strArr != null) {
            try {
                for (String str : strArr) {
                    if (m1493(context, str) != 0) {
                        return false;
                    }
                }
                return true;
            } catch (Throwable unused) {
                return false;
            }
        }
        return true;
    }
}
