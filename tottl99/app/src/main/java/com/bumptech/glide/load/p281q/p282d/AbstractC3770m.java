package com.bumptech.glide.load.p281q.p282d;

import android.os.Build;
import com.bumptech.glide.load.C3521i;

/* renamed from: com.bumptech.glide.load.q.d.m */
/* loaded from: classes.dex */
public abstract class AbstractC3770m {

    /* renamed from: e */
    public static final AbstractC3770m f14572e;

    /* renamed from: g */
    public static final AbstractC3770m f14574g;

    /* renamed from: h */
    public static final C3521i<AbstractC3770m> f14575h;

    /* renamed from: i */
    static final boolean f14576i;

    /* renamed from: a */
    public static final AbstractC3770m f14568a = new C3771a();

    /* renamed from: b */
    public static final AbstractC3770m f14569b = new C3772b();

    /* renamed from: c */
    public static final AbstractC3770m f14570c = new C3775e();

    /* renamed from: d */
    public static final AbstractC3770m f14571d = new C3773c();

    /* renamed from: f */
    public static final AbstractC3770m f14573f = new C3776f();

    /* renamed from: com.bumptech.glide.load.q.d.m$a */
    /* loaded from: classes.dex */
    private static class C3771a extends AbstractC3770m {
        C3771a() {
        }

        @Override // com.bumptech.glide.load.p281q.p282d.AbstractC3770m
        /* renamed from: a */
        public EnumC3777g mo13383a(int i, int i2, int i3, int i4) {
            return EnumC3777g.QUALITY;
        }

        @Override // com.bumptech.glide.load.p281q.p282d.AbstractC3770m
        /* renamed from: b */
        public float mo13384b(int i, int i2, int i3, int i4) {
            int min = Math.min(i2 / i4, i / i3);
            if (min == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(min);
        }
    }

    /* renamed from: com.bumptech.glide.load.q.d.m$b */
    /* loaded from: classes.dex */
    private static class C3772b extends AbstractC3770m {
        C3772b() {
        }

        @Override // com.bumptech.glide.load.p281q.p282d.AbstractC3770m
        /* renamed from: a */
        public EnumC3777g mo13383a(int i, int i2, int i3, int i4) {
            return EnumC3777g.MEMORY;
        }

        @Override // com.bumptech.glide.load.p281q.p282d.AbstractC3770m
        /* renamed from: b */
        public float mo13384b(int i, int i2, int i3, int i4) {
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
    private static class C3773c extends AbstractC3770m {
        C3773c() {
        }

        @Override // com.bumptech.glide.load.p281q.p282d.AbstractC3770m
        /* renamed from: a */
        public EnumC3777g mo13383a(int i, int i2, int i3, int i4) {
            return mo13384b(i, i2, i3, i4) == 1.0f ? EnumC3777g.QUALITY : AbstractC3770m.f14570c.mo13383a(i, i2, i3, i4);
        }

        @Override // com.bumptech.glide.load.p281q.p282d.AbstractC3770m
        /* renamed from: b */
        public float mo13384b(int i, int i2, int i3, int i4) {
            return Math.min(1.0f, AbstractC3770m.f14570c.mo13384b(i, i2, i3, i4));
        }
    }

    /* renamed from: com.bumptech.glide.load.q.d.m$d */
    /* loaded from: classes.dex */
    private static class C3774d extends AbstractC3770m {
        C3774d() {
        }

        @Override // com.bumptech.glide.load.p281q.p282d.AbstractC3770m
        /* renamed from: a */
        public EnumC3777g mo13383a(int i, int i2, int i3, int i4) {
            return EnumC3777g.QUALITY;
        }

        @Override // com.bumptech.glide.load.p281q.p282d.AbstractC3770m
        /* renamed from: b */
        public float mo13384b(int i, int i2, int i3, int i4) {
            return Math.max(i3 / i, i4 / i2);
        }
    }

    /* renamed from: com.bumptech.glide.load.q.d.m$e */
    /* loaded from: classes.dex */
    private static class C3775e extends AbstractC3770m {
        C3775e() {
        }

        @Override // com.bumptech.glide.load.p281q.p282d.AbstractC3770m
        /* renamed from: a */
        public EnumC3777g mo13383a(int i, int i2, int i3, int i4) {
            return AbstractC3770m.f14576i ? EnumC3777g.QUALITY : EnumC3777g.MEMORY;
        }

        @Override // com.bumptech.glide.load.p281q.p282d.AbstractC3770m
        /* renamed from: b */
        public float mo13384b(int i, int i2, int i3, int i4) {
            if (AbstractC3770m.f14576i) {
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
    private static class C3776f extends AbstractC3770m {
        C3776f() {
        }

        @Override // com.bumptech.glide.load.p281q.p282d.AbstractC3770m
        /* renamed from: a */
        public EnumC3777g mo13383a(int i, int i2, int i3, int i4) {
            return EnumC3777g.QUALITY;
        }

        @Override // com.bumptech.glide.load.p281q.p282d.AbstractC3770m
        /* renamed from: b */
        public float mo13384b(int i, int i2, int i3, int i4) {
            return 1.0f;
        }
    }

    /* renamed from: com.bumptech.glide.load.q.d.m$g */
    /* loaded from: classes.dex */
    public enum EnumC3777g {
        MEMORY,
        QUALITY
    }

    static {
        C3774d c3774d = new C3774d();
        f14572e = c3774d;
        f14574g = c3774d;
        f14575h = C3521i.m16026f("com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy", c3774d);
        f14576i = Build.VERSION.SDK_INT >= 19;
    }

    /* renamed from: a */
    public abstract EnumC3777g mo13383a(int i, int i2, int i3, int i4);

    /* renamed from: b */
    public abstract float mo13384b(int i, int i2, int i3, int i4);
}
