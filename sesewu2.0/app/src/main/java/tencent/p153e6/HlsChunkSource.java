package tencent.p153e6;

import android.net.Uri;
import android.os.SystemClock;
import android.util.Pair;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p057b6.BaseMediaChunkIterator;
import tencent.p057b6.Chunk;
import tencent.p057b6.DataChunk;
import tencent.p057b6.MediaChunk;
import tencent.p057b6.MediaChunkIterator;
import tencent.p092c9.AbstractIndexedListIterator;
import tencent.p092c9.ImmutableList;
import tencent.p092c9.RegularImmutableList;
import tencent.p185f6.DefaultHlsPlaylistTracker;
import tencent.p185f6.HlsMediaPlaylist;
import tencent.p185f6.HlsPlaylistTracker;
import tencent.p583s1.outline;
import tencent.p650u6.BaseTrackSelection;
import tencent.p650u6.ExoTrackSelection;
import tencent.p679v4.Format;
import tencent.p681v6.C5817h0;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p712w6.AbstractC6127k;
import tencent.p712w6.DataSpec;
import tencent.p712w6.TransferListener;
import tencent.p774y6.C6958m0;
import tencent.p804z5.TrackGroup;

/* renamed from: tencent.e6.i */
/* loaded from: classes.dex */
public class HlsChunkSource {

    /* renamed from: a */
    public final HlsExtractorFactory f8272a;

    /* renamed from: b */
    public final AbstractC6127k f8273b;

    /* renamed from: c */
    public final AbstractC6127k f8274c;

    /* renamed from: d */
    public final TimestampAdjusterProvider f8275d;

    /* renamed from: e */
    public final Uri[] f8276e;

    /* renamed from: f */
    public final Format[] f8277f;

    /* renamed from: g */
    public final HlsPlaylistTracker f8278g;

    /* renamed from: h */
    public final TrackGroup f8279h;

    /* renamed from: i */
    public final List<Format> f8280i;

    /* renamed from: k */
    public boolean f8282k;

    /* renamed from: m */
    public IOException f8284m;

    /* renamed from: n */
    public Uri f8285n;

    /* renamed from: o */
    public boolean f8286o;

    /* renamed from: p */
    public ExoTrackSelection f8287p;

    /* renamed from: r */
    public boolean f8289r;

    /* renamed from: j */
    public final FullSegmentEncryptionKeyCache f8281j = new FullSegmentEncryptionKeyCache(4);

    /* renamed from: l */
    public byte[] f8283l = C6958m0.f26350f;

    /* renamed from: q */
    public long f8288q = -9223372036854775807L;

    /* compiled from: HlsChunkSource.java */
    /* renamed from: tencent.e6.i$a */
    /* loaded from: classes.dex */
    public static final class C1713a extends DataChunk {

        /* renamed from: l */
        public byte[] f8290l;

        public C1713a(AbstractC6127k kVar, DataSpec mVar, Format y0Var, int i, Object obj, byte[] bArr) {
            super(kVar, mVar, 3, y0Var, i, obj, bArr);
        }
    }

    /* compiled from: HlsChunkSource.java */
    /* renamed from: tencent.e6.i$b */
    /* loaded from: classes.dex */
    public static final class C1714b {

        /* renamed from: a */
        public Chunk f8291a = null;

        /* renamed from: b */
        public boolean f8292b = false;

        /* renamed from: c */
        public Uri f8293c = null;
    }

    /* compiled from: HlsChunkSource.java */
    /* renamed from: tencent.e6.i$c */
    /* loaded from: classes.dex */
    public static final class C1715c extends BaseMediaChunkIterator {

        /* renamed from: e */
        public final List<HlsMediaPlaylist.C1853e> f8294e;

        /* renamed from: f */
        public final long f8295f;

        public C1715c(String str, long j, List<HlsMediaPlaylist.C1853e> list) {
            super(0L, list.size() - 1);
            this.f8295f = j;
            this.f8294e = list;
        }

        @Override // tencent.p057b6.MediaChunkIterator
        /* renamed from: a */
        public long mo8138a() {
            m9735c();
            HlsMediaPlaylist.C1853e eVar = this.f8294e.get((int) this.f5864d);
            return this.f8295f + eVar.f8871e + eVar.f8869c;
        }

        @Override // tencent.p057b6.MediaChunkIterator
        /* renamed from: b */
        public long mo8137b() {
            m9735c();
            return this.f8295f + this.f8294e.get((int) this.f5864d).f8871e;
        }
    }

    /* compiled from: HlsChunkSource.java */
    /* renamed from: tencent.e6.i$d */
    /* loaded from: classes.dex */
    public static final class C1716d extends BaseTrackSelection {

        /* renamed from: g */
        public int f8296g;

        public C1716d(TrackGroup q0Var, int[] iArr) {
            super(q0Var, iArr, 0);
            this.f8296g = mo3085i(q0Var.f27206b[iArr[0]]);
        }

        @Override // tencent.p650u6.ExoTrackSelection
        /* renamed from: j */
        public void mo3094j(long j, long j2, long j3, List<? extends MediaChunk> list, MediaChunkIterator[] oVarArr) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (m3123u(this.f8296g, elapsedRealtime)) {
                for (int i = this.f21073b - 1; i >= 0; i--) {
                    if (!m3123u(i, elapsedRealtime)) {
                        this.f8296g = i;
                        return;
                    }
                }
                throw new IllegalStateException();
            }
        }

        @Override // tencent.p650u6.ExoTrackSelection
        /* renamed from: n */
        public int mo3093n() {
            return 0;
        }

        @Override // tencent.p650u6.ExoTrackSelection
        /* renamed from: o */
        public int mo3092o() {
            return this.f8296g;
        }

        @Override // tencent.p650u6.ExoTrackSelection
        /* renamed from: q */
        public Object mo3091q() {
            return null;
        }
    }

    /* compiled from: HlsChunkSource.java */
    /* renamed from: tencent.e6.i$e */
    /* loaded from: classes.dex */
    public static final class C1717e {

        /* renamed from: a */
        public final HlsMediaPlaylist.C1853e f8297a;

        /* renamed from: b */
        public final long f8298b;

        /* renamed from: c */
        public final int f8299c;

        /* renamed from: d */
        public final boolean f8300d;

        public C1717e(HlsMediaPlaylist.C1853e eVar, long j, int i) {
            this.f8297a = eVar;
            this.f8298b = j;
            this.f8299c = i;
            this.f8300d = (eVar instanceof HlsMediaPlaylist.C1850b) && ((HlsMediaPlaylist.C1850b) eVar).f8862m;
        }
    }

    public HlsChunkSource(HlsExtractorFactory kVar, HlsPlaylistTracker kVar2, Uri[] uriArr, Format[] y0VarArr, HlsDataSourceFactory jVar, TransferListener d0Var, TimestampAdjusterProvider tVar, List<Format> list) {
        this.f8272a = kVar;
        this.f8278g = kVar2;
        this.f8276e = uriArr;
        this.f8277f = y0VarArr;
        this.f8275d = tVar;
        this.f8280i = list;
        AbstractC6127k a = jVar.mo8930a(1);
        this.f8273b = a;
        if (d0Var != null) {
            a.mo223m(d0Var);
        }
        this.f8274c = jVar.mo8930a(3);
        this.f8279h = new TrackGroup(y0VarArr);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < uriArr.length; i++) {
            if ((y0VarArr[i].f22198e & 16384) == 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        this.f8287p = new C1716d(this.f8279h, AnimatorSetCompat.m2311v0(arrayList));
    }

    /* renamed from: a */
    public MediaChunkIterator[] m8934a(HlsMediaChunk mVar, long j) {
        List list;
        int a = mVar == null ? -1 : this.f8279h.m238a(mVar.f5887d);
        int length = this.f8287p.length();
        MediaChunkIterator[] oVarArr = new MediaChunkIterator[length];
        boolean z = false;
        int i = 0;
        while (i < length) {
            int g = this.f8287p.mo3086g(i);
            Uri uri = this.f8276e[g];
            if (!((DefaultHlsPlaylistTracker) this.f8278g).m8719e(uri)) {
                oVarArr[i] = MediaChunkIterator.f5935a;
            } else {
                HlsMediaPlaylist c = ((DefaultHlsPlaylistTracker) this.f8278g).m8721c(uri, z);
                Objects.requireNonNull(c);
                long j2 = c.f8846h - ((DefaultHlsPlaylistTracker) this.f8278g).f8809o;
                if (g != a) {
                    z = true;
                }
                Pair<Long, Integer> c2 = m8932c(mVar, z, c, j2, j);
                long longValue = ((Long) c2.first).longValue();
                int intValue = ((Integer) c2.second).intValue();
                String str = c.f8883a;
                int i2 = (int) (longValue - c.f8849k);
                if (i2 < 0 || c.f8856r.size() < i2) {
                    AbstractIndexedListIterator<Object> aVar = ImmutableList.f6743b;
                    list = RegularImmutableList.f6711e;
                } else {
                    ArrayList arrayList = new ArrayList();
                    if (i2 < c.f8856r.size()) {
                        if (intValue != -1) {
                            HlsMediaPlaylist.C1852d dVar = c.f8856r.get(i2);
                            if (intValue == 0) {
                                arrayList.add(dVar);
                            } else if (intValue < dVar.f8866m.size()) {
                                outline.m3600t0(dVar.f8866m, intValue, arrayList);
                            }
                            i2++;
                        }
                        outline.m3600t0(c.f8856r, i2, arrayList);
                        intValue = 0;
                    }
                    if (c.f8852n != -9223372036854775807L) {
                        if (intValue == -1) {
                            intValue = 0;
                        }
                        if (intValue < c.f8857s.size()) {
                            outline.m3600t0(c.f8857s, intValue, arrayList);
                        }
                    }
                    list = Collections.unmodifiableList(arrayList);
                }
                oVarArr[i] = new C1715c(str, j2, list);
            }
            i++;
            z = false;
        }
        return oVarArr;
    }

    /* renamed from: b */
    public int m8933b(HlsMediaChunk mVar) {
        List<HlsMediaPlaylist.C1850b> list;
        if (mVar.f8318o == -1) {
            return 1;
        }
        HlsMediaPlaylist c = ((DefaultHlsPlaylistTracker) this.f8278g).m8721c(this.f8276e[this.f8279h.m238a(mVar.f5887d)], false);
        Objects.requireNonNull(c);
        int i = (int) (mVar.f5934j - c.f8849k);
        if (i < 0) {
            return 1;
        }
        if (i < c.f8856r.size()) {
            list = c.f8856r.get(i).f8866m;
        } else {
            list = c.f8857s;
        }
        if (mVar.f8318o >= list.size()) {
            return 2;
        }
        HlsMediaPlaylist.C1850b bVar = list.get(mVar.f8318o);
        if (bVar.f8862m) {
            return 0;
        }
        return C6958m0.m628a(Uri.parse(C5817h0.m2465d0(c.f8883a, bVar.f8867a)), mVar.f5885b.f23474a) ? 1 : 2;
    }

    /* renamed from: c */
    public final Pair<Long, Integer> m8932c(HlsMediaChunk mVar, boolean z, HlsMediaPlaylist gVar, long j, long j2) {
        List<HlsMediaPlaylist.C1850b> list;
        long j3;
        int i = -1;
        if (mVar == null || z) {
            long j4 = gVar.f8859u + j;
            if (mVar != null && !this.f8286o) {
                j2 = mVar.f5890g;
            }
            if (!gVar.f8853o && j2 >= j4) {
                return new Pair<>(Long.valueOf(gVar.f8849k + gVar.f8856r.size()), -1);
            }
            long j5 = j2 - j;
            int i2 = 0;
            int d = C6958m0.m625d(gVar.f8856r, Long.valueOf(j5), true, !((DefaultHlsPlaylistTracker) this.f8278g).f8808n || mVar == null);
            long j6 = d + gVar.f8849k;
            if (d >= 0) {
                HlsMediaPlaylist.C1852d dVar = gVar.f8856r.get(d);
                if (j5 < dVar.f8871e + dVar.f8869c) {
                    list = dVar.f8866m;
                } else {
                    list = gVar.f8857s;
                }
                while (true) {
                    if (i2 >= list.size()) {
                        break;
                    }
                    HlsMediaPlaylist.C1850b bVar = list.get(i2);
                    if (j5 >= bVar.f8871e + bVar.f8869c) {
                        i2++;
                    } else if (bVar.f8861l) {
                        j6 += list == gVar.f8857s ? 1L : 0L;
                        i = i2;
                    }
                }
            }
            return new Pair<>(Long.valueOf(j6), Integer.valueOf(i));
        } else if (!mVar.f8310H) {
            return new Pair<>(Long.valueOf(mVar.f5934j), Integer.valueOf(mVar.f8318o));
        } else {
            if (mVar.f8318o == -1) {
                j3 = mVar.mo9717c();
            } else {
                j3 = mVar.f5934j;
            }
            Long valueOf = Long.valueOf(j3);
            int i3 = mVar.f8318o;
            if (i3 != -1) {
                i = i3 + 1;
            }
            return new Pair<>(valueOf, Integer.valueOf(i));
        }
    }

    /* renamed from: d */
    public final Chunk m8931d(Uri uri, int i) {
        if (uri == null) {
            return null;
        }
        byte[] remove = this.f8281j.f8271a.remove(uri);
        if (remove != null) {
            this.f8281j.f8271a.put(uri, remove);
            return null;
        }
        Map emptyMap = Collections.emptyMap();
        C5817h0.m2416w(uri, "The uri must be set.");
        return new C1713a(this.f8274c, new DataSpec(uri, 0L, 1, null, emptyMap, 0L, -1L, null, 1, null), this.f8277f[i], this.f8287p.mo3093n(), this.f8287p.mo3091q(), this.f8283l);
    }
}
