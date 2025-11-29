package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import android.os.SystemClock;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.d0.j;
import com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker;
import com.google.android.exoplayer2.source.hls.playlist.b;
import com.google.android.exoplayer2.trackselection.f;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.h;
import com.google.android.exoplayer2.util.a0;
import com.google.android.exoplayer2.util.b0;
import java.io.IOException;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.List;

/* compiled from: HlsChunkSource.java */
/* loaded from: classes.dex */
class e {

    /* renamed from: a  reason: collision with root package name */
    private final g f5234a;

    /* renamed from: b  reason: collision with root package name */
    private final h f5235b;

    /* renamed from: c  reason: collision with root package name */
    private final h f5236c;

    /* renamed from: d  reason: collision with root package name */
    private final o f5237d;
    private final b.a[] e;
    private final HlsPlaylistTracker f;
    private final TrackGroup g;
    private final List<Format> h;
    private boolean i;
    private byte[] j;
    private IOException k;
    private b.a l;
    private boolean m;
    private Uri n;
    private byte[] o;
    private String p;
    private byte[] q;
    private f r;
    private long s = C.f4435b;
    private boolean t;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: HlsChunkSource.java */
    /* loaded from: classes.dex */
    public static final class a extends j {
        public final String m;
        private byte[] n;

        public a(h hVar, DataSpec dataSpec, Format format, int i, Object obj, byte[] bArr, String str) {
            super(hVar, dataSpec, 3, format, i, obj, bArr);
            this.m = str;
        }

        @Override // com.google.android.exoplayer2.source.d0.j
        protected void a(byte[] bArr, int i) throws IOException {
            this.n = Arrays.copyOf(bArr, i);
        }

        public byte[] f() {
            return this.n;
        }
    }

    /* compiled from: HlsChunkSource.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public com.google.android.exoplayer2.source.d0.c f5238a;

        /* renamed from: b  reason: collision with root package name */
        public boolean f5239b;

        /* renamed from: c  reason: collision with root package name */
        public b.a f5240c;

        public b() {
            a();
        }

        public void a() {
            this.f5238a = null;
            this.f5239b = false;
            this.f5240c = null;
        }
    }

    /* compiled from: HlsChunkSource.java */
    /* loaded from: classes.dex */
    private static final class c extends com.google.android.exoplayer2.trackselection.b {
        private int g;

        public c(TrackGroup trackGroup, int[] iArr) {
            super(trackGroup, iArr);
            this.g = a(trackGroup.a(0));
        }

        @Override // com.google.android.exoplayer2.trackselection.f
        public void a(long j, long j2, long j3) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (b(this.g, elapsedRealtime)) {
                for (int i = this.f5453b - 1; i >= 0; i--) {
                    if (!b(i, elapsedRealtime)) {
                        this.g = i;
                        return;
                    }
                }
                throw new IllegalStateException();
            }
        }

        @Override // com.google.android.exoplayer2.trackselection.f
        public int b() {
            return this.g;
        }

        @Override // com.google.android.exoplayer2.trackselection.f
        public int g() {
            return 0;
        }

        @Override // com.google.android.exoplayer2.trackselection.f
        public Object h() {
            return null;
        }
    }

    public e(g gVar, HlsPlaylistTracker hlsPlaylistTracker, b.a[] aVarArr, f fVar, o oVar, List<Format> list) {
        this.f5234a = gVar;
        this.f = hlsPlaylistTracker;
        this.e = aVarArr;
        this.f5237d = oVar;
        this.h = list;
        Format[] formatArr = new Format[aVarArr.length];
        int[] iArr = new int[aVarArr.length];
        for (int i = 0; i < aVarArr.length; i++) {
            formatArr[i] = aVarArr[i].f5255b;
            iArr[i] = i;
        }
        this.f5235b = fVar.a(1);
        this.f5236c = fVar.a(3);
        this.g = new TrackGroup(formatArr);
        this.r = new c(this.g, iArr);
    }

    private void e() {
        this.n = null;
        this.o = null;
        this.p = null;
        this.q = null;
    }

    public TrackGroup a() {
        return this.g;
    }

    public f b() {
        return this.r;
    }

    public void c() throws IOException {
        IOException iOException = this.k;
        if (iOException == null) {
            b.a aVar = this.l;
            if (aVar != null && this.t) {
                this.f.d(aVar);
                return;
            }
            return;
        }
        throw iOException;
    }

    public void d() {
        this.k = null;
    }

    public void a(f fVar) {
        this.r = fVar;
    }

    public void a(boolean z) {
        this.i = z;
    }

    public void a(i iVar, long j, long j2, b bVar) {
        long b2;
        int a2 = iVar == null ? -1 : this.g.a(iVar.f5096c);
        long j3 = j2 - j;
        long a3 = a(j);
        if (iVar != null && !this.m) {
            long d2 = iVar.d();
            j3 = Math.max(0L, j3 - d2);
            if (a3 != C.f4435b) {
                a3 = Math.max(0L, a3 - d2);
            }
        }
        this.r.a(j, j3, a3);
        int d3 = this.r.d();
        boolean z = false;
        boolean z2 = a2 != d3;
        b.a aVar = this.e[d3];
        if (!this.f.c(aVar)) {
            bVar.f5240c = aVar;
            boolean z3 = this.t;
            if (this.l == aVar) {
                z = true;
            }
            this.t = z3 & z;
            this.l = aVar;
            return;
        }
        HlsMediaPlaylist a4 = this.f.a(aVar);
        this.m = a4.k;
        a(a4);
        long a5 = a4.e - this.f.a();
        if (iVar == null || z2) {
            long j4 = a4.p + a5;
            long j5 = (iVar == null || this.m) ? j2 : iVar.f;
            if (a4.l || j5 < j4) {
                List<HlsMediaPlaylist.a> list = a4.o;
                Long valueOf = Long.valueOf(j5 - a5);
                boolean z4 = !this.f.b() || iVar == null;
                long j6 = a4.h;
                b2 = b0.b((List<? extends Comparable<? super Long>>) list, valueOf, true, z4) + j6;
                if (b2 < j6 && iVar != null) {
                    aVar = this.e[a2];
                    HlsMediaPlaylist a6 = this.f.a(aVar);
                    a5 = a6.e - this.f.a();
                    b2 = iVar.e();
                    a4 = a6;
                    d3 = a2;
                }
            } else {
                b2 = a4.h + a4.o.size();
            }
        } else {
            b2 = iVar.e();
        }
        long j7 = a4.h;
        if (b2 < j7) {
            this.k = new BehindLiveWindowException();
            return;
        }
        int i = (int) (b2 - j7);
        if (i < a4.o.size()) {
            this.t = false;
            DataSpec dataSpec = null;
            this.l = null;
            HlsMediaPlaylist.a aVar2 = a4.o.get(i);
            String str = aVar2.t0;
            if (str != null) {
                Uri b3 = a0.b(a4.f5256a, str);
                if (!b3.equals(this.n)) {
                    bVar.f5238a = a(b3, aVar2.u0, d3, this.r.g(), this.r.h());
                    return;
                } else if (!b0.a((Object) aVar2.u0, (Object) this.p)) {
                    a(b3, aVar2.u0, this.o);
                }
            } else {
                e();
            }
            HlsMediaPlaylist.a aVar3 = aVar2.p0;
            if (aVar3 != null) {
                dataSpec = new DataSpec(a0.b(a4.f5256a, aVar3.o0), aVar3.v0, aVar3.w0, null);
            }
            long j8 = aVar2.s0 + a5;
            int i2 = a4.g + aVar2.r0;
            bVar.f5238a = new i(this.f5234a, this.f5235b, new DataSpec(a0.b(a4.f5256a, aVar2.o0), aVar2.v0, aVar2.w0, null), dataSpec, aVar, this.h, this.r.g(), this.r.h(), j8, j8 + aVar2.q0, b2, i2, aVar2.x0, this.i, this.f5237d.a(i2), iVar, a4.n, this.o, this.q);
        } else if (a4.l) {
            bVar.f5239b = true;
        } else {
            bVar.f5240c = aVar;
            boolean z5 = this.t;
            if (this.l == aVar) {
                z = true;
            }
            this.t = z5 & z;
            this.l = aVar;
        }
    }

    public void a(com.google.android.exoplayer2.source.d0.c cVar) {
        if (cVar instanceof a) {
            a aVar = (a) cVar;
            this.j = aVar.e();
            a(aVar.f5094a.f5500a, aVar.m, aVar.f());
        }
    }

    public boolean a(com.google.android.exoplayer2.source.d0.c cVar, boolean z, IOException iOException) {
        if (z) {
            f fVar = this.r;
            if (com.google.android.exoplayer2.source.d0.h.a(fVar, fVar.c(this.g.a(cVar.f5096c)), iOException)) {
                return true;
            }
        }
        return false;
    }

    public boolean a(b.a aVar, boolean z) {
        int c2;
        int a2 = this.g.a(aVar.f5255b);
        if (a2 == -1 || (c2 = this.r.c(a2)) == -1) {
            return true;
        }
        this.t = (this.l == aVar) | this.t;
        return !z || this.r.a(c2, 60000L);
    }

    private long a(long j) {
        return (this.s > C.f4435b ? 1 : (this.s == C.f4435b ? 0 : -1)) != 0 ? this.s - j : C.f4435b;
    }

    private void a(HlsMediaPlaylist hlsMediaPlaylist) {
        this.s = hlsMediaPlaylist.l ? C.f4435b : hlsMediaPlaylist.b() - this.f.a();
    }

    private a a(Uri uri, String str, int i, int i2, Object obj) {
        return new a(this.f5236c, new DataSpec(uri, 0L, -1L, null, 1), this.e[i].f5255b, i2, obj, this.j, str);
    }

    private void a(Uri uri, String str, byte[] bArr) {
        byte[] byteArray = new BigInteger(b0.k(str).startsWith("0x") ? str.substring(2) : str, 16).toByteArray();
        byte[] bArr2 = new byte[16];
        int length = byteArray.length > 16 ? byteArray.length - 16 : 0;
        System.arraycopy(byteArray, length, bArr2, (bArr2.length - byteArray.length) + length, byteArray.length - length);
        this.n = uri;
        this.o = bArr;
        this.p = str;
        this.q = bArr2;
    }
}
