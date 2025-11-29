package com.google.android.exoplayer2.source.hls;

import android.os.Handler;
import android.util.Log;
import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.extractor.DummyTrackOutput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.SampleQueue;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.source.SequenceableLoader;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.hls.HlsChunkSource;
import com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist;
import com.google.android.exoplayer2.source.p189a.Chunk;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2855ab;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.exoplayer2.source.hls.m */
/* loaded from: classes.dex */
public final class HlsSampleStreamWrapper implements ExtractorOutput, SampleQueue.AbstractC2760b, SequenceableLoader, Loader.AbstractC2836a<Chunk>, Loader.AbstractC2839d {

    /* renamed from: a */
    public static final int f18404a = -1;

    /* renamed from: b */
    public static final int f18405b = -2;

    /* renamed from: c */
    public static final int f18406c = -3;

    /* renamed from: d */
    private static final String f18407d = "HlsSampleStreamWrapper";

    /* renamed from: e */
    private static final int f18408e = 0;

    /* renamed from: f */
    private static final int f18409f = 1;

    /* renamed from: g */
    private static final int f18410g = 2;

    /* renamed from: h */
    private static final int f18411h = 3;

    /* renamed from: A */
    private boolean f18412A;

    /* renamed from: C */
    private boolean f18414C;

    /* renamed from: D */
    private boolean f18415D;

    /* renamed from: E */
    private int f18416E;

    /* renamed from: F */
    private Format f18417F;

    /* renamed from: G */
    private boolean f18418G;

    /* renamed from: H */
    private TrackGroupArray f18419H;

    /* renamed from: I */
    private TrackGroupArray f18420I;

    /* renamed from: J */
    private int[] f18421J;

    /* renamed from: K */
    private int f18422K;

    /* renamed from: L */
    private boolean f18423L;

    /* renamed from: O */
    private long f18426O;

    /* renamed from: P */
    private long f18427P;

    /* renamed from: Q */
    private boolean f18428Q;

    /* renamed from: R */
    private boolean f18429R;

    /* renamed from: S */
    private boolean f18430S;

    /* renamed from: T */
    private boolean f18431T;

    /* renamed from: U */
    private long f18432U;

    /* renamed from: V */
    private int f18433V;

    /* renamed from: i */
    private final int f18434i;

    /* renamed from: j */
    private final AbstractC2707a f18435j;

    /* renamed from: k */
    private final HlsChunkSource f18436k;

    /* renamed from: l */
    private final Allocator f18437l;

    /* renamed from: m */
    private final Format f18438m;

    /* renamed from: n */
    private final int f18439n;

    /* renamed from: p */
    private final MediaSourceEventListener.C2745a f18441p;

    /* renamed from: y */
    private boolean f18450y;

    /* renamed from: o */
    private final Loader f18440o = new Loader("Loader:HlsSampleStreamWrapper");

    /* renamed from: q */
    private final HlsChunkSource.C2701b f18442q = new HlsChunkSource.C2701b();

    /* renamed from: x */
    private int[] f18449x = new int[0];

    /* renamed from: z */
    private int f18451z = -1;

    /* renamed from: B */
    private int f18413B = -1;

    /* renamed from: w */
    private SampleQueue[] f18448w = new SampleQueue[0];

    /* renamed from: N */
    private boolean[] f18425N = new boolean[0];

    /* renamed from: M */
    private boolean[] f18424M = new boolean[0];

    /* renamed from: r */
    private final ArrayList<HlsMediaChunk> f18443r = new ArrayList<>();

    /* renamed from: v */
    private final ArrayList<HlsSampleStream> f18447v = new ArrayList<>();

    /* renamed from: s */
    private final Runnable f18444s = new Runnable() { // from class: com.google.android.exoplayer2.source.hls.m.1
        @Override // java.lang.Runnable
        public void run() {
            HlsSampleStreamWrapper.this.m24304l();
        }
    };

    /* renamed from: t */
    private final Runnable f18445t = new Runnable() { // from class: com.google.android.exoplayer2.source.hls.m.2
        @Override // java.lang.Runnable
        public void run() {
            HlsSampleStreamWrapper.this.m24305k();
        }
    };

    /* renamed from: u */
    private final Handler f18446u = new Handler();

    /* compiled from: HlsSampleStreamWrapper.java */
    /* renamed from: com.google.android.exoplayer2.source.hls.m$a */
    /* loaded from: classes.dex */
    public interface AbstractC2707a extends SequenceableLoader.AbstractC2761a<HlsSampleStreamWrapper> {
        /* renamed from: a */
        void mo24299a(HlsMasterPlaylist.C2713a aVar);

        /* renamed from: g */
        void mo24298g();
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: a */
    public void mo23931a(long j) {
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
    /* renamed from: a */
    public void mo24197a(SeekMap mVar) {
    }

    public HlsSampleStreamWrapper(int i, AbstractC2707a aVar, HlsChunkSource eVar, Allocator bVar, long j, Format format, int i2, MediaSourceEventListener.C2745a aVar2) {
        this.f18434i = i;
        this.f18435j = aVar;
        this.f18436k = eVar;
        this.f18437l = bVar;
        this.f18438m = format;
        this.f18439n = i2;
        this.f18441p = aVar2;
        this.f18426O = j;
        this.f18427P = j;
    }

    /* renamed from: b */
    public void m24318b() {
        if (!this.f18415D) {
            mo23930c(this.f18426O);
        }
    }

    /* renamed from: a */
    public void m24329a(TrackGroupArray trackGroupArray, int i, TrackGroupArray trackGroupArray2) {
        this.f18415D = true;
        this.f18419H = trackGroupArray;
        this.f18420I = trackGroupArray2;
        this.f18422K = i;
        this.f18435j.mo24298g();
    }

    /* renamed from: c */
    public void m24312c() throws IOException {
        m24307i();
    }

    /* renamed from: f */
    public TrackGroupArray m24309f() {
        return this.f18419H;
    }

    /* renamed from: a */
    public int m24336a(int i) {
        int i2 = this.f18421J[i];
        if (i2 == -1) {
            return this.f18420I.m24794a(this.f18419H.m24795a(i)) == -1 ? -2 : -3;
        }
        boolean[] zArr = this.f18424M;
        if (zArr[i2]) {
            return -2;
        }
        zArr[i2] = true;
        return i2;
    }

    /* renamed from: b */
    public void m24317b(int i) {
        int i2 = this.f18421J[i];
        Assertions.m22985b(this.f18424M[i2]);
        this.f18424M[i2] = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x012b  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m24319a(com.google.android.exoplayer2.trackselection.TrackSelection[] r17, boolean[] r18, com.google.android.exoplayer2.source.SampleStream[] r19, boolean[] r20, long r21, boolean r23) {
        /*
            Method dump skipped, instructions count: 320
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper.m24319a(com.google.android.exoplayer2.trackselection.f[], boolean[], com.google.android.exoplayer2.source.x[], boolean[], long, boolean):boolean");
    }

    /* renamed from: a */
    public void m24332a(long j, boolean z) {
        if (this.f18414C) {
            int length = this.f18448w.length;
            for (int i = 0; i < length; i++) {
                this.f18448w[i].m23970a(j, z, this.f18424M[i]);
            }
        }
    }

    /* renamed from: b */
    public boolean m24314b(long j, boolean z) {
        this.f18426O = j;
        if (this.f18414C && !z && !m24300p() && m24310d(j)) {
            return false;
        }
        this.f18427P = j;
        this.f18430S = false;
        this.f18443r.clear();
        if (this.f18440o.m23227b()) {
            this.f18440o.m23225c();
            return true;
        }
        m24306j();
        return true;
    }

    /* renamed from: h */
    public void m24308h() {
        if (this.f18415D) {
            for (SampleQueue wVar : this.f18448w) {
                wVar.m23941m();
            }
        }
        this.f18440o.m23231a(this);
        this.f18446u.removeCallbacksAndMessages(null);
        this.f18418G = true;
        this.f18447v.clear();
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC2839d
    /* renamed from: g */
    public void mo23214g() {
        m24306j();
    }

    /* renamed from: a */
    public void m24321a(boolean z) {
        this.f18436k.m24372a(z);
    }

    /* renamed from: a */
    public boolean m24322a(HlsMasterPlaylist.C2713a aVar, boolean z) {
        return this.f18436k.m24374a(aVar, z);
    }

    /* renamed from: c */
    public boolean m24311c(int i) {
        return this.f18430S || (!m24300p() && this.f18448w[i].m23952d());
    }

    /* renamed from: i */
    public void m24307i() throws IOException {
        this.f18440o.mo23023a();
        this.f18436k.m24382a();
    }

    /* renamed from: a */
    public int m24334a(int i, FormatHolder mVar, DecoderInputBuffer decoderInputBuffer, boolean z) {
        if (m24300p()) {
            return -3;
        }
        if (!this.f18443r.isEmpty()) {
            int i2 = 0;
            while (i2 < this.f18443r.size() - 1 && m24324a(this.f18443r.get(i2))) {
                i2++;
            }
            if (i2 > 0) {
                C2855ab.m22947a((List) this.f18443r, 0, i2);
            }
            HlsMediaChunk iVar = this.f18443r.get(0);
            Format format = iVar.f17795d;
            if (!format.equals(this.f18417F)) {
                this.f18441p.m24034a(this.f18434i, format, iVar.f17796e, iVar.f17797f, iVar.f17798g);
            }
            this.f18417F = format;
        }
        return this.f18448w[i].m23964a(mVar, decoderInputBuffer, z, this.f18430S, this.f18426O);
    }

    /* renamed from: a */
    public int m24335a(int i, long j) {
        if (m24300p()) {
            return 0;
        }
        SampleQueue wVar = this.f18448w[i];
        if (this.f18430S && j > wVar.m23945i()) {
            return wVar.m23940n();
        }
        int b = wVar.m23956b(j, true, true);
        if (b == -1) {
            return 0;
        }
        return b;
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: d */
    public long mo23929d() {
        ArrayList<HlsMediaChunk> arrayList;
        if (this.f18430S) {
            return Long.MIN_VALUE;
        }
        if (m24300p()) {
            return this.f18427P;
        }
        long j = this.f18426O;
        HlsMediaChunk o = m24301o();
        if (!o.mo24357g()) {
            o = this.f18443r.size() > 1 ? this.f18443r.get(arrayList.size() - 2) : null;
        }
        if (o != null) {
            j = Math.max(j, o.f17799h);
        }
        if (this.f18414C) {
            for (SampleQueue wVar : this.f18448w) {
                j = Math.max(j, wVar.m23945i());
            }
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: e */
    public long mo23928e() {
        if (m24300p()) {
            return this.f18427P;
        }
        if (this.f18430S) {
            return Long.MIN_VALUE;
        }
        return m24301o().f17799h;
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: c */
    public boolean mo23930c(long j) {
        long j2;
        HlsMediaChunk iVar;
        if (this.f18430S || this.f18440o.m23227b()) {
            return false;
        }
        if (m24300p()) {
            iVar = null;
            j2 = this.f18427P;
        } else {
            HlsMediaChunk o = m24301o();
            iVar = o;
            j2 = o.f17799h;
        }
        this.f18436k.m24376a(iVar, j, j2, this.f18442q);
        boolean z = this.f18442q.f18336b;
        Chunk cVar = this.f18442q.f18335a;
        HlsMasterPlaylist.C2713a aVar = this.f18442q.f18337c;
        this.f18442q.m24365a();
        if (z) {
            this.f18427P = C2423C.f15137b;
            this.f18430S = true;
            return true;
        } else if (cVar == null) {
            if (aVar != null) {
                this.f18435j.mo24299a(aVar);
            }
            return false;
        } else {
            if (m24328a(cVar)) {
                this.f18427P = C2423C.f15137b;
                HlsMediaChunk iVar2 = (HlsMediaChunk) cVar;
                iVar2.m24361a(this);
                this.f18443r.add(iVar2);
            }
            this.f18441p.m24025a(cVar.f17793b, cVar.f17794c, this.f18434i, cVar.f17795d, cVar.f17796e, cVar.f17797f, cVar.f17798g, cVar.f17799h, this.f18440o.m23232a(cVar, this, this.f18439n));
            return true;
        }
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo23223a(Chunk cVar, long j, long j2) {
        this.f18436k.m24378a(cVar);
        this.f18441p.m24024a(cVar.f17793b, cVar.f17794c, this.f18434i, cVar.f17795d, cVar.f17796e, cVar.f17797f, cVar.f17798g, cVar.f17799h, j, j2, cVar.mo24358e());
        if (!this.f18415D) {
            mo23930c(this.f18426O);
        } else {
            this.f18435j.mo23927a((AbstractC2707a) this);
        }
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo23221a(Chunk cVar, long j, long j2, boolean z) {
        this.f18441p.m24016b(cVar.f17793b, cVar.f17794c, this.f18434i, cVar.f17795d, cVar.f17796e, cVar.f17797f, cVar.f17798g, cVar.f17799h, j, j2, cVar.mo24358e());
        if (!z) {
            m24306j();
            if (this.f18416E > 0) {
                this.f18435j.mo23927a((AbstractC2707a) this);
            }
        }
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public int mo23222a(Chunk cVar, long j, long j2, IOException iOException) {
        boolean z;
        long e = cVar.mo24358e();
        boolean a = m24328a(cVar);
        if (this.f18436k.m24377a(cVar, !a || e == 0, iOException)) {
            if (a) {
                ArrayList<HlsMediaChunk> arrayList = this.f18443r;
                Assertions.m22985b(arrayList.remove(arrayList.size() - 1) == cVar);
                if (this.f18443r.isEmpty()) {
                    this.f18427P = this.f18426O;
                }
            }
            z = true;
        } else {
            z = false;
        }
        this.f18441p.m24023a(cVar.f17793b, cVar.f17794c, this.f18434i, cVar.f17795d, cVar.f17796e, cVar.f17797f, cVar.f17798g, cVar.f17799h, j, j2, cVar.mo24358e(), iOException, z);
        if (!z) {
            return iOException instanceof ParserException ? 3 : 0;
        }
        if (!this.f18415D) {
            mo23930c(this.f18426O);
            return 2;
        }
        this.f18435j.mo23927a((AbstractC2707a) this);
        return 2;
    }

    /* renamed from: a */
    public void m24333a(int i, boolean z, boolean z2) {
        if (!z2) {
            this.f18450y = false;
            this.f18412A = false;
        }
        this.f18433V = i;
        for (SampleQueue wVar : this.f18448w) {
            wVar.m23974a(i);
        }
        if (z) {
            for (SampleQueue wVar2 : this.f18448w) {
                wVar2.m23959b();
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
    /* renamed from: a */
    public TrackOutput mo24200a(int i, int i2) {
        SampleQueue[] wVarArr = this.f18448w;
        int length = wVarArr.length;
        boolean z = false;
        if (i2 == 1) {
            int i3 = this.f18451z;
            if (i3 != -1) {
                if (this.f18450y) {
                    return this.f18449x[i3] == i ? wVarArr[i3] : m24316b(i, i2);
                }
                this.f18450y = true;
                this.f18449x[i3] = i;
                return wVarArr[i3];
            } else if (this.f18431T) {
                return m24316b(i, i2);
            }
        } else if (i2 == 2) {
            int i4 = this.f18413B;
            if (i4 != -1) {
                if (this.f18412A) {
                    return this.f18449x[i4] == i ? wVarArr[i4] : m24316b(i, i2);
                }
                this.f18412A = true;
                this.f18449x[i4] = i;
                return wVarArr[i4];
            } else if (this.f18431T) {
                return m24316b(i, i2);
            }
        } else {
            for (int i5 = 0; i5 < length; i5++) {
                if (this.f18449x[i5] == i) {
                    return this.f18448w[i5];
                }
            }
            if (this.f18431T) {
                return m24316b(i, i2);
            }
        }
        SampleQueue wVar = new SampleQueue(this.f18437l);
        wVar.m23974a(this.f18433V);
        wVar.m23973a(this.f18432U);
        wVar.m23962a(this);
        int i6 = length + 1;
        this.f18449x = Arrays.copyOf(this.f18449x, i6);
        this.f18449x[length] = i;
        this.f18448w = (SampleQueue[]) Arrays.copyOf(this.f18448w, i6);
        this.f18448w[length] = wVar;
        this.f18425N = Arrays.copyOf(this.f18425N, i6);
        boolean[] zArr = this.f18425N;
        if (i2 == 1 || i2 == 2) {
            z = true;
        }
        zArr[length] = z;
        this.f18423L |= this.f18425N[length];
        if (i2 == 1) {
            this.f18450y = true;
            this.f18451z = length;
        } else if (i2 == 2) {
            this.f18412A = true;
            this.f18413B = length;
        }
        this.f18424M = Arrays.copyOf(this.f18424M, i6);
        return wVar;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
    /* renamed from: a */
    public void mo24202a() {
        this.f18431T = true;
        this.f18446u.post(this.f18445t);
    }

    @Override // com.google.android.exoplayer2.source.SampleQueue.AbstractC2760b
    /* renamed from: a */
    public void mo23936a(Format format) {
        this.f18446u.post(this.f18444s);
    }

    /* renamed from: b */
    public void m24315b(long j) {
        this.f18432U = j;
        for (SampleQueue wVar : this.f18448w) {
            wVar.m23973a(j);
        }
    }

    /* renamed from: a */
    private void m24320a(SampleStream[] xVarArr) {
        this.f18447v.clear();
        for (SampleStream xVar : xVarArr) {
            if (xVar != null) {
                this.f18447v.add((HlsSampleStream) xVar);
            }
        }
    }

    /* renamed from: a */
    private boolean m24324a(HlsMediaChunk iVar) {
        int i = iVar.f18351a;
        int length = this.f18448w.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (this.f18424M[i2] && this.f18448w[i2].m23947g() == i) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: j */
    private void m24306j() {
        for (SampleQueue wVar : this.f18448w) {
            wVar.m23960a(this.f18428Q);
        }
        this.f18428Q = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public void m24305k() {
        this.f18414C = true;
        m24304l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public void m24304l() {
        if (!this.f18418G && this.f18421J == null && this.f18414C) {
            for (SampleQueue wVar : this.f18448w) {
                if (wVar.m23946h() == null) {
                    return;
                }
            }
            if (this.f18419H != null) {
                m24303m();
                return;
            }
            m24302n();
            this.f18415D = true;
            this.f18435j.mo24298g();
        }
    }

    /* renamed from: m */
    private void m24303m() {
        int i = this.f18419H.f17781b;
        this.f18421J = new int[i];
        Arrays.fill(this.f18421J, -1);
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = 0;
            while (true) {
                SampleQueue[] wVarArr = this.f18448w;
                if (i3 >= wVarArr.length) {
                    break;
                } else if (m24331a(wVarArr[i3].m23946h(), this.f18419H.m24795a(i2).m24800a(0))) {
                    this.f18421J[i2] = i3;
                    break;
                } else {
                    i3++;
                }
            }
        }
        Iterator<HlsSampleStream> it = this.f18447v.iterator();
        while (it.hasNext()) {
            it.next().m24339a();
        }
    }

    /* renamed from: n */
    private void m24302n() {
        int length = this.f18448w.length;
        boolean z = false;
        int i = 0;
        char c = 0;
        int i2 = -1;
        while (true) {
            char c2 = 3;
            if (i >= length) {
                break;
            }
            String str = this.f18448w[i].m23946h().f15213h;
            if (!MimeTypes.m22831b(str)) {
                if (MimeTypes.m22833a(str)) {
                    c2 = 2;
                } else {
                    c2 = MimeTypes.m22830c(str) ? (char) 1 : (char) 0;
                }
            }
            if (c2 > c) {
                i2 = i;
                c = c2;
            } else if (c2 == c && i2 != -1) {
                i2 = -1;
            }
            i++;
        }
        TrackGroup b = this.f18436k.m24371b();
        int i3 = b.f17777a;
        this.f18422K = -1;
        this.f18421J = new int[length];
        for (int i4 = 0; i4 < length; i4++) {
            this.f18421J[i4] = i4;
        }
        TrackGroup[] trackGroupArr = new TrackGroup[length];
        for (int i5 = 0; i5 < length; i5++) {
            Format h = this.f18448w[i5].m23946h();
            if (i5 == i2) {
                Format[] formatArr = new Format[i3];
                for (int i6 = 0; i6 < i3; i6++) {
                    formatArr[i6] = m24330a(b.m24800a(i6), h, true);
                }
                trackGroupArr[i5] = new TrackGroup(formatArr);
                this.f18422K = i5;
            } else {
                trackGroupArr[i5] = new TrackGroup(m24330a((c != 3 || !MimeTypes.m22833a(h.f15213h)) ? null : this.f18438m, h, false));
            }
        }
        this.f18419H = new TrackGroupArray(trackGroupArr);
        if (this.f18420I == null) {
            z = true;
        }
        Assertions.m22985b(z);
        this.f18420I = TrackGroupArray.f17780a;
    }

    /* renamed from: o */
    private HlsMediaChunk m24301o() {
        ArrayList<HlsMediaChunk> arrayList = this.f18443r;
        return arrayList.get(arrayList.size() - 1);
    }

    /* renamed from: p */
    private boolean m24300p() {
        return this.f18427P != C2423C.f15137b;
    }

    /* renamed from: d */
    private boolean m24310d(long j) {
        int length = this.f18448w.length;
        int i = 0;
        while (true) {
            boolean z = true;
            if (i >= length) {
                return true;
            }
            SampleQueue wVar = this.f18448w[i];
            wVar.m23943k();
            if (wVar.m23956b(j, true, false) == -1) {
                z = false;
            }
            if (z || (!this.f18425N[i] && this.f18423L)) {
                i++;
            }
        }
        return false;
    }

    /* renamed from: a */
    private static Format m24330a(Format format, Format format2, boolean z) {
        if (format == null) {
            return format2;
        }
        int i = z ? format.f15209d : -1;
        String a = C2855ab.m22953a(format.f15210e, MimeTypes.m22825h(format2.f15213h));
        String g = MimeTypes.m22826g(a);
        return format2.m26366a(format.f15208c, g == null ? format2.f15213h : g, a, i, format.f15218m, format.f15219n, format.f15231z, format.f15205A);
    }

    /* renamed from: a */
    private static boolean m24328a(Chunk cVar) {
        return cVar instanceof HlsMediaChunk;
    }

    /* renamed from: a */
    private static boolean m24331a(Format format, Format format2) {
        String str = format.f15213h;
        String str2 = format2.f15213h;
        int h = MimeTypes.m22825h(str);
        if (h != 3) {
            return h == MimeTypes.m22825h(str2);
        }
        if (!C2855ab.m22955a((Object) str, (Object) str2)) {
            return false;
        }
        return (!MimeTypes.f20437W.equals(str) && !MimeTypes.f20438X.equals(str)) || format.f15206B == format2.f15206B;
    }

    /* renamed from: b */
    private static DummyTrackOutput m24316b(int i, int i2) {
        Log.w(f18407d, "Unmapped track with id " + i + " of type " + i2);
        return new DummyTrackOutput();
    }
}
