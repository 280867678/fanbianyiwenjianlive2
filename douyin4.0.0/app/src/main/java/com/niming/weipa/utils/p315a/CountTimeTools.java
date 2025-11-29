package com.niming.weipa.utils.p315a;

import android.util.Log;

/* renamed from: com.niming.weipa.utils.a.c */
/* loaded from: classes2.dex */
public final class CountTimeTools {

    /* renamed from: a */
    private static final String f32612a = "CountDownTimer";

    /* renamed from: b */
    private static boolean f32613b = true;

    /* renamed from: a */
    public static void m6641a(String str) {
        if (f32613b) {
            Log.i(f32612a, str);
        }
    }

    /* renamed from: a */
    public static String m6642a(long j) {
        long j2;
        long j3;
        long j4 = j / 1000;
        if (3600 <= j4) {
            j2 = j4 / 3600;
            j4 -= 3600 * j2;
        } else {
            j2 = 0;
        }
        if (60 <= j4) {
            j3 = j4 / 60;
            j4 -= 60 * j3;
        } else {
            j3 = 0;
        }
        if (0 > j4) {
            j4 = 0;
        }
        StringBuilder sb = new StringBuilder();
        if (j2 < 10) {
            sb.append("0");
            sb.append(j2);
            sb.append(":");
        } else {
            sb.append(j2);
            sb.append(":");
        }
        if (j3 < 10) {
            sb.append("0");
            sb.append(j3);
            sb.append(":");
        } else {
            sb.append(j3);
            sb.append(":");
        }
        if (j4 < 10) {
            sb.append("0");
            sb.append(j4);
        } else {
            sb.append(j4);
        }
        return sb.toString();
    }

    /* renamed from: b */
    public static String m6640b(long j) {
        long j2;
        long j3;
        long j4 = j / 1000;
        if (3600 <= j4) {
            j2 = j4 / 3600;
            j4 -= 3600 * j2;
        } else {
            j2 = 0;
        }
        if (60 <= j4) {
            j3 = j4 / 60;
            j4 -= 60 * j3;
        } else {
            j3 = 0;
        }
        if (0 > j4) {
            j4 = 0;
        }
        StringBuilder sb = new StringBuilder();
        if (j2 > 0) {
            if (j2 < 10) {
                sb.append("0");
                sb.append(j2);
                sb.append(":");
            } else {
                sb.append(j2);
                sb.append(":");
            }
        }
        if (j3 > 0) {
            if (j3 < 10) {
                sb.append("0");
                sb.append(j3);
                sb.append(":");
            } else {
                sb.append(j3);
                sb.append(":");
            }
        }
        if (j4 < 10) {
            sb.append("0");
            sb.append(j4);
        } else {
            sb.append(j4);
        }
        return sb.toString();
    }
}
