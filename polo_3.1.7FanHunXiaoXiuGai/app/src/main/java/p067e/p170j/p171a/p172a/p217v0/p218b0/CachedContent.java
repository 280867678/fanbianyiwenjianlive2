package p067e.p170j.p171a.p172a.p217v0.p218b0;

import android.support.annotation.Nullable;
import android.support.p004v7.widget.RecyclerView;
import com.google.android.exoplayer2.upstream.cache.Cache;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.TreeSet;
import p067e.p170j.p171a.p172a.p219w0.Assertions;

/* renamed from: e.j.a.a.v0.b0.i */
/* loaded from: classes.dex */
public final class CachedContent {

    /* renamed from: a */
    public final int f16245a;

    /* renamed from: b */
    public final String f16246b;

    /* renamed from: e */
    public boolean f16249e;

    /* renamed from: d */
    public DefaultContentMetadata f16248d = DefaultContentMetadata.f16261c;

    /* renamed from: c */
    public final TreeSet<SimpleCacheSpan> f16247c = new TreeSet<>();

    public CachedContent(int i, String str) {
        this.f16245a = i;
        this.f16246b = str;
    }

    /* renamed from: a */
    public static CachedContent m6563a(int i, DataInputStream dataInputStream) throws IOException {
        CachedContent iVar = new CachedContent(dataInputStream.readInt(), dataInputStream.readUTF());
        if (i < 2) {
            long readLong = dataInputStream.readLong();
            ContentMetadataMutations mVar = new ContentMetadataMutations();
            ContentMetadataInternal.m6531a(mVar, readLong);
            iVar.m6559a(mVar);
        } else {
            iVar.f16248d = DefaultContentMetadata.m6521a(dataInputStream);
        }
        return iVar;
    }

    /* renamed from: b */
    public TreeSet<SimpleCacheSpan> m6555b() {
        return this.f16247c;
    }

    /* renamed from: c */
    public boolean m6553c() {
        return this.f16247c.isEmpty();
    }

    /* renamed from: d */
    public boolean m6552d() {
        return this.f16249e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || CachedContent.class != obj.getClass()) {
            return false;
        }
        CachedContent iVar = (CachedContent) obj;
        return this.f16245a == iVar.f16245a && this.f16246b.equals(iVar.f16246b) && this.f16247c.equals(iVar.f16247c) && this.f16248d.equals(iVar.f16248d);
    }

    public int hashCode() {
        return (m6564a(Integer.MAX_VALUE) * 31) + this.f16247c.hashCode();
    }

    /* renamed from: b */
    public SimpleCacheSpan m6554b(SimpleCacheSpan qVar) throws Cache.CacheException {
        SimpleCacheSpan a = qVar.m6478a(this.f16245a);
        if (qVar.f16242f.renameTo(a.f16242f)) {
            Assertions.m6341b(this.f16247c.remove(qVar));
            this.f16247c.add(a);
            return a;
        }
        throw new Cache.CacheException("Renaming of " + qVar.f16242f + " to " + a.f16242f + " failed.");
    }

    /* renamed from: a */
    public void m6557a(DataOutputStream dataOutputStream) throws IOException {
        dataOutputStream.writeInt(this.f16245a);
        dataOutputStream.writeUTF(this.f16246b);
        this.f16248d.m6520a(dataOutputStream);
    }

    /* renamed from: a */
    public ContentMetadata m6565a() {
        return this.f16248d;
    }

    /* renamed from: a */
    public boolean m6559a(ContentMetadataMutations mVar) {
        DefaultContentMetadata nVar = this.f16248d;
        this.f16248d = nVar.m6522a(mVar);
        return !this.f16248d.equals(nVar);
    }

    /* renamed from: a */
    public void m6556a(boolean z) {
        this.f16249e = z;
    }

    /* renamed from: a */
    public void m6558a(SimpleCacheSpan qVar) {
        this.f16247c.add(qVar);
    }

    /* renamed from: a */
    public SimpleCacheSpan m6562a(long j) {
        SimpleCacheSpan a = SimpleCacheSpan.m6475a(this.f16246b, j);
        SimpleCacheSpan floor = this.f16247c.floor(a);
        if (floor != null && floor.f16239c + floor.f16240d > j) {
            return floor;
        }
        SimpleCacheSpan ceiling = this.f16247c.ceiling(a);
        if (ceiling == null) {
            return SimpleCacheSpan.m6472b(this.f16246b, j);
        }
        return SimpleCacheSpan.m6474a(this.f16246b, j, ceiling.f16239c - j);
    }

    /* renamed from: a */
    public long m6561a(long j, long j2) {
        SimpleCacheSpan a = m6562a(j);
        if (a.m6571a()) {
            return -Math.min(a.m6569b() ? RecyclerView.FOREVER_NS : a.f16240d, j2);
        }
        long j3 = j + j2;
        long j4 = a.f16239c + a.f16240d;
        if (j4 < j3) {
            for (SimpleCacheSpan qVar : this.f16247c.tailSet(a, false)) {
                long j5 = qVar.f16239c;
                if (j5 > j4) {
                    break;
                }
                j4 = Math.max(j4, j5 + qVar.f16240d);
                if (j4 >= j3) {
                    break;
                }
            }
        }
        return Math.min(j4 - j, j2);
    }

    /* renamed from: a */
    public boolean m6560a(CacheSpan gVar) {
        if (!this.f16247c.remove(gVar)) {
            return false;
        }
        gVar.f16242f.delete();
        return true;
    }

    /* renamed from: a */
    public int m6564a(int i) {
        int i2;
        int i3;
        int hashCode = (this.f16245a * 31) + this.f16246b.hashCode();
        if (i < 2) {
            long a = ContentMetadataInternal.m6533a(this.f16248d);
            i3 = hashCode * 31;
            i2 = (int) (a ^ (a >>> 32));
        } else {
            i3 = hashCode * 31;
            i2 = this.f16248d.hashCode();
        }
        return i3 + i2;
    }
}
