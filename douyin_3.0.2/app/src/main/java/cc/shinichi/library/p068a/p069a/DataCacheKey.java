package cc.shinichi.library.p068a.p069a;

import com.bumptech.glide.load.Key;
import java.security.MessageDigest;

/* renamed from: cc.shinichi.library.a.a.a */
/* loaded from: classes.dex */
public class DataCacheKey implements Key {

    /* renamed from: c */
    private final Key f8591c;

    /* renamed from: d */
    private final Key f8592d;

    public DataCacheKey(Key cVar, Key cVar2) {
        this.f8591c = cVar;
        this.f8592d = cVar2;
    }

    /* renamed from: a */
    public Key m30390a() {
        return this.f8591c;
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (!(obj instanceof DataCacheKey)) {
            return false;
        }
        DataCacheKey aVar = (DataCacheKey) obj;
        return this.f8591c.equals(aVar.f8591c) && this.f8592d.equals(aVar.f8592d);
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return (this.f8591c.hashCode() * 31) + this.f8592d.hashCode();
    }

    public String toString() {
        return "DataCacheKey{sourceKey=" + this.f8591c + ", signature=" + this.f8592d + '}';
    }

    @Override // com.bumptech.glide.load.Key
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        this.f8591c.updateDiskCacheKey(messageDigest);
        this.f8592d.updateDiskCacheKey(messageDigest);
    }
}
