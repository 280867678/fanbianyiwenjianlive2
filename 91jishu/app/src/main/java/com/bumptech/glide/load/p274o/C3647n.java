package com.bumptech.glide.load.p274o;

import com.bumptech.glide.load.AbstractC3537g;
import com.bumptech.glide.load.AbstractC3546n;
import com.bumptech.glide.load.C3542j;
import com.bumptech.glide.p295t.C3956j;
import java.security.MessageDigest;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.bumptech.glide.load.o.n */
/* loaded from: classes.dex */
public class C3647n implements AbstractC3537g {

    /* renamed from: b */
    private final Object f14350b;

    /* renamed from: c */
    private final int f14351c;

    /* renamed from: d */
    private final int f14352d;

    /* renamed from: e */
    private final Class<?> f14353e;

    /* renamed from: f */
    private final Class<?> f14354f;

    /* renamed from: g */
    private final AbstractC3537g f14355g;

    /* renamed from: h */
    private final Map<Class<?>, AbstractC3546n<?>> f14356h;

    /* renamed from: i */
    private final C3542j f14357i;

    /* renamed from: j */
    private int f14358j;

    public C3647n(Object obj, AbstractC3537g abstractC3537g, int i, int i2, Map<Class<?>, AbstractC3546n<?>> map, Class<?> cls, Class<?> cls2, C3542j c3542j) {
        this.f14350b = C3956j.m12961d(obj);
        this.f14355g = (AbstractC3537g) C3956j.m12960e(abstractC3537g, "Signature must not be null");
        this.f14351c = i;
        this.f14352d = i2;
        this.f14356h = (Map) C3956j.m12961d(map);
        this.f14353e = (Class) C3956j.m12960e(cls, "Resource class must not be null");
        this.f14354f = (Class) C3956j.m12960e(cls2, "Transcode class must not be null");
        this.f14357i = (C3542j) C3956j.m12961d(c3542j);
    }

    @Override // com.bumptech.glide.load.AbstractC3537g
    public boolean equals(Object obj) {
        if (obj instanceof C3647n) {
            C3647n c3647n = (C3647n) obj;
            return this.f14350b.equals(c3647n.f14350b) && this.f14355g.equals(c3647n.f14355g) && this.f14352d == c3647n.f14352d && this.f14351c == c3647n.f14351c && this.f14356h.equals(c3647n.f14356h) && this.f14353e.equals(c3647n.f14353e) && this.f14354f.equals(c3647n.f14354f) && this.f14357i.equals(c3647n.f14357i);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.AbstractC3537g
    public int hashCode() {
        if (this.f14358j == 0) {
            int hashCode = this.f14350b.hashCode();
            this.f14358j = hashCode;
            int hashCode2 = (hashCode * 31) + this.f14355g.hashCode();
            this.f14358j = hashCode2;
            int i = (hashCode2 * 31) + this.f14351c;
            this.f14358j = i;
            int i2 = (i * 31) + this.f14352d;
            this.f14358j = i2;
            int hashCode3 = (i2 * 31) + this.f14356h.hashCode();
            this.f14358j = hashCode3;
            int hashCode4 = (hashCode3 * 31) + this.f14353e.hashCode();
            this.f14358j = hashCode4;
            int hashCode5 = (hashCode4 * 31) + this.f14354f.hashCode();
            this.f14358j = hashCode5;
            this.f14358j = (hashCode5 * 31) + this.f14357i.hashCode();
        }
        return this.f14358j;
    }

    public String toString() {
        return "EngineKey{model=" + this.f14350b + ", width=" + this.f14351c + ", height=" + this.f14352d + ", resourceClass=" + this.f14353e + ", transcodeClass=" + this.f14354f + ", signature=" + this.f14355g + ", hashCode=" + this.f14358j + ", transformations=" + this.f14356h + ", options=" + this.f14357i + '}';
    }

    @Override // com.bumptech.glide.load.AbstractC3537g
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }
}
