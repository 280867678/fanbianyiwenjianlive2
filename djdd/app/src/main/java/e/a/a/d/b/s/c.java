package e.a.a.d.b.s;

import android.os.Build;

/* compiled from: CachingPolicy.java */
/* loaded from: classes.dex */
public class c {
    public static final int BMP_BPP_ARGB_4444 = 16;
    public static final int BMP_BPP_ARGB_8888 = 32;
    public static final int CACHE_PERIOD_AUTO = 0;
    public static final int CACHE_PERIOD_NOT_RECYCLE = -1;

    /* renamed from: a  reason: collision with root package name */
    public int f11271a;

    /* renamed from: b  reason: collision with root package name */
    public float f11272b;

    /* renamed from: c  reason: collision with root package name */
    public long f11273c;

    /* renamed from: d  reason: collision with root package name */
    public float f11274d;

    /* renamed from: e  reason: collision with root package name */
    public int f11275e;

    /* renamed from: f  reason: collision with root package name */
    public int f11276f = 20;

    /* renamed from: g  reason: collision with root package name */
    public int f11277g = 150;
    public static final c POLICY_LAZY = new c(16, 0.3f, 0, 50, 0.01f);
    public static final c POLICY_GREEDY = new c(16, 0.5f, -1, 50, 0.005f);
    public static final c POLICY_DEFAULT = POLICY_LAZY;

    public c(int i2, float f2, long j2, int i3, float f3) {
        this.f11271a = 16;
        this.f11272b = 0.3f;
        this.f11273c = 0L;
        this.f11274d = 0.01f;
        this.f11275e = 0;
        this.f11271a = i2;
        if (Build.VERSION.SDK_INT >= 19) {
            this.f11271a = 32;
        }
        this.f11272b = f2;
        this.f11273c = j2;
        this.f11275e = i3;
        this.f11274d = f3;
    }
}
