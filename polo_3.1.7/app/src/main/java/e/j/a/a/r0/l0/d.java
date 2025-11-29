package e.j.a.a.r0.l0;

import android.support.annotation.Nullable;
import android.util.Base64;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import e.j.a.a.m0.v.m;
import e.j.a.a.r0.a0;
import e.j.a.a.r0.d0;
import e.j.a.a.r0.e0;
import e.j.a.a.r0.i0.g;
import e.j.a.a.r0.l0.c;
import e.j.a.a.r0.l0.f.a;
import e.j.a.a.r0.r;
import e.j.a.a.r0.y;
import e.j.a.a.t0.f;
import e.j.a.a.v0.a0;
import e.j.a.a.v0.v;
import e.j.a.a.v0.w;
import java.io.IOException;
import java.util.ArrayList;

/* compiled from: SsMediaPeriod.java */
/* loaded from: classes.dex */
public final class d implements y, e0.a<g<c>> {

    /* renamed from: b  reason: collision with root package name */
    public final c.a f10257b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    public final a0 f10258c;

    /* renamed from: d  reason: collision with root package name */
    public final w f10259d;

    /* renamed from: e  reason: collision with root package name */
    public final v f10260e;

    /* renamed from: f  reason: collision with root package name */
    public final a0.a f10261f;

    /* renamed from: g  reason: collision with root package name */
    public final e.j.a.a.v0.d f10262g;

    /* renamed from: h  reason: collision with root package name */
    public final TrackGroupArray f10263h;

    /* renamed from: i  reason: collision with root package name */
    public final m[] f10264i;
    public final r j;
    @Nullable
    public y.a k;
    public a l;
    public g<c>[] m;
    public e0 n;
    public boolean o;

    public d(a aVar, c.a aVar2, @Nullable e.j.a.a.v0.a0 a0Var, r rVar, v vVar, a0.a aVar3, w wVar, e.j.a.a.v0.d dVar) {
        this.f10257b = aVar2;
        this.f10258c = a0Var;
        this.f10259d = wVar;
        this.f10260e = vVar;
        this.f10261f = aVar3;
        this.f10262g = dVar;
        this.j = rVar;
        this.f10263h = b(aVar);
        a.C0102a aVar4 = aVar.f10279e;
        if (aVar4 != null) {
            this.f10264i = new m[]{new m(true, null, 8, a(aVar4.f10284b), 0, 0, null)};
        } else {
            this.f10264i = null;
        }
        this.l = aVar;
        this.m = a(0);
        this.n = rVar.a(this.m);
        aVar3.a();
    }

    @Override // e.j.a.a.r0.y, e.j.a.a.r0.e0
    public boolean b(long j) {
        return this.n.b(j);
    }

    @Override // e.j.a.a.r0.y
    public void c() throws IOException {
        this.f10259d.a();
    }

    @Override // e.j.a.a.r0.y
    public long d() {
        if (this.o) {
            return -9223372036854775807L;
        }
        this.f10261f.c();
        this.o = true;
        return -9223372036854775807L;
    }

    @Override // e.j.a.a.r0.y
    public TrackGroupArray e() {
        return this.f10263h;
    }

    @Override // e.j.a.a.r0.y, e.j.a.a.r0.e0
    public long f() {
        return this.n.f();
    }

    public void a(a aVar) {
        this.l = aVar;
        for (g<c> gVar : this.m) {
            gVar.h().a(aVar);
        }
        this.k.a((y.a) this);
    }

    @Override // e.j.a.a.r0.y, e.j.a.a.r0.e0
    public long b() {
        return this.n.b();
    }

    @Override // e.j.a.a.r0.y, e.j.a.a.r0.e0
    public void c(long j) {
        this.n.c(j);
    }

    public static TrackGroupArray b(a aVar) {
        TrackGroup[] trackGroupArr = new TrackGroup[aVar.f10280f.length];
        int i2 = 0;
        while (true) {
            a.b[] bVarArr = aVar.f10280f;
            if (i2 >= bVarArr.length) {
                return new TrackGroupArray(trackGroupArr);
            }
            trackGroupArr[i2] = new TrackGroup(bVarArr[i2].j);
            i2++;
        }
    }

    public void a() {
        for (g<c> gVar : this.m) {
            gVar.l();
        }
        this.k = null;
        this.f10261f.b();
    }

    @Override // e.j.a.a.r0.y
    public void a(y.a aVar, long j) {
        this.k = aVar;
        aVar.a((y) this);
    }

    @Override // e.j.a.a.r0.y
    public long a(f[] fVarArr, boolean[] zArr, d0[] d0VarArr, boolean[] zArr2, long j) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < fVarArr.length; i2++) {
            if (d0VarArr[i2] != null) {
                g gVar = (g) d0VarArr[i2];
                if (fVarArr[i2] == null || !zArr[i2]) {
                    gVar.l();
                    d0VarArr[i2] = null;
                } else {
                    arrayList.add(gVar);
                }
            }
            if (d0VarArr[i2] == null && fVarArr[i2] != null) {
                g<c> a2 = a(fVarArr[i2], j);
                arrayList.add(a2);
                d0VarArr[i2] = a2;
                zArr2[i2] = true;
            }
        }
        this.m = a(arrayList.size());
        arrayList.toArray(this.m);
        this.n = this.j.a(this.m);
        return j;
    }

    @Override // e.j.a.a.r0.y
    public void a(long j, boolean z) {
        for (g<c> gVar : this.m) {
            gVar.a(j, z);
        }
    }

    @Override // e.j.a.a.r0.y
    public long a(long j) {
        for (g<c> gVar : this.m) {
            gVar.a(j);
        }
        return j;
    }

    @Override // e.j.a.a.r0.y
    public long a(long j, e.j.a.a.e0 e0Var) {
        g<c>[] gVarArr;
        for (g<c> gVar : this.m) {
            if (gVar.f9947b == 2) {
                return gVar.a(j, e0Var);
            }
        }
        return j;
    }

    public void a(g<c> gVar) {
        this.k.a((y.a) this);
    }

    public final g<c> a(f fVar, long j) {
        int a2 = this.f10263h.a(fVar.a());
        return new g<>(this.l.f10280f[a2].f10285a, null, null, this.f10257b.a(this.f10259d, this.l, a2, fVar, this.f10264i, this.f10258c), this, this.f10262g, j, this.f10260e, this.f10261f);
    }

    public static g<c>[] a(int i2) {
        return new g[i2];
    }

    public static byte[] a(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < bArr.length; i2 += 2) {
            sb.append((char) bArr[i2]);
        }
        String sb2 = sb.toString();
        byte[] decode = Base64.decode(sb2.substring(sb2.indexOf("<KID>") + 5, sb2.indexOf("</KID>")), 0);
        a(decode, 0, 3);
        a(decode, 1, 2);
        a(decode, 4, 5);
        a(decode, 6, 7);
        return decode;
    }

    public static void a(byte[] bArr, int i2, int i3) {
        byte b2 = bArr[i2];
        bArr[i2] = bArr[i3];
        bArr[i3] = b2;
    }
}
