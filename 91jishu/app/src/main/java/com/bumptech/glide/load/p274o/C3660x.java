package com.bumptech.glide.load.p274o;

import com.bumptech.glide.load.AbstractC3537g;
import com.bumptech.glide.load.AbstractC3546n;
import com.bumptech.glide.load.C3542j;
import com.bumptech.glide.load.p274o.p275a0.AbstractC3554b;
import com.bumptech.glide.p295t.C3952g;
import com.bumptech.glide.p295t.C3957k;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.load.o.x */
/* loaded from: classes.dex */
final class C3660x implements AbstractC3537g {

    /* renamed from: b */
    private static final C3952g<Class<?>, byte[]> f14396b = new C3952g<>(50);

    /* renamed from: c */
    private final AbstractC3554b f14397c;

    /* renamed from: d */
    private final AbstractC3537g f14398d;

    /* renamed from: e */
    private final AbstractC3537g f14399e;

    /* renamed from: f */
    private final int f14400f;

    /* renamed from: g */
    private final int f14401g;

    /* renamed from: h */
    private final Class<?> f14402h;

    /* renamed from: i */
    private final C3542j f14403i;

    /* renamed from: j */
    private final AbstractC3546n<?> f14404j;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3660x(AbstractC3554b abstractC3554b, AbstractC3537g abstractC3537g, AbstractC3537g abstractC3537g2, int i, int i2, AbstractC3546n<?> abstractC3546n, Class<?> cls, C3542j c3542j) {
        this.f14397c = abstractC3554b;
        this.f14398d = abstractC3537g;
        this.f14399e = abstractC3537g2;
        this.f14400f = i;
        this.f14401g = i2;
        this.f14404j = abstractC3546n;
        this.f14402h = cls;
        this.f14403i = c3542j;
    }

    /* renamed from: b */
    private byte[] m13654b() {
        C3952g<Class<?>, byte[]> c3952g = f14396b;
        byte[] m12974g = c3952g.m12974g(this.f14402h);
        if (m12974g == null) {
            byte[] bytes = this.f14402h.getName().getBytes(AbstractC3537g.f14087a);
            c3952g.m12970k(this.f14402h, bytes);
            return bytes;
        }
        return m12974g;
    }

    @Override // com.bumptech.glide.load.AbstractC3537g
    public boolean equals(Object obj) {
        if (obj instanceof C3660x) {
            C3660x c3660x = (C3660x) obj;
            return this.f14401g == c3660x.f14401g && this.f14400f == c3660x.f14400f && C3957k.m12956d(this.f14404j, c3660x.f14404j) && this.f14402h.equals(c3660x.f14402h) && this.f14398d.equals(c3660x.f14398d) && this.f14399e.equals(c3660x.f14399e) && this.f14403i.equals(c3660x.f14403i);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.AbstractC3537g
    public int hashCode() {
        int hashCode = (((((this.f14398d.hashCode() * 31) + this.f14399e.hashCode()) * 31) + this.f14400f) * 31) + this.f14401g;
        AbstractC3546n<?> abstractC3546n = this.f14404j;
        if (abstractC3546n != null) {
            hashCode = (hashCode * 31) + abstractC3546n.hashCode();
        }
        return (((hashCode * 31) + this.f14402h.hashCode()) * 31) + this.f14403i.hashCode();
    }

    public String toString() {
        return "ResourceCacheKey{sourceKey=" + this.f14398d + ", signature=" + this.f14399e + ", width=" + this.f14400f + ", height=" + this.f14401g + ", decodedResourceClass=" + this.f14402h + ", transformation='" + this.f14404j + "', options=" + this.f14403i + '}';
    }

    @Override // com.bumptech.glide.load.AbstractC3537g
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        byte[] bArr = (byte[]) this.f14397c.mo13888c(8, byte[].class);
        ByteBuffer.wrap(bArr).putInt(this.f14400f).putInt(this.f14401g).array();
        this.f14399e.updateDiskCacheKey(messageDigest);
        this.f14398d.updateDiskCacheKey(messageDigest);
        messageDigest.update(bArr);
        AbstractC3546n<?> abstractC3546n = this.f14404j;
        if (abstractC3546n != null) {
            abstractC3546n.updateDiskCacheKey(messageDigest);
        }
        this.f14403i.updateDiskCacheKey(messageDigest);
        messageDigest.update(m13654b());
        this.f14397c.put(bArr);
    }
}
