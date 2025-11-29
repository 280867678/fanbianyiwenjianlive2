package e.j.a.a.r0.k0;

import android.support.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker;
import e.j.a.a.r0.a0;
import e.j.a.a.r0.d0;
import e.j.a.a.r0.e0;
import e.j.a.a.r0.k0.n;
import e.j.a.a.r0.k0.q.d;
import e.j.a.a.r0.r;
import e.j.a.a.r0.y;
import e.j.a.a.v0.a0;
import e.j.a.a.v0.d;
import e.j.a.a.v0.v;
import e.j.a.a.w0.e;
import e.j.a.a.w0.i0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;

/* compiled from: HlsMediaPeriod.java */
/* loaded from: classes.dex */
public final class k implements y, n.a, HlsPlaylistTracker.b {

    /* renamed from: b  reason: collision with root package name */
    public final h f10153b;

    /* renamed from: c  reason: collision with root package name */
    public final HlsPlaylistTracker f10154c;

    /* renamed from: d  reason: collision with root package name */
    public final g f10155d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    public final a0 f10156e;

    /* renamed from: f  reason: collision with root package name */
    public final v f10157f;

    /* renamed from: g  reason: collision with root package name */
    public final a0.a f10158g;

    /* renamed from: h  reason: collision with root package name */
    public final d f10159h;
    public final r k;
    public final boolean l;
    @Nullable
    public y.a m;
    public int n;
    public TrackGroupArray o;
    public e0 r;
    public boolean s;

    /* renamed from: i  reason: collision with root package name */
    public final IdentityHashMap<d0, Integer> f10160i = new IdentityHashMap<>();
    public final o j = new o();
    public n[] p = new n[0];
    public n[] q = new n[0];

    public k(h hVar, HlsPlaylistTracker hlsPlaylistTracker, g gVar, @Nullable e.j.a.a.v0.a0 a0Var, v vVar, a0.a aVar, d dVar, r rVar, boolean z) {
        this.f10153b = hVar;
        this.f10154c = hlsPlaylistTracker;
        this.f10155d = gVar;
        this.f10156e = a0Var;
        this.f10157f = vVar;
        this.f10158g = aVar;
        this.f10159h = dVar;
        this.k = rVar;
        this.l = z;
        this.r = rVar.a(new e0[0]);
        aVar.a();
    }

    @Override // e.j.a.a.r0.y
    public long a(long j, e.j.a.a.e0 e0Var) {
        return j;
    }

    @Override // e.j.a.a.r0.y, e.j.a.a.r0.e0
    public boolean b(long j) {
        if (this.o != null) {
            return this.r.b(j);
        }
        for (n nVar : this.p) {
            nVar.i();
        }
        return false;
    }

    @Override // e.j.a.a.r0.y
    public void c() throws IOException {
        for (n nVar : this.p) {
            nVar.c();
        }
    }

    @Override // e.j.a.a.r0.y
    public long d() {
        if (this.s) {
            return -9223372036854775807L;
        }
        this.f10158g.c();
        this.s = true;
        return -9223372036854775807L;
    }

    @Override // e.j.a.a.r0.y
    public TrackGroupArray e() {
        return this.o;
    }

    @Override // e.j.a.a.r0.y, e.j.a.a.r0.e0
    public long f() {
        return this.r.f();
    }

    public void g() {
        this.f10154c.a(this);
        for (n nVar : this.p) {
            nVar.p();
        }
        this.m = null;
        this.f10158g.b();
    }

    @Override // e.j.a.a.r0.k0.n.a
    public void onPrepared() {
        int i2 = this.n - 1;
        this.n = i2;
        if (i2 <= 0) {
            int i3 = 0;
            for (n nVar : this.p) {
                i3 += nVar.e().f2522b;
            }
            TrackGroup[] trackGroupArr = new TrackGroup[i3];
            n[] nVarArr = this.p;
            int length = nVarArr.length;
            int i4 = 0;
            int i5 = 0;
            while (i4 < length) {
                n nVar2 = nVarArr[i4];
                int i6 = nVar2.e().f2522b;
                for (int i7 = 0; i7 < i6; i7++) {
                    i5++;
                    trackGroupArr[i5] = nVar2.e().a(i7);
                }
                i4++;
                i5 = i5;
            }
            this.o = new TrackGroupArray(trackGroupArr);
            this.m.a((y) this);
        }
    }

    @Override // e.j.a.a.r0.y
    public void a(y.a aVar, long j) {
        this.m = aVar;
        this.f10154c.b(this);
        d(j);
    }

    @Override // e.j.a.a.r0.y, e.j.a.a.r0.e0
    public void c(long j) {
        this.r.c(j);
    }

    public final void d(long j) {
        e.j.a.a.r0.k0.q.d c2 = this.f10154c.c();
        List<d.a> list = c2.f10211e;
        List<d.a> list2 = c2.f10212f;
        int size = list.size() + 1 + list2.size();
        this.p = new n[size];
        this.n = size;
        a(c2, j);
        char c3 = 0;
        int i2 = 0;
        int i3 = 1;
        while (i2 < list.size()) {
            d.a aVar = list.get(i2);
            d.a[] aVarArr = new d.a[1];
            aVarArr[c3] = aVar;
            n a2 = a(1, aVarArr, (Format) null, Collections.emptyList(), j);
            i3++;
            this.p[i3] = a2;
            Format format = aVar.f10217b;
            if (!this.l || format.f2376e == null) {
                a2.i();
            } else {
                a2.a(new TrackGroupArray(new TrackGroup(format)), 0, TrackGroupArray.f2521e);
            }
            i2++;
            c3 = 0;
        }
        for (int i4 = 0; i4 < list2.size(); i4++) {
            d.a aVar2 = list2.get(i4);
            n a3 = a(3, new d.a[]{aVar2}, (Format) null, Collections.emptyList(), j);
            i3++;
            this.p[i3] = a3;
            a3.a(new TrackGroupArray(new TrackGroup(aVar2.f10217b)), 0, TrackGroupArray.f2521e);
        }
        this.q = this.p;
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x00ea, code lost:
        if (r11 != r8[0]) goto L_0x00ee;
     */
    @Override // e.j.a.a.r0.y
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long a(e.j.a.a.t0.f[] r21, boolean[] r22, e.j.a.a.r0.d0[] r23, boolean[] r24, long r25) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: e.j.a.a.r0.k0.k.a(e.j.a.a.t0.f[], boolean[], e.j.a.a.r0.d0[], boolean[], long):long");
    }

    @Override // e.j.a.a.r0.y, e.j.a.a.r0.e0
    public long b() {
        return this.r.b();
    }

    @Override // e.j.a.a.r0.y
    public void a(long j, boolean z) {
        for (n nVar : this.q) {
            nVar.a(j, z);
        }
    }

    @Override // e.j.a.a.r0.y
    public long a(long j) {
        n[] nVarArr = this.q;
        if (nVarArr.length > 0) {
            boolean b2 = nVarArr[0].b(j, false);
            int i2 = 1;
            while (true) {
                n[] nVarArr2 = this.q;
                if (i2 >= nVarArr2.length) {
                    break;
                }
                nVarArr2[i2].b(j, b2);
                i2++;
            }
            if (b2) {
                this.j.a();
            }
        }
        return j;
    }

    @Override // e.j.a.a.r0.k0.n.a
    public void a(d.a aVar) {
        this.f10154c.a(aVar);
    }

    public void a(n nVar) {
        this.m.a((y.a) this);
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.b
    public void a() {
        this.m.a((y.a) this);
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.b
    public boolean a(d.a aVar, long j) {
        boolean z = true;
        for (n nVar : this.p) {
            z &= nVar.a(aVar, j);
        }
        this.m.a((y.a) this);
        return z;
    }

    public final void a(e.j.a.a.r0.k0.q.d dVar, long j) {
        ArrayList arrayList;
        ArrayList arrayList2 = new ArrayList(dVar.f10210d);
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            d.a aVar = (d.a) arrayList2.get(i2);
            Format format = aVar.f10217b;
            if (format.n > 0 || i0.a(format.f2376e, 2) != null) {
                arrayList3.add(aVar);
            } else if (i0.a(format.f2376e, 1) != null) {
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
        e.a(!arrayList.isEmpty());
        d.a[] aVarArr = (d.a[]) arrayList.toArray(new d.a[0]);
        String str = aVarArr[0].f10217b.f2376e;
        n a2 = a(0, aVarArr, dVar.f10213g, dVar.f10214h, j);
        this.p[0] = a2;
        if (!this.l || str == null) {
            a2.a(true);
            a2.i();
            return;
        }
        boolean z = i0.a(str, 2) != null;
        boolean z2 = i0.a(str, 1) != null;
        ArrayList arrayList5 = new ArrayList();
        if (z) {
            Format[] formatArr = new Format[arrayList.size()];
            for (int i3 = 0; i3 < formatArr.length; i3++) {
                formatArr[i3] = a(aVarArr[i3].f10217b);
            }
            arrayList5.add(new TrackGroup(formatArr));
            if (z2 && (dVar.f10213g != null || dVar.f10211e.isEmpty())) {
                arrayList5.add(new TrackGroup(a(aVarArr[0].f10217b, dVar.f10213g, false)));
            }
            List<Format> list = dVar.f10214h;
            if (list != null) {
                for (int i4 = 0; i4 < list.size(); i4++) {
                    arrayList5.add(new TrackGroup(list.get(i4)));
                }
            }
        } else if (z2) {
            Format[] formatArr2 = new Format[arrayList.size()];
            for (int i5 = 0; i5 < formatArr2.length; i5++) {
                formatArr2[i5] = a(aVarArr[i5].f10217b, dVar.f10213g, true);
            }
            arrayList5.add(new TrackGroup(formatArr2));
        } else {
            throw new IllegalArgumentException("Unexpected codecs attribute: " + str);
        }
        TrackGroup trackGroup = new TrackGroup(Format.a("ID3", "application/id3", (String) null, -1, (DrmInitData) null));
        arrayList5.add(trackGroup);
        a2.a(new TrackGroupArray((TrackGroup[]) arrayList5.toArray(new TrackGroup[0])), 0, new TrackGroupArray(trackGroup));
    }

    public final n a(int i2, d.a[] aVarArr, Format format, List<Format> list, long j) {
        return new n(i2, this, new f(this.f10153b, this.f10154c, aVarArr, this.f10155d, this.f10156e, this.j, list), this.f10159h, j, format, this.f10157f, this.f10158g);
    }

    public static Format a(Format format) {
        String a2 = i0.a(format.f2376e, 2);
        return Format.a(format.f2373b, format.f2374c, format.f2378g, e.j.a.a.w0.r.d(a2), a2, format.f2375d, format.m, format.n, format.o, (List<byte[]>) null, format.z);
    }

    public static Format a(Format format, Format format2, boolean z) {
        String str;
        int i2;
        int i3;
        String str2;
        String str3 = null;
        if (format2 != null) {
            String str4 = format2.f2376e;
            int i4 = format2.u;
            int i5 = format2.z;
            String str5 = format2.A;
            str3 = format2.f2374c;
            str2 = str4;
            i3 = i4;
            i2 = i5;
            str = str5;
        } else {
            String a2 = i0.a(format.f2376e, 1);
            if (z) {
                int i6 = format.u;
                int i7 = format.z;
                str2 = a2;
                i3 = i6;
                str3 = format.f2374c;
                str = str3;
                i2 = i7;
            } else {
                str2 = a2;
                str = null;
                i3 = -1;
                i2 = 0;
            }
        }
        return Format.a(format.f2373b, str3, format.f2378g, e.j.a.a.w0.r.d(str2), str2, z ? format.f2375d : -1, i3, -1, (List<byte[]>) null, i2, str);
    }
}
