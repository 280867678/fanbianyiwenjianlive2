package master.flame.danmaku.danmaku.model.android;

import android.os.Build;

/* renamed from: master.flame.danmaku.danmaku.model.android.c */
/* loaded from: classes.dex */
public class C19882c {

    /* renamed from: a */
    public static final int f60791a = 16;

    /* renamed from: b */
    public static final int f60792b = 32;

    /* renamed from: c */
    public static final int f60793c = 0;

    /* renamed from: d */
    public static final int f60794d = -1;

    /* renamed from: e */
    public static final C19882c f60795e = new C19882c(16, 0.3f, 0, 50, 0.01f);

    /* renamed from: f */
    public static final C19882c f60796f = new C19882c(16, 0.5f, -1, 50, 0.005f);

    /* renamed from: g */
    public static final C19882c f60797g = f60795e;

    /* renamed from: h */
    public int f60798h;

    /* renamed from: i */
    public float f60799i;

    /* renamed from: j */
    public long f60800j;

    /* renamed from: k */
    public float f60801k;

    /* renamed from: l */
    public int f60802l;

    /* renamed from: m */
    public int f60803m = 20;

    /* renamed from: n */
    public int f60804n = 150;

    public C19882c(int i, float f, long j, int i2, float f2) {
        this.f60798h = 16;
        this.f60799i = 0.3f;
        this.f60800j = 0L;
        this.f60801k = 0.01f;
        this.f60802l = 0;
        this.f60798h = i;
        if (Build.VERSION.SDK_INT >= 19) {
            this.f60798h = 32;
        }
        this.f60799i = f;
        this.f60800j = j;
        this.f60802l = i2;
        this.f60801k = f2;
    }
}
