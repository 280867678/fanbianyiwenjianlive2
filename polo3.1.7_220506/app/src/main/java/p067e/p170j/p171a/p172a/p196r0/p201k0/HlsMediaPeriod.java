package p067e.p170j.p171a.p172a.p196r0.p201k0;

import android.support.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import p067e.p170j.p171a.p172a.SeekParameters;
import p067e.p170j.p171a.p172a.p196r0.CompositeSequenceableLoaderFactory;
import p067e.p170j.p171a.p172a.p196r0.MediaPeriod;
import p067e.p170j.p171a.p172a.p196r0.MediaSourceEventListener;
import p067e.p170j.p171a.p172a.p196r0.SampleStream;
import p067e.p170j.p171a.p172a.p196r0.SequenceableLoader;
import p067e.p170j.p171a.p172a.p196r0.p201k0.HlsSampleStreamWrapper;
import p067e.p170j.p171a.p172a.p196r0.p201k0.p202q.HlsMasterPlaylist;
import p067e.p170j.p171a.p172a.p214t0.AbstractC4604f;
import p067e.p170j.p171a.p172a.p217v0.AbstractC4617a0;
import p067e.p170j.p171a.p172a.p217v0.Allocator;
import p067e.p170j.p171a.p172a.p217v0.LoadErrorHandlingPolicy;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.MimeTypes;

/* renamed from: e.j.a.a.r0.k0.k */
/* loaded from: classes.dex */
public final class HlsMediaPeriod implements MediaPeriod, HlsSampleStreamWrapper.AbstractC4545a, HlsPlaylistTracker.AbstractC1479b {

    /* renamed from: b */
    public final HlsExtractorFactory f15331b;

    /* renamed from: c */
    public final HlsPlaylistTracker f15332c;

    /* renamed from: d */
    public final HlsDataSourceFactory f15333d;
    @Nullable

    /* renamed from: e */
    public final AbstractC4617a0 f15334e;

    /* renamed from: f */
    public final LoadErrorHandlingPolicy f15335f;

    /* renamed from: g */
    public final MediaSourceEventListener.C4483a f15336g;

    /* renamed from: h */
    public final Allocator f15337h;

    /* renamed from: k */
    public final CompositeSequenceableLoaderFactory f15340k;

    /* renamed from: l */
    public final boolean f15341l;
    @Nullable

    /* renamed from: m */
    public MediaPeriod.AbstractC4573a f15342m;

    /* renamed from: n */
    public int f15343n;

    /* renamed from: o */
    public TrackGroupArray f15344o;

    /* renamed from: r */
    public SequenceableLoader f15347r;

    /* renamed from: s */
    public boolean f15348s;

    /* renamed from: i */
    public final IdentityHashMap<SampleStream, Integer> f15338i = new IdentityHashMap<>();

    /* renamed from: j */
    public final TimestampAdjusterProvider f15339j = new TimestampAdjusterProvider();

    /* renamed from: p */
    public HlsSampleStreamWrapper[] f15345p = new HlsSampleStreamWrapper[0];

    /* renamed from: q */
    public HlsSampleStreamWrapper[] f15346q = new HlsSampleStreamWrapper[0];

    public HlsMediaPeriod(HlsExtractorFactory hVar, HlsPlaylistTracker hlsPlaylistTracker, HlsDataSourceFactory gVar, @Nullable AbstractC4617a0 a0Var, LoadErrorHandlingPolicy vVar, MediaSourceEventListener.C4483a aVar, Allocator dVar, CompositeSequenceableLoaderFactory rVar, boolean z) {
        this.f15331b = hVar;
        this.f15332c = hlsPlaylistTracker;
        this.f15333d = gVar;
        this.f15334e = a0Var;
        this.f15335f = vVar;
        this.f15336g = aVar;
        this.f15337h = dVar;
        this.f15340k = rVar;
        this.f15341l = z;
        this.f15347r = rVar.mo7101a(new SequenceableLoader[0]);
        aVar.m7676a();
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaPeriod
    /* renamed from: a */
    public long mo7027a(long j, SeekParameters e0Var) {
        return j;
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaPeriod, p067e.p170j.p171a.p172a.p196r0.SequenceableLoader
    /* renamed from: b */
    public boolean mo7022b(long j) {
        if (this.f15344o != null) {
            return this.f15347r.mo7022b(j);
        }
        for (HlsSampleStreamWrapper nVar : this.f15345p) {
            nVar.m7252i();
        }
        return false;
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaPeriod
    /* renamed from: c */
    public void mo7021c() throws IOException {
        for (HlsSampleStreamWrapper nVar : this.f15345p) {
            nVar.m7259c();
        }
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaPeriod
    /* renamed from: d */
    public long mo7019d() {
        if (this.f15348s) {
            return -9223372036854775807L;
        }
        this.f15336g.m7647c();
        this.f15348s = true;
        return -9223372036854775807L;
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaPeriod
    /* renamed from: e */
    public TrackGroupArray mo7018e() {
        return this.f15344o;
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaPeriod, p067e.p170j.p171a.p172a.p196r0.SequenceableLoader
    /* renamed from: f */
    public long mo7017f() {
        return this.f15347r.mo7017f();
    }

    /* renamed from: g */
    public void m7285g() {
        this.f15332c.mo7229a(this);
        for (HlsSampleStreamWrapper nVar : this.f15345p) {
            nVar.m7245p();
        }
        this.f15342m = null;
        this.f15336g.m7654b();
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.p201k0.HlsSampleStreamWrapper.AbstractC4545a
    public void onPrepared() {
        int i = this.f15343n - 1;
        this.f15343n = i;
        if (i <= 0) {
            int i2 = 0;
            for (HlsSampleStreamWrapper nVar : this.f15345p) {
                i2 += nVar.m7255e().f3518b;
            }
            TrackGroup[] trackGroupArr = new TrackGroup[i2];
            HlsSampleStreamWrapper[] nVarArr = this.f15345p;
            int length = nVarArr.length;
            int i3 = 0;
            int i4 = 0;
            while (i3 < length) {
                HlsSampleStreamWrapper nVar2 = nVarArr[i3];
                int i5 = nVar2.m7255e().f3518b;
                for (int i6 = 0; i6 < i5; i6++) {
                    i4++;
                    trackGroupArr[i4] = nVar2.m7255e().m19093a(i6);
                }
                i3++;
                i4 = i4;
            }
            this.f15344o = new TrackGroupArray(trackGroupArr);
            this.f15342m.mo7016a((MediaPeriod) this);
        }
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaPeriod
    /* renamed from: a */
    public void mo7025a(MediaPeriod.AbstractC4573a aVar, long j) {
        this.f15342m = aVar;
        this.f15332c.mo7214b(this);
        m7286d(j);
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaPeriod, p067e.p170j.p171a.p172a.p196r0.SequenceableLoader
    /* renamed from: c */
    public void mo7020c(long j) {
        this.f15347r.mo7020c(j);
    }

    /* renamed from: d */
    public final void m7286d(long j) {
        HlsMasterPlaylist c = this.f15332c.mo7210c();
        List<HlsMasterPlaylist.C4549a> list = c.f15453e;
        List<HlsMasterPlaylist.C4549a> list2 = c.f15454f;
        int size = list.size() + 1 + list2.size();
        this.f15345p = new HlsSampleStreamWrapper[size];
        this.f15343n = size;
        m7287a(c, j);
        char c2 = 0;
        int i = 0;
        int i2 = 1;
        while (i < list.size()) {
            HlsMasterPlaylist.C4549a aVar = list.get(i);
            HlsMasterPlaylist.C4549a[] aVarArr = new HlsMasterPlaylist.C4549a[1];
            aVarArr[c2] = aVar;
            HlsSampleStreamWrapper a = m7292a(1, aVarArr, (Format) null, Collections.emptyList(), j);
            i2++;
            this.f15345p[i2] = a;
            Format format = aVar.f15459b;
            if (!this.f15341l || format.f3247e == null) {
                a.m7252i();
            } else {
                a.m7272a(new TrackGroupArray(new TrackGroup(format)), 0, TrackGroupArray.f3517e);
            }
            i++;
            c2 = 0;
        }
        for (int i3 = 0; i3 < list2.size(); i3++) {
            HlsMasterPlaylist.C4549a aVar2 = list2.get(i3);
            HlsSampleStreamWrapper a2 = m7292a(3, new HlsMasterPlaylist.C4549a[]{aVar2}, (Format) null, Collections.emptyList(), j);
            i2++;
            this.f15345p[i2] = a2;
            a2.m7272a(new TrackGroupArray(new TrackGroup(aVar2.f15459b)), 0, TrackGroupArray.f3517e);
        }
        this.f15346q = this.f15345p;
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x00ea, code lost:
        if (r11 != r8[0]) goto L_0x00ee;
     */
    @Override // p067e.p170j.p171a.p172a.p196r0.MediaPeriod
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long mo7024a(AbstractC4604f[] fVarArr, boolean[] zArr, SampleStream[] d0VarArr, boolean[] zArr2, long j) {
        SampleStream[] d0VarArr2 = d0VarArr;
        int[] iArr = new int[fVarArr.length];
        int[] iArr2 = new int[fVarArr.length];
        for (int i = 0; i < fVarArr.length; i++) {
            iArr[i] = d0VarArr2[i] == null ? -1 : this.f15338i.get(d0VarArr2[i]).intValue();
            iArr2[i] = -1;
            if (fVarArr[i] != null) {
                TrackGroup a = fVarArr[i].mo6654a();
                int i2 = 0;
                while (true) {
                    HlsSampleStreamWrapper[] nVarArr = this.f15345p;
                    if (i2 >= nVarArr.length) {
                        break;
                    } else if (nVarArr[i2].m7255e().m19092a(a) != -1) {
                        iArr2[i] = i2;
                        break;
                    } else {
                        i2++;
                    }
                }
            }
        }
        this.f15338i.clear();
        SampleStream[] d0VarArr3 = new SampleStream[fVarArr.length];
        SampleStream[] d0VarArr4 = new SampleStream[fVarArr.length];
        AbstractC4604f[] fVarArr2 = new AbstractC4604f[fVarArr.length];
        HlsSampleStreamWrapper[] nVarArr2 = new HlsSampleStreamWrapper[this.f15345p.length];
        int i3 = 0;
        int i4 = 0;
        boolean z = false;
        while (i4 < this.f15345p.length) {
            for (int i5 = 0; i5 < fVarArr.length; i5++) {
                AbstractC4604f fVar = null;
                d0VarArr4[i5] = iArr[i5] == i4 ? d0VarArr2[i5] : null;
                if (iArr2[i5] == i4) {
                    fVar = fVarArr[i5];
                }
                fVarArr2[i5] = fVar;
            }
            HlsSampleStreamWrapper nVar = this.f15345p[i4];
            boolean a2 = nVar.m7263a(fVarArr2, zArr, d0VarArr4, zArr2, j, z);
            int i6 = 0;
            boolean z2 = false;
            while (true) {
                boolean z3 = true;
                if (i6 >= fVarArr.length) {
                    break;
                }
                if (iArr2[i6] == i4) {
                    Assertions.m6341b(d0VarArr4[i6] != null);
                    d0VarArr3[i6] = d0VarArr4[i6];
                    this.f15338i.put(d0VarArr4[i6], Integer.valueOf(i4));
                    z2 = true;
                } else if (iArr[i6] == i4) {
                    if (d0VarArr4[i6] != null) {
                        z3 = false;
                    }
                    Assertions.m6341b(z3);
                }
                i6++;
            }
            if (z2) {
                nVarArr2[i3] = nVar;
                int i7 = i3 + 1;
                if (i3 == 0) {
                    nVar.m7265a(true);
                    if (!a2) {
                        HlsSampleStreamWrapper[] nVarArr3 = this.f15346q;
                        if (nVarArr3.length != 0) {
                        }
                    }
                    this.f15339j.m7240a();
                    i3 = i7;
                    z = true;
                } else {
                    nVar.m7265a(false);
                }
                i3 = i7;
            } else {
                i3 = i3;
            }
            i4++;
            d0VarArr2 = d0VarArr;
            nVarArr2 = nVarArr2;
            fVarArr2 = fVarArr2;
        }
        System.arraycopy(d0VarArr3, 0, d0VarArr, 0, d0VarArr3.length);
        this.f15346q = (HlsSampleStreamWrapper[]) Arrays.copyOf(nVarArr2, i3);
        this.f15347r = this.f15340k.mo7101a(this.f15346q);
        return j;
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaPeriod, p067e.p170j.p171a.p172a.p196r0.SequenceableLoader
    /* renamed from: b */
    public long mo7023b() {
        return this.f15347r.mo7023b();
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaPeriod
    /* renamed from: a */
    public void mo7026a(long j, boolean z) {
        for (HlsSampleStreamWrapper nVar : this.f15346q) {
            nVar.m7275a(j, z);
        }
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaPeriod
    /* renamed from: a */
    public long mo7028a(long j) {
        HlsSampleStreamWrapper[] nVarArr = this.f15346q;
        if (nVarArr.length > 0) {
            boolean b = nVarArr[0].m7260b(j, false);
            int i = 1;
            while (true) {
                HlsSampleStreamWrapper[] nVarArr2 = this.f15346q;
                if (i >= nVarArr2.length) {
                    break;
                }
                nVarArr2[i].m7260b(j, b);
                i++;
            }
            if (b) {
                this.f15339j.m7240a();
            }
        }
        return j;
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.p201k0.HlsSampleStreamWrapper.AbstractC4545a
    /* renamed from: a */
    public void mo7243a(HlsMasterPlaylist.C4549a aVar) {
        this.f15332c.mo7224a(aVar);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo7111a(HlsSampleStreamWrapper nVar) {
        this.f15342m.mo7111a((MediaPeriod.AbstractC4573a) this);
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.AbstractC1479b
    /* renamed from: a */
    public void mo7293a() {
        this.f15342m.mo7111a((MediaPeriod.AbstractC4573a) this);
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.AbstractC1479b
    /* renamed from: a */
    public boolean mo7288a(HlsMasterPlaylist.C4549a aVar, long j) {
        boolean z = true;
        for (HlsSampleStreamWrapper nVar : this.f15345p) {
            z &= nVar.m7266a(aVar, j);
        }
        this.f15342m.mo7111a((MediaPeriod.AbstractC4573a) this);
        return z;
    }

    /* renamed from: a */
    public final void m7287a(HlsMasterPlaylist dVar, long j) {
        ArrayList arrayList;
        ArrayList arrayList2 = new ArrayList(dVar.f15452d);
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (int i = 0; i < arrayList2.size(); i++) {
            HlsMasterPlaylist.C4549a aVar = (HlsMasterPlaylist.C4549a) arrayList2.get(i);
            Format format = aVar.f15459b;
            if (format.f3256n > 0 || C4643i0.m6262a(format.f3247e, 2) != null) {
                arrayList3.add(aVar);
            } else if (C4643i0.m6262a(format.f3247e, 1) != null) {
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
        Assertions.m6343a(!arrayList.isEmpty());
        HlsMasterPlaylist.C4549a[] aVarArr = (HlsMasterPlaylist.C4549a[]) arrayList.toArray(new HlsMasterPlaylist.C4549a[0]);
        String str = aVarArr[0].f15459b.f3247e;
        HlsSampleStreamWrapper a = m7292a(0, aVarArr, dVar.f15455g, dVar.f15456h, j);
        this.f15345p[0] = a;
        if (!this.f15341l || str == null) {
            a.m7265a(true);
            a.m7252i();
            return;
        }
        boolean z = C4643i0.m6262a(str, 2) != null;
        boolean z2 = C4643i0.m6262a(str, 1) != null;
        ArrayList arrayList5 = new ArrayList();
        if (z) {
            Format[] formatArr = new Format[arrayList.size()];
            for (int i2 = 0; i2 < formatArr.length; i2++) {
                formatArr[i2] = m7291a(aVarArr[i2].f15459b);
            }
            arrayList5.add(new TrackGroup(formatArr));
            if (z2 && (dVar.f15455g != null || dVar.f15453e.isEmpty())) {
                arrayList5.add(new TrackGroup(m7290a(aVarArr[0].f15459b, dVar.f15455g, false)));
            }
            List<Format> list = dVar.f15456h;
            if (list != null) {
                for (int i3 = 0; i3 < list.size(); i3++) {
                    arrayList5.add(new TrackGroup(list.get(i3)));
                }
            }
        } else if (z2) {
            Format[] formatArr2 = new Format[arrayList.size()];
            for (int i4 = 0; i4 < formatArr2.length; i4++) {
                formatArr2[i4] = m7290a(aVarArr[i4].f15459b, dVar.f15455g, true);
            }
            arrayList5.add(new TrackGroup(formatArr2));
        } else {
            throw new IllegalArgumentException("Unexpected codecs attribute: " + str);
        }
        TrackGroup trackGroup = new TrackGroup(Format.m19257a("ID3", "application/id3", (String) null, -1, (DrmInitData) null));
        arrayList5.add(trackGroup);
        a.m7272a(new TrackGroupArray((TrackGroup[]) arrayList5.toArray(new TrackGroup[0])), 0, new TrackGroupArray(trackGroup));
    }

    /* renamed from: a */
    public final HlsSampleStreamWrapper m7292a(int i, HlsMasterPlaylist.C4549a[] aVarArr, Format format, List<Format> list, long j) {
        return new HlsSampleStreamWrapper(i, this, new HlsChunkSource(this.f15331b, this.f15332c, aVarArr, this.f15333d, this.f15334e, this.f15339j, list), this.f15337h, j, format, this.f15335f, this.f15336g);
    }

    /* renamed from: a */
    public static Format m7291a(Format format) {
        String a = C4643i0.m6262a(format.f3247e, 2);
        return Format.m19255a(format.f3244b, format.f3245c, format.f3249g, MimeTypes.m6170d(a), a, format.f3246d, format.f3255m, format.f3256n, format.f3257o, (List<byte[]>) null, format.f3268z);
    }

    /* renamed from: a */
    public static Format m7290a(Format format, Format format2, boolean z) {
        String str;
        int i;
        int i2;
        String str2;
        String str3 = null;
        if (format2 != null) {
            String str4 = format2.f3247e;
            int i3 = format2.f3263u;
            int i4 = format2.f3268z;
            String str5 = format2.f3241A;
            str3 = format2.f3245c;
            str2 = str4;
            i2 = i3;
            i = i4;
            str = str5;
        } else {
            String a = C4643i0.m6262a(format.f3247e, 1);
            if (z) {
                int i5 = format.f3263u;
                int i6 = format.f3268z;
                str2 = a;
                i2 = i5;
                str3 = format.f3245c;
                str = str3;
                i = i6;
            } else {
                str2 = a;
                str = null;
                i2 = -1;
                i = 0;
            }
        }
        return Format.m19254a(format.f3244b, str3, format.f3249g, MimeTypes.m6170d(str2), str2, z ? format.f3246d : -1, i2, -1, (List<byte[]>) null, i, str);
    }
}
