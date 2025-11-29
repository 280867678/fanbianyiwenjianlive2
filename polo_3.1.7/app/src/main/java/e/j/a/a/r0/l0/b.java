package e.j.a.a.r0.l0;

import android.net.Uri;
import android.support.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import e.j.a.a.e0;
import e.j.a.a.m0.v.g;
import e.j.a.a.m0.v.l;
import e.j.a.a.m0.v.m;
import e.j.a.a.r0.i0.d;
import e.j.a.a.r0.i0.e;
import e.j.a.a.r0.i0.i;
import e.j.a.a.r0.l0.c;
import e.j.a.a.r0.l0.f.a;
import e.j.a.a.t0.f;
import e.j.a.a.v0.a0;
import e.j.a.a.v0.j;
import e.j.a.a.v0.w;
import e.j.a.a.w0.i0;
import java.io.IOException;
import java.util.List;

/* compiled from: DefaultSsChunkSource.java */
/* loaded from: classes.dex */
public class b implements c {

    /* renamed from: a  reason: collision with root package name */
    public final w f10248a;

    /* renamed from: b  reason: collision with root package name */
    public final int f10249b;

    /* renamed from: c  reason: collision with root package name */
    public final f f10250c;

    /* renamed from: d  reason: collision with root package name */
    public final e[] f10251d;

    /* renamed from: e  reason: collision with root package name */
    public final j f10252e;

    /* renamed from: f  reason: collision with root package name */
    public e.j.a.a.r0.l0.f.a f10253f;

    /* renamed from: g  reason: collision with root package name */
    public int f10254g;

    /* renamed from: h  reason: collision with root package name */
    public IOException f10255h;

    /* compiled from: DefaultSsChunkSource.java */
    /* loaded from: classes.dex */
    public static final class a implements c.a {

        /* renamed from: a  reason: collision with root package name */
        public final j.a f10256a;

        public a(j.a aVar) {
            this.f10256a = aVar;
        }

        @Override // e.j.a.a.r0.l0.c.a
        public c a(w wVar, e.j.a.a.r0.l0.f.a aVar, int i2, f fVar, m[] mVarArr, @Nullable a0 a0Var) {
            j a2 = this.f10256a.a();
            if (a0Var != null) {
                a2.a(a0Var);
            }
            return new b(wVar, aVar, i2, fVar, a2, mVarArr);
        }
    }

    /* compiled from: DefaultSsChunkSource.java */
    /* renamed from: e.j.a.a.r0.l0.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0101b extends e.j.a.a.r0.i0.b {
        public C0101b(a.b bVar, int i2, int i3) {
            super(i3, bVar.k - 1);
        }
    }

    public b(w wVar, e.j.a.a.r0.l0.f.a aVar, int i2, f fVar, j jVar, m[] mVarArr) {
        this.f10248a = wVar;
        this.f10253f = aVar;
        this.f10249b = i2;
        this.f10250c = fVar;
        this.f10252e = jVar;
        a.b bVar = aVar.f10280f[i2];
        this.f10251d = new e[fVar.length()];
        for (int i3 = 0; i3 < this.f10251d.length; i3++) {
            int b2 = fVar.b(i3);
            Format format = bVar.j[b2];
            this.f10251d[i3] = new e(new g(3, null, new l(b2, bVar.f10285a, bVar.f10287c, -9223372036854775807L, aVar.f10281g, format, 0, mVarArr, bVar.f10285a == 2 ? 4 : 0, null, null), null), bVar.f10285a, format);
        }
    }

    @Override // e.j.a.a.r0.i0.h
    public long a(long j, e0 e0Var) {
        a.b bVar = this.f10253f.f10280f[this.f10249b];
        int a2 = bVar.a(j);
        long b2 = bVar.b(a2);
        return i0.a(j, e0Var, b2, (b2 >= j || a2 >= bVar.k + (-1)) ? b2 : bVar.b(a2 + 1));
    }

    @Override // e.j.a.a.r0.i0.h
    public void a(d dVar) {
    }

    @Override // e.j.a.a.r0.l0.c
    public void a(e.j.a.a.r0.l0.f.a aVar) {
        a.b[] bVarArr = this.f10253f.f10280f;
        int i2 = this.f10249b;
        a.b bVar = bVarArr[i2];
        int i3 = bVar.k;
        a.b bVar2 = aVar.f10280f[i2];
        if (i3 == 0 || bVar2.k == 0) {
            this.f10254g += i3;
        } else {
            int i4 = i3 - 1;
            long b2 = bVar.b(i4) + bVar.a(i4);
            long b3 = bVar2.b(0);
            if (b2 <= b3) {
                this.f10254g += i3;
            } else {
                this.f10254g += bVar.a(b3);
            }
        }
        this.f10253f = aVar;
    }

    @Override // e.j.a.a.r0.i0.h
    public void a() throws IOException {
        IOException iOException = this.f10255h;
        if (iOException == null) {
            this.f10248a.a();
            return;
        }
        throw iOException;
    }

    @Override // e.j.a.a.r0.i0.h
    public int a(long j, List<? extends e.j.a.a.r0.i0.l> list) {
        if (this.f10255h != null || this.f10250c.length() < 2) {
            return list.size();
        }
        return this.f10250c.a(j, list);
    }

    @Override // e.j.a.a.r0.i0.h
    public final void a(long j, long j2, List<? extends e.j.a.a.r0.i0.l> list, e.j.a.a.r0.i0.f fVar) {
        int i2;
        long j3 = j2;
        if (this.f10255h == null) {
            e.j.a.a.r0.l0.f.a aVar = this.f10253f;
            a.b bVar = aVar.f10280f[this.f10249b];
            if (bVar.k == 0) {
                fVar.f9946b = !aVar.f10278d;
                return;
            }
            if (list.isEmpty()) {
                i2 = bVar.a(j3);
            } else {
                i2 = (int) (((e.j.a.a.r0.i0.l) list.get(list.size() - 1)).g() - this.f10254g);
                if (i2 < 0) {
                    this.f10255h = new BehindLiveWindowException();
                    return;
                }
            }
            if (i2 >= bVar.k) {
                fVar.f9946b = !this.f10253f.f10278d;
                return;
            }
            long j4 = j3 - j;
            long a2 = a(j);
            e.j.a.a.r0.i0.m[] mVarArr = new e.j.a.a.r0.i0.m[this.f10250c.length()];
            for (int i3 = 0; i3 < mVarArr.length; i3++) {
                mVarArr[i3] = new C0101b(bVar, this.f10250c.b(i3), i2);
            }
            this.f10250c.a(j, j4, a2, list, mVarArr);
            long b2 = bVar.b(i2);
            long a3 = b2 + bVar.a(i2);
            if (!list.isEmpty()) {
                j3 = -9223372036854775807L;
            }
            int i4 = i2 + this.f10254g;
            int b3 = this.f10250c.b();
            e eVar = this.f10251d[b3];
            fVar.f9945a = a(this.f10250c.f(), this.f10252e, bVar.a(this.f10250c.b(b3), i2), null, i4, b2, a3, j3, this.f10250c.g(), this.f10250c.h(), eVar);
        }
    }

    @Override // e.j.a.a.r0.i0.h
    public boolean a(d dVar, boolean z, Exception exc, long j) {
        if (z && j != -9223372036854775807L) {
            f fVar = this.f10250c;
            if (fVar.a(fVar.a(dVar.f9924c), j)) {
                return true;
            }
        }
        return false;
    }

    public static e.j.a.a.r0.i0.l a(Format format, j jVar, Uri uri, String str, int i2, long j, long j2, long j3, int i3, Object obj, e eVar) {
        return new i(jVar, new e.j.a.a.v0.l(uri, 0L, -1L, str), format, i3, obj, j, j2, j3, -9223372036854775807L, i2, 1, j, eVar);
    }

    public final long a(long j) {
        e.j.a.a.r0.l0.f.a aVar = this.f10253f;
        if (!aVar.f10278d) {
            return -9223372036854775807L;
        }
        a.b bVar = aVar.f10280f[this.f10249b];
        int i2 = bVar.k - 1;
        return (bVar.b(i2) + bVar.a(i2)) - j;
    }
}
