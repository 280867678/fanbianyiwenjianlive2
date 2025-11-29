package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import android.os.SystemClock;
import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker;
import com.google.android.exoplayer2.source.p169a.Chunk;
import com.google.android.exoplayer2.source.p169a.ChunkedTrackBlacklistUtil;
import com.google.android.exoplayer2.source.p169a.DataChunk;
import com.google.android.exoplayer2.trackselection.BaseTrackSelection;
import com.google.android.exoplayer2.trackselection.TrackSelection;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.util.C2493ab;
import com.google.android.exoplayer2.util.UriUtil;
import java.io.IOException;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.source.hls.e */
/* loaded from: classes.dex */
class HlsChunkSource {

    /* renamed from: a */
    private final HlsExtractorFactory f16287a;

    /* renamed from: b */
    private final DataSource f16288b;

    /* renamed from: c */
    private final DataSource f16289c;

    /* renamed from: d */
    private final TimestampAdjusterProvider f16290d;

    /* renamed from: e */
    private final HlsMasterPlaylist.C2351a[] f16291e;

    /* renamed from: f */
    private final HlsPlaylistTracker f16292f;

    /* renamed from: g */
    private final TrackGroup f16293g;

    /* renamed from: h */
    private final List<Format> f16294h;

    /* renamed from: i */
    private boolean f16295i;

    /* renamed from: j */
    private byte[] f16296j;

    /* renamed from: k */
    private IOException f16297k;

    /* renamed from: l */
    private HlsMasterPlaylist.C2351a f16298l;

    /* renamed from: m */
    private boolean f16299m;

    /* renamed from: n */
    private Uri f16300n;

    /* renamed from: o */
    private byte[] f16301o;

    /* renamed from: p */
    private String f16302p;

    /* renamed from: q */
    private byte[] f16303q;

    /* renamed from: r */
    private TrackSelection f16304r;

    /* renamed from: s */
    private long f16305s = C2061C.f13111b;

    /* renamed from: t */
    private boolean f16306t;

    /* compiled from: HlsChunkSource.java */
    /* renamed from: com.google.android.exoplayer2.source.hls.e$b */
    /* loaded from: classes.dex */
    public static final class C2339b {

        /* renamed from: a */
        public Chunk f16309a;

        /* renamed from: b */
        public boolean f16310b;

        /* renamed from: c */
        public HlsMasterPlaylist.C2351a f16311c;

        public C2339b() {
            m21780a();
        }

        /* renamed from: a */
        public void m21780a() {
            this.f16309a = null;
            this.f16310b = false;
            this.f16311c = null;
        }
    }

    public HlsChunkSource(HlsExtractorFactory gVar, HlsPlaylistTracker hlsPlaylistTracker, HlsMasterPlaylist.C2351a[] aVarArr, HlsDataSourceFactory fVar, TimestampAdjusterProvider oVar, List<Format> list) {
        this.f16287a = gVar;
        this.f16292f = hlsPlaylistTracker;
        this.f16291e = aVarArr;
        this.f16290d = oVar;
        this.f16294h = list;
        Format[] formatArr = new Format[aVarArr.length];
        int[] iArr = new int[aVarArr.length];
        for (int i = 0; i < aVarArr.length; i++) {
            formatArr[i] = aVarArr[i].f16501b;
            iArr[i] = i;
        }
        this.f16288b = fVar.mo21779a(1);
        this.f16289c = fVar.mo21779a(3);
        this.f16293g = new TrackGroup(formatArr);
        this.f16304r = new C2340c(this.f16293g, iArr);
    }

    /* renamed from: a */
    public void m21797a() throws IOException {
        IOException iOException = this.f16297k;
        if (iOException == null) {
            HlsMasterPlaylist.C2351a aVar = this.f16298l;
            if (aVar != null && this.f16306t) {
                this.f16292f.mo21670c(aVar);
                return;
            }
            return;
        }
        throw iOException;
    }

    /* renamed from: b */
    public TrackGroup m21786b() {
        return this.f16293g;
    }

    /* renamed from: a */
    public void m21788a(TrackSelection fVar) {
        this.f16304r = fVar;
    }

    /* renamed from: c */
    public TrackSelection m21785c() {
        return this.f16304r;
    }

    /* renamed from: d */
    public void m21784d() {
        this.f16297k = null;
    }

    /* renamed from: a */
    public void m21787a(boolean z) {
        this.f16295i = z;
    }

    /* renamed from: a */
    public void m21791a(HlsMediaChunk iVar, long j, long j2, C2339b bVar) {
        long j3;
        long j4;
        long j5;
        int a = iVar == null ? -1 : this.f16293g.m22214a(iVar.f15769d);
        long j6 = j2 - j;
        long a2 = m21796a(j);
        if (iVar == null || this.f16299m) {
            j4 = j6;
            j3 = a2;
        } else {
            long d = iVar.m22199d();
            long max = Math.max(0L, j6 - d);
            if (a2 != C2061C.f13111b) {
                j4 = max;
                j3 = Math.max(0L, a2 - d);
            } else {
                j4 = max;
                j3 = a2;
            }
        }
        this.f16304r.mo20911a(j, j4, j3);
        int i = this.f16304r.mo20899i();
        boolean z = false;
        boolean z2 = a != i;
        HlsMasterPlaylist.C2351a aVar = this.f16291e[i];
        if (!this.f16292f.mo21674b(aVar)) {
            bVar.f16311c = aVar;
            boolean z3 = this.f16306t;
            if (this.f16298l == aVar) {
                z = true;
            }
            this.f16306t = z3 & z;
            this.f16298l = aVar;
            return;
        }
        HlsMediaPlaylist a3 = this.f16292f.mo21685a(aVar);
        this.f16299m = a3.f16448l;
        m21790a(a3);
        long c = a3.f16442f - this.f16292f.mo21673c();
        if (iVar == null || z2) {
            long j7 = a3.f16453q + c;
            long j8 = (iVar == null || this.f16299m) ? j2 : iVar.f15772g;
            if (a3.f16449m || j8 < j7) {
                j5 = C2493ab.m20360a((List<? extends Comparable<? super Long>>) a3.f16452p, Long.valueOf(j8 - c), true, !this.f16292f.mo21665e() || iVar == null) + a3.f16445i;
                if (j5 < a3.f16445i && iVar != null) {
                    aVar = this.f16291e[a];
                    HlsMediaPlaylist a4 = this.f16292f.mo21685a(aVar);
                    c = a4.f16442f - this.f16292f.mo21673c();
                    j5 = iVar.mo22161f();
                    a3 = a4;
                    i = a;
                }
            } else {
                j5 = a3.f16445i + a3.f16452p.size();
            }
        } else {
            i = i;
            a3 = a3;
            j5 = iVar.mo22161f();
            aVar = aVar;
        }
        if (j5 < a3.f16445i) {
            this.f16297k = new BehindLiveWindowException();
            return;
        }
        int i2 = (int) (j5 - a3.f16445i);
        if (i2 < a3.f16452p.size()) {
            this.f16306t = false;
            this.f16298l = null;
            HlsMediaPlaylist.C2347a aVar2 = a3.f16452p.get(i2);
            if (aVar2.f16459f != null) {
                Uri a5 = UriUtil.m20396a(a3.f16502r, aVar2.f16459f);
                if (!a5.equals(this.f16300n)) {
                    bVar.f16309a = m21795a(a5, aVar2.f16460g, i, this.f16304r.mo20908b(), this.f16304r.mo20906c());
                    return;
                } else if (!C2493ab.m20370a((Object) aVar2.f16460g, (Object) this.f16302p)) {
                    m21794a(a5, aVar2.f16460g, this.f16301o);
                }
            } else {
                m21783e();
            }
            HlsMediaPlaylist.C2347a aVar3 = aVar2.f16455b;
            DataSpec dataSpec = aVar3 != null ? new DataSpec(UriUtil.m20396a(a3.f16502r, aVar3.f16454a), aVar3.f16461h, aVar3.f16462i, null) : null;
            long j9 = aVar2.f16458e + c;
            int i3 = a3.f16444h + aVar2.f16457d;
            bVar.f16309a = new HlsMediaChunk(this.f16287a, this.f16288b, new DataSpec(UriUtil.m20396a(a3.f16502r, aVar2.f16454a), aVar2.f16461h, aVar2.f16462i, null), dataSpec, aVar, this.f16294h, this.f16304r.mo20908b(), this.f16304r.mo20906c(), j9, j9 + aVar2.f16456c, j5, i3, aVar2.f16463j, this.f16295i, this.f16290d.m21711a(i3), iVar, a3.f16451o, this.f16301o, this.f16303q);
        } else if (a3.f16449m) {
            bVar.f16310b = true;
        } else {
            bVar.f16311c = aVar;
            boolean z4 = this.f16306t;
            if (this.f16298l == aVar) {
                z = true;
            }
            this.f16306t = z4 & z;
            this.f16298l = aVar;
        }
    }

    /* renamed from: a */
    public void m21793a(Chunk cVar) {
        if (cVar instanceof C2338a) {
            C2338a aVar = (C2338a) cVar;
            this.f16296j = aVar.m22163c();
            m21794a(aVar.f15767b.f18002c, aVar.f16307a, aVar.m21781f());
        }
    }

    /* renamed from: a */
    public boolean m21792a(Chunk cVar, boolean z, IOException iOException) {
        if (z) {
            TrackSelection fVar = this.f16304r;
            if (ChunkedTrackBlacklistUtil.m22166a(fVar, fVar.mo20905c(this.f16293g.m22214a(cVar.f15769d)), iOException)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public boolean m21789a(HlsMasterPlaylist.C2351a aVar, boolean z) {
        int c;
        int a = this.f16293g.m22214a(aVar.f16501b);
        if (a == -1 || (c = this.f16304r.mo20905c(a)) == -1) {
            return true;
        }
        this.f16306t = (this.f16298l == aVar) | this.f16306t;
        return !z || this.f16304r.mo20912a(c, 60000L);
    }

    /* renamed from: a */
    private long m21796a(long j) {
        return (this.f16305s > C2061C.f13111b ? 1 : (this.f16305s == C2061C.f13111b ? 0 : -1)) != 0 ? this.f16305s - j : C2061C.f13111b;
    }

    /* renamed from: a */
    private void m21790a(HlsMediaPlaylist hlsMediaPlaylist) {
        this.f16305s = hlsMediaPlaylist.f16449m ? C2061C.f13111b : hlsMediaPlaylist.m21703a() - this.f16292f.mo21673c();
    }

    /* renamed from: a */
    private C2338a m21795a(Uri uri, String str, int i, int i2, Object obj) {
        return new C2338a(this.f16289c, new DataSpec(uri, 0L, -1L, null, 1), this.f16291e[i].f16501b, i2, obj, this.f16296j, str);
    }

    /* renamed from: a */
    private void m21794a(Uri uri, String str, byte[] bArr) {
        byte[] byteArray = new BigInteger(C2493ab.m20329d(str).startsWith("0x") ? str.substring(2) : str, 16).toByteArray();
        byte[] bArr2 = new byte[16];
        int length = byteArray.length > 16 ? byteArray.length - 16 : 0;
        System.arraycopy(byteArray, length, bArr2, (bArr2.length - byteArray.length) + length, byteArray.length - length);
        this.f16300n = uri;
        this.f16301o = bArr;
        this.f16302p = str;
        this.f16303q = bArr2;
    }

    /* renamed from: e */
    private void m21783e() {
        this.f16300n = null;
        this.f16301o = null;
        this.f16302p = null;
        this.f16303q = null;
    }

    /* compiled from: HlsChunkSource.java */
    /* renamed from: com.google.android.exoplayer2.source.hls.e$c */
    /* loaded from: classes.dex */
    private static final class C2340c extends BaseTrackSelection {

        /* renamed from: a */
        private int f16312a;

        @Override // com.google.android.exoplayer2.trackselection.TrackSelection
        /* renamed from: b */
        public int mo20908b() {
            return 0;
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelection
        /* renamed from: c */
        public Object mo20906c() {
            return null;
        }

        public C2340c(TrackGroup trackGroup, int[] iArr) {
            super(trackGroup, iArr);
            this.f16312a = mo20909a(trackGroup.m22215a(0));
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelection
        /* renamed from: a */
        public void mo20911a(long j, long j2, long j3) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (m20936b(this.f16312a, elapsedRealtime)) {
                for (int i = this.f17675h - 1; i >= 0; i--) {
                    if (!m20936b(i, elapsedRealtime)) {
                        this.f16312a = i;
                        return;
                    }
                }
                throw new IllegalStateException();
            }
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelection
        /* renamed from: a */
        public int mo20915a() {
            return this.f16312a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: HlsChunkSource.java */
    /* renamed from: com.google.android.exoplayer2.source.hls.e$a */
    /* loaded from: classes.dex */
    public static final class C2338a extends DataChunk {

        /* renamed from: a */
        public final String f16307a;

        /* renamed from: j */
        private byte[] f16308j;

        public C2338a(DataSource hVar, DataSpec dataSpec, Format format, int i, Object obj, byte[] bArr, String str) {
            super(hVar, dataSpec, 3, format, i, obj, bArr);
            this.f16307a = str;
        }

        @Override // com.google.android.exoplayer2.source.p169a.DataChunk
        /* renamed from: a */
        protected void mo21782a(byte[] bArr, int i) throws IOException {
            this.f16308j = Arrays.copyOf(bArr, i);
        }

        /* renamed from: f */
        public byte[] m21781f() {
            return this.f16308j;
        }
    }
}
