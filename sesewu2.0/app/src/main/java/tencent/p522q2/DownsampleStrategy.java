package tencent.p522q2;

import tencent.p212g2.Option;

/* renamed from: tencent.q2.m */
/* loaded from: classes.dex */
public abstract class DownsampleStrategy {

    /* renamed from: c */
    public static final DownsampleStrategy f17595c;

    /* renamed from: e */
    public static final DownsampleStrategy f17597e;

    /* renamed from: f */
    public static final Option<DownsampleStrategy> f17598f;

    /* renamed from: a */
    public static final DownsampleStrategy f17593a = new C4445c();

    /* renamed from: b */
    public static final DownsampleStrategy f17594b = new C4443a();

    /* renamed from: d */
    public static final DownsampleStrategy f17596d = new C4446d();

    /* renamed from: g */
    public static final boolean f17599g = true;

    /* compiled from: DownsampleStrategy.java */
    /* renamed from: tencent.q2.m$a */
    /* loaded from: classes.dex */
    public static class C4443a extends DownsampleStrategy {
        @Override // tencent.p522q2.DownsampleStrategy
        /* renamed from: a */
        public EnumC4447e mo4766a(int i, int i2, int i3, int i4) {
            EnumC4447e eVar = EnumC4447e.QUALITY;
            return (mo4765b(i, i2, i3, i4) != 1.0f && !DownsampleStrategy.f17599g) ? EnumC4447e.MEMORY : eVar;
        }

        @Override // tencent.p522q2.DownsampleStrategy
        /* renamed from: b */
        public float mo4765b(int i, int i2, int i3, int i4) {
            return Math.min(1.0f, DownsampleStrategy.f17593a.mo4765b(i, i2, i3, i4));
        }
    }

    /* compiled from: DownsampleStrategy.java */
    /* renamed from: tencent.q2.m$b */
    /* loaded from: classes.dex */
    public static class C4444b extends DownsampleStrategy {
        @Override // tencent.p522q2.DownsampleStrategy
        /* renamed from: a */
        public EnumC4447e mo4766a(int i, int i2, int i3, int i4) {
            return EnumC4447e.QUALITY;
        }

        @Override // tencent.p522q2.DownsampleStrategy
        /* renamed from: b */
        public float mo4765b(int i, int i2, int i3, int i4) {
            return Math.max(i3 / i, i4 / i2);
        }
    }

    /* compiled from: DownsampleStrategy.java */
    /* renamed from: tencent.q2.m$c */
    /* loaded from: classes.dex */
    public static class C4445c extends DownsampleStrategy {
        @Override // tencent.p522q2.DownsampleStrategy
        /* renamed from: a */
        public EnumC4447e mo4766a(int i, int i2, int i3, int i4) {
            if (DownsampleStrategy.f17599g) {
                return EnumC4447e.QUALITY;
            }
            return EnumC4447e.MEMORY;
        }

        @Override // tencent.p522q2.DownsampleStrategy
        /* renamed from: b */
        public float mo4765b(int i, int i2, int i3, int i4) {
            if (DownsampleStrategy.f17599g) {
                return Math.min(i3 / i, i4 / i2);
            }
            int max = Math.max(i2 / i4, i / i3);
            if (max == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(max);
        }
    }

    /* compiled from: DownsampleStrategy.java */
    /* renamed from: tencent.q2.m$d */
    /* loaded from: classes.dex */
    public static class C4446d extends DownsampleStrategy {
        @Override // tencent.p522q2.DownsampleStrategy
        /* renamed from: a */
        public EnumC4447e mo4766a(int i, int i2, int i3, int i4) {
            return EnumC4447e.QUALITY;
        }

        @Override // tencent.p522q2.DownsampleStrategy
        /* renamed from: b */
        public float mo4765b(int i, int i2, int i3, int i4) {
            return 1.0f;
        }
    }

    /* compiled from: DownsampleStrategy.java */
    /* renamed from: tencent.q2.m$e */
    /* loaded from: classes.dex */
    public enum EnumC4447e {
        MEMORY,
        QUALITY
    }

    static {
        C4444b bVar = new C4444b();
        f17595c = bVar;
        f17597e = bVar;
        f17598f = Option.m8493a("com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy", bVar);
    }

    /* renamed from: a */
    public abstract EnumC4447e mo4766a(int i, int i2, int i3, int i4);

    /* renamed from: b */
    public abstract float mo4765b(int i, int i2, int i3, int i4);
}
