package com.bumptech.glide.load.resource.bitmap;

import android.os.Build;
import com.bumptech.glide.load.Option;

/* loaded from: classes.dex */
public abstract class DownsampleStrategy {

    /* renamed from: a */
    public static final DownsampleStrategy f13872a = new C2207a();

    /* renamed from: b */
    public static final DownsampleStrategy f13873b = new C2208b();

    /* renamed from: c */
    public static final DownsampleStrategy f13874c = new C2211e();

    /* renamed from: d */
    public static final DownsampleStrategy f13875d = new C2209c();

    /* renamed from: e */
    public static final DownsampleStrategy f13876e = new C2210d();

    /* renamed from: f */
    public static final DownsampleStrategy f13877f = new C2212f();

    /* renamed from: g */
    public static final DownsampleStrategy f13878g = f13876e;

    /* renamed from: h */
    public static final Option<DownsampleStrategy> f13879h = Option.m28274a("com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy", f13878g);

    /* renamed from: i */
    static final boolean f13880i;

    /* loaded from: classes.dex */
    public enum SampleSizeRounding {
        MEMORY,
        QUALITY
    }

    /* renamed from: a */
    public abstract float mo27870a(int i, int i2, int i3, int i4);

    /* renamed from: b */
    public abstract SampleSizeRounding mo27869b(int i, int i2, int i3, int i4);

    static {
        f13880i = Build.VERSION.SDK_INT >= 19;
    }

    /* renamed from: com.bumptech.glide.load.resource.bitmap.DownsampleStrategy$e */
    /* loaded from: classes.dex */
    private static class C2211e extends DownsampleStrategy {
        C2211e() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        /* renamed from: a */
        public float mo27870a(int i, int i2, int i3, int i4) {
            if (f13880i) {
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
        public SampleSizeRounding mo27869b(int i, int i2, int i3, int i4) {
            if (f13880i) {
                return SampleSizeRounding.QUALITY;
            }
            return SampleSizeRounding.MEMORY;
        }
    }

    /* renamed from: com.bumptech.glide.load.resource.bitmap.DownsampleStrategy$d */
    /* loaded from: classes.dex */
    private static class C2210d extends DownsampleStrategy {
        C2210d() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        /* renamed from: a */
        public float mo27870a(int i, int i2, int i3, int i4) {
            return Math.max(i3 / i, i4 / i2);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        /* renamed from: b */
        public SampleSizeRounding mo27869b(int i, int i2, int i3, int i4) {
            return SampleSizeRounding.QUALITY;
        }
    }

    /* renamed from: com.bumptech.glide.load.resource.bitmap.DownsampleStrategy$a */
    /* loaded from: classes.dex */
    private static class C2207a extends DownsampleStrategy {
        C2207a() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        /* renamed from: a */
        public float mo27870a(int i, int i2, int i3, int i4) {
            int min = Math.min(i2 / i4, i / i3);
            if (min == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(min);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        /* renamed from: b */
        public SampleSizeRounding mo27869b(int i, int i2, int i3, int i4) {
            return SampleSizeRounding.QUALITY;
        }
    }

    /* renamed from: com.bumptech.glide.load.resource.bitmap.DownsampleStrategy$b */
    /* loaded from: classes.dex */
    private static class C2208b extends DownsampleStrategy {
        C2208b() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        /* renamed from: a */
        public float mo27870a(int i, int i2, int i3, int i4) {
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
        public SampleSizeRounding mo27869b(int i, int i2, int i3, int i4) {
            return SampleSizeRounding.MEMORY;
        }
    }

    /* renamed from: com.bumptech.glide.load.resource.bitmap.DownsampleStrategy$f */
    /* loaded from: classes.dex */
    private static class C2212f extends DownsampleStrategy {
        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        /* renamed from: a */
        public float mo27870a(int i, int i2, int i3, int i4) {
            return 1.0f;
        }

        C2212f() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        /* renamed from: b */
        public SampleSizeRounding mo27869b(int i, int i2, int i3, int i4) {
            return SampleSizeRounding.QUALITY;
        }
    }

    /* renamed from: com.bumptech.glide.load.resource.bitmap.DownsampleStrategy$c */
    /* loaded from: classes.dex */
    private static class C2209c extends DownsampleStrategy {
        C2209c() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        /* renamed from: a */
        public float mo27870a(int i, int i2, int i3, int i4) {
            return Math.min(1.0f, f13874c.mo27870a(i, i2, i3, i4));
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        /* renamed from: b */
        public SampleSizeRounding mo27869b(int i, int i2, int i3, int i4) {
            if (mo27870a(i, i2, i3, i4) == 1.0f) {
                return SampleSizeRounding.QUALITY;
            }
            return f13874c.mo27869b(i, i2, i3, i4);
        }
    }
}
