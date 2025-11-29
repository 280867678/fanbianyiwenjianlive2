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
    private static final int f18137c = 2;

    /* renamed from: d */
    private static final int f18138d = Integer.MAX_VALUE;

    /* renamed from: a */
    public final int f18139a;

    /* renamed from: b */
    public final String f18140b;

    /* renamed from: g */
    private boolean f18143g;

    /* renamed from: f */
    private DefaultContentMetadata f18142f = DefaultContentMetadata.f18172b;

    /* renamed from: e */
    private final TreeSet<SimpleCacheSpan> f18141e = new TreeSet<>();

    /* renamed from: a */
    public static CachedContent m20590a(int i, DataInputStream dataInputStream) throws IOException {
        CachedContent fVar = new CachedContent(dataInputStream.readInt(), dataInputStream.readUTF());
        if (i < 2) {
            long readLong = dataInputStream.readLong();
            ContentMetadataMutations kVar = new ContentMetadataMutations();
            ContentMetadataInternal.m20553a(kVar, readLong);
            fVar.m20586a(kVar);
        } else {
            fVar.f18142f = DefaultContentMetadata.m20541a(dataInputStream);
        }
        return fVar;
    }

    public CachedContent(int i, String str) {
        this.f18139a = i;
        this.f18140b = str;
    }

    /* renamed from: a */
    public void m20584a(DataOutputStream dataOutputStream) throws IOException {
        dataOutputStream.writeInt(this.f18139a);
        dataOutputStream.writeUTF(this.f18140b);
        this.f18142f.m20540a(dataOutputStream);
    }

    /* renamed from: a */
    public ContentMetadata m20592a() {
        return this.f18142f;
    }

    /* renamed from: a */
    public boolean m20586a(ContentMetadataMutations kVar) {
        DefaultContentMetadata lVar = this.f18142f;
        this.f18142f = lVar.m20542a(kVar);
        return !this.f18142f.equals(lVar);
    }

    /* renamed from: b */
    public boolean m20582b() {
        return this.f18143g;
    }

    /* renamed from: a */
    public void m20583a(boolean z) {
        this.f18143g = z;
    }

    /* renamed from: a */
    public void m20585a(SimpleCacheSpan pVar) {
        this.f18141e.add(pVar);
    }

    /* renamed from: c */
    public TreeSet<SimpleCacheSpan> m20580c() {
        return this.f18141e;
    }

    /* renamed from: a */
    public SimpleCacheSpan m20589a(long j) {
        SimpleCacheSpan a = SimpleCacheSpan.m20486a(this.f18140b, j);
        SimpleCacheSpan floor = this.f18141e.floor(a);
        if (floor != null && floor.f18128b + floor.f18129c > j) {
            return floor;
        }
        SimpleCacheSpan ceiling = this.f18141e.ceiling(a);
        if (ceiling == null) {
            return SimpleCacheSpan.m20483b(this.f18140b, j);
        }
        return SimpleCacheSpan.m20485a(this.f18140b, j, ceiling.f18128b - j);
    }

    /* renamed from: a */
    public long m20588a(long j, long j2) {
        SimpleCacheSpan a = m20589a(j);
        if (a.m20601b()) {
            return -Math.min(a.m20603a() ? Long.MAX_VALUE : a.f18129c, j2);
        }
        long j3 = j + j2;
        long j4 = a.f18128b + a.f18129c;
        if (j4 < j3) {
            for (SimpleCacheSpan pVar : this.f18141e.tailSet(a, false)) {
                if (pVar.f18128b > j4) {
                    break;
                }
                j4 = Math.max(j4, pVar.f18128b + pVar.f18129c);
                if (j4 >= j3) {
                    break;
                }
            }
        }
        return Math.min(j4 - j, j2);
    }

    /* renamed from: b */
    public SimpleCacheSpan m20581b(SimpleCacheSpan pVar) throws Cache.CacheException {
        Assertions.m20400b(this.f18141e.remove(pVar));
        SimpleCacheSpan a = pVar.m20489a(this.f18139a);
        if (pVar.f18131e.renameTo(a.f18131e)) {
            this.f18141e.add(a);
            return a;
        }
        throw new Cache.CacheException("Renaming of " + pVar.f18131e + " to " + a.f18131e + " failed.");
    }

    /* renamed from: d */
    public boolean m20579d() {
        return this.f18141e.isEmpty();
    }

    /* renamed from: a */
    public boolean m20587a(CacheSpan dVar) {
        if (!this.f18141e.remove(dVar)) {
            return false;
        }
        dVar.f18131e.delete();
        return true;
    }

    /* renamed from: a */
    public int m20591a(int i) {
        int hashCode = (this.f18139a * 31) + this.f18140b.hashCode();
        if (i >= 2) {
            return (hashCode * 31) + this.f18142f.hashCode();
        }
        long a = ContentMetadataInternal.m20555a(this.f18142f);
        return (hashCode * 31) + ((int) (a ^ (a >>> 32)));
    }

    public int hashCode() {
        return (m20591a(Integer.MAX_VALUE) * 31) + this.f18141e.hashCode();
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CachedContent fVar = (CachedContent) obj;
        return this.f18139a == fVar.f18139a && this.f18140b.equals(fVar.f18140b) && this.f18141e.equals(fVar.f18141e) && this.f18142f.equals(fVar.f18142f);
    }
}
