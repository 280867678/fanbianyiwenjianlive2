package d.b.a.q.r.c;

import d.b.a.q.j;

/* compiled from: DownsampleStrategy.java */
/* loaded from: classes.dex */
public abstract class n {
    public static final n FIT_CENTER = new e();
    public static final n CENTER_OUTSIDE = new d();
    public static final n AT_LEAST = new a();
    public static final n AT_MOST = new b();
    public static final n CENTER_INSIDE = new c();
    public static final n NONE = new f();
    public static final n DEFAULT = CENTER_OUTSIDE;
    public static final j<n> OPTION = j.a("com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy", DEFAULT);

    /* compiled from: DownsampleStrategy.java */
    /* loaded from: classes.dex */
    private static class a extends n {
        a() {
        }

        @Override // d.b.a.q.r.c.n
        public g a(int i2, int i3, int i4, int i5) {
            return g.QUALITY;
        }

        @Override // d.b.a.q.r.c.n
        public float b(int i2, int i3, int i4, int i5) {
            int min = Math.min(i3 / i5, i2 / i4);
            if (min == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(min);
        }
    }

    /* compiled from: DownsampleStrategy.java */
    /* loaded from: classes.dex */
    private static class b extends n {
        b() {
        }

        @Override // d.b.a.q.r.c.n
        public g a(int i2, int i3, int i4, int i5) {
            return g.MEMORY;
        }

        @Override // d.b.a.q.r.c.n
        public float b(int i2, int i3, int i4, int i5) {
            int ceil = (int) Math.ceil(Math.max(i3 / i5, i2 / i4));
            int i6 = 1;
            int max = Math.max(1, Integer.highestOneBit(ceil));
            if (max >= ceil) {
                i6 = 0;
            }
            return 1.0f / (max << i6);
        }
    }

    /* compiled from: DownsampleStrategy.java */
    /* loaded from: classes.dex */
    private static class c extends n {
        c() {
        }

        @Override // d.b.a.q.r.c.n
        public g a(int i2, int i3, int i4, int i5) {
            return g.QUALITY;
        }

        @Override // d.b.a.q.r.c.n
        public float b(int i2, int i3, int i4, int i5) {
            return Math.min(1.0f, n.FIT_CENTER.b(i2, i3, i4, i5));
        }
    }

    /* compiled from: DownsampleStrategy.java */
    /* loaded from: classes.dex */
    private static class d extends n {
        d() {
        }

        @Override // d.b.a.q.r.c.n
        public g a(int i2, int i3, int i4, int i5) {
            return g.QUALITY;
        }

        @Override // d.b.a.q.r.c.n
        public float b(int i2, int i3, int i4, int i5) {
            return Math.max(i4 / i2, i5 / i3);
        }
    }

    /* compiled from: DownsampleStrategy.java */
    /* loaded from: classes.dex */
    private static class e extends n {
        e() {
        }

        @Override // d.b.a.q.r.c.n
        public g a(int i2, int i3, int i4, int i5) {
            return g.QUALITY;
        }

        @Override // d.b.a.q.r.c.n
        public float b(int i2, int i3, int i4, int i5) {
            return Math.min(i4 / i2, i5 / i3);
        }
    }

    /* compiled from: DownsampleStrategy.java */
    /* loaded from: classes.dex */
    private static class f extends n {
        f() {
        }

        @Override // d.b.a.q.r.c.n
        public g a(int i2, int i3, int i4, int i5) {
            return g.QUALITY;
        }

        @Override // d.b.a.q.r.c.n
        public float b(int i2, int i3, int i4, int i5) {
            return 1.0f;
        }
    }

    /* compiled from: DownsampleStrategy.java */
    /* loaded from: classes.dex */
    public enum g {
        MEMORY,
        QUALITY
    }

    public abstract g a(int i2, int i3, int i4, int i5);

    public abstract float b(int i2, int i3, int i4, int i5);
}
