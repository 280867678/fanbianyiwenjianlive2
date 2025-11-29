package com.google.android.gms.internal.measurement;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.os.UserManager;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public class zzcm {

    /* renamed from: a */
    public static UserManager f20357a;

    /* renamed from: b */
    public static volatile boolean f20358b = !m23955a();

    /* renamed from: c */
    public static boolean f20359c = false;

    /* renamed from: a */
    public static boolean m23955a() {
        return Build.VERSION.SDK_INT >= 24;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0028, code lost:
        if (r2.isUserRunning(android.os.Process.myUserHandle()) == false) goto L15;
     */
    @android.annotation.TargetApi(24)
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m23953b(android.content.Context r6) {
        /*
            r0 = 1
            r1 = 1
        L2:
            r2 = 2
            r3 = 0
            r4 = 0
            if (r1 > r2) goto L39
            android.os.UserManager r2 = com.google.android.gms.internal.measurement.zzcm.f20357a
            if (r2 != 0) goto L15
            java.lang.Class<android.os.UserManager> r2 = android.os.UserManager.class
            java.lang.Object r2 = r6.getSystemService(r2)
            android.os.UserManager r2 = (android.os.UserManager) r2
            com.google.android.gms.internal.measurement.zzcm.f20357a = r2
        L15:
            android.os.UserManager r2 = com.google.android.gms.internal.measurement.zzcm.f20357a
            if (r2 != 0) goto L1a
            return r0
        L1a:
            boolean r5 = r2.isUserUnlocked()     // Catch: java.lang.NullPointerException -> L2c
            if (r5 != 0) goto L2a
            android.os.UserHandle r5 = android.os.Process.myUserHandle()     // Catch: java.lang.NullPointerException -> L2c
            boolean r6 = r2.isUserRunning(r5)     // Catch: java.lang.NullPointerException -> L2c
            if (r6 != 0) goto L39
        L2a:
            r4 = 1
            goto L39
        L2c:
            r2 = move-exception
            java.lang.String r4 = "DirectBootUtils"
            java.lang.String r5 = "Failed to check if user is unlocked."
            android.util.Log.w(r4, r5, r2)
            com.google.android.gms.internal.measurement.zzcm.f20357a = r3
            int r1 = r1 + 1
            goto L2
        L39:
            if (r4 == 0) goto L3d
            com.google.android.gms.internal.measurement.zzcm.f20357a = r3
        L3d:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzcm.m23953b(android.content.Context):boolean");
    }

    @TargetApi(24)
    /* renamed from: c */
    public static boolean m23952c(Context context) {
        if (f20358b) {
            return true;
        }
        synchronized (zzcm.class) {
            if (f20358b) {
                return true;
            }
            boolean b = m23953b(context);
            if (b) {
                f20358b = b;
            }
            return b;
        }
    }

    /* renamed from: a */
    public static boolean m23954a(Context context) {
        return !m23955a() || m23952c(context);
    }
}
