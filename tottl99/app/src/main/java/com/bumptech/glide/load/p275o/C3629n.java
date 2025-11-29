package com.bumptech.glide.load.p275o;

import com.bumptech.glide.load.AbstractC3519g;
import com.bumptech.glide.load.AbstractC3528n;
import com.bumptech.glide.load.C3524j;
import com.bumptech.glide.p296t.C3938j;
import java.security.MessageDigest;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.bumptech.glide.load.o.n */
/* loaded from: classes.dex */
public class C3629n implements AbstractC3519g {

    /* renamed from: b */
    private final Object f14344b;

    /* renamed from: c */
    private final int f14345c;

    /* renamed from: d */
    private final int f14346d;

    /* renamed from: e */
    private final Class<?> f14347e;

    /* renamed from: f */
    private final Class<?> f14348f;

    /* renamed from: g */
    private final AbstractC3519g f14349g;

    /* renamed from: h */
    private final Map<Class<?>, AbstractC3528n<?>> f14350h;

    /* renamed from: i */
    private final C3524j f14351i;

    /* renamed from: j */
    private int f14352j;

    public C3629n(Object obj, AbstractC3519g abstractC3519g, int i, int i2, Map<Class<?>, AbstractC3528n<?>> map, Class<?> cls, Class<?> cls2, C3524j c3524j) {
        this.f14344b = C3938j.m17439d(obj);
        this.f14349g = (AbstractC3519g) C3938j.m17440e(abstractC3519g, "Signature must not be null");
        this.f14345c = i;
        this.f14346d = i2;
        this.f14350h = (Map) C3938j.m17439d(map);
        this.f14347e = (Class) C3938j.m17440e(cls, "Resource class must not be null");
        this.f14348f = (Class) C3938j.m17440e(cls2, "Transcode class must not be null");
        this.f14351i = (C3524j) C3938j.m17439d(c3524j);
    }

    @Override // com.bumptech.glide.load.AbstractC3519g
    public boolean equals(Object obj) {
        if (obj instanceof C3629n) {
            C3629n c3629n = (C3629n) obj;
            return this.f14344b.equals(c3629n.f14344b) && this.f14349g.equals(c3629n.f14349g) && this.f14346d == c3629n.f14346d && this.f14345c == c3629n.f14345c && this.f14350h.equals(c3629n.f14350h) && this.f14347e.equals(c3629n.f14347e) && this.f14348f.equals(c3629n.f14348f) && this.f14351i.equals(c3629n.f14351i);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.AbstractC3519g
    public int hashCode() {
        if (this.f14352j == 0) {
            int hashCode = this.f14344b.hashCode();
            this.f14352j = hashCode;
            int hashCode2 = (hashCode * 31) + this.f14349g.hashCode();
            this.f14352j = hashCode2;
            int i = (hashCode2 * 31) + this.f14345c;
            this.f14352j = i;
            int i2 = (i * 31) + this.f14346d;
            this.f14352j = i2;
            int hashCode3 = (i2 * 31) + this.f14350h.hashCode();
            this.f14352j = hashCode3;
            int hashCode4 = (hashCode3 * 31) + this.f14347e.hashCode();
            this.f14352j = hashCode4;
            int hashCode5 = (hashCode4 * 31) + this.f14348f.hashCode();
            this.f14352j = hashCode5;
            this.f14352j = (hashCode5 * 31) + this.f14351i.hashCode();
        }
        return this.f14352j;
    }

    public String toString() {
        return "EngineKey{model=" + this.f14344b + ", width=" + this.f14345c + ", height=" + this.f14346d + ", resourceClass=" + this.f14347e + ", transcodeClass=" + this.f14348f + ", signature=" + this.f14349g + ", hashCode=" + this.f14352j + ", transformations=" + this.f14350h + ", options=" + this.f14351i + '}';
    }

    @Override // com.bumptech.glide.load.AbstractC3519g
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }
}
