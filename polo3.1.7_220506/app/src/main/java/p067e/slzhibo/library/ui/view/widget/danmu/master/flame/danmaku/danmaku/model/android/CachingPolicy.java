package p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android;

import android.os.Build;

/* renamed from: e.t.a.h.f.k.n.a.a.a.b.a.r.c */
/* loaded from: classes2.dex */
public class CachingPolicy {

    /* renamed from: h */
    public static final CachingPolicy f19448h = new CachingPolicy(16, 0.3f, 0, 50, 0.01f);

    /* renamed from: i */
    public static final CachingPolicy f19449i = f19448h;

    /* renamed from: a */
    public int f19450a;

    /* renamed from: b */
    public float f19451b;

    /* renamed from: c */
    public long f19452c;

    /* renamed from: d */
    public float f19453d;

    /* renamed from: e */
    public int f19454e;

    /* renamed from: f */
    public int f19455f = 20;

    /* renamed from: g */
    public int f19456g = 150;

    static {
        new CachingPolicy(16, 0.5f, -1L, 50, 0.005f);
    }

    public CachingPolicy(int i, float f, long j, int i2, float f2) {
        this.f19450a = 16;
        this.f19451b = 0.3f;
        this.f19452c = 0L;
        this.f19453d = 0.01f;
        this.f19454e = 0;
        this.f19450a = i;
        if (Build.VERSION.SDK_INT >= 19) {
            this.f19450a = 32;
        }
        this.f19451b = f;
        this.f19452c = j;
        this.f19454e = i2;
        this.f19453d = f2;
    }
}
