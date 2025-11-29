package com.google.android.gms.internal.measurement;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.os.UserManager;
import androidx.annotation.GuardedBy;
import androidx.annotation.RequiresApi;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public class y0 {
    @GuardedBy("DirectBootUtils.class")

    /* renamed from: a  reason: collision with root package name */
    private static UserManager f6375a;

    /* renamed from: b  reason: collision with root package name */
    private static volatile boolean f6376b = !a();
    @GuardedBy("DirectBootUtils.class")

    /* renamed from: c  reason: collision with root package name */
    private static boolean f6377c = false;

    private y0() {
    }

    public static boolean a() {
        return Build.VERSION.SDK_INT >= 24;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0028, code lost:
        if (r2.isUserRunning(android.os.Process.myUserHandle()) == false) goto L_0x002a;
     */
    @androidx.annotation.RequiresApi(24)
    @android.annotation.TargetApi(24)
    @androidx.annotation.GuardedBy("DirectBootUtils.class")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean b(android.content.Context r6) {
        /*
            r0 = 1
            r1 = 1
        L_0x0002:
            r2 = 2
            r3 = 0
            r4 = 0
            if (r1 > r2) goto L_0x0039
            android.os.UserManager r2 = com.google.android.gms.internal.measurement.y0.f6375a
            if (r2 != 0) goto L_0x0015
            java.lang.Class<android.os.UserManager> r2 = android.os.UserManager.class
            java.lang.Object r2 = r6.getSystemService(r2)
            android.os.UserManager r2 = (android.os.UserManager) r2
            com.google.android.gms.internal.measurement.y0.f6375a = r2
        L_0x0015:
            android.os.UserManager r2 = com.google.android.gms.internal.measurement.y0.f6375a
            if (r2 != 0) goto L_0x001a
            return r0
        L_0x001a:
            boolean r5 = r2.isUserUnlocked()     // Catch: NullPointerException -> 0x002c
            if (r5 != 0) goto L_0x002a
            android.os.UserHandle r5 = android.os.Process.myUserHandle()     // Catch: NullPointerException -> 0x002c
            boolean r6 = r2.isUserRunning(r5)     // Catch: NullPointerException -> 0x002c
            if (r6 != 0) goto L_0x0039
        L_0x002a:
            r4 = 1
            goto L_0x0039
        L_0x002c:
            r2 = move-exception
            java.lang.String r4 = "DirectBootUtils"
            java.lang.String r5 = "Failed to check if user is unlocked."
            android.util.Log.w(r4, r5, r2)
            com.google.android.gms.internal.measurement.y0.f6375a = r3
            int r1 = r1 + 1
            goto L_0x0002
        L_0x0039:
            if (r4 == 0) goto L_0x003d
            com.google.android.gms.internal.measurement.y0.f6375a = r3
        L_0x003d:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.y0.b(android.content.Context):boolean");
    }

    @RequiresApi(24)
    @TargetApi(24)
    private static boolean c(Context context) {
        if (f6376b) {
            return true;
        }
        synchronized (y0.class) {
            if (f6376b) {
                return true;
            }
            boolean b2 = b(context);
            if (b2) {
                f6376b = b2;
            }
            return b2;
        }
    }

    public static boolean a(Context context) {
        return !a() || c(context);
    }
}
