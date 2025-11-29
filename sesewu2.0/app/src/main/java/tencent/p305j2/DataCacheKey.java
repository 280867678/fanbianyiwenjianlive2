package tencent.p305j2;

import java.security.MessageDigest;
import tencent.p212g2.Key;
import tencent.p583s1.outline;

/* renamed from: tencent.j2.e */
/* loaded from: classes.dex */
public final class DataCacheKey implements Key {

    /* renamed from: b */
    public final Key f11177b;

    /* renamed from: c */
    public final Key f11178c;

    public DataCacheKey(Key mVar, Key mVar2) {
        this.f11177b = mVar;
        this.f11178c = mVar2;
    }

    @Override // tencent.p212g2.Key
    /* renamed from: b */
    public void mo3141b(MessageDigest messageDigest) {
        this.f11177b.mo3141b(messageDigest);
        this.f11178c.mo3141b(messageDigest);
    }

    @Override // tencent.p212g2.Key
    public boolean equals(Object obj) {
        if (!(obj instanceof DataCacheKey)) {
            return false;
        }
        DataCacheKey eVar = (DataCacheKey) obj;
        return this.f11177b.equals(eVar.f11177b) && this.f11178c.equals(eVar.f11178c);
    }

    @Override // tencent.p212g2.Key
    public int hashCode() {
        return this.f11178c.hashCode() + (this.f11177b.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("DataCacheKey{sourceKey=");
        T.append(this.f11177b);
        T.append(", signature=");
        T.append(this.f11178c);
        T.append('}');
        return T.toString();
    }
}
