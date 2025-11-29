package e.j.a.a.v0.b0;

import android.support.annotation.Nullable;
import android.support.v7.widget.RecyclerView;
import com.google.android.exoplayer2.upstream.cache.Cache;
import e.j.a.a.w0.e;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.TreeSet;

/* compiled from: CachedContent.java */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: a  reason: collision with root package name */
    public final int f10701a;

    /* renamed from: b  reason: collision with root package name */
    public final String f10702b;

    /* renamed from: e  reason: collision with root package name */
    public boolean f10705e;

    /* renamed from: d  reason: collision with root package name */
    public n f10704d = n.f10717c;

    /* renamed from: c  reason: collision with root package name */
    public final TreeSet<q> f10703c = new TreeSet<>();

    public i(int i2, String str) {
        this.f10701a = i2;
        this.f10702b = str;
    }

    public static i a(int i2, DataInputStream dataInputStream) throws IOException {
        i iVar = new i(dataInputStream.readInt(), dataInputStream.readUTF());
        if (i2 < 2) {
            long readLong = dataInputStream.readLong();
            m mVar = new m();
            l.a(mVar, readLong);
            iVar.a(mVar);
        } else {
            iVar.f10704d = n.a(dataInputStream);
        }
        return iVar;
    }

    public TreeSet<q> b() {
        return this.f10703c;
    }

    public boolean c() {
        return this.f10703c.isEmpty();
    }

    public boolean d() {
        return this.f10705e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i.class != obj.getClass()) {
            return false;
        }
        i iVar = (i) obj;
        return this.f10701a == iVar.f10701a && this.f10702b.equals(iVar.f10702b) && this.f10703c.equals(iVar.f10703c) && this.f10704d.equals(iVar.f10704d);
    }

    public int hashCode() {
        return (a(Integer.MAX_VALUE) * 31) + this.f10703c.hashCode();
    }

    public q b(q qVar) throws Cache.CacheException {
        q a2 = qVar.a(this.f10701a);
        if (qVar.f10698f.renameTo(a2.f10698f)) {
            e.b(this.f10703c.remove(qVar));
            this.f10703c.add(a2);
            return a2;
        }
        throw new Cache.CacheException("Renaming of " + qVar.f10698f + " to " + a2.f10698f + " failed.");
    }

    public void a(DataOutputStream dataOutputStream) throws IOException {
        dataOutputStream.writeInt(this.f10701a);
        dataOutputStream.writeUTF(this.f10702b);
        this.f10704d.a(dataOutputStream);
    }

    public k a() {
        return this.f10704d;
    }

    public boolean a(m mVar) {
        n nVar = this.f10704d;
        this.f10704d = nVar.a(mVar);
        return !this.f10704d.equals(nVar);
    }

    public void a(boolean z) {
        this.f10705e = z;
    }

    public void a(q qVar) {
        this.f10703c.add(qVar);
    }

    public q a(long j) {
        q a2 = q.a(this.f10702b, j);
        q floor = this.f10703c.floor(a2);
        if (floor != null && floor.f10695c + floor.f10696d > j) {
            return floor;
        }
        q ceiling = this.f10703c.ceiling(a2);
        if (ceiling == null) {
            return q.b(this.f10702b, j);
        }
        return q.a(this.f10702b, j, ceiling.f10695c - j);
    }

    public long a(long j, long j2) {
        q a2 = a(j);
        if (a2.a()) {
            return -Math.min(a2.b() ? RecyclerView.FOREVER_NS : a2.f10696d, j2);
        }
        long j3 = j + j2;
        long j4 = a2.f10695c + a2.f10696d;
        if (j4 < j3) {
            for (q qVar : this.f10703c.tailSet(a2, false)) {
                long j5 = qVar.f10695c;
                if (j5 > j4) {
                    break;
                }
                j4 = Math.max(j4, j5 + qVar.f10696d);
                if (j4 >= j3) {
                    break;
                }
            }
        }
        return Math.min(j4 - j, j2);
    }

    public boolean a(g gVar) {
        if (!this.f10703c.remove(gVar)) {
            return false;
        }
        gVar.f10698f.delete();
        return true;
    }

    public int a(int i2) {
        int i3;
        int i4;
        int hashCode = (this.f10701a * 31) + this.f10702b.hashCode();
        if (i2 < 2) {
            long a2 = l.a(this.f10704d);
            i4 = hashCode * 31;
            i3 = (int) (a2 ^ (a2 >>> 32));
        } else {
            i4 = hashCode * 31;
            i3 = this.f10704d.hashCode();
        }
        return i4 + i3;
    }
}
