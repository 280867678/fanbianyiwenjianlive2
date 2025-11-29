package master.flame.danmaku.danmaku.model.android;

import android.os.Build;

/* compiled from: CachingPolicy.java */
/* loaded from: classes2.dex */
public class c {
    public static final c h = new c(16, 0.3f, 0, 50, 0.01f);
    public static final c i = h;
    public int a;
    public float b;
    public long c;
    public float d;
    public int e;
    public int f = 20;
    public int g = 150;

    static {
        new c(16, 0.5f, -1L, 50, 0.005f);
    }

    public c(int i2, float f, long j, int i3, float f2) {
        this.a = 16;
        this.b = 0.3f;
        this.c = 0L;
        this.d = 0.01f;
        this.e = 0;
        this.a = i2;
        if (Build.VERSION.SDK_INT >= 19) {
            this.a = 32;
        }
        this.b = f;
        this.c = j;
        this.e = i3;
        this.d = f2;
    }
}
