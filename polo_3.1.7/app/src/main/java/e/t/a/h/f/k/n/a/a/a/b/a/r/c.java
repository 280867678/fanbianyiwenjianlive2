package e.t.a.h.f.k.n.a.a.a.b.a.r;

import android.os.Build;

/* compiled from: CachingPolicy.java */
/* loaded from: classes2.dex */
public class c {

    /* renamed from: h  reason: collision with root package name */
    public static final c f13405h = new c(16, 0.3f, 0, 50, 0.01f);

    /* renamed from: i  reason: collision with root package name */
    public static final c f13406i = f13405h;

    /* renamed from: a  reason: collision with root package name */
    public int f13407a;

    /* renamed from: b  reason: collision with root package name */
    public float f13408b;

    /* renamed from: c  reason: collision with root package name */
    public long f13409c;

    /* renamed from: d  reason: collision with root package name */
    public float f13410d;

    /* renamed from: e  reason: collision with root package name */
    public int f13411e;

    /* renamed from: f  reason: collision with root package name */
    public int f13412f = 20;

    /* renamed from: g  reason: collision with root package name */
    public int f13413g = 150;

    static {
        new c(16, 0.5f, -1L, 50, 0.005f);
    }

    public c(int i2, float f2, long j, int i3, float f3) {
        this.f13407a = 16;
        this.f13408b = 0.3f;
        this.f13409c = 0L;
        this.f13410d = 0.01f;
        this.f13411e = 0;
        this.f13407a = i2;
        if (Build.VERSION.SDK_INT >= 19) {
            this.f13407a = 32;
        }
        this.f13408b = f2;
        this.f13409c = j;
        this.f13411e = i3;
        this.f13410d = f3;
    }
}
