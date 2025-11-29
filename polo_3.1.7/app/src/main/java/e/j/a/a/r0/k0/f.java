package e.j.a.a.r0.k0;

import android.net.Uri;
import android.os.SystemClock;
import android.support.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker;
import e.j.a.a.r0.i0.m;
import e.j.a.a.r0.k0.q.d;
import e.j.a.a.r0.k0.q.e;
import e.j.a.a.v0.a0;
import e.j.a.a.v0.j;
import e.j.a.a.v0.l;
import e.j.a.a.w0.i0;
import java.io.IOException;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.List;

/* compiled from: HlsChunkSource.java */
/* loaded from: classes.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    public final h f10139a;

    /* renamed from: b  reason: collision with root package name */
    public final j f10140b;

    /* renamed from: c  reason: collision with root package name */
    public final j f10141c;

    /* renamed from: d  reason: collision with root package name */
    public final o f10142d;

    /* renamed from: e  reason: collision with root package name */
    public final d.a[] f10143e;

    /* renamed from: f  reason: collision with root package name */
    public final HlsPlaylistTracker f10144f;

    /* renamed from: g  reason: collision with root package name */
    public final TrackGroup f10145g;

    /* renamed from: h  reason: collision with root package name */
    public final List<Format> f10146h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f10147i;
    public byte[] j;
    public IOException k;
    public d.a l;
    public boolean m;
    public Uri n;
    public byte[] o;
    public String p;
    public byte[] q;
    public e.j.a.a.t0.f r;
    public long s = -9223372036854775807L;
    public boolean t;

    /* compiled from: HlsChunkSource.java */
    /* loaded from: classes.dex */
    public static final class a extends e.j.a.a.r0.i0.j {
        public final String k;
        public byte[] l;

        public a(j jVar, l lVar, Format format, int i2, Object obj, byte[] bArr, String str) {
            super(jVar, lVar, 3, format, i2, obj, bArr);
            this.k = str;
        }

        @Override // e.j.a.a.r0.i0.j
        public void a(byte[] bArr, int i2) throws IOException {
            this.l = Arrays.copyOf(bArr, i2);
        }

        public byte[] h() {
            return this.l;
        }
    }

    /* compiled from: HlsChunkSource.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public e.j.a.a.r0.i0.d f10148a;

        /* renamed from: b  reason: collision with root package name */
        public boolean f10149b;

        /* renamed from: c  reason: collision with root package name */
        public d.a f10150c;

        public b() {
            a();
        }

        public void a() {
            this.f10148a = null;
            this.f10149b = false;
            this.f10150c = null;
        }
    }

    /* compiled from: HlsChunkSource.java */
    /* loaded from: classes.dex */
    public static final class c extends e.j.a.a.r0.i0.b {
        public c(e eVar, long j, int i2) {
            super(i2, eVar.o.size() - 1);
        }
    }

    /* compiled from: HlsChunkSource.java */
    /* loaded from: classes.dex */
    public static final class d extends e.j.a.a.t0.b {

        /* renamed from: g  reason: collision with root package name */
        public int f10151g;

        public d(TrackGroup trackGroup, int[] iArr) {
            super(trackGroup, iArr);
            this.f10151g = a(trackGroup.a(0));
        }

        @Override // e.j.a.a.t0.b, e.j.a.a.t0.f
        public void a(long j, long j2, long j3, List<? extends e.j.a.a.r0.i0.l> list, m[] mVarArr) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (b(this.f10151g, elapsedRealtime)) {
                for (int i2 = this.f10597b - 1; i2 >= 0; i2--) {
                    if (!b(i2, elapsedRealtime)) {
                        this.f10151g = i2;
                        return;
                    }
                }
                throw new IllegalStateException();
            }
        }

        @Override // e.j.a.a.t0.f
        public int b() {
            return this.f10151g;
        }

        @Override // e.j.a.a.t0.f
        public int g() {
            return 0;
        }

        @Override // e.j.a.a.t0.f
        public Object h() {
            return null;
        }
    }

    public f(h hVar, HlsPlaylistTracker hlsPlaylistTracker, d.a[] aVarArr, g gVar, @Nullable a0 a0Var, o oVar, List<Format> list) {
        this.f10139a = hVar;
        this.f10144f = hlsPlaylistTracker;
        this.f10143e = aVarArr;
        this.f10142d = oVar;
        this.f10146h = list;
        Format[] formatArr = new Format[aVarArr.length];
        int[] iArr = new int[aVarArr.length];
        for (int i2 = 0; i2 < aVarArr.length; i2++) {
            formatArr[i2] = aVarArr[i2].f10217b;
            iArr[i2] = i2;
        }
        this.f10140b = gVar.a(1);
        if (a0Var != null) {
            this.f10140b.a(a0Var);
        }
        this.f10141c = gVar.a(3);
        this.f10145g = new TrackGroup(formatArr);
        this.r = new d(this.f10145g, iArr);
    }

    public void a(e.j.a.a.t0.f fVar) {
        this.r = fVar;
    }

    public TrackGroup b() {
        return this.f10145g;
    }

    public e.j.a.a.t0.f c() {
        return this.r;
    }

    public void d() throws IOException {
        IOException iOException = this.k;
        if (iOException == null) {
            d.a aVar = this.l;
            if (aVar != null && this.t) {
                this.f10144f.c(aVar);
                return;
            }
            return;
        }
        throw iOException;
    }

    public void e() {
        this.k = null;
    }

    public void a(boolean z) {
        this.f10147i = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(long r40, long r42, java.util.List<e.j.a.a.r0.k0.j> r44, e.j.a.a.r0.k0.f.b r45) {
        /*
            Method dump skipped, instructions count: 478
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: e.j.a.a.r0.k0.f.a(long, long, java.util.List, e.j.a.a.r0.k0.f$b):void");
    }

    public void a(e.j.a.a.r0.i0.d dVar) {
        if (dVar instanceof a) {
            a aVar = (a) dVar;
            this.j = aVar.g();
            a(aVar.f9922a.f10750a, aVar.k, aVar.h());
        }
    }

    public boolean a(e.j.a.a.r0.i0.d dVar, long j) {
        e.j.a.a.t0.f fVar = this.r;
        return fVar.a(fVar.c(this.f10145g.a(dVar.f9924c)), j);
    }

    public boolean a(d.a aVar, long j) {
        int c2;
        int a2 = this.f10145g.a(aVar.f10217b);
        if (a2 == -1 || (c2 = this.r.c(a2)) == -1) {
            return true;
        }
        this.t = (this.l == aVar) | this.t;
        return j == -9223372036854775807L || this.r.a(c2, j);
    }

    public m[] a(@Nullable j jVar, long j) {
        int a2 = jVar == null ? -1 : this.f10145g.a(jVar.f9924c);
        m[] mVarArr = new m[this.r.length()];
        for (int i2 = 0; i2 < mVarArr.length; i2++) {
            int b2 = this.r.b(i2);
            d.a aVar = this.f10143e[b2];
            if (!this.f10144f.b(aVar)) {
                mVarArr[i2] = m.f9963a;
            } else {
                e a3 = this.f10144f.a(aVar, false);
                long a4 = a3.f10220f - this.f10144f.a();
                long a5 = a(jVar, b2 != a2, a3, a4, j);
                long j2 = a3.f10223i;
                if (a5 < j2) {
                    mVarArr[i2] = m.f9963a;
                } else {
                    mVarArr[i2] = new c(a3, a4, (int) (a5 - j2));
                }
            }
        }
        return mVarArr;
    }

    public final long a(@Nullable j jVar, boolean z, e eVar, long j, long j2) {
        long a2;
        long j3;
        if (jVar != null && !z) {
            return jVar.g();
        }
        long j4 = eVar.p + j;
        if (jVar != null && !this.m) {
            j2 = jVar.f9927f;
        }
        if (eVar.l || j2 < j4) {
            a2 = i0.a((List<? extends Comparable<? super Long>>) eVar.o, Long.valueOf(j2 - j), true, !this.f10144f.b() || jVar == null);
            j3 = eVar.f10223i;
        } else {
            a2 = eVar.f10223i;
            j3 = eVar.o.size();
        }
        return a2 + j3;
    }

    public final long a(long j) {
        if (this.s != -9223372036854775807L) {
            return this.s - j;
        }
        return -9223372036854775807L;
    }

    public final void a(e eVar) {
        this.s = eVar.l ? -9223372036854775807L : eVar.b() - this.f10144f.a();
    }

    public final a a(Uri uri, String str, int i2, int i3, Object obj) {
        return new a(this.f10141c, new l(uri, 0L, -1L, null, 1), this.f10143e[i2].f10217b, i3, obj, this.j, str);
    }

    public final void a(Uri uri, String str, byte[] bArr) {
        byte[] byteArray = new BigInteger(i0.j(str).startsWith("0x") ? str.substring(2) : str, 16).toByteArray();
        byte[] bArr2 = new byte[16];
        int length = byteArray.length > 16 ? byteArray.length - 16 : 0;
        System.arraycopy(byteArray, length, bArr2, (bArr2.length - byteArray.length) + length, byteArray.length - length);
        this.n = uri;
        this.o = bArr;
        this.p = str;
        this.q = bArr2;
    }

    public final void a() {
        this.n = null;
        this.o = null;
        this.p = null;
        this.q = null;
    }
}
