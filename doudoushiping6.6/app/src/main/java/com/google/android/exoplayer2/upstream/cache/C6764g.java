package com.google.android.exoplayer2.upstream.cache;

import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.util.C6808a;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.TreeSet;

/* renamed from: com.google.android.exoplayer2.upstream.cache.g */
/* loaded from: classes4.dex */
final class C6764g {

    /* renamed from: c */
    private static final int f22277c = 2;

    /* renamed from: d */
    private static final int f22278d = Integer.MAX_VALUE;

    /* renamed from: a */
    public final int f22279a;

    /* renamed from: b */
    public final String f22280b;

    /* renamed from: g */
    private boolean f22283g;

    /* renamed from: f */
    private C6771m f22282f = C6771m.f22312b;

    /* renamed from: e */
    private final TreeSet<C6776q> f22281e = new TreeSet<>();

    /* renamed from: a */
    public static C6764g m48021a(int i, DataInputStream dataInputStream) throws IOException {
        C6764g gVar = new C6764g(dataInputStream.readInt(), dataInputStream.readUTF());
        if (i < 2) {
            long readLong = dataInputStream.readLong();
            C6770l lVar = new C6770l();
            C6769k.m47984a(lVar, readLong);
            gVar.m48017a(lVar);
        } else {
            gVar.f22282f = C6771m.m47972a(dataInputStream);
        }
        return gVar;
    }

    public C6764g(int i, String str) {
        this.f22279a = i;
        this.f22280b = str;
    }

    /* renamed from: a */
    public void m48015a(DataOutputStream dataOutputStream) throws IOException {
        dataOutputStream.writeInt(this.f22279a);
        dataOutputStream.writeUTF(this.f22280b);
        this.f22282f.m47971a(dataOutputStream);
    }

    /* renamed from: a */
    public AbstractC6768j m48023a() {
        return this.f22282f;
    }

    /* renamed from: a */
    public boolean m48017a(C6770l lVar) {
        C6771m mVar = this.f22282f;
        this.f22282f = mVar.m47973a(lVar);
        return !this.f22282f.equals(mVar);
    }

    /* renamed from: b */
    public boolean m48013b() {
        return this.f22283g;
    }

    /* renamed from: a */
    public void m48014a(boolean z) {
        this.f22283g = z;
    }

    /* renamed from: a */
    public void m48016a(C6776q qVar) {
        this.f22281e.add(qVar);
    }

    /* renamed from: c */
    public TreeSet<C6776q> m48011c() {
        return this.f22281e;
    }

    /* renamed from: a */
    public C6776q m48020a(long j) {
        C6776q a = C6776q.m47917a(this.f22280b, j);
        C6776q floor = this.f22281e.floor(a);
        if (floor != null && floor.f22268b + floor.f22269c > j) {
            return floor;
        }
        C6776q ceiling = this.f22281e.ceiling(a);
        if (ceiling == null) {
            return C6776q.m47914b(this.f22280b, j);
        }
        return C6776q.m47916a(this.f22280b, j, ceiling.f22268b - j);
    }

    /* renamed from: a */
    public long m48019a(long j, long j2) {
        C6776q a = m48020a(j);
        if (a.m48032b()) {
            return -Math.min(a.m48034a() ? Long.MAX_VALUE : a.f22269c, j2);
        }
        long j3 = j + j2;
        long j4 = a.f22268b + a.f22269c;
        if (j4 < j3) {
            for (C6776q qVar : this.f22281e.tailSet(a, false)) {
                if (qVar.f22268b > j4) {
                    break;
                }
                j4 = Math.max(j4, qVar.f22268b + qVar.f22269c);
                if (j4 >= j3) {
                    break;
                }
            }
        }
        return Math.min(j4 - j, j2);
    }

    /* renamed from: b */
    public C6776q m48012b(C6776q qVar) throws Cache.CacheException {
        C6808a.m47822b(this.f22281e.remove(qVar));
        C6776q a = qVar.m47920a(this.f22279a);
        if (qVar.f22271e.renameTo(a.f22271e)) {
            this.f22281e.add(a);
            return a;
        }
        throw new Cache.CacheException("Renaming of " + qVar.f22271e + " to " + a.f22271e + " failed.");
    }

    /* renamed from: d */
    public boolean m48010d() {
        return this.f22281e.isEmpty();
    }

    /* renamed from: a */
    public boolean m48018a(C6761e eVar) {
        if (!this.f22281e.remove(eVar)) {
            return false;
        }
        eVar.f22271e.delete();
        return true;
    }

    /* renamed from: a */
    public int m48022a(int i) {
        int i2;
        int i3;
        int hashCode = (this.f22279a * 31) + this.f22280b.hashCode();
        if (i < 2) {
            long a = C6769k.m47986a(this.f22282f);
            i3 = hashCode * 31;
            i2 = (int) (a ^ (a >>> 32));
        } else {
            i3 = hashCode * 31;
            i2 = this.f22282f.hashCode();
        }
        return i3 + i2;
    }

    public int hashCode() {
        return (m48022a(Integer.MAX_VALUE) * 31) + this.f22281e.hashCode();
    }

    public boolean equals(@AbstractC0209ag Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C6764g gVar = (C6764g) obj;
        return this.f22279a == gVar.f22279a && this.f22280b.equals(gVar.f22280b) && this.f22281e.equals(gVar.f22281e) && this.f22282f.equals(gVar.f22282f);
    }
}
