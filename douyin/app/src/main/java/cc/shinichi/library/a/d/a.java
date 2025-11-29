package cc.shinichi.library.a.d;

import com.bumptech.glide.load.c;
import java.security.MessageDigest;

/* compiled from: DataCacheKey.java */
/* loaded from: classes.dex */
public class a implements c {

    /* renamed from: c  reason: collision with root package name */
    private final c f2835c;

    /* renamed from: d  reason: collision with root package name */
    private final c f2836d;

    public a(c cVar, c cVar2) {
        this.f2835c = cVar;
        this.f2836d = cVar2;
    }

    public c a() {
        return this.f2835c;
    }

    @Override // com.bumptech.glide.load.c
    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f2835c.equals(aVar.f2835c) && this.f2836d.equals(aVar.f2836d);
    }

    @Override // com.bumptech.glide.load.c
    public int hashCode() {
        return (this.f2835c.hashCode() * 31) + this.f2836d.hashCode();
    }

    public String toString() {
        return "DataCacheKey{sourceKey=" + this.f2835c + ", signature=" + this.f2836d + '}';
    }

    @Override // com.bumptech.glide.load.c
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        this.f2835c.updateDiskCacheKey(messageDigest);
        this.f2836d.updateDiskCacheKey(messageDigest);
    }
}
