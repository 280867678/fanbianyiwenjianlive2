package com.niming.weipa.utils.g0;

import android.util.Log;

/* compiled from: CountTimeTools.java */
/* loaded from: classes2.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private static final String f9307a = "CountDownTimer";

    /* renamed from: b  reason: collision with root package name */
    private static boolean f9308b = true;

    public static void a(String str) {
        if (f9308b) {
            Log.i(f9307a, str);
        }
    }

    public static String b(long j) {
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

    public static String a(long j) {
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
