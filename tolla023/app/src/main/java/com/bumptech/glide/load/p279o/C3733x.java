package com.bumptech.glide.load.p279o;

import com.bumptech.glide.load.AbstractC3610g;
import com.bumptech.glide.load.AbstractC3619n;
import com.bumptech.glide.load.C3615j;
import com.bumptech.glide.load.p279o.p280a0.AbstractC3627b;
import com.bumptech.glide.p300t.C4025g;
import com.bumptech.glide.p300t.C4030k;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.load.o.x */
/* loaded from: classes.dex */
final class C3733x implements AbstractC3610g {

    /* renamed from: b */
    private static final C4025g<Class<?>, byte[]> f14569b = new C4025g<>(50);

    /* renamed from: c */
    private final AbstractC3627b f14570c;

    /* renamed from: d */
    private final AbstractC3610g f14571d;

    /* renamed from: e */
    private final AbstractC3610g f14572e;

    /* renamed from: f */
    private final int f14573f;

    /* renamed from: g */
    private final int f14574g;

    /* renamed from: h */
    private final Class<?> f14575h;

    /* renamed from: i */
    private final C3615j f14576i;

    /* renamed from: j */
    private final AbstractC3619n<?> f14577j;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3733x(AbstractC3627b abstractC3627b, AbstractC3610g abstractC3610g, AbstractC3610g abstractC3610g2, int i, int i2, AbstractC3619n<?> abstractC3619n, Class<?> cls, C3615j c3615j) {
        this.f14570c = abstractC3627b;
        this.f14571d = abstractC3610g;
        this.f14572e = abstractC3610g2;
        this.f14573f = i;
        this.f14574g = i2;
        this.f14577j = abstractC3619n;
        this.f14575h = cls;
        this.f14576i = c3615j;
    }

    /* renamed from: b */
    private byte[] m14565b() {
        C4025g<Class<?>, byte[]> c4025g = f14569b;
        byte[] m13885g = c4025g.m13885g(this.f14575h);
        if (m13885g == null) {
            byte[] bytes = this.f14575h.getName().getBytes(AbstractC3610g.f14260a);
            c4025g.m13881k(this.f14575h, bytes);
            return bytes;
        }
        return m13885g;
    }

    @Override // com.bumptech.glide.load.AbstractC3610g
    public boolean equals(Object obj) {
        if (obj instanceof C3733x) {
            C3733x c3733x = (C3733x) obj;
            return this.f14574g == c3733x.f14574g && this.f14573f == c3733x.f14573f && C4030k.m13867d(this.f14577j, c3733x.f14577j) && this.f14575h.equals(c3733x.f14575h) && this.f14571d.equals(c3733x.f14571d) && this.f14572e.equals(c3733x.f14572e) && this.f14576i.equals(c3733x.f14576i);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.AbstractC3610g
    public int hashCode() {
        int hashCode = (((((this.f14571d.hashCode() * 31) + this.f14572e.hashCode()) * 31) + this.f14573f) * 31) + this.f14574g;
        AbstractC3619n<?> abstractC3619n = this.f14577j;
        if (abstractC3619n != null) {
            hashCode = (hashCode * 31) + abstractC3619n.hashCode();
        }
        return (((hashCode * 31) + this.f14575h.hashCode()) * 31) + this.f14576i.hashCode();
    }

    public String toString() {
        return "ResourceCacheKey{sourceKey=" + this.f14571d + ", signature=" + this.f14572e + ", width=" + this.f14573f + ", height=" + this.f14574g + ", decodedResourceClass=" + this.f14575h + ", transformation='" + this.f14577j + "', options=" + this.f14576i + '}';
    }

    @Override // com.bumptech.glide.load.AbstractC3610g
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        byte[] bArr = (byte[]) this.f14570c.mo14799c(8, byte[].class);
        ByteBuffer.wrap(bArr).putInt(this.f14573f).putInt(this.f14574g).array();
        this.f14572e.updateDiskCacheKey(messageDigest);
        this.f14571d.updateDiskCacheKey(messageDigest);
        messageDigest.update(bArr);
        AbstractC3619n<?> abstractC3619n = this.f14577j;
        if (abstractC3619n != null) {
            abstractC3619n.updateDiskCacheKey(messageDigest);
        }
        this.f14576i.updateDiskCacheKey(messageDigest);
        messageDigest.update(m14565b());
        this.f14570c.put(bArr);
    }
}
