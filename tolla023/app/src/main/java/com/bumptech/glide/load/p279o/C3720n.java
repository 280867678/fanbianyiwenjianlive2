package com.bumptech.glide.load.p279o;

import com.bumptech.glide.load.AbstractC3610g;
import com.bumptech.glide.load.AbstractC3619n;
import com.bumptech.glide.load.C3615j;
import com.bumptech.glide.p300t.C4029j;
import java.security.MessageDigest;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.bumptech.glide.load.o.n */
/* loaded from: classes.dex */
public class C3720n implements AbstractC3610g {

    /* renamed from: b */
    private final Object f14523b;

    /* renamed from: c */
    private final int f14524c;

    /* renamed from: d */
    private final int f14525d;

    /* renamed from: e */
    private final Class<?> f14526e;

    /* renamed from: f */
    private final Class<?> f14527f;

    /* renamed from: g */
    private final AbstractC3610g f14528g;

    /* renamed from: h */
    private final Map<Class<?>, AbstractC3619n<?>> f14529h;

    /* renamed from: i */
    private final C3615j f14530i;

    /* renamed from: j */
    private int f14531j;

    public C3720n(Object obj, AbstractC3610g abstractC3610g, int i, int i2, Map<Class<?>, AbstractC3619n<?>> map, Class<?> cls, Class<?> cls2, C3615j c3615j) {
        this.f14523b = C4029j.m13872d(obj);
        this.f14528g = (AbstractC3610g) C4029j.m13871e(abstractC3610g, "Signature must not be null");
        this.f14524c = i;
        this.f14525d = i2;
        this.f14529h = (Map) C4029j.m13872d(map);
        this.f14526e = (Class) C4029j.m13871e(cls, "Resource class must not be null");
        this.f14527f = (Class) C4029j.m13871e(cls2, "Transcode class must not be null");
        this.f14530i = (C3615j) C4029j.m13872d(c3615j);
    }

    @Override // com.bumptech.glide.load.AbstractC3610g
    public boolean equals(Object obj) {
        if (obj instanceof C3720n) {
            C3720n c3720n = (C3720n) obj;
            return this.f14523b.equals(c3720n.f14523b) && this.f14528g.equals(c3720n.f14528g) && this.f14525d == c3720n.f14525d && this.f14524c == c3720n.f14524c && this.f14529h.equals(c3720n.f14529h) && this.f14526e.equals(c3720n.f14526e) && this.f14527f.equals(c3720n.f14527f) && this.f14530i.equals(c3720n.f14530i);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.AbstractC3610g
    public int hashCode() {
        if (this.f14531j == 0) {
            int hashCode = this.f14523b.hashCode();
            this.f14531j = hashCode;
            int hashCode2 = (hashCode * 31) + this.f14528g.hashCode();
            this.f14531j = hashCode2;
            int i = (hashCode2 * 31) + this.f14524c;
            this.f14531j = i;
            int i2 = (i * 31) + this.f14525d;
            this.f14531j = i2;
            int hashCode3 = (i2 * 31) + this.f14529h.hashCode();
            this.f14531j = hashCode3;
            int hashCode4 = (hashCode3 * 31) + this.f14526e.hashCode();
            this.f14531j = hashCode4;
            int hashCode5 = (hashCode4 * 31) + this.f14527f.hashCode();
            this.f14531j = hashCode5;
            this.f14531j = (hashCode5 * 31) + this.f14530i.hashCode();
        }
        return this.f14531j;
    }

    public String toString() {
        return "EngineKey{model=" + this.f14523b + ", width=" + this.f14524c + ", height=" + this.f14525d + ", resourceClass=" + this.f14526e + ", transcodeClass=" + this.f14527f + ", signature=" + this.f14528g + ", hashCode=" + this.f14531j + ", transformations=" + this.f14529h + ", options=" + this.f14530i + '}';
    }

    @Override // com.bumptech.glide.load.AbstractC3610g
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }
}
