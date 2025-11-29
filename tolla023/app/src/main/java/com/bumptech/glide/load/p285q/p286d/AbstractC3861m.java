package com.bumptech.glide.load.p285q.p286d;

import android.os.Build;
import com.bumptech.glide.load.C3612i;

/* renamed from: com.bumptech.glide.load.q.d.m */
/* loaded from: classes.dex */
public abstract class AbstractC3861m {

    /* renamed from: e */
    public static final AbstractC3861m f14751e;

    /* renamed from: g */
    public static final AbstractC3861m f14753g;

    /* renamed from: h */
    public static final C3612i<AbstractC3861m> f14754h;

    /* renamed from: i */
    static final boolean f14755i;

    /* renamed from: a */
    public static final AbstractC3861m f14747a = new C3862a();

    /* renamed from: b */
    public static final AbstractC3861m f14748b = new C3863b();

    /* renamed from: c */
    public static final AbstractC3861m f14749c = new C3866e();

    /* renamed from: d */
    public static final AbstractC3861m f14750d = new C3864c();

    /* renamed from: f */
    public static final AbstractC3861m f14752f = new C3867f();

    /* renamed from: com.bumptech.glide.load.q.d.m$a */
    /* loaded from: classes.dex */
    private static class C3862a extends AbstractC3861m {
        C3862a() {
        }

        @Override // com.bumptech.glide.load.p285q.p286d.AbstractC3861m
        /* renamed from: a */
        public EnumC3868g mo14399a(int i, int i2, int i3, int i4) {
            return EnumC3868g.QUALITY;
        }

        @Override // com.bumptech.glide.load.p285q.p286d.AbstractC3861m
        /* renamed from: b */
        public float mo14398b(int i, int i2, int i3, int i4) {
            int min = Math.min(i2 / i4, i / i3);
            if (min == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(min);
        }
    }

    /* renamed from: com.bumptech.glide.load.q.d.m$b */
    /* loaded from: classes.dex */
    private static class C3863b extends AbstractC3861m {
        C3863b() {
        }

        @Override // com.bumptech.glide.load.p285q.p286d.AbstractC3861m
        /* renamed from: a */
        public EnumC3868g mo14399a(int i, int i2, int i3, int i4) {
            return EnumC3868g.MEMORY;
        }

        @Override // com.bumptech.glide.load.p285q.p286d.AbstractC3861m
        /* renamed from: b */
        public float mo14398b(int i, int i2, int i3, int i4) {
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
    private static class C3864c extends AbstractC3861m {
        C3864c() {
        }

        @Override // com.bumptech.glide.load.p285q.p286d.AbstractC3861m
        /* renamed from: a */
        public EnumC3868g mo14399a(int i, int i2, int i3, int i4) {
            return mo14398b(i, i2, i3, i4) == 1.0f ? EnumC3868g.QUALITY : AbstractC3861m.f14749c.mo14399a(i, i2, i3, i4);
        }

        @Override // com.bumptech.glide.load.p285q.p286d.AbstractC3861m
        /* renamed from: b */
        public float mo14398b(int i, int i2, int i3, int i4) {
            return Math.min(1.0f, AbstractC3861m.f14749c.mo14398b(i, i2, i3, i4));
        }
    }

    /* renamed from: com.bumptech.glide.load.q.d.m$d */
    /* loaded from: classes.dex */
    private static class C3865d extends AbstractC3861m {
        C3865d() {
        }

        @Override // com.bumptech.glide.load.p285q.p286d.AbstractC3861m
        /* renamed from: a */
        public EnumC3868g mo14399a(int i, int i2, int i3, int i4) {
            return EnumC3868g.QUALITY;
        }

        @Override // com.bumptech.glide.load.p285q.p286d.AbstractC3861m
        /* renamed from: b */
        public float mo14398b(int i, int i2, int i3, int i4) {
            return Math.max(i3 / i, i4 / i2);
        }
    }

    /* renamed from: com.bumptech.glide.load.q.d.m$e */
    /* loaded from: classes.dex */
    private static class C3866e extends AbstractC3861m {
        C3866e() {
        }

        @Override // com.bumptech.glide.load.p285q.p286d.AbstractC3861m
        /* renamed from: a */
        public EnumC3868g mo14399a(int i, int i2, int i3, int i4) {
            return AbstractC3861m.f14755i ? EnumC3868g.QUALITY : EnumC3868g.MEMORY;
        }

        @Override // com.bumptech.glide.load.p285q.p286d.AbstractC3861m
        /* renamed from: b */
        public float mo14398b(int i, int i2, int i3, int i4) {
            if (AbstractC3861m.f14755i) {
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
    private static class C3867f extends AbstractC3861m {
        C3867f() {
        }

        @Override // com.bumptech.glide.load.p285q.p286d.AbstractC3861m
        /* renamed from: a */
        public EnumC3868g mo14399a(int i, int i2, int i3, int i4) {
            return EnumC3868g.QUALITY;
        }

        @Override // com.bumptech.glide.load.p285q.p286d.AbstractC3861m
        /* renamed from: b */
        public float mo14398b(int i, int i2, int i3, int i4) {
            return 1.0f;
        }
    }

    /* renamed from: com.bumptech.glide.load.q.d.m$g */
    /* loaded from: classes.dex */
    public enum EnumC3868g {
        MEMORY,
        QUALITY
    }

    static {
        C3865d c3865d = new C3865d();
        f14751e = c3865d;
        f14753g = c3865d;
        f14754h = C3612i.m14839f("com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy", c3865d);
        f14755i = Build.VERSION.SDK_INT >= 19;
    }

    /* renamed from: a */
    public abstract EnumC3868g mo14399a(int i, int i2, int i3, int i4);

    /* renamed from: b */
    public abstract float mo14398b(int i, int i2, int i3, int i4);
}
