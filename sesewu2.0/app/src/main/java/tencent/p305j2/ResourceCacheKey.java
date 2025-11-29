package tencent.p305j2;

import java.nio.ByteBuffer;
import java.security.MessageDigest;
import tencent.p118d3.C1479j;
import tencent.p118d3.LruCache;
import tencent.p212g2.Key;
import tencent.p212g2.Options;
import tencent.p212g2.Transformation;
import tencent.p336k2.ArrayPool;
import tencent.p583s1.outline;

/* renamed from: tencent.j2.y */
/* loaded from: classes.dex */
public final class ResourceCacheKey implements Key {

    /* renamed from: j */
    public static final LruCache<Class<?>, byte[]> f11352j = new LruCache<>(50);

    /* renamed from: b */
    public final ArrayPool f11353b;

    /* renamed from: c */
    public final Key f11354c;

    /* renamed from: d */
    public final Key f11355d;

    /* renamed from: e */
    public final int f11356e;

    /* renamed from: f */
    public final int f11357f;

    /* renamed from: g */
    public final Class<?> f11358g;

    /* renamed from: h */
    public final Options f11359h;

    /* renamed from: i */
    public final Transformation<?> f11360i;

    public ResourceCacheKey(ArrayPool bVar, Key mVar, Key mVar2, int i, int i2, Transformation<?> sVar, Class<?> cls, Options oVar) {
        this.f11353b = bVar;
        this.f11354c = mVar;
        this.f11355d = mVar2;
        this.f11356e = i;
        this.f11357f = i2;
        this.f11360i = sVar;
        this.f11358g = cls;
        this.f11359h = oVar;
    }

    @Override // tencent.p212g2.Key
    /* renamed from: b */
    public void mo3141b(MessageDigest messageDigest) {
        byte[] bArr = (byte[]) this.f11353b.mo7539c(8, byte[].class);
        ByteBuffer.wrap(bArr).putInt(this.f11356e).putInt(this.f11357f).array();
        this.f11355d.mo3141b(messageDigest);
        this.f11354c.mo3141b(messageDigest);
        messageDigest.update(bArr);
        Transformation<?> sVar = this.f11360i;
        if (sVar != null) {
            sVar.mo3141b(messageDigest);
        }
        this.f11359h.mo3141b(messageDigest);
        LruCache<Class<?>, byte[]> gVar = f11352j;
        byte[] a = gVar.m9261a(this.f11358g);
        if (a == null) {
            a = this.f11358g.getName().getBytes(Key.f9601a);
            gVar.m9260d(this.f11358g, a);
        }
        messageDigest.update(a);
        this.f11353b.mo7538d(bArr);
    }

    @Override // tencent.p212g2.Key
    public boolean equals(Object obj) {
        if (!(obj instanceof ResourceCacheKey)) {
            return false;
        }
        ResourceCacheKey yVar = (ResourceCacheKey) obj;
        return this.f11357f == yVar.f11357f && this.f11356e == yVar.f11356e && C1479j.m9255b(this.f11360i, yVar.f11360i) && this.f11358g.equals(yVar.f11358g) && this.f11354c.equals(yVar.f11354c) && this.f11355d.equals(yVar.f11355d) && this.f11359h.equals(yVar.f11359h);
    }

    @Override // tencent.p212g2.Key
    public int hashCode() {
        int hashCode = ((((this.f11355d.hashCode() + (this.f11354c.hashCode() * 31)) * 31) + this.f11356e) * 31) + this.f11357f;
        Transformation<?> sVar = this.f11360i;
        if (sVar != null) {
            hashCode = (hashCode * 31) + sVar.hashCode();
        }
        int hashCode2 = this.f11358g.hashCode();
        return this.f11359h.hashCode() + ((hashCode2 + (hashCode * 31)) * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("ResourceCacheKey{sourceKey=");
        T.append(this.f11354c);
        T.append(", signature=");
        T.append(this.f11355d);
        T.append(", width=");
        T.append(this.f11356e);
        T.append(", height=");
        T.append(this.f11357f);
        T.append(", decodedResourceClass=");
        T.append(this.f11358g);
        T.append(", transformation='");
        T.append(this.f11360i);
        T.append('\'');
        T.append(", options=");
        T.append(this.f11359h);
        T.append('}');
        return T.toString();
    }
}
