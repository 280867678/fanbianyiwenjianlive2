package com.tencent.liteav.p379j;

import android.util.Log;

/* renamed from: com.tencent.liteav.j.b */
/* loaded from: classes5.dex */
public class C12780b {

    /* renamed from: a */
    private static boolean f44405a;

    /* renamed from: b */
    private static int f44406b;

    /* renamed from: c */
    private static int f44407c;

    /* renamed from: d */
    private static int f44408d;

    /* renamed from: e */
    private static int f44409e;

    /* renamed from: f */
    private static int f44410f;

    /* renamed from: g */
    private static int f44411g;

    /* renamed from: h */
    private static int f44412h;

    /* renamed from: i */
    private static boolean f44413i;

    /* renamed from: a */
    public static void m28441a() {
        f44406b++;
        if (f44405a) {
            Log.w("FrameCounter", "decodeVideoCount:" + f44406b);
        }
    }

    /* renamed from: b */
    public static void m28440b() {
        f44407c++;
        if (f44405a) {
            Log.w("FrameCounter", "decodeAudioCount:" + f44407c);
        }
    }

    /* renamed from: c */
    public static void m28439c() {
        f44408d++;
        if (f44405a) {
            Log.w("FrameCounter", "processVideoCount:" + f44408d);
        }
    }

    /* renamed from: d */
    public static void m28438d() {
        f44409e++;
        if (f44405a) {
            Log.w("FrameCounter", "processAudioCount:" + f44409e);
        }
    }

    /* renamed from: e */
    public static void m28437e() {
        f44410f++;
        if (f44405a) {
            Log.w("FrameCounter", "renderVideoCount:" + f44410f);
        }
    }

    /* renamed from: f */
    public static void m28436f() {
        f44411g++;
        if (f44405a) {
            Log.w("FrameCounter", "encodeVideoCount:" + f44411g);
        }
    }

    /* renamed from: g */
    public static void m28435g() {
        f44412h++;
        if (f44405a) {
            Log.w("FrameCounter", "encodeAudioCount:" + f44412h);
        }
    }

    /* renamed from: h */
    public static void m28434h() {
        f44413i = true;
        f44406b = 0;
        f44407c = 0;
        f44408d = 0;
        f44409e = 0;
        f44410f = 0;
        f44411g = 0;
        f44412h = 0;
    }
}
