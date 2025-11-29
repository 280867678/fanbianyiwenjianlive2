package com.bumptech.glide.load.p252d.p253a;

import com.bumptech.glide.load.Option;

/* renamed from: com.bumptech.glide.load.d.a.k */
/* loaded from: classes.dex */
public abstract class DownsampleStrategy {

    /* renamed from: a */
    public static final DownsampleStrategy f14211a = new C2875e();

    /* renamed from: b */
    public static final DownsampleStrategy f14212b = new C2874d();

    /* renamed from: c */
    public static final DownsampleStrategy f14213c = new C2871a();

    /* renamed from: d */
    public static final DownsampleStrategy f14214d = new C2872b();

    /* renamed from: e */
    public static final DownsampleStrategy f14215e = new C2873c();

    /* renamed from: f */
    public static final DownsampleStrategy f14216f = new C2876f();

    /* renamed from: g */
    public static final DownsampleStrategy f14217g = f14212b;

    /* renamed from: h */
    public static final Option<DownsampleStrategy> f14218h = Option.m10484a("com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy", f14217g);

    /* compiled from: DownsampleStrategy.java */
    /* renamed from: com.bumptech.glide.load.d.a.k$g */
    /* loaded from: classes.dex */
    public enum EnumC2877g {
        MEMORY,
        QUALITY
    }

    /* renamed from: a */
    public abstract float mo10666a(int i, int i2, int i3, int i4);

    /* renamed from: b */
    public abstract EnumC2877g mo10665b(int i, int i2, int i3, int i4);

    /* compiled from: DownsampleStrategy.java */
    /* renamed from: com.bumptech.glide.load.d.a.k$e */
    /* loaded from: classes.dex */
    private static class C2875e extends DownsampleStrategy {
        C2875e() {
        }

        @Override // com.bumptech.glide.load.p252d.p253a.DownsampleStrategy
        /* renamed from: a */
        public float mo10666a(int i, int i2, int i3, int i4) {
            return Math.min(i3 / i, i4 / i2);
        }

        @Override // com.bumptech.glide.load.p252d.p253a.DownsampleStrategy
        /* renamed from: b */
        public EnumC2877g mo10665b(int i, int i2, int i3, int i4) {
            return EnumC2877g.QUALITY;
        }
    }

    /* compiled from: DownsampleStrategy.java */
    /* renamed from: com.bumptech.glide.load.d.a.k$d */
    /* loaded from: classes.dex */
    private static class C2874d extends DownsampleStrategy {
        C2874d() {
        }

        @Override // com.bumptech.glide.load.p252d.p253a.DownsampleStrategy
        /* renamed from: a */
        public float mo10666a(int i, int i2, int i3, int i4) {
            return Math.max(i3 / i, i4 / i2);
        }

        @Override // com.bumptech.glide.load.p252d.p253a.DownsampleStrategy
        /* renamed from: b */
        public EnumC2877g mo10665b(int i, int i2, int i3, int i4) {
            return EnumC2877g.QUALITY;
        }
    }

    /* compiled from: DownsampleStrategy.java */
    /* renamed from: com.bumptech.glide.load.d.a.k$a */
    /* loaded from: classes.dex */
    private static class C2871a extends DownsampleStrategy {
        C2871a() {
        }

        @Override // com.bumptech.glide.load.p252d.p253a.DownsampleStrategy
        /* renamed from: a */
        public float mo10666a(int i, int i2, int i3, int i4) {
            int min = Math.min(i2 / i4, i / i3);
            if (min == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(min);
        }

        @Override // com.bumptech.glide.load.p252d.p253a.DownsampleStrategy
        /* renamed from: b */
        public EnumC2877g mo10665b(int i, int i2, int i3, int i4) {
            return EnumC2877g.QUALITY;
        }
    }

    /* compiled from: DownsampleStrategy.java */
    /* renamed from: com.bumptech.glide.load.d.a.k$b */
    /* loaded from: classes.dex */
    private static class C2872b extends DownsampleStrategy {
        C2872b() {
        }

        @Override // com.bumptech.glide.load.p252d.p253a.DownsampleStrategy
        /* renamed from: a */
        public float mo10666a(int i, int i2, int i3, int i4) {
            int ceil = (int) Math.ceil(Math.max(i2 / i4, i / i3));
            int i5 = 1;
            int max = Math.max(1, Integer.highestOneBit(ceil));
            if (max >= ceil) {
                i5 = 0;
            }
            return 1.0f / (max << i5);
        }

        @Override // com.bumptech.glide.load.p252d.p253a.DownsampleStrategy
        /* renamed from: b */
        public EnumC2877g mo10665b(int i, int i2, int i3, int i4) {
            return EnumC2877g.MEMORY;
        }
    }

    /* compiled from: DownsampleStrategy.java */
    /* renamed from: com.bumptech.glide.load.d.a.k$f */
    /* loaded from: classes.dex */
    private static class C2876f extends DownsampleStrategy {
        @Override // com.bumptech.glide.load.p252d.p253a.DownsampleStrategy
        /* renamed from: a */
        public float mo10666a(int i, int i2, int i3, int i4) {
            return 1.0f;
        }

        C2876f() {
        }

        @Override // com.bumptech.glide.load.p252d.p253a.DownsampleStrategy
        /* renamed from: b */
        public EnumC2877g mo10665b(int i, int i2, int i3, int i4) {
            return EnumC2877g.QUALITY;
        }
    }

    /* compiled from: DownsampleStrategy.java */
    /* renamed from: com.bumptech.glide.load.d.a.k$c */
    /* loaded from: classes.dex */
    private static class C2873c extends DownsampleStrategy {
        C2873c() {
        }

        @Override // com.bumptech.glide.load.p252d.p253a.DownsampleStrategy
        /* renamed from: a */
        public float mo10666a(int i, int i2, int i3, int i4) {
            return Math.min(1.0f, f14211a.mo10666a(i, i2, i3, i4));
        }

        @Override // com.bumptech.glide.load.p252d.p253a.DownsampleStrategy
        /* renamed from: b */
        public EnumC2877g mo10665b(int i, int i2, int i3, int i4) {
            return EnumC2877g.QUALITY;
        }
    }
}
