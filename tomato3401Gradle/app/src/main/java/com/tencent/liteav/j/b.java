package com.tencent.liteav.j;

import android.util.Log;

/* compiled from: FrameCounter.java */
/* loaded from: classes3.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private static boolean f1225a;

    /* renamed from: b  reason: collision with root package name */
    private static int f1226b;
    private static int c;
    private static int d;
    private static int e;
    private static int f;
    private static int g;
    private static int h;
    private static boolean i;

    public static void a() {
        f1226b++;
        if (f1225a) {
            Log.w("FrameCounter", "decodeVideoCount:" + f1226b);
        }
    }

    public static void b() {
        c++;
        if (f1225a) {
            Log.w("FrameCounter", "decodeAudioCount:" + c);
        }
    }

    public static void c() {
        d++;
        if (f1225a) {
            Log.w("FrameCounter", "processVideoCount:" + d);
        }
    }

    public static void d() {
        e++;
        if (f1225a) {
            Log.w("FrameCounter", "processAudioCount:" + e);
        }
    }

    public static void e() {
        f++;
        if (f1225a) {
            Log.w("FrameCounter", "renderVideoCount:" + f);
        }
    }

    public static void f() {
        g++;
        if (f1225a) {
            Log.w("FrameCounter", "encodeVideoCount:" + g);
        }
    }

    public static void g() {
        h++;
        if (f1225a) {
            Log.w("FrameCounter", "encodeAudioCount:" + h);
        }
    }

    public static void h() {
        i = true;
        f1226b = 0;
        c = 0;
        d = 0;
        e = 0;
        f = 0;
        g = 0;
        h = 0;
    }
}
