package p067e.p170j.p171a.p172a.p196r0.p201k0;

import android.net.Uri;
import android.os.SystemClock;
import android.support.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker;
import java.io.IOException;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.List;
import p067e.p170j.p171a.p172a.p196r0.p198i0.BaseMediaChunkIterator;
import p067e.p170j.p171a.p172a.p196r0.p198i0.Chunk;
import p067e.p170j.p171a.p172a.p196r0.p198i0.DataChunk;
import p067e.p170j.p171a.p172a.p196r0.p198i0.MediaChunk;
import p067e.p170j.p171a.p172a.p196r0.p198i0.MediaChunkIterator;
import p067e.p170j.p171a.p172a.p196r0.p201k0.p202q.HlsMasterPlaylist;
import p067e.p170j.p171a.p172a.p196r0.p201k0.p202q.HlsMediaPlaylist;
import p067e.p170j.p171a.p172a.p214t0.AbstractC4604f;
import p067e.p170j.p171a.p172a.p214t0.BaseTrackSelection;
import p067e.p170j.p171a.p172a.p217v0.AbstractC4617a0;
import p067e.p170j.p171a.p172a.p217v0.AbstractC4625j;
import p067e.p170j.p171a.p172a.p217v0.DataSpec;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.UriUtil;

/* renamed from: e.j.a.a.r0.k0.f */
/* loaded from: classes.dex */
public class HlsChunkSource {

    /* renamed from: a */
    public final HlsExtractorFactory f15280a;

    /* renamed from: b */
    public final AbstractC4625j f15281b;

    /* renamed from: c */
    public final AbstractC4625j f15282c;

    /* renamed from: d */
    public final TimestampAdjusterProvider f15283d;

    /* renamed from: e */
    public final HlsMasterPlaylist.C4549a[] f15284e;

    /* renamed from: f */
    public final HlsPlaylistTracker f15285f;

    /* renamed from: g */
    public final TrackGroup f15286g;

    /* renamed from: h */
    public final List<Format> f15287h;

    /* renamed from: i */
    public boolean f15288i;

    /* renamed from: j */
    public byte[] f15289j;

    /* renamed from: k */
    public IOException f15290k;

    /* renamed from: l */
    public HlsMasterPlaylist.C4549a f15291l;

    /* renamed from: m */
    public boolean f15292m;

    /* renamed from: n */
    public Uri f15293n;

    /* renamed from: o */
    public byte[] f15294o;

    /* renamed from: p */
    public String f15295p;

    /* renamed from: q */
    public byte[] f15296q;

    /* renamed from: r */
    public AbstractC4604f f15297r;

    /* renamed from: s */
    public long f15298s = -9223372036854775807L;

    /* renamed from: t */
    public boolean f15299t;

    /* compiled from: HlsChunkSource.java */
    /* renamed from: e.j.a.a.r0.k0.f$a */
    /* loaded from: classes.dex */
    public static final class C4539a extends DataChunk {

        /* renamed from: k */
        public final String f15300k;

        /* renamed from: l */
        public byte[] f15301l;

        public C4539a(AbstractC4625j jVar, DataSpec lVar, Format format, int i, Object obj, byte[] bArr, String str) {
            super(jVar, lVar, 3, format, i, obj, bArr);
            this.f15300k = str;
        }

        @Override // p067e.p170j.p171a.p172a.p196r0.p198i0.DataChunk
        /* renamed from: a */
        public void mo7305a(byte[] bArr, int i) throws IOException {
            this.f15301l = Arrays.copyOf(bArr, i);
        }

        /* renamed from: h */
        public byte[] m7304h() {
            return this.f15301l;
        }
    }

    /* compiled from: HlsChunkSource.java */
    /* renamed from: e.j.a.a.r0.k0.f$b */
    /* loaded from: classes.dex */
    public static final class C4540b {

        /* renamed from: a */
        public Chunk f15302a;

        /* renamed from: b */
        public boolean f15303b;

        /* renamed from: c */
        public HlsMasterPlaylist.C4549a f15304c;

        public C4540b() {
            m7303a();
        }

        /* renamed from: a */
        public void m7303a() {
            this.f15302a = null;
            this.f15303b = false;
            this.f15304c = null;
        }
    }

    /* compiled from: HlsChunkSource.java */
    /* renamed from: e.j.a.a.r0.k0.f$c */
    /* loaded from: classes.dex */
    public static final class C4541c extends BaseMediaChunkIterator {
        public C4541c(HlsMediaPlaylist eVar, long j, int i) {
            super(i, eVar.f15471o.size() - 1);
        }
    }

    /* compiled from: HlsChunkSource.java */
    /* renamed from: e.j.a.a.r0.k0.f$d */
    /* loaded from: classes.dex */
    public static final class C4542d extends BaseTrackSelection {

        /* renamed from: g */
        public int f15305g;

        public C4542d(TrackGroup trackGroup, int[] iArr) {
            super(trackGroup, iArr);
            this.f15305g = mo6647a(trackGroup.m19095a(0));
        }

        @Override // p067e.p170j.p171a.p172a.p214t0.BaseTrackSelection, p067e.p170j.p171a.p172a.p214t0.AbstractC4604f
        /* renamed from: a */
        public void mo6649a(long j, long j2, long j3, List<? extends MediaChunk> list, MediaChunkIterator[] mVarArr) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (m6672b(this.f15305g, elapsedRealtime)) {
                for (int i = this.f16089b - 1; i >= 0; i--) {
                    if (!m6672b(i, elapsedRealtime)) {
                        this.f15305g = i;
                        return;
                    }
                }
                throw new IllegalStateException();
            }
        }

        @Override // p067e.p170j.p171a.p172a.p214t0.AbstractC4604f
        /* renamed from: b */
        public int mo6646b() {
            return this.f15305g;
        }

        @Override // p067e.p170j.p171a.p172a.p214t0.AbstractC4604f
        /* renamed from: g */
        public int mo6639g() {
            return 0;
        }

        @Override // p067e.p170j.p171a.p172a.p214t0.AbstractC4604f
        /* renamed from: h */
        public Object mo6638h() {
            return null;
        }
    }

    public HlsChunkSource(HlsExtractorFactory hVar, HlsPlaylistTracker hlsPlaylistTracker, HlsMasterPlaylist.C4549a[] aVarArr, HlsDataSourceFactory gVar, @Nullable AbstractC4617a0 a0Var, TimestampAdjusterProvider oVar, List<Format> list) {
        this.f15280a = hVar;
        this.f15285f = hlsPlaylistTracker;
        this.f15284e = aVarArr;
        this.f15283d = oVar;
        this.f15287h = list;
        Format[] formatArr = new Format[aVarArr.length];
        int[] iArr = new int[aVarArr.length];
        for (int i = 0; i < aVarArr.length; i++) {
            formatArr[i] = aVarArr[i].f15459b;
            iArr[i] = i;
        }
        this.f15281b = gVar.mo7302a(1);
        if (a0Var != null) {
            this.f15281b.mo6399a(a0Var);
        }
        this.f15282c = gVar.mo7302a(3);
        this.f15286g = new TrackGroup(formatArr);
        this.f15297r = new C4542d(this.f15286g, iArr);
    }

    /* renamed from: a */
    public void m7311a(AbstractC4604f fVar) {
        this.f15297r = fVar;
    }

    /* renamed from: b */
    public TrackGroup m7309b() {
        return this.f15286g;
    }

    /* renamed from: c */
    public AbstractC4604f m7308c() {
        return this.f15297r;
    }

    /* renamed from: d */
    public void m7307d() throws IOException {
        IOException iOException = this.f15290k;
        if (iOException == null) {
            HlsMasterPlaylist.C4549a aVar = this.f15291l;
            if (aVar != null && this.f15299t) {
                this.f15285f.mo7208c(aVar);
                return;
            }
            return;
        }
        throw iOException;
    }

    /* renamed from: e */
    public void m7306e() {
        this.f15290k = null;
    }

    /* renamed from: a */
    public void m7310a(boolean z) {
        this.f15288i = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008d  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m7320a(long j, long j2, List<HlsMediaChunk> list, C4540b bVar) {
        long j3;
        HlsMasterPlaylist.C4549a aVar;
        long j4;
        int i;
        HlsMasterPlaylist.C4549a aVar2;
        HlsMediaChunk jVar = list.isEmpty() ? null : list.get(list.size() - 1);
        int a = jVar == null ? -1 : this.f15286g.m19094a(jVar.f14982c);
        long j5 = j2 - j;
        long a2 = m7321a(j);
        if (jVar != null && !this.f15292m) {
            long d = jVar.m7564d();
            j5 = Math.max(0L, j5 - d);
            if (a2 != -9223372036854775807L) {
                j5 = j5;
                j3 = Math.max(0L, a2 - d);
                this.f15297r.mo6649a(j, j5, j3, list, m7315a(jVar, j2));
                int e = this.f15297r.mo6641e();
                boolean z = false;
                boolean z2 = a == e;
                aVar = this.f15284e[e];
                if (this.f15285f.mo7212b(aVar)) {
                    bVar.f15304c = aVar;
                    boolean z3 = this.f15299t;
                    if (this.f15291l == aVar) {
                        z = true;
                    }
                    this.f15299t = z3 & z;
                    this.f15291l = aVar;
                    return;
                }
                HlsMediaPlaylist a3 = this.f15285f.mo7221a(aVar, true);
                this.f15292m = a3.f15486c;
                m7312a(a3);
                long a4 = a3.f15462f - this.f15285f.mo7231a();
                long a5 = m7314a(jVar, z2, a3, a4, j2);
                if (a5 >= a3.f15465i) {
                    j4 = a5;
                    i = e;
                    aVar2 = aVar;
                } else if (jVar == null || !z2) {
                    this.f15290k = new BehindLiveWindowException();
                    return;
                } else {
                    aVar2 = this.f15284e[a];
                    a3 = this.f15285f.mo7221a(aVar2, true);
                    a4 = a3.f15462f - this.f15285f.mo7231a();
                    j4 = jVar.mo7527g();
                    i = a;
                }
                int i2 = (int) (j4 - a3.f15465i);
                if (i2 < a3.f15471o.size()) {
                    this.f15299t = false;
                    DataSpec lVar = null;
                    this.f15291l = null;
                    HlsMediaPlaylist.C4550a aVar3 = a3.f15471o.get(i2);
                    String str = aVar3.f15479h;
                    if (str != null) {
                        Uri b = UriUtil.m6293b(a3.f15484a, str);
                        if (!b.equals(this.f15293n)) {
                            bVar.f15302a = m7319a(b, aVar3.f15480i, i, this.f15297r.mo6639g(), this.f15297r.mo6638h());
                            return;
                        } else if (!C4643i0.m6264a((Object) aVar3.f15480i, (Object) this.f15295p)) {
                            m7318a(b, aVar3.f15480i, this.f15294o);
                        }
                    } else {
                        m7322a();
                    }
                    HlsMediaPlaylist.C4550a aVar4 = aVar3.f15474c;
                    if (aVar4 != null) {
                        lVar = new DataSpec(UriUtil.m6293b(a3.f15484a, aVar4.f15473b), aVar4.f15481j, aVar4.f15482k, null);
                    }
                    long j6 = aVar3.f15477f + a4;
                    int i3 = a3.f15464h + aVar3.f15476e;
                    bVar.f15302a = new HlsMediaChunk(this.f15280a, this.f15281b, new DataSpec(UriUtil.m6293b(a3.f15484a, aVar3.f15473b), aVar3.f15481j, aVar3.f15482k, null), lVar, aVar2, this.f15287h, this.f15297r.mo6639g(), this.f15297r.mo6638h(), j6, j6 + aVar3.f15475d, j4, i3, aVar3.f15483l, this.f15288i, this.f15283d.m7239a(i3), jVar, aVar3.f15478g, this.f15294o, this.f15296q);
                    return;
                } else if (a3.f15468l) {
                    bVar.f15303b = true;
                    return;
                } else {
                    bVar.f15304c = aVar2;
                    boolean z4 = this.f15299t;
                    if (this.f15291l == aVar2) {
                        z = true;
                    }
                    this.f15299t = z4 & z;
                    this.f15291l = aVar2;
                    return;
                }
            }
        }
        j3 = a2;
        this.f15297r.mo6649a(j, j5, j3, list, m7315a(jVar, j2));
        int e2 = this.f15297r.mo6641e();
        boolean z5 = false;
        if (a == e2) {
        }
        aVar = this.f15284e[e2];
        if (this.f15285f.mo7212b(aVar)) {
        }
    }

    /* renamed from: a */
    public void m7317a(Chunk dVar) {
        if (dVar instanceof C4539a) {
            C4539a aVar = (C4539a) dVar;
            this.f15289j = aVar.m7528g();
            m7318a(aVar.f14980a.f16295a, aVar.f15300k, aVar.m7304h());
        }
    }

    /* renamed from: a */
    public boolean m7316a(Chunk dVar, long j) {
        AbstractC4604f fVar = this.f15297r;
        return fVar.mo6651a(fVar.mo6643c(this.f15286g.m19094a(dVar.f14982c)), j);
    }

    /* renamed from: a */
    public boolean m7313a(HlsMasterPlaylist.C4549a aVar, long j) {
        int c;
        int a = this.f15286g.m19094a(aVar.f15459b);
        if (a == -1 || (c = this.f15297r.mo6643c(a)) == -1) {
            return true;
        }
        this.f15299t = (this.f15291l == aVar) | this.f15299t;
        return j == -9223372036854775807L || this.f15297r.mo6651a(c, j);
    }

    /* renamed from: a */
    public MediaChunkIterator[] m7315a(@Nullable HlsMediaChunk jVar, long j) {
        int a = jVar == null ? -1 : this.f15286g.m19094a(jVar.f14982c);
        MediaChunkIterator[] mVarArr = new MediaChunkIterator[this.f15297r.length()];
        for (int i = 0; i < mVarArr.length; i++) {
            int b = this.f15297r.mo6645b(i);
            HlsMasterPlaylist.C4549a aVar = this.f15284e[b];
            if (!this.f15285f.mo7212b(aVar)) {
                mVarArr[i] = MediaChunkIterator.f15047a;
            } else {
                HlsMediaPlaylist a2 = this.f15285f.mo7221a(aVar, false);
                long a3 = a2.f15462f - this.f15285f.mo7231a();
                long a4 = m7314a(jVar, b != a, a2, a3, j);
                long j2 = a2.f15465i;
                if (a4 < j2) {
                    mVarArr[i] = MediaChunkIterator.f15047a;
                } else {
                    mVarArr[i] = new C4541c(a2, a3, (int) (a4 - j2));
                }
            }
        }
        return mVarArr;
    }

    /* renamed from: a */
    public final long m7314a(@Nullable HlsMediaChunk jVar, boolean z, HlsMediaPlaylist eVar, long j, long j2) {
        long a;
        long j3;
        if (jVar != null && !z) {
            return jVar.mo7527g();
        }
        long j4 = eVar.f15472p + j;
        if (jVar != null && !this.f15292m) {
            j2 = jVar.f14985f;
        }
        if (eVar.f15468l || j2 < j4) {
            a = C4643i0.m6253a((List<? extends Comparable<? super Long>>) eVar.f15471o, Long.valueOf(j2 - j), true, !this.f15285f.mo7215b() || jVar == null);
            j3 = eVar.f15465i;
        } else {
            a = eVar.f15465i;
            j3 = eVar.f15471o.size();
        }
        return a + j3;
    }

    /* renamed from: a */
    public final long m7321a(long j) {
        if (this.f15298s != -9223372036854775807L) {
            return this.f15298s - j;
        }
        return -9223372036854775807L;
    }

    /* renamed from: a */
    public final void m7312a(HlsMediaPlaylist eVar) {
        this.f15298s = eVar.f15468l ? -9223372036854775807L : eVar.m7177b() - this.f15285f.mo7231a();
    }

    /* renamed from: a */
    public final C4539a m7319a(Uri uri, String str, int i, int i2, Object obj) {
        return new C4539a(this.f15282c, new DataSpec(uri, 0L, -1L, null, 1), this.f15284e[i].f15459b, i2, obj, this.f15289j, str);
    }

    /* renamed from: a */
    public final void m7318a(Uri uri, String str, byte[] bArr) {
        byte[] byteArray = new BigInteger(C4643i0.m6219j(str).startsWith("0x") ? str.substring(2) : str, 16).toByteArray();
        byte[] bArr2 = new byte[16];
        int length = byteArray.length > 16 ? byteArray.length - 16 : 0;
        System.arraycopy(byteArray, length, bArr2, (bArr2.length - byteArray.length) + length, byteArray.length - length);
        this.f15293n = uri;
        this.f15294o = bArr;
        this.f15295p = str;
        this.f15296q = bArr2;
    }

    /* renamed from: a */
    public final void m7322a() {
        this.f15293n = null;
        this.f15294o = null;
        this.f15295p = null;
        this.f15296q = null;
    }
}
