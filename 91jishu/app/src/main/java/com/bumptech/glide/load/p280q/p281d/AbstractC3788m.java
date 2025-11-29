package com.bumptech.glide.load.p280q.p281d;

import android.os.Build;
import com.bumptech.glide.load.C3539i;

/* renamed from: com.bumptech.glide.load.q.d.m */
/* loaded from: classes.dex */
public abstract class AbstractC3788m {

    /* renamed from: e */
    public static final AbstractC3788m f14578e;

    /* renamed from: g */
    public static final AbstractC3788m f14580g;

    /* renamed from: h */
    public static final C3539i<AbstractC3788m> f14581h;

    /* renamed from: i */
    static final boolean f14582i;

    /* renamed from: a */
    public static final AbstractC3788m f14574a = new C3789a();

    /* renamed from: b */
    public static final AbstractC3788m f14575b = new C3790b();

    /* renamed from: c */
    public static final AbstractC3788m f14576c = new C3793e();

    /* renamed from: d */
    public static final AbstractC3788m f14577d = new C3791c();

    /* renamed from: f */
    public static final AbstractC3788m f14579f = new C3794f();

    /* renamed from: com.bumptech.glide.load.q.d.m$a */
    /* loaded from: classes.dex */
    private static class C3789a extends AbstractC3788m {
        C3789a() {
        }

        @Override // com.bumptech.glide.load.p280q.p281d.AbstractC3788m
        /* renamed from: a */
        public EnumC3795g mo13488a(int i, int i2, int i3, int i4) {
            return EnumC3795g.QUALITY;
        }

        @Override // com.bumptech.glide.load.p280q.p281d.AbstractC3788m
        /* renamed from: b */
        public float mo13487b(int i, int i2, int i3, int i4) {
            int min = Math.min(i2 / i4, i / i3);
            if (min == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(min);
        }
    }

    /* renamed from: com.bumptech.glide.load.q.d.m$b */
    /* loaded from: classes.dex */
    private static class C3790b extends AbstractC3788m {
        C3790b() {
        }

        @Override // com.bumptech.glide.load.p280q.p281d.AbstractC3788m
        /* renamed from: a */
        public EnumC3795g mo13488a(int i, int i2, int i3, int i4) {
            return EnumC3795g.MEMORY;
        }

        @Override // com.bumptech.glide.load.p280q.p281d.AbstractC3788m
        /* renamed from: b */
        public float mo13487b(int i, int i2, int i3, int i4) {
            int ceil = (int) Math.ceil(Math.max(i2 / i4, i / i3));
            int i5 = 1;
            int max = Math.max(1, Integer.highestOneBit(ceil));
            if (max >= ceil) {
                i5 = 0;
            }
            return 1.0f / (max << i5);
        }
    }

    /* renamed from: com.bumptech.glide.load.q.d.m$c */
    /* loaded from: classes.dex */
    private static class C3791c extends AbstractC3788m {
        C3791c() {
        }

        @Override // com.bumptech.glide.load.p280q.p281d.AbstractC3788m
        /* renamed from: a */
        public EnumC3795g mo13488a(int i, int i2, int i3, int i4) {
            return mo13487b(i, i2, i3, i4) == 1.0f ? EnumC3795g.QUALITY : AbstractC3788m.f14576c.mo13488a(i, i2, i3, i4);
        }

        @Override // com.bumptech.glide.load.p280q.p281d.AbstractC3788m
        /* renamed from: b */
        public float mo13487b(int i, int i2, int i3, int i4) {
            return Math.min(1.0f, AbstractC3788m.f14576c.mo13487b(i, i2, i3, i4));
        }
    }

    /* renamed from: com.bumptech.glide.load.q.d.m$d */
    /* loaded from: classes.dex */
    private static class C3792d extends AbstractC3788m {
        C3792d() {
        }

        @Override // com.bumptech.glide.load.p280q.p281d.AbstractC3788m
        /* renamed from: a */
        public EnumC3795g mo13488a(int i, int i2, int i3, int i4) {
            return EnumC3795g.QUALITY;
        }

        @Override // com.bumptech.glide.load.p280q.p281d.AbstractC3788m
        /* renamed from: b */
        public float mo13487b(int i, int i2, int i3, int i4) {
            return Math.max(i3 / i, i4 / i2);
        }
    }

    /* renamed from: com.bumptech.glide.load.q.d.m$e */
    /* loaded from: classes.dex */
    private static class C3793e extends AbstractC3788m {
        C3793e() {
        }

        @Override // com.bumptech.glide.load.p280q.p281d.AbstractC3788m
        /* renamed from: a */
        public EnumC3795g mo13488a(int i, int i2, int i3, int i4) {
            return AbstractC3788m.f14582i ? EnumC3795g.QUALITY : EnumC3795g.MEMORY;
        }

        @Override // com.bumptech.glide.load.p280q.p281d.AbstractC3788m
        /* renamed from: b */
        public float mo13487b(int i, int i2, int i3, int i4) {
            if (AbstractC3788m.f14582i) {
                return Math.min(i3 / i, i4 / i2);
            }
            int max = Math.max(i2 / i4, i / i3);
            if (max != 0) {
                return 1.0f / Integer.highestOneBit(max);
            }
            return 1.0f;
        }
    }

    /* renamed from: com.bumptech.glide.load.q.d.m$f */
    /* loaded from: classes.dex */
    private static class C3794f extends AbstractC3788m {
        C3794f() {
        }

        @Override // com.bumptech.glide.load.p280q.p281d.AbstractC3788m
        /* renamed from: a */
        public EnumC3795g mo13488a(int i, int i2, int i3, int i4) {
            return EnumC3795g.QUALITY;
        }

        @Override // com.bumptech.glide.load.p280q.p281d.AbstractC3788m
        /* renamed from: b */
        public float mo13487b(int i, int i2, int i3, int i4) {
            return 1.0f;
        }
    }

    /* renamed from: com.bumptech.glide.load.q.d.m$g */
    /* loaded from: classes.dex */
    public enum EnumC3795g {
        MEMORY,
        QUALITY
    }

    static {
        C3792d c3792d = new C3792d();
        f14578e = c3792d;
        f14580g = c3792d;
        f14581h = C3539i.m13928f("com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy", c3792d);
        f14582i = Build.VERSION.SDK_INT >= 19;
    }

    /* renamed from: a */
    public abstract EnumC3795g mo13488a(int i, int i2, int i3, int i4);

    /* renamed from: b */
    public abstract float mo13487b(int i, int i2, int i3, int i4);
}
