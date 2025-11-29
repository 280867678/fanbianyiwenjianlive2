package cc.shinichi.library.p070a.p071a;

import com.bumptech.glide.load.AbstractC2119c;
import java.security.MessageDigest;

/* renamed from: cc.shinichi.library.a.a.a */
/* loaded from: classes.dex */
public class DataCacheKey implements AbstractC2119c {

    /* renamed from: c */
    private final AbstractC2119c f10115c;

    /* renamed from: d */
    private final AbstractC2119c f10116d;

    public DataCacheKey(AbstractC2119c cVar, AbstractC2119c cVar2) {
        this.f10115c = cVar;
        this.f10116d = cVar2;
    }

    /* renamed from: a */
    public AbstractC2119c m34247a() {
        return this.f10115c;
    }

    @Override // com.bumptech.glide.load.AbstractC2119c
    public boolean equals(Object obj) {
        if (!(obj instanceof DataCacheKey)) {
            return false;
        }
        DataCacheKey aVar = (DataCacheKey) obj;
        return this.f10115c.equals(aVar.f10115c) && this.f10116d.equals(aVar.f10116d);
    }

    @Override // com.bumptech.glide.load.AbstractC2119c
    public int hashCode() {
        return (this.f10115c.hashCode() * 31) + this.f10116d.hashCode();
    }

    public String toString() {
        return "DataCacheKey{sourceKey=" + this.f10115c + ", signature=" + this.f10116d + '}';
    }

    @Override // com.bumptech.glide.load.AbstractC2119c
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        this.f10115c.updateDiskCacheKey(messageDigest);
        this.f10116d.updateDiskCacheKey(messageDigest);
    }
}
