package com.bumptech.glide.load.p279o.p280a0;

import android.graphics.Bitmap;
import com.bumptech.glide.p300t.C4030k;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.bumptech.glide.load.o.a0.c */
/* loaded from: classes.dex */
public class C3628c implements AbstractC3644l {

    /* renamed from: a */
    private final C3630b f14281a = new C3630b();

    /* renamed from: b */
    private final C3635h<C3629a, Bitmap> f14282b = new C3635h<>();

    /* renamed from: com.bumptech.glide.load.o.a0.c$a */
    /* loaded from: classes.dex */
    public static class C3629a implements AbstractC3645m {

        /* renamed from: a */
        private final C3630b f14283a;

        /* renamed from: b */
        private int f14284b;

        /* renamed from: c */
        private int f14285c;

        /* renamed from: d */
        private Bitmap.Config f14286d;

        public C3629a(C3630b c3630b) {
            this.f14283a = c3630b;
        }

        /* renamed from: a */
        public void m14823a(int i, int i2, Bitmap.Config config) {
            this.f14284b = i;
            this.f14285c = i2;
            this.f14286d = config;
        }

        public boolean equals(Object obj) {
            if (obj instanceof C3629a) {
                C3629a c3629a = (C3629a) obj;
                return this.f14284b == c3629a.f14284b && this.f14285c == c3629a.f14285c && this.f14286d == c3629a.f14286d;
            }
            return false;
        }

        public int hashCode() {
            int i = ((this.f14284b * 31) + this.f14285c) * 31;
            Bitmap.Config config = this.f14286d;
            return i + (config != null ? config.hashCode() : 0);
        }

        @Override // com.bumptech.glide.load.p279o.p280a0.AbstractC3645m
        public void offer() {
            this.f14283a.m14819c(this);
        }

        public String toString() {
            return C3628c.m14825g(this.f14284b, this.f14285c, this.f14286d);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.o.a0.c$b */
    /* loaded from: classes.dex */
    public static class C3630b extends AbstractC3631d<C3629a> {
        C3630b() {
        }

        @Override // com.bumptech.glide.load.p279o.p280a0.AbstractC3631d
        /* renamed from: d */
        public C3629a mo14752a() {
            return new C3629a(this);
        }

        /* renamed from: e */
        C3629a m14821e(int i, int i2, Bitmap.Config config) {
            C3629a m14820b = m14820b();
            m14820b.m14823a(i, i2, config);
            return m14820b;
        }
    }

    /* renamed from: g */
    static String m14825g(int i, int i2, Bitmap.Config config) {
        return "[" + i + "x" + i2 + "], " + config;
    }

    /* renamed from: h */
    private static String m14824h(Bitmap bitmap) {
        return m14825g(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig());
    }

    @Override // com.bumptech.glide.load.p279o.p280a0.AbstractC3644l
    /* renamed from: a */
    public Bitmap mo14764a() {
        return this.f14282b.m14811f();
    }

    @Override // com.bumptech.glide.load.p279o.p280a0.AbstractC3644l
    /* renamed from: b */
    public String mo14763b(int i, int i2, Bitmap.Config config) {
        return m14825g(i, i2, config);
    }

    @Override // com.bumptech.glide.load.p279o.p280a0.AbstractC3644l
    /* renamed from: c */
    public void mo14762c(Bitmap bitmap) {
        this.f14282b.m14813d(this.f14281a.m14821e(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig()), bitmap);
    }

    @Override // com.bumptech.glide.load.p279o.p280a0.AbstractC3644l
    /* renamed from: d */
    public Bitmap mo14761d(int i, int i2, Bitmap.Config config) {
        return this.f14282b.m14816a(this.f14281a.m14821e(i, i2, config));
    }

    @Override // com.bumptech.glide.load.p279o.p280a0.AbstractC3644l
    /* renamed from: e */
    public int mo14760e(Bitmap bitmap) {
        return C4030k.m13863h(bitmap);
    }

    @Override // com.bumptech.glide.load.p279o.p280a0.AbstractC3644l
    /* renamed from: f */
    public String mo14759f(Bitmap bitmap) {
        return m14824h(bitmap);
    }

    public String toString() {
        return "AttributeStrategy:\n  " + this.f14282b;
    }
}
