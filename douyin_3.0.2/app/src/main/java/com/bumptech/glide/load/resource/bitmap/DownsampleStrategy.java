package com.bumptech.glide.load.resource.bitmap;

import android.os.Build;
import com.bumptech.glide.load.Option;

/* loaded from: classes.dex */
public abstract class DownsampleStrategy {

    /* renamed from: a */
    public static final DownsampleStrategy f12128a = new C1922a();

    /* renamed from: b */
    public static final DownsampleStrategy f12129b = new C1923b();

    /* renamed from: c */
    public static final DownsampleStrategy f12130c = new C1926e();

    /* renamed from: d */
    public static final DownsampleStrategy f12131d = new C1924c();

    /* renamed from: e */
    public static final DownsampleStrategy f12132e = new C1925d();

    /* renamed from: f */
    public static final DownsampleStrategy f12133f = new C1927f();

    /* renamed from: g */
    public static final DownsampleStrategy f12134g = f12132e;

    /* renamed from: h */
    public static final Option<DownsampleStrategy> f12135h = Option.m25141a("com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy", f12134g);

    /* renamed from: i */
    static final boolean f12136i;

    /* loaded from: classes.dex */
    public enum SampleSizeRounding {
        MEMORY,
        QUALITY
    }

    /* renamed from: a */
    public abstract float mo24737a(int i, int i2, int i3, int i4);

    /* renamed from: b */
    public abstract SampleSizeRounding mo24736b(int i, int i2, int i3, int i4);

    static {
        f12136i = Build.VERSION.SDK_INT >= 19;
    }

    /* renamed from: com.bumptech.glide.load.resource.bitmap.DownsampleStrategy$e */
    /* loaded from: classes.dex */
    private static class C1926e extends DownsampleStrategy {
        C1926e() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        /* renamed from: a */
        public float mo24737a(int i, int i2, int i3, int i4) {
            if (f12136i) {
                return Math.min(i3 / i, i4 / i2);
            }
            int max = Math.max(i2 / i4, i / i3);
            if (max == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(max);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        /* renamed from: b */
        public SampleSizeRounding mo24736b(int i, int i2, int i3, int i4) {
            if (f12136i) {
                return SampleSizeRounding.QUALITY;
            }
            return SampleSizeRounding.MEMORY;
        }
    }

    /* renamed from: com.bumptech.glide.load.resource.bitmap.DownsampleStrategy$d */
    /* loaded from: classes.dex */
    private static class C1925d extends DownsampleStrategy {
        C1925d() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        /* renamed from: a */
        public float mo24737a(int i, int i2, int i3, int i4) {
            return Math.max(i3 / i, i4 / i2);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        /* renamed from: b */
        public SampleSizeRounding mo24736b(int i, int i2, int i3, int i4) {
            return SampleSizeRounding.QUALITY;
        }
    }

    /* renamed from: com.bumptech.glide.load.resource.bitmap.DownsampleStrategy$a */
    /* loaded from: classes.dex */
    private static class C1922a extends DownsampleStrategy {
        C1922a() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        /* renamed from: a */
        public float mo24737a(int i, int i2, int i3, int i4) {
            int min = Math.min(i2 / i4, i / i3);
            if (min == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(min);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        /* renamed from: b */
        public SampleSizeRounding mo24736b(int i, int i2, int i3, int i4) {
            return SampleSizeRounding.QUALITY;
        }
    }

    /* renamed from: com.bumptech.glide.load.resource.bitmap.DownsampleStrategy$b */
    /* loaded from: classes.dex */
    private static class C1923b extends DownsampleStrategy {
        C1923b() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        /* renamed from: a */
        public float mo24737a(int i, int i2, int i3, int i4) {
            int ceil = (int) Math.ceil(Math.max(i2 / i4, i / i3));
            int i5 = 1;
            int max = Math.max(1, Integer.highestOneBit(ceil));
            if (max >= ceil) {
                i5 = 0;
            }
            return 1.0f / (max << i5);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        /* renamed from: b */
        public SampleSizeRounding mo24736b(int i, int i2, int i3, int i4) {
            return SampleSizeRounding.MEMORY;
        }
    }

    /* renamed from: com.bumptech.glide.load.resource.bitmap.DownsampleStrategy$f */
    /* loaded from: classes.dex */
    private static class C1927f extends DownsampleStrategy {
        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        /* renamed from: a */
        public float mo24737a(int i, int i2, int i3, int i4) {
            return 1.0f;
        }

        C1927f() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        /* renamed from: b */
        public SampleSizeRounding mo24736b(int i, int i2, int i3, int i4) {
            return SampleSizeRounding.QUALITY;
        }
    }

    /* renamed from: com.bumptech.glide.load.resource.bitmap.DownsampleStrategy$c */
    /* loaded from: classes.dex */
    private static class C1924c extends DownsampleStrategy {
        C1924c() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        /* renamed from: a */
        public float mo24737a(int i, int i2, int i3, int i4) {
            return Math.min(1.0f, f12130c.mo24737a(i, i2, i3, i4));
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        /* renamed from: b */
        public SampleSizeRounding mo24736b(int i, int i2, int i3, int i4) {
            if (mo24737a(i, i2, i3, i4) == 1.0f) {
                return SampleSizeRounding.QUALITY;
            }
            return f12130c.mo24736b(i, i2, i3, i4);
        }
    }
}
