package com.bumptech.glide.load.p274o.p275a0;

import android.graphics.Bitmap;
import com.bumptech.glide.p295t.C3957k;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.bumptech.glide.load.o.a0.c */
/* loaded from: classes.dex */
public class C3555c implements AbstractC3571l {

    /* renamed from: a */
    private final C3557b f14108a = new C3557b();

    /* renamed from: b */
    private final C3562h<C3556a, Bitmap> f14109b = new C3562h<>();

    /* renamed from: com.bumptech.glide.load.o.a0.c$a */
    /* loaded from: classes.dex */
    public static class C3556a implements AbstractC3572m {

        /* renamed from: a */
        private final C3557b f14110a;

        /* renamed from: b */
        private int f14111b;

        /* renamed from: c */
        private int f14112c;

        /* renamed from: d */
        private Bitmap.Config f14113d;

        public C3556a(C3557b c3557b) {
            this.f14110a = c3557b;
        }

        /* renamed from: a */
        public void m13912a(int i, int i2, Bitmap.Config config) {
            this.f14111b = i;
            this.f14112c = i2;
            this.f14113d = config;
        }

        public boolean equals(Object obj) {
            if (obj instanceof C3556a) {
                C3556a c3556a = (C3556a) obj;
                return this.f14111b == c3556a.f14111b && this.f14112c == c3556a.f14112c && this.f14113d == c3556a.f14113d;
            }
            return false;
        }

        public int hashCode() {
            int i = ((this.f14111b * 31) + this.f14112c) * 31;
            Bitmap.Config config = this.f14113d;
            return i + (config != null ? config.hashCode() : 0);
        }

        @Override // com.bumptech.glide.load.p274o.p275a0.AbstractC3572m
        public void offer() {
            this.f14110a.m13908c(this);
        }

        public String toString() {
            return C3555c.m13914g(this.f14111b, this.f14112c, this.f14113d);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.o.a0.c$b */
    /* loaded from: classes.dex */
    public static class C3557b extends AbstractC3558d<C3556a> {
        C3557b() {
        }

        @Override // com.bumptech.glide.load.p274o.p275a0.AbstractC3558d
        /* renamed from: d */
        public C3556a mo13841a() {
            return new C3556a(this);
        }

        /* renamed from: e */
        C3556a m13910e(int i, int i2, Bitmap.Config config) {
            C3556a m13909b = m13909b();
            m13909b.m13912a(i, i2, config);
            return m13909b;
        }
    }

    /* renamed from: g */
    static String m13914g(int i, int i2, Bitmap.Config config) {
        return "[" + i + "x" + i2 + "], " + config;
    }

    /* renamed from: h */
    private static String m13913h(Bitmap bitmap) {
        return m13914g(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig());
    }

    @Override // com.bumptech.glide.load.p274o.p275a0.AbstractC3571l
    /* renamed from: a */
    public Bitmap mo13853a() {
        return this.f14109b.m13900f();
    }

    @Override // com.bumptech.glide.load.p274o.p275a0.AbstractC3571l
    /* renamed from: b */
    public String mo13852b(int i, int i2, Bitmap.Config config) {
        return m13914g(i, i2, config);
    }

    @Override // com.bumptech.glide.load.p274o.p275a0.AbstractC3571l
    /* renamed from: c */
    public void mo13851c(Bitmap bitmap) {
        this.f14109b.m13902d(this.f14108a.m13910e(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig()), bitmap);
    }

    @Override // com.bumptech.glide.load.p274o.p275a0.AbstractC3571l
    /* renamed from: d */
    public Bitmap mo13850d(int i, int i2, Bitmap.Config config) {
        return this.f14109b.m13905a(this.f14108a.m13910e(i, i2, config));
    }

    @Override // com.bumptech.glide.load.p274o.p275a0.AbstractC3571l
    /* renamed from: e */
    public int mo13849e(Bitmap bitmap) {
        return C3957k.m12952h(bitmap);
    }

    @Override // com.bumptech.glide.load.p274o.p275a0.AbstractC3571l
    /* renamed from: f */
    public String mo13848f(Bitmap bitmap) {
        return m13913h(bitmap);
    }

    public String toString() {
        return "AttributeStrategy:\n  " + this.f14109b;
    }
}
