package com.bumptech.glide.load.p275o.p276a0;

import android.graphics.Bitmap;
import com.bumptech.glide.p296t.C3939k;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.bumptech.glide.load.o.a0.c */
/* loaded from: classes.dex */
public class C3537c implements AbstractC3553l {

    /* renamed from: a */
    private final C3539b f14102a = new C3539b();

    /* renamed from: b */
    private final C3544h<C3538a, Bitmap> f14103b = new C3544h<>();

    /* renamed from: com.bumptech.glide.load.o.a0.c$a */
    /* loaded from: classes.dex */
    public static class C3538a implements AbstractC3554m {

        /* renamed from: a */
        private final C3539b f14104a;

        /* renamed from: b */
        private int f14105b;

        /* renamed from: c */
        private int f14106c;

        /* renamed from: d */
        private Bitmap.Config f14107d;

        public C3538a(C3539b c3539b) {
            this.f14104a = c3539b;
        }

        /* renamed from: a */
        public void mo13034a(int i, int i2, Bitmap.Config config) {
            this.f14105b = i;
            this.f14106c = i2;
            this.f14107d = config;
        }

        public boolean equals(Object obj) {
            if (obj instanceof C3538a) {
                C3538a c3538a = (C3538a) obj;
                return this.f14105b == c3538a.f14105b && this.f14106c == c3538a.f14106c && this.f14107d == c3538a.f14107d;
            }
            return false;
        }

        public int hashCode() {
            int i = ((this.f14105b * 31) + this.f14106c) * 31;
            Bitmap.Config config = this.f14107d;
            return i + (config != null ? config.hashCode() : 0);
        }

        @Override // com.bumptech.glide.load.p275o.p276a0.AbstractC3554m
        public void offer() {
            this.f14104a.mo13043c(this);
        }

        public String toString() {
            return C3537c.m16055g(this.f14105b, this.f14106c, this.f14107d);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.o.a0.c$b */
    /* loaded from: classes.dex */
    public static class C3539b extends AbstractC3540d<C3538a> {
        C3539b() {
        }

        @Override // com.bumptech.glide.load.p275o.p276a0.AbstractC3540d
        /* renamed from: d */
        public C3538a mo13039a() {
            return new C3538a(this);
        }

        /* renamed from: e */
        C3538a mo13041e(int i, int i2, Bitmap.Config config) {
            C3538a mo13042b = mo13042b();
            mo13042b.mo13034a(i, i2, config);
            return mo13042b;
        }
    }

    /* renamed from: g */
    static String m16055g(int i, int i2, Bitmap.Config config) {
        return "[" + i + "x" + i2 + "], " + config;
    }

    /* renamed from: h */
    private static String m16056h(Bitmap bitmap) {
        return m16055g(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig());
    }

    @Override // com.bumptech.glide.load.p275o.p276a0.AbstractC3553l
    /* renamed from: a */
    public Bitmap mo13027a() {
        return this.f14103b.mo13053f();
    }

    @Override // com.bumptech.glide.load.p275o.p276a0.AbstractC3553l
    /* renamed from: b */
    public String mo13028b(int i, int i2, Bitmap.Config config) {
        return m16055g(i, i2, config);
    }

    @Override // com.bumptech.glide.load.p275o.p276a0.AbstractC3553l
    /* renamed from: c */
    public void mo13029c(Bitmap bitmap) {
        this.f14103b.mo13052d(this.f14102a.mo13041e(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig()), bitmap);
    }

    @Override // com.bumptech.glide.load.p275o.p276a0.AbstractC3553l
    /* renamed from: d */
    public Bitmap mo13030d(int i, int i2, Bitmap.Config config) {
        return this.f14103b.mo13051a(this.f14102a.mo13041e(i, i2, config));
    }

    @Override // com.bumptech.glide.load.p275o.p276a0.AbstractC3553l
    /* renamed from: e */
    public int mo13031e(Bitmap bitmap) {
        return C3939k.m17448h(bitmap);
    }

    @Override // com.bumptech.glide.load.p275o.p276a0.AbstractC3553l
    /* renamed from: f */
    public String mo13032f(Bitmap bitmap) {
        return m16056h(bitmap);
    }

    public String toString() {
        return "AttributeStrategy:\n  " + this.f14103b;
    }
}
