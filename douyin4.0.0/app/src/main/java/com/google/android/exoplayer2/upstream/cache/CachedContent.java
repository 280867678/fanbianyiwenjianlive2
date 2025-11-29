package com.google.android.exoplayer2.upstream.cache;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.util.Assertions;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.TreeSet;

/* renamed from: com.google.android.exoplayer2.upstream.cache.f */
/* loaded from: classes.dex */
final class CachedContent {

    /* renamed from: c */
    private static final int f20163c = 2;

    /* renamed from: d */
    private static final int f20164d = Integer.MAX_VALUE;

    /* renamed from: a */
    public final int f20165a;

    /* renamed from: b */
    public final String f20166b;

    /* renamed from: g */
    private boolean f20169g;

    /* renamed from: f */
    private DefaultContentMetadata f20168f = DefaultContentMetadata.f20198b;

    /* renamed from: e */
    private final TreeSet<SimpleCacheSpan> f20167e = new TreeSet<>();

    /* renamed from: a */
    public static CachedContent m23175a(int i, DataInputStream dataInputStream) throws IOException {
        CachedContent fVar = new CachedContent(dataInputStream.readInt(), dataInputStream.readUTF());
        if (i < 2) {
            long readLong = dataInputStream.readLong();
            ContentMetadataMutations kVar = new ContentMetadataMutations();
            ContentMetadataInternal.m23138a(kVar, readLong);
            fVar.m23171a(kVar);
        } else {
            fVar.f20168f = DefaultContentMetadata.m23126a(dataInputStream);
        }
        return fVar;
    }

    public CachedContent(int i, String str) {
        this.f20165a = i;
        this.f20166b = str;
    }

    /* renamed from: a */
    public void m23169a(DataOutputStream dataOutputStream) throws IOException {
        dataOutputStream.writeInt(this.f20165a);
        dataOutputStream.writeUTF(this.f20166b);
        this.f20168f.m23125a(dataOutputStream);
    }

    /* renamed from: a */
    public ContentMetadata m23177a() {
        return this.f20168f;
    }

    /* renamed from: a */
    public boolean m23171a(ContentMetadataMutations kVar) {
        DefaultContentMetadata lVar = this.f20168f;
        this.f20168f = lVar.m23127a(kVar);
        return !this.f20168f.equals(lVar);
    }

    /* renamed from: b */
    public boolean m23167b() {
        return this.f20169g;
    }

    /* renamed from: a */
    public void m23168a(boolean z) {
        this.f20169g = z;
    }

    /* renamed from: a */
    public void m23170a(SimpleCacheSpan pVar) {
        this.f20167e.add(pVar);
    }

    /* renamed from: c */
    public TreeSet<SimpleCacheSpan> m23165c() {
        return this.f20167e;
    }

    /* renamed from: a */
    public SimpleCacheSpan m23174a(long j) {
        SimpleCacheSpan a = SimpleCacheSpan.m23071a(this.f20166b, j);
        SimpleCacheSpan floor = this.f20167e.floor(a);
        if (floor != null && floor.f20154b + floor.f20155c > j) {
            return floor;
        }
        SimpleCacheSpan ceiling = this.f20167e.ceiling(a);
        if (ceiling == null) {
            return SimpleCacheSpan.m23068b(this.f20166b, j);
        }
        return SimpleCacheSpan.m23070a(this.f20166b, j, ceiling.f20154b - j);
    }

    /* renamed from: a */
    public long m23173a(long j, long j2) {
        SimpleCacheSpan a = m23174a(j);
        if (a.m23186b()) {
            return -Math.min(a.m23188a() ? Long.MAX_VALUE : a.f20155c, j2);
        }
        long j3 = j + j2;
        long j4 = a.f20154b + a.f20155c;
        if (j4 < j3) {
            for (SimpleCacheSpan pVar : this.f20167e.tailSet(a, false)) {
                if (pVar.f20154b > j4) {
                    break;
                }
                j4 = Math.max(j4, pVar.f20154b + pVar.f20155c);
                if (j4 >= j3) {
                    break;
                }
            }
        }
        return Math.min(j4 - j, j2);
    }

    /* renamed from: b */
    public SimpleCacheSpan m23166b(SimpleCacheSpan pVar) throws Cache.CacheException {
        Assertions.m22985b(this.f20167e.remove(pVar));
        SimpleCacheSpan a = pVar.m23074a(this.f20165a);
        if (pVar.f20157e.renameTo(a.f20157e)) {
            this.f20167e.add(a);
            return a;
        }
        throw new Cache.CacheException("Renaming of " + pVar.f20157e + " to " + a.f20157e + " failed.");
    }

    /* renamed from: d */
    public boolean m23164d() {
        return this.f20167e.isEmpty();
    }

    /* renamed from: a */
    public boolean m23172a(CacheSpan dVar) {
        if (!this.f20167e.remove(dVar)) {
            return false;
        }
        dVar.f20157e.delete();
        return true;
    }

    /* renamed from: a */
    public int m23176a(int i) {
        int hashCode = (this.f20165a * 31) + this.f20166b.hashCode();
        if (i >= 2) {
            return (hashCode * 31) + this.f20168f.hashCode();
        }
        long a = ContentMetadataInternal.m23140a(this.f20168f);
        return (hashCode * 31) + ((int) (a ^ (a >>> 32)));
    }

    public int hashCode() {
        return (m23176a(Integer.MAX_VALUE) * 31) + this.f20167e.hashCode();
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CachedContent fVar = (CachedContent) obj;
        return this.f20165a == fVar.f20165a && this.f20166b.equals(fVar.f20166b) && this.f20167e.equals(fVar.f20167e) && this.f20168f.equals(fVar.f20168f);
    }
}
