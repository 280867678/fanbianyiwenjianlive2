package com.google.android.exoplayer2.source.e0;

import android.util.Base64;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.extractor.mp4.g;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.d0.f;
import com.google.android.exoplayer2.source.e0.d;
import com.google.android.exoplayer2.source.r;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.a;
import com.google.android.exoplayer2.source.t;
import com.google.android.exoplayer2.source.x;
import com.google.android.exoplayer2.source.y;
import com.google.android.exoplayer2.upstream.b;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SsMediaPeriod.java */
/* loaded from: classes.dex */
public final class e implements r, y.a<f<d>> {
    private static final int B0 = 8;
    private boolean A0;
    private final d.a o0;
    private final com.google.android.exoplayer2.upstream.r p0;
    private final int q0;
    private final t.a r0;
    private final b s0;
    private final TrackGroupArray t0;
    private final g[] u0;
    private final com.google.android.exoplayer2.source.g v0;
    @Nullable
    private r.a w0;
    private a x0;
    private f<d>[] y0;
    private y z0;

    public e(a aVar, d.a aVar2, com.google.android.exoplayer2.source.g gVar, int i, t.a aVar3, com.google.android.exoplayer2.upstream.r rVar, b bVar) {
        this.o0 = aVar2;
        this.p0 = rVar;
        this.q0 = i;
        this.r0 = aVar3;
        this.s0 = bVar;
        this.v0 = gVar;
        this.t0 = b(aVar);
        a.C0201a aVar4 = aVar.e;
        if (aVar4 != null) {
            this.u0 = new g[]{new g(true, null, 8, a(aVar4.f5295b), 0, 0, null)};
        } else {
            this.u0 = null;
        }
        this.x0 = aVar;
        this.y0 = a(0);
        this.z0 = gVar.a(this.y0);
        aVar3.a();
    }

    @Override // com.google.android.exoplayer2.source.r, com.google.android.exoplayer2.source.y
    public boolean b(long j) {
        return this.z0.b(j);
    }

    @Override // com.google.android.exoplayer2.source.r
    public void c() throws IOException {
        this.p0.a();
    }

    @Override // com.google.android.exoplayer2.source.r
    public long d() {
        if (this.A0) {
            return C.f4435b;
        }
        this.r0.c();
        this.A0 = true;
        return C.f4435b;
    }

    @Override // com.google.android.exoplayer2.source.r
    public TrackGroupArray e() {
        return this.t0;
    }

    @Override // com.google.android.exoplayer2.source.r, com.google.android.exoplayer2.source.y
    public long f() {
        return this.z0.f();
    }

    public void g() {
        for (f<d> fVar : this.y0) {
            fVar.j();
        }
        this.w0 = null;
        this.r0.b();
    }

    public void a(a aVar) {
        this.x0 = aVar;
        for (f<d> fVar : this.y0) {
            fVar.h().a(aVar);
        }
        this.w0.a((r.a) this);
    }

    @Override // com.google.android.exoplayer2.source.r, com.google.android.exoplayer2.source.y
    public long b() {
        return this.z0.b();
    }

    @Override // com.google.android.exoplayer2.source.r, com.google.android.exoplayer2.source.y
    public void c(long j) {
        this.z0.c(j);
    }

    private static TrackGroupArray b(a aVar) {
        TrackGroup[] trackGroupArr = new TrackGroup[aVar.f.length];
        int i = 0;
        while (true) {
            a.b[] bVarArr = aVar.f;
            if (i >= bVarArr.length) {
                return new TrackGroupArray(trackGroupArr);
            }
            trackGroupArr[i] = new TrackGroup(bVarArr[i].j);
            i++;
        }
    }

    @Override // com.google.android.exoplayer2.source.r
    public void a(r.a aVar, long j) {
        this.w0 = aVar;
        aVar.a((r) this);
    }

    @Override // com.google.android.exoplayer2.source.r
    public long a(com.google.android.exoplayer2.trackselection.f[] fVarArr, boolean[] zArr, x[] xVarArr, boolean[] zArr2, long j) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < fVarArr.length; i++) {
            if (xVarArr[i] != null) {
                f fVar = (f) xVarArr[i];
                if (fVarArr[i] == null || !zArr[i]) {
                    fVar.j();
                    xVarArr[i] = null;
                } else {
                    arrayList.add(fVar);
                }
            }
            if (xVarArr[i] == null && fVarArr[i] != null) {
                f<d> a2 = a(fVarArr[i], j);
                arrayList.add(a2);
                xVarArr[i] = a2;
                zArr2[i] = true;
            }
        }
        this.y0 = a(arrayList.size());
        arrayList.toArray(this.y0);
        this.z0 = this.v0.a(this.y0);
        return j;
    }

    @Override // com.google.android.exoplayer2.source.r
    public void a(long j, boolean z) {
        for (f<d> fVar : this.y0) {
            fVar.a(j, z);
        }
    }

    @Override // com.google.android.exoplayer2.source.r
    public long a(long j) {
        for (f<d> fVar : this.y0) {
            fVar.a(j);
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.r
    public long a(long j, com.google.android.exoplayer2.y yVar) {
        f<d>[] fVarArr;
        for (f<d> fVar : this.y0) {
            if (fVar.o0 == 2) {
                return fVar.a(j, yVar);
            }
        }
        return j;
    }

    public void a(f<d> fVar) {
        this.w0.a((r.a) this);
    }

    private f<d> a(com.google.android.exoplayer2.trackselection.f fVar, long j) {
        int a2 = this.t0.a(fVar.a());
        return new f<>(this.x0.f[a2].f5296a, null, null, this.o0.a(this.p0, this.x0, a2, fVar, this.u0), this, this.s0, j, this.q0, this.r0);
    }

    private static f<d>[] a(int i) {
        return new f[i];
    }

    private static byte[] a(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < bArr.length; i += 2) {
            sb.append((char) bArr[i]);
        }
        String sb2 = sb.toString();
        byte[] decode = Base64.decode(sb2.substring(sb2.indexOf("<KID>") + 5, sb2.indexOf("</KID>")), 0);
        a(decode, 0, 3);
        a(decode, 1, 2);
        a(decode, 4, 5);
        a(decode, 6, 7);
        return decode;
    }

    private static void a(byte[] bArr, int i, int i2) {
        byte b2 = bArr[i];
        bArr[i] = bArr[i2];
        bArr[i2] = b2;
    }
}
