package com.google.android.exoplayer2.source.hls;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.g;
import com.google.android.exoplayer2.source.hls.m;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker;
import com.google.android.exoplayer2.source.hls.playlist.b;
import com.google.android.exoplayer2.source.r;
import com.google.android.exoplayer2.source.t;
import com.google.android.exoplayer2.source.x;
import com.google.android.exoplayer2.source.y;
import com.google.android.exoplayer2.upstream.b;
import com.google.android.exoplayer2.util.a;
import com.google.android.exoplayer2.util.b0;
import com.google.android.exoplayer2.util.n;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;

/* compiled from: HlsMediaPeriod.java */
/* loaded from: classes.dex */
public final class j implements r, m.c, HlsPlaylistTracker.a {
    private TrackGroupArray A0;
    private y D0;
    private boolean E0;
    private final g o0;
    private final HlsPlaylistTracker p0;
    private final f q0;
    private final int r0;
    private final t.a s0;
    private final b t0;
    private final g w0;
    private final boolean x0;
    @Nullable
    private r.a y0;
    private int z0;
    private final IdentityHashMap<x, Integer> u0 = new IdentityHashMap<>();
    private final o v0 = new o();
    private m[] B0 = new m[0];
    private m[] C0 = new m[0];

    public j(g gVar, HlsPlaylistTracker hlsPlaylistTracker, f fVar, int i, t.a aVar, b bVar, g gVar2, boolean z) {
        this.o0 = gVar;
        this.p0 = hlsPlaylistTracker;
        this.q0 = fVar;
        this.r0 = i;
        this.s0 = aVar;
        this.t0 = bVar;
        this.w0 = gVar2;
        this.x0 = z;
        this.D0 = gVar2.a(new y[0]);
        aVar.a();
    }

    @Override // com.google.android.exoplayer2.source.r
    public long a(long j, com.google.android.exoplayer2.y yVar) {
        return j;
    }

    @Override // com.google.android.exoplayer2.source.r, com.google.android.exoplayer2.source.y
    public boolean b(long j) {
        if (this.A0 != null) {
            return this.D0.b(j);
        }
        for (m mVar : this.B0) {
            mVar.h();
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.source.r
    public void c() throws IOException {
        for (m mVar : this.B0) {
            mVar.c();
        }
    }

    @Override // com.google.android.exoplayer2.source.r
    public long d() {
        if (this.E0) {
            return C.f4435b;
        }
        this.s0.c();
        this.E0 = true;
        return C.f4435b;
    }

    @Override // com.google.android.exoplayer2.source.r
    public TrackGroupArray e() {
        return this.A0;
    }

    @Override // com.google.android.exoplayer2.source.r, com.google.android.exoplayer2.source.y
    public long f() {
        return this.D0.f();
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.a
    public void g() {
        this.y0.a((r.a) this);
    }

    public void h() {
        this.p0.a(this);
        for (m mVar : this.B0) {
            mVar.j();
        }
        this.y0 = null;
        this.s0.b();
    }

    @Override // com.google.android.exoplayer2.source.r
    public void a(r.a aVar, long j) {
        this.y0 = aVar;
        this.p0.b(this);
        d(j);
    }

    @Override // com.google.android.exoplayer2.source.r, com.google.android.exoplayer2.source.y
    public void c(long j) {
        this.D0.c(j);
    }

    private void d(long j) {
        com.google.android.exoplayer2.source.hls.playlist.b c2 = this.p0.c();
        List<b.a> list = c2.f5253d;
        List<b.a> list2 = c2.e;
        int size = list.size() + 1 + list2.size();
        this.B0 = new m[size];
        this.z0 = size;
        a(c2, j);
        char c3 = 0;
        int i = 0;
        int i2 = 1;
        while (i < list.size()) {
            b.a aVar = list.get(i);
            b.a[] aVarArr = new b.a[1];
            aVarArr[c3] = aVar;
            m a2 = a(1, aVarArr, (Format) null, Collections.emptyList(), j);
            i2++;
            this.B0[i2] = a2;
            Format format = aVar.f5255b;
            if (!this.x0 || format.q0 == null) {
                a2.h();
            } else {
                a2.a(new TrackGroupArray(new TrackGroup(format)), 0, TrackGroupArray.r0);
            }
            i++;
            c3 = 0;
        }
        for (int i3 = 0; i3 < list2.size(); i3++) {
            b.a aVar2 = list2.get(i3);
            m a3 = a(3, new b.a[]{aVar2}, (Format) null, Collections.emptyList(), j);
            i2++;
            this.B0[i2] = a3;
            a3.a(new TrackGroupArray(new TrackGroup(aVar2.f5255b)), 0, TrackGroupArray.r0);
        }
        this.C0 = this.B0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x00ea, code lost:
        if (r11 != r8[0]) goto L_0x00ee;
     */
    @Override // com.google.android.exoplayer2.source.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long a(com.google.android.exoplayer2.trackselection.f[] r21, boolean[] r22, com.google.android.exoplayer2.source.x[] r23, boolean[] r24, long r25) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.hls.j.a(com.google.android.exoplayer2.trackselection.f[], boolean[], com.google.android.exoplayer2.source.x[], boolean[], long):long");
    }

    @Override // com.google.android.exoplayer2.source.r, com.google.android.exoplayer2.source.y
    public long b() {
        return this.D0.b();
    }

    @Override // com.google.android.exoplayer2.source.r
    public void a(long j, boolean z) {
        for (m mVar : this.C0) {
            mVar.a(j, z);
        }
    }

    @Override // com.google.android.exoplayer2.source.r
    public long a(long j) {
        m[] mVarArr = this.C0;
        if (mVarArr.length > 0) {
            boolean b2 = mVarArr[0].b(j, false);
            int i = 1;
            while (true) {
                m[] mVarArr2 = this.C0;
                if (i >= mVarArr2.length) {
                    break;
                }
                mVarArr2[i].b(j, b2);
                i++;
            }
            if (b2) {
                this.v0.a();
            }
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.hls.m.c
    public void a() {
        int i = this.z0 - 1;
        this.z0 = i;
        if (i <= 0) {
            int i2 = 0;
            for (m mVar : this.B0) {
                i2 += mVar.e().o0;
            }
            TrackGroup[] trackGroupArr = new TrackGroup[i2];
            m[] mVarArr = this.B0;
            int length = mVarArr.length;
            int i3 = 0;
            int i4 = 0;
            while (i3 < length) {
                m mVar2 = mVarArr[i3];
                int i5 = mVar2.e().o0;
                for (int i6 = 0; i6 < i5; i6++) {
                    i4++;
                    trackGroupArr[i4] = mVar2.e().a(i6);
                }
                i3++;
                i4 = i4;
            }
            this.A0 = new TrackGroupArray(trackGroupArr);
            this.y0.a((r) this);
        }
    }

    @Override // com.google.android.exoplayer2.source.hls.m.c
    public void a(b.a aVar) {
        this.p0.b(aVar);
    }

    public void a(m mVar) {
        this.y0.a((r.a) this);
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.a
    public boolean a(b.a aVar, boolean z) {
        boolean z2 = true;
        for (m mVar : this.B0) {
            z2 &= mVar.a(aVar, z);
        }
        this.y0.a((r.a) this);
        return z2;
    }

    private void a(com.google.android.exoplayer2.source.hls.playlist.b bVar, long j) {
        ArrayList arrayList;
        ArrayList arrayList2 = new ArrayList(bVar.f5252c);
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (int i = 0; i < arrayList2.size(); i++) {
            b.a aVar = (b.a) arrayList2.get(i);
            Format format = aVar.f5255b;
            if (format.z0 > 0 || b0.a(format.q0, 2) != null) {
                arrayList3.add(aVar);
            } else if (b0.a(format.q0, 1) != null) {
                arrayList4.add(aVar);
            }
        }
        if (!arrayList3.isEmpty()) {
            arrayList = arrayList3;
        } else {
            if (arrayList4.size() < arrayList2.size()) {
                arrayList2.removeAll(arrayList4);
            }
            arrayList = arrayList2;
        }
        a.a(!arrayList.isEmpty());
        b.a[] aVarArr = (b.a[]) arrayList.toArray(new b.a[0]);
        String str = aVarArr[0].f5255b.q0;
        m a2 = a(0, aVarArr, bVar.f, bVar.g, j);
        this.B0[0] = a2;
        if (!this.x0 || str == null) {
            a2.a(true);
            a2.h();
            return;
        }
        boolean z = b0.a(str, 2) != null;
        boolean z2 = b0.a(str, 1) != null;
        ArrayList arrayList5 = new ArrayList();
        if (z) {
            Format[] formatArr = new Format[arrayList.size()];
            for (int i2 = 0; i2 < formatArr.length; i2++) {
                formatArr[i2] = a(aVarArr[i2].f5255b);
            }
            arrayList5.add(new TrackGroup(formatArr));
            if (z2 && (bVar.f != null || bVar.f5253d.isEmpty())) {
                arrayList5.add(new TrackGroup(a(aVarArr[0].f5255b, bVar.f, -1)));
            }
            List<Format> list = bVar.g;
            if (list != null) {
                for (int i3 = 0; i3 < list.size(); i3++) {
                    arrayList5.add(new TrackGroup(list.get(i3)));
                }
            }
        } else if (z2) {
            Format[] formatArr2 = new Format[arrayList.size()];
            for (int i4 = 0; i4 < formatArr2.length; i4++) {
                Format format2 = aVarArr[i4].f5255b;
                formatArr2[i4] = a(format2, bVar.f, format2.p0);
            }
            arrayList5.add(new TrackGroup(formatArr2));
        } else {
            throw new IllegalArgumentException("Unexpected codecs attribute: " + str);
        }
        TrackGroup trackGroup = new TrackGroup(Format.a("ID3", n.V, (String) null, -1, (DrmInitData) null));
        arrayList5.add(trackGroup);
        a2.a(new TrackGroupArray((TrackGroup[]) arrayList5.toArray(new TrackGroup[0])), 0, new TrackGroupArray(trackGroup));
    }

    private m a(int i, b.a[] aVarArr, Format format, List<Format> list, long j) {
        return new m(i, this, new e(this.o0, this.p0, aVarArr, this.q0, this.v0, list), this.t0, j, format, this.r0, this.s0);
    }

    private static Format a(Format format) {
        String a2 = b0.a(format.q0, 2);
        return Format.a(format.o0, n.d(a2), a2, format.p0, -1, format.y0, format.z0, format.A0, (List<byte[]>) null, (DrmInitData) null);
    }

    private static Format a(Format format, Format format2, int i) {
        String str;
        int i2;
        int i3;
        String str2;
        if (format2 != null) {
            String str3 = format2.q0;
            int i4 = format2.G0;
            int i5 = format2.L0;
            str = format2.M0;
            str2 = str3;
            i3 = i4;
            i2 = i5;
        } else {
            str2 = b0.a(format.q0, 1);
            str = null;
            i3 = -1;
            i2 = 0;
        }
        return Format.a(format.o0, n.d(str2), str2, i, -1, i3, -1, null, null, i2, str);
    }
}
