package com.google.android.exoplayer2.upstream.cache;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.util.a;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.TreeSet;

/* compiled from: CachedContent.java */
/* loaded from: classes.dex */
final class f {
    private static final int f = 2;
    private static final int g = Integer.MAX_VALUE;

    /* renamed from: a  reason: collision with root package name */
    public final int f5541a;

    /* renamed from: b  reason: collision with root package name */
    public final String f5542b;
    private boolean e;

    /* renamed from: d  reason: collision with root package name */
    private l f5544d = l.f5555d;

    /* renamed from: c  reason: collision with root package name */
    private final TreeSet<p> f5543c = new TreeSet<>();

    public f(int i, String str) {
        this.f5541a = i;
        this.f5542b = str;
    }

    public static f a(int i, DataInputStream dataInputStream) throws IOException {
        f fVar = new f(dataInputStream.readInt(), dataInputStream.readUTF());
        if (i < 2) {
            long readLong = dataInputStream.readLong();
            k kVar = new k();
            j.a(kVar, readLong);
            fVar.a(kVar);
        } else {
            fVar.f5544d = l.a(dataInputStream);
        }
        return fVar;
    }

    public TreeSet<p> b() {
        return this.f5543c;
    }

    public boolean c() {
        return this.f5543c.isEmpty();
    }

    public boolean d() {
        return this.e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f.class != obj.getClass()) {
            return false;
        }
        f fVar = (f) obj;
        return this.f5541a == fVar.f5541a && this.f5542b.equals(fVar.f5542b) && this.f5543c.equals(fVar.f5543c) && this.f5544d.equals(fVar.f5544d);
    }

    public int hashCode() {
        return (a(Integer.MAX_VALUE) * 31) + this.f5543c.hashCode();
    }

    public p b(p pVar) throws Cache.CacheException {
        a.b(this.f5543c.remove(pVar));
        p a2 = pVar.a(this.f5541a);
        if (pVar.s0.renameTo(a2.s0)) {
            this.f5543c.add(a2);
            return a2;
        }
        throw new Cache.CacheException("Renaming of " + pVar.s0 + " to " + a2.s0 + " failed.");
    }

    public void a(DataOutputStream dataOutputStream) throws IOException {
        dataOutputStream.writeInt(this.f5541a);
        dataOutputStream.writeUTF(this.f5542b);
        this.f5544d.a(dataOutputStream);
    }

    public i a() {
        return this.f5544d;
    }

    public boolean a(k kVar) {
        l lVar = this.f5544d;
        this.f5544d = lVar.a(kVar);
        return !this.f5544d.equals(lVar);
    }

    public void a(boolean z) {
        this.e = z;
    }

    public void a(p pVar) {
        this.f5543c.add(pVar);
    }

    public p a(long j) {
        p a2 = p.a(this.f5542b, j);
        p floor = this.f5543c.floor(a2);
        if (floor != null && floor.p0 + floor.q0 > j) {
            return floor;
        }
        p ceiling = this.f5543c.ceiling(a2);
        if (ceiling == null) {
            return p.b(this.f5542b, j);
        }
        return p.a(this.f5542b, j, ceiling.p0 - j);
    }

    public long a(long j, long j2) {
        p a2 = a(j);
        if (a2.a()) {
            return -Math.min(a2.b() ? Long.MAX_VALUE : a2.q0, j2);
        }
        long j3 = j + j2;
        long j4 = a2.p0 + a2.q0;
        if (j4 < j3) {
            for (p pVar : this.f5543c.tailSet(a2, false)) {
                long j5 = pVar.p0;
                if (j5 > j4) {
                    break;
                }
                j4 = Math.max(j4, j5 + pVar.q0);
                if (j4 >= j3) {
                    break;
                }
            }
        }
        return Math.min(j4 - j, j2);
    }

    public boolean a(d dVar) {
        if (!this.f5543c.remove(dVar)) {
            return false;
        }
        dVar.s0.delete();
        return true;
    }

    public int a(int i) {
        int i2;
        int i3;
        int hashCode = (this.f5541a * 31) + this.f5542b.hashCode();
        if (i < 2) {
            long a2 = j.a(this.f5544d);
            i3 = hashCode * 31;
            i2 = (int) (a2 ^ (a2 >>> 32));
        } else {
            i3 = hashCode * 31;
            i2 = this.f5544d.hashCode();
        }
        return i3 + i2;
    }
}
