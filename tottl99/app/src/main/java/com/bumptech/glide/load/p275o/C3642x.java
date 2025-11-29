package com.bumptech.glide.load.p275o;

import com.bumptech.glide.load.AbstractC3519g;
import com.bumptech.glide.load.AbstractC3528n;
import com.bumptech.glide.load.C3524j;
import com.bumptech.glide.load.p275o.p276a0.AbstractC3536b;
import com.bumptech.glide.p296t.C3934g;
import com.bumptech.glide.p296t.C3939k;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.load.o.x */
/* loaded from: classes.dex */
final class C3642x implements AbstractC3519g {

    /* renamed from: b */
    private static final C3934g<Class<?>, byte[]> f14390b = new C3934g<>(50);

    /* renamed from: c */
    private final AbstractC3536b f14391c;

    /* renamed from: d */
    private final AbstractC3519g f14392d;

    /* renamed from: e */
    private final AbstractC3519g f14393e;

    /* renamed from: f */
    private final int f14394f;

    /* renamed from: g */
    private final int f14395g;

    /* renamed from: h */
    private final Class<?> f14396h;

    /* renamed from: i */
    private final C3524j f14397i;

    /* renamed from: j */
    private final AbstractC3528n<?> f14398j;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3642x(AbstractC3536b abstractC3536b, AbstractC3519g abstractC3519g, AbstractC3519g abstractC3519g2, int i, int i2, AbstractC3528n<?> abstractC3528n, Class<?> cls, C3524j c3524j) {
        this.f14391c = abstractC3536b;
        this.f14392d = abstractC3519g;
        this.f14393e = abstractC3519g2;
        this.f14394f = i;
        this.f14395g = i2;
        this.f14398j = abstractC3528n;
        this.f14396h = cls;
        this.f14397i = c3524j;
    }

    /* renamed from: b */
    private byte[] m16414b() {
        C3934g<Class<?>, byte[]> c3934g = f14390b;
        byte[] mo13727g = c3934g.mo13727g(this.f14396h);
        if (mo13727g == null) {
            byte[] bytes = this.f14396h.getName().getBytes(AbstractC3519g.f14081a);
            c3934g.mo13729k(this.f14396h, bytes);
            return bytes;
        }
        return mo13727g;
    }

    @Override // com.bumptech.glide.load.AbstractC3519g
    public boolean equals(Object obj) {
        if (obj instanceof C3642x) {
            C3642x c3642x = (C3642x) obj;
            return this.f14395g == c3642x.f14395g && this.f14394f == c3642x.f14394f && C3939k.m17444d(this.f14398j, c3642x.f14398j) && this.f14396h.equals(c3642x.f14396h) && this.f14392d.equals(c3642x.f14392d) && this.f14393e.equals(c3642x.f14393e) && this.f14397i.equals(c3642x.f14397i);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.AbstractC3519g
    public int hashCode() {
        int hashCode = (((((this.f14392d.hashCode() * 31) + this.f14393e.hashCode()) * 31) + this.f14394f) * 31) + this.f14395g;
        AbstractC3528n<?> abstractC3528n = this.f14398j;
        if (abstractC3528n != null) {
            hashCode = (hashCode * 31) + abstractC3528n.hashCode();
        }
        return (((hashCode * 31) + this.f14396h.hashCode()) * 31) + this.f14397i.hashCode();
    }

    public String toString() {
        return "ResourceCacheKey{sourceKey=" + this.f14392d + ", signature=" + this.f14393e + ", width=" + this.f14394f + ", height=" + this.f14395g + ", decodedResourceClass=" + this.f14396h + ", transformation='" + this.f14398j + "', options=" + this.f14397i + '}';
    }

    @Override // com.bumptech.glide.load.AbstractC3519g
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        byte[] bArr = (byte[]) this.f14391c.mo13023c(8, byte[].class);
        ByteBuffer.wrap(bArr).putInt(this.f14394f).putInt(this.f14395g).array();
        this.f14393e.updateDiskCacheKey(messageDigest);
        this.f14392d.updateDiskCacheKey(messageDigest);
        messageDigest.update(bArr);
        AbstractC3528n<?> abstractC3528n = this.f14398j;
        if (abstractC3528n != null) {
            abstractC3528n.updateDiskCacheKey(messageDigest);
        }
        this.f14397i.updateDiskCacheKey(messageDigest);
        messageDigest.update(m16414b());
        this.f14391c.put(bArr);
    }
}
