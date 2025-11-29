package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import android.os.SystemClock;
import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker;
import com.google.android.exoplayer2.source.p189a.Chunk;
import com.google.android.exoplayer2.source.p189a.ChunkedTrackBlacklistUtil;
import com.google.android.exoplayer2.source.p189a.DataChunk;
import com.google.android.exoplayer2.trackselection.BaseTrackSelection;
import com.google.android.exoplayer2.trackselection.TrackSelection;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.util.C2855ab;
import com.google.android.exoplayer2.util.UriUtil;
import java.io.IOException;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.source.hls.e */
/* loaded from: classes.dex */
class HlsChunkSource {

    /* renamed from: a */
    private final HlsExtractorFactory f18313a;

    /* renamed from: b */
    private final DataSource f18314b;

    /* renamed from: c */
    private final DataSource f18315c;

    /* renamed from: d */
    private final TimestampAdjusterProvider f18316d;

    /* renamed from: e */
    private final HlsMasterPlaylist.C2713a[] f18317e;

    /* renamed from: f */
    private final HlsPlaylistTracker f18318f;

    /* renamed from: g */
    private final TrackGroup f18319g;

    /* renamed from: h */
    private final List<Format> f18320h;

    /* renamed from: i */
    private boolean f18321i;

    /* renamed from: j */
    private byte[] f18322j;

    /* renamed from: k */
    private IOException f18323k;

    /* renamed from: l */
    private HlsMasterPlaylist.C2713a f18324l;

    /* renamed from: m */
    private boolean f18325m;

    /* renamed from: n */
    private Uri f18326n;

    /* renamed from: o */
    private byte[] f18327o;

    /* renamed from: p */
    private String f18328p;

    /* renamed from: q */
    private byte[] f18329q;

    /* renamed from: r */
    private TrackSelection f18330r;

    /* renamed from: s */
    private long f18331s = C2423C.f15137b;

    /* renamed from: t */
    private boolean f18332t;

    /* compiled from: HlsChunkSource.java */
    /* renamed from: com.google.android.exoplayer2.source.hls.e$b */
    /* loaded from: classes.dex */
    public static final class C2701b {

        /* renamed from: a */
        public Chunk f18335a;

        /* renamed from: b */
        public boolean f18336b;

        /* renamed from: c */
        public HlsMasterPlaylist.C2713a f18337c;

        public C2701b() {
            m24365a();
        }

        /* renamed from: a */
        public void m24365a() {
            this.f18335a = null;
            this.f18336b = false;
            this.f18337c = null;
        }
    }

    public HlsChunkSource(HlsExtractorFactory gVar, HlsPlaylistTracker hlsPlaylistTracker, HlsMasterPlaylist.C2713a[] aVarArr, HlsDataSourceFactory fVar, TimestampAdjusterProvider oVar, List<Format> list) {
        this.f18313a = gVar;
        this.f18318f = hlsPlaylistTracker;
        this.f18317e = aVarArr;
        this.f18316d = oVar;
        this.f18320h = list;
        Format[] formatArr = new Format[aVarArr.length];
        int[] iArr = new int[aVarArr.length];
        for (int i = 0; i < aVarArr.length; i++) {
            formatArr[i] = aVarArr[i].f18527b;
            iArr[i] = i;
        }
        this.f18314b = fVar.mo24364a(1);
        this.f18315c = fVar.mo24364a(3);
        this.f18319g = new TrackGroup(formatArr);
        this.f18330r = new C2702c(this.f18319g, iArr);
    }

    /* renamed from: a */
    public void m24382a() throws IOException {
        IOException iOException = this.f18323k;
        if (iOException == null) {
            HlsMasterPlaylist.C2713a aVar = this.f18324l;
            if (aVar != null && this.f18332t) {
                this.f18318f.mo24255c(aVar);
                return;
            }
            return;
        }
        throw iOException;
    }

    /* renamed from: b */
    public TrackGroup m24371b() {
        return this.f18319g;
    }

    /* renamed from: a */
    public void m24373a(TrackSelection fVar) {
        this.f18330r = fVar;
    }

    /* renamed from: c */
    public TrackSelection m24370c() {
        return this.f18330r;
    }

    /* renamed from: d */
    public void m24369d() {
        this.f18323k = null;
    }

    /* renamed from: a */
    public void m24372a(boolean z) {
        this.f18321i = z;
    }

    /* renamed from: a */
    public void m24376a(HlsMediaChunk iVar, long j, long j2, C2701b bVar) {
        long j3;
        long j4;
        long j5;
        int a = iVar == null ? -1 : this.f18319g.m24799a(iVar.f17795d);
        long j6 = j2 - j;
        long a2 = m24381a(j);
        if (iVar == null || this.f18325m) {
            j4 = j6;
            j3 = a2;
        } else {
            long d = iVar.m24784d();
            long max = Math.max(0L, j6 - d);
            if (a2 != C2423C.f15137b) {
                j4 = max;
                j3 = Math.max(0L, a2 - d);
            } else {
                j4 = max;
                j3 = a2;
            }
        }
        this.f18330r.mo23496a(j, j4, j3);
        int i = this.f18330r.mo23484i();
        boolean z = false;
        boolean z2 = a != i;
        HlsMasterPlaylist.C2713a aVar = this.f18317e[i];
        if (!this.f18318f.mo24259b(aVar)) {
            bVar.f18337c = aVar;
            boolean z3 = this.f18332t;
            if (this.f18324l == aVar) {
                z = true;
            }
            this.f18332t = z3 & z;
            this.f18324l = aVar;
            return;
        }
        HlsMediaPlaylist a3 = this.f18318f.mo24270a(aVar);
        this.f18325m = a3.f18474l;
        m24375a(a3);
        long c = a3.f18468f - this.f18318f.mo24258c();
        if (iVar == null || z2) {
            long j7 = a3.f18479q + c;
            long j8 = (iVar == null || this.f18325m) ? j2 : iVar.f17798g;
            if (a3.f18475m || j8 < j7) {
                j5 = C2855ab.m22945a((List<? extends Comparable<? super Long>>) a3.f18478p, Long.valueOf(j8 - c), true, !this.f18318f.mo24250e() || iVar == null) + a3.f18471i;
                if (j5 < a3.f18471i && iVar != null) {
                    aVar = this.f18317e[a];
                    HlsMediaPlaylist a4 = this.f18318f.mo24270a(aVar);
                    c = a4.f18468f - this.f18318f.mo24258c();
                    j5 = iVar.mo24746f();
                    a3 = a4;
                    i = a;
                }
            } else {
                j5 = a3.f18471i + a3.f18478p.size();
            }
        } else {
            i = i;
            a3 = a3;
            j5 = iVar.mo24746f();
            aVar = aVar;
        }
        if (j5 < a3.f18471i) {
            this.f18323k = new BehindLiveWindowException();
            return;
        }
        int i2 = (int) (j5 - a3.f18471i);
        if (i2 < a3.f18478p.size()) {
            this.f18332t = false;
            this.f18324l = null;
            HlsMediaPlaylist.C2709a aVar2 = a3.f18478p.get(i2);
            if (aVar2.f18485f != null) {
                Uri a5 = UriUtil.m22981a(a3.f18528r, aVar2.f18485f);
                if (!a5.equals(this.f18326n)) {
                    bVar.f18335a = m24380a(a5, aVar2.f18486g, i, this.f18330r.mo23493b(), this.f18330r.mo23491c());
                    return;
                } else if (!C2855ab.m22955a((Object) aVar2.f18486g, (Object) this.f18328p)) {
                    m24379a(a5, aVar2.f18486g, this.f18327o);
                }
            } else {
                m24368e();
            }
            HlsMediaPlaylist.C2709a aVar3 = aVar2.f18481b;
            DataSpec dataSpec = aVar3 != null ? new DataSpec(UriUtil.m22981a(a3.f18528r, aVar3.f18480a), aVar3.f18487h, aVar3.f18488i, null) : null;
            long j9 = aVar2.f18484e + c;
            int i3 = a3.f18470h + aVar2.f18483d;
            bVar.f18335a = new HlsMediaChunk(this.f18313a, this.f18314b, new DataSpec(UriUtil.m22981a(a3.f18528r, aVar2.f18480a), aVar2.f18487h, aVar2.f18488i, null), dataSpec, aVar, this.f18320h, this.f18330r.mo23493b(), this.f18330r.mo23491c(), j9, j9 + aVar2.f18482c, j5, i3, aVar2.f18489j, this.f18321i, this.f18316d.m24296a(i3), iVar, a3.f18477o, this.f18327o, this.f18329q);
        } else if (a3.f18475m) {
            bVar.f18336b = true;
        } else {
            bVar.f18337c = aVar;
            boolean z4 = this.f18332t;
            if (this.f18324l == aVar) {
                z = true;
            }
            this.f18332t = z4 & z;
            this.f18324l = aVar;
        }
    }

    /* renamed from: a */
    public void m24378a(Chunk cVar) {
        if (cVar instanceof C2700a) {
            C2700a aVar = (C2700a) cVar;
            this.f18322j = aVar.m24748c();
            m24379a(aVar.f17793b.f20028c, aVar.f18333a, aVar.m24366f());
        }
    }

    /* renamed from: a */
    public boolean m24377a(Chunk cVar, boolean z, IOException iOException) {
        if (z) {
            TrackSelection fVar = this.f18330r;
            if (ChunkedTrackBlacklistUtil.m24751a(fVar, fVar.mo23490c(this.f18319g.m24799a(cVar.f17795d)), iOException)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public boolean m24374a(HlsMasterPlaylist.C2713a aVar, boolean z) {
        int c;
        int a = this.f18319g.m24799a(aVar.f18527b);
        if (a == -1 || (c = this.f18330r.mo23490c(a)) == -1) {
            return true;
        }
        this.f18332t = (this.f18324l == aVar) | this.f18332t;
        return !z || this.f18330r.mo23497a(c, 60000L);
    }

    /* renamed from: a */
    private long m24381a(long j) {
        return (this.f18331s > C2423C.f15137b ? 1 : (this.f18331s == C2423C.f15137b ? 0 : -1)) != 0 ? this.f18331s - j : C2423C.f15137b;
    }

    /* renamed from: a */
    private void m24375a(HlsMediaPlaylist hlsMediaPlaylist) {
        this.f18331s = hlsMediaPlaylist.f18475m ? C2423C.f15137b : hlsMediaPlaylist.m24288a() - this.f18318f.mo24258c();
    }

    /* renamed from: a */
    private C2700a m24380a(Uri uri, String str, int i, int i2, Object obj) {
        return new C2700a(this.f18315c, new DataSpec(uri, 0L, -1L, null, 1), this.f18317e[i].f18527b, i2, obj, this.f18322j, str);
    }

    /* renamed from: a */
    private void m24379a(Uri uri, String str, byte[] bArr) {
        byte[] byteArray = new BigInteger(C2855ab.m22914d(str).startsWith("0x") ? str.substring(2) : str, 16).toByteArray();
        byte[] bArr2 = new byte[16];
        int length = byteArray.length > 16 ? byteArray.length - 16 : 0;
        System.arraycopy(byteArray, length, bArr2, (bArr2.length - byteArray.length) + length, byteArray.length - length);
        this.f18326n = uri;
        this.f18327o = bArr;
        this.f18328p = str;
        this.f18329q = bArr2;
    }

    /* renamed from: e */
    private void m24368e() {
        this.f18326n = null;
        this.f18327o = null;
        this.f18328p = null;
        this.f18329q = null;
    }

    /* compiled from: HlsChunkSource.java */
    /* renamed from: com.google.android.exoplayer2.source.hls.e$c */
    /* loaded from: classes.dex */
    private static final class C2702c extends BaseTrackSelection {

        /* renamed from: a */
        private int f18338a;

        @Override // com.google.android.exoplayer2.trackselection.TrackSelection
        /* renamed from: b */
        public int mo23493b() {
            return 0;
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelection
        /* renamed from: c */
        public Object mo23491c() {
            return null;
        }

        public C2702c(TrackGroup trackGroup, int[] iArr) {
            super(trackGroup, iArr);
            this.f18338a = mo23494a(trackGroup.m24800a(0));
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelection
        /* renamed from: a */
        public void mo23496a(long j, long j2, long j3) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (m23521b(this.f18338a, elapsedRealtime)) {
                for (int i = this.f19701h - 1; i >= 0; i--) {
                    if (!m23521b(i, elapsedRealtime)) {
                        this.f18338a = i;
                        return;
                    }
                }
                throw new IllegalStateException();
            }
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelection
        /* renamed from: a */
        public int mo23500a() {
            return this.f18338a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: HlsChunkSource.java */
    /* renamed from: com.google.android.exoplayer2.source.hls.e$a */
    /* loaded from: classes.dex */
    public static final class C2700a extends DataChunk {

        /* renamed from: a */
        public final String f18333a;

        /* renamed from: j */
        private byte[] f18334j;

        public C2700a(DataSource hVar, DataSpec dataSpec, Format format, int i, Object obj, byte[] bArr, String str) {
            super(hVar, dataSpec, 3, format, i, obj, bArr);
            this.f18333a = str;
        }

        @Override // com.google.android.exoplayer2.source.p189a.DataChunk
        /* renamed from: a */
        protected void mo24367a(byte[] bArr, int i) throws IOException {
            this.f18334j = Arrays.copyOf(bArr, i);
        }

        /* renamed from: f */
        public byte[] m24366f() {
            return this.f18334j;
        }
    }
}
