package com.google.android.exoplayer2.source.hls;

import android.os.Handler;
import android.util.Log;
import com.google.android.exoplayer2.C2061C;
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
import com.google.android.exoplayer2.source.p169a.Chunk;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2493ab;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.exoplayer2.source.hls.m */
/* loaded from: classes.dex */
public final class HlsSampleStreamWrapper implements ExtractorOutput, SampleQueue.AbstractC2398b, SequenceableLoader, Loader.AbstractC2474a<Chunk>, Loader.AbstractC2477d {

    /* renamed from: a */
    public static final int f16378a = -1;

    /* renamed from: b */
    public static final int f16379b = -2;

    /* renamed from: c */
    public static final int f16380c = -3;

    /* renamed from: d */
    private static final String f16381d = "HlsSampleStreamWrapper";

    /* renamed from: e */
    private static final int f16382e = 0;

    /* renamed from: f */
    private static final int f16383f = 1;

    /* renamed from: g */
    private static final int f16384g = 2;

    /* renamed from: h */
    private static final int f16385h = 3;

    /* renamed from: A */
    private boolean f16386A;

    /* renamed from: C */
    private boolean f16388C;

    /* renamed from: D */
    private boolean f16389D;

    /* renamed from: E */
    private int f16390E;

    /* renamed from: F */
    private Format f16391F;

    /* renamed from: G */
    private boolean f16392G;

    /* renamed from: H */
    private TrackGroupArray f16393H;

    /* renamed from: I */
    private TrackGroupArray f16394I;

    /* renamed from: J */
    private int[] f16395J;

    /* renamed from: K */
    private int f16396K;

    /* renamed from: L */
    private boolean f16397L;

    /* renamed from: O */
    private long f16400O;

    /* renamed from: P */
    private long f16401P;

    /* renamed from: Q */
    private boolean f16402Q;

    /* renamed from: R */
    private boolean f16403R;

    /* renamed from: S */
    private boolean f16404S;

    /* renamed from: T */
    private boolean f16405T;

    /* renamed from: U */
    private long f16406U;

    /* renamed from: V */
    private int f16407V;

    /* renamed from: i */
    private final int f16408i;

    /* renamed from: j */
    private final AbstractC2345a f16409j;

    /* renamed from: k */
    private final HlsChunkSource f16410k;

    /* renamed from: l */
    private final Allocator f16411l;

    /* renamed from: m */
    private final Format f16412m;

    /* renamed from: n */
    private final int f16413n;

    /* renamed from: p */
    private final MediaSourceEventListener.C2383a f16415p;

    /* renamed from: y */
    private boolean f16424y;

    /* renamed from: o */
    private final Loader f16414o = new Loader("Loader:HlsSampleStreamWrapper");

    /* renamed from: q */
    private final HlsChunkSource.C2339b f16416q = new HlsChunkSource.C2339b();

    /* renamed from: x */
    private int[] f16423x = new int[0];

    /* renamed from: z */
    private int f16425z = -1;

    /* renamed from: B */
    private int f16387B = -1;

    /* renamed from: w */
    private SampleQueue[] f16422w = new SampleQueue[0];

    /* renamed from: N */
    private boolean[] f16399N = new boolean[0];

    /* renamed from: M */
    private boolean[] f16398M = new boolean[0];

    /* renamed from: r */
    private final ArrayList<HlsMediaChunk> f16417r = new ArrayList<>();

    /* renamed from: v */
    private final ArrayList<HlsSampleStream> f16421v = new ArrayList<>();

    /* renamed from: s */
    private final Runnable f16418s = new Runnable() { // from class: com.google.android.exoplayer2.source.hls.m.1
        @Override // java.lang.Runnable
        public void run() {
            HlsSampleStreamWrapper.this.m21719l();
        }
    };

    /* renamed from: t */
    private final Runnable f16419t = new Runnable() { // from class: com.google.android.exoplayer2.source.hls.m.2
        @Override // java.lang.Runnable
        public void run() {
            HlsSampleStreamWrapper.this.m21720k();
        }
    };

    /* renamed from: u */
    private final Handler f16420u = new Handler();

    /* compiled from: HlsSampleStreamWrapper.java */
    /* renamed from: com.google.android.exoplayer2.source.hls.m$a */
    /* loaded from: classes.dex */
    public interface AbstractC2345a extends SequenceableLoader.AbstractC2399a<HlsSampleStreamWrapper> {
        /* renamed from: a */
        void mo21714a(HlsMasterPlaylist.C2351a aVar);

        /* renamed from: g */
        void mo21713g();
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: a */
    public void mo21346a(long j) {
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
    /* renamed from: a */
    public void mo21612a(SeekMap mVar) {
    }

    public HlsSampleStreamWrapper(int i, AbstractC2345a aVar, HlsChunkSource eVar, Allocator bVar, long j, Format format, int i2, MediaSourceEventListener.C2383a aVar2) {
        this.f16408i = i;
        this.f16409j = aVar;
        this.f16410k = eVar;
        this.f16411l = bVar;
        this.f16412m = format;
        this.f16413n = i2;
        this.f16415p = aVar2;
        this.f16400O = j;
        this.f16401P = j;
    }

    /* renamed from: b */
    public void m21733b() {
        if (!this.f16389D) {
            mo21345c(this.f16400O);
        }
    }

    /* renamed from: a */
    public void m21744a(TrackGroupArray trackGroupArray, int i, TrackGroupArray trackGroupArray2) {
        this.f16389D = true;
        this.f16393H = trackGroupArray;
        this.f16394I = trackGroupArray2;
        this.f16396K = i;
        this.f16409j.mo21713g();
    }

    /* renamed from: c */
    public void m21727c() throws IOException {
        m21722i();
    }

    /* renamed from: f */
    public TrackGroupArray m21724f() {
        return this.f16393H;
    }

    /* renamed from: a */
    public int m21751a(int i) {
        int i2 = this.f16395J[i];
        if (i2 == -1) {
            return this.f16394I.m22209a(this.f16393H.m22210a(i)) == -1 ? -2 : -3;
        }
        boolean[] zArr = this.f16398M;
        if (zArr[i2]) {
            return -2;
        }
        zArr[i2] = true;
        return i2;
    }

    /* renamed from: b */
    public void m21732b(int i) {
        int i2 = this.f16395J[i];
        Assertions.m20400b(this.f16398M[i2]);
        this.f16398M[i2] = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x012b  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m21734a(com.google.android.exoplayer2.trackselection.TrackSelection[] r17, boolean[] r18, com.google.android.exoplayer2.source.SampleStream[] r19, boolean[] r20, long r21, boolean r23) {
        /*
            Method dump skipped, instructions count: 320
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper.m21734a(com.google.android.exoplayer2.trackselection.f[], boolean[], com.google.android.exoplayer2.source.x[], boolean[], long, boolean):boolean");
    }

    /* renamed from: a */
    public void m21747a(long j, boolean z) {
        if (this.f16388C) {
            int length = this.f16422w.length;
            for (int i = 0; i < length; i++) {
                this.f16422w[i].m21385a(j, z, this.f16398M[i]);
            }
        }
    }

    /* renamed from: b */
    public boolean m21729b(long j, boolean z) {
        this.f16400O = j;
        if (this.f16388C && !z && !m21715p() && m21725d(j)) {
            return false;
        }
        this.f16401P = j;
        this.f16404S = false;
        this.f16417r.clear();
        if (this.f16414o.m20642b()) {
            this.f16414o.m20640c();
            return true;
        }
        m21721j();
        return true;
    }

    /* renamed from: h */
    public void m21723h() {
        if (this.f16389D) {
            for (SampleQueue wVar : this.f16422w) {
                wVar.m21356m();
            }
        }
        this.f16414o.m20646a(this);
        this.f16420u.removeCallbacksAndMessages(null);
        this.f16392G = true;
        this.f16421v.clear();
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC2477d
    /* renamed from: g */
    public void mo20629g() {
        m21721j();
    }

    /* renamed from: a */
    public void m21736a(boolean z) {
        this.f16410k.m21787a(z);
    }

    /* renamed from: a */
    public boolean m21737a(HlsMasterPlaylist.C2351a aVar, boolean z) {
        return this.f16410k.m21789a(aVar, z);
    }

    /* renamed from: c */
    public boolean m21726c(int i) {
        return this.f16404S || (!m21715p() && this.f16422w[i].m21367d());
    }

    /* renamed from: i */
    public void m21722i() throws IOException {
        this.f16414o.mo20438a();
        this.f16410k.m21797a();
    }

    /* renamed from: a */
    public int m21749a(int i, FormatHolder mVar, DecoderInputBuffer decoderInputBuffer, boolean z) {
        if (m21715p()) {
            return -3;
        }
        if (!this.f16417r.isEmpty()) {
            int i2 = 0;
            while (i2 < this.f16417r.size() - 1 && m21739a(this.f16417r.get(i2))) {
                i2++;
            }
            if (i2 > 0) {
                C2493ab.m20362a((List) this.f16417r, 0, i2);
            }
            HlsMediaChunk iVar = this.f16417r.get(0);
            Format format = iVar.f15769d;
            if (!format.equals(this.f16391F)) {
                this.f16415p.m21449a(this.f16408i, format, iVar.f15770e, iVar.f15771f, iVar.f15772g);
            }
            this.f16391F = format;
        }
        return this.f16422w[i].m21379a(mVar, decoderInputBuffer, z, this.f16404S, this.f16400O);
    }

    /* renamed from: a */
    public int m21750a(int i, long j) {
        if (m21715p()) {
            return 0;
        }
        SampleQueue wVar = this.f16422w[i];
        if (this.f16404S && j > wVar.m21360i()) {
            return wVar.m21355n();
        }
        int b = wVar.m21371b(j, true, true);
        if (b == -1) {
            return 0;
        }
        return b;
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: d */
    public long mo21344d() {
        ArrayList<HlsMediaChunk> arrayList;
        if (this.f16404S) {
            return Long.MIN_VALUE;
        }
        if (m21715p()) {
            return this.f16401P;
        }
        long j = this.f16400O;
        HlsMediaChunk o = m21716o();
        if (!o.mo21772g()) {
            o = this.f16417r.size() > 1 ? this.f16417r.get(arrayList.size() - 2) : null;
        }
        if (o != null) {
            j = Math.max(j, o.f15773h);
        }
        if (this.f16388C) {
            for (SampleQueue wVar : this.f16422w) {
                j = Math.max(j, wVar.m21360i());
            }
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: e */
    public long mo21343e() {
        if (m21715p()) {
            return this.f16401P;
        }
        if (this.f16404S) {
            return Long.MIN_VALUE;
        }
        return m21716o().f15773h;
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: c */
    public boolean mo21345c(long j) {
        long j2;
        HlsMediaChunk iVar;
        if (this.f16404S || this.f16414o.m20642b()) {
            return false;
        }
        if (m21715p()) {
            iVar = null;
            j2 = this.f16401P;
        } else {
            HlsMediaChunk o = m21716o();
            iVar = o;
            j2 = o.f15773h;
        }
        this.f16410k.m21791a(iVar, j, j2, this.f16416q);
        boolean z = this.f16416q.f16310b;
        Chunk cVar = this.f16416q.f16309a;
        HlsMasterPlaylist.C2351a aVar = this.f16416q.f16311c;
        this.f16416q.m21780a();
        if (z) {
            this.f16401P = C2061C.f13111b;
            this.f16404S = true;
            return true;
        } else if (cVar == null) {
            if (aVar != null) {
                this.f16409j.mo21714a(aVar);
            }
            return false;
        } else {
            if (m21743a(cVar)) {
                this.f16401P = C2061C.f13111b;
                HlsMediaChunk iVar2 = (HlsMediaChunk) cVar;
                iVar2.m21776a(this);
                this.f16417r.add(iVar2);
            }
            this.f16415p.m21440a(cVar.f15767b, cVar.f15768c, this.f16408i, cVar.f15769d, cVar.f15770e, cVar.f15771f, cVar.f15772g, cVar.f15773h, this.f16414o.m20647a(cVar, this, this.f16413n));
            return true;
        }
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo20638a(Chunk cVar, long j, long j2) {
        this.f16410k.m21793a(cVar);
        this.f16415p.m21439a(cVar.f15767b, cVar.f15768c, this.f16408i, cVar.f15769d, cVar.f15770e, cVar.f15771f, cVar.f15772g, cVar.f15773h, j, j2, cVar.mo21773e());
        if (!this.f16389D) {
            mo21345c(this.f16400O);
        } else {
            this.f16409j.mo21342a((AbstractC2345a) this);
        }
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo20636a(Chunk cVar, long j, long j2, boolean z) {
        this.f16415p.m21431b(cVar.f15767b, cVar.f15768c, this.f16408i, cVar.f15769d, cVar.f15770e, cVar.f15771f, cVar.f15772g, cVar.f15773h, j, j2, cVar.mo21773e());
        if (!z) {
            m21721j();
            if (this.f16390E > 0) {
                this.f16409j.mo21342a((AbstractC2345a) this);
            }
        }
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public int mo20637a(Chunk cVar, long j, long j2, IOException iOException) {
        boolean z;
        long e = cVar.mo21773e();
        boolean a = m21743a(cVar);
        if (this.f16410k.m21792a(cVar, !a || e == 0, iOException)) {
            if (a) {
                ArrayList<HlsMediaChunk> arrayList = this.f16417r;
                Assertions.m20400b(arrayList.remove(arrayList.size() - 1) == cVar);
                if (this.f16417r.isEmpty()) {
                    this.f16401P = this.f16400O;
                }
            }
            z = true;
        } else {
            z = false;
        }
        this.f16415p.m21438a(cVar.f15767b, cVar.f15768c, this.f16408i, cVar.f15769d, cVar.f15770e, cVar.f15771f, cVar.f15772g, cVar.f15773h, j, j2, cVar.mo21773e(), iOException, z);
        if (!z) {
            return iOException instanceof ParserException ? 3 : 0;
        }
        if (!this.f16389D) {
            mo21345c(this.f16400O);
            return 2;
        }
        this.f16409j.mo21342a((AbstractC2345a) this);
        return 2;
    }

    /* renamed from: a */
    public void m21748a(int i, boolean z, boolean z2) {
        if (!z2) {
            this.f16424y = false;
            this.f16386A = false;
        }
        this.f16407V = i;
        for (SampleQueue wVar : this.f16422w) {
            wVar.m21389a(i);
        }
        if (z) {
            for (SampleQueue wVar2 : this.f16422w) {
                wVar2.m21374b();
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
    /* renamed from: a */
    public TrackOutput mo21615a(int i, int i2) {
        SampleQueue[] wVarArr = this.f16422w;
        int length = wVarArr.length;
        boolean z = false;
        if (i2 == 1) {
            int i3 = this.f16425z;
            if (i3 != -1) {
                if (this.f16424y) {
                    return this.f16423x[i3] == i ? wVarArr[i3] : m21731b(i, i2);
                }
                this.f16424y = true;
                this.f16423x[i3] = i;
                return wVarArr[i3];
            } else if (this.f16405T) {
                return m21731b(i, i2);
            }
        } else if (i2 == 2) {
            int i4 = this.f16387B;
            if (i4 != -1) {
                if (this.f16386A) {
                    return this.f16423x[i4] == i ? wVarArr[i4] : m21731b(i, i2);
                }
                this.f16386A = true;
                this.f16423x[i4] = i;
                return wVarArr[i4];
            } else if (this.f16405T) {
                return m21731b(i, i2);
            }
        } else {
            for (int i5 = 0; i5 < length; i5++) {
                if (this.f16423x[i5] == i) {
                    return this.f16422w[i5];
                }
            }
            if (this.f16405T) {
                return m21731b(i, i2);
            }
        }
        SampleQueue wVar = new SampleQueue(this.f16411l);
        wVar.m21389a(this.f16407V);
        wVar.m21388a(this.f16406U);
        wVar.m21377a(this);
        int i6 = length + 1;
        this.f16423x = Arrays.copyOf(this.f16423x, i6);
        this.f16423x[length] = i;
        this.f16422w = (SampleQueue[]) Arrays.copyOf(this.f16422w, i6);
        this.f16422w[length] = wVar;
        this.f16399N = Arrays.copyOf(this.f16399N, i6);
        boolean[] zArr = this.f16399N;
        if (i2 == 1 || i2 == 2) {
            z = true;
        }
        zArr[length] = z;
        this.f16397L |= this.f16399N[length];
        if (i2 == 1) {
            this.f16424y = true;
            this.f16425z = length;
        } else if (i2 == 2) {
            this.f16386A = true;
            this.f16387B = length;
        }
        this.f16398M = Arrays.copyOf(this.f16398M, i6);
        return wVar;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
    /* renamed from: a */
    public void mo21617a() {
        this.f16405T = true;
        this.f16420u.post(this.f16419t);
    }

    @Override // com.google.android.exoplayer2.source.SampleQueue.AbstractC2398b
    /* renamed from: a */
    public void mo21351a(Format format) {
        this.f16420u.post(this.f16418s);
    }

    /* renamed from: b */
    public void m21730b(long j) {
        this.f16406U = j;
        for (SampleQueue wVar : this.f16422w) {
            wVar.m21388a(j);
        }
    }

    /* renamed from: a */
    private void m21735a(SampleStream[] xVarArr) {
        this.f16421v.clear();
        for (SampleStream xVar : xVarArr) {
            if (xVar != null) {
                this.f16421v.add((HlsSampleStream) xVar);
            }
        }
    }

    /* renamed from: a */
    private boolean m21739a(HlsMediaChunk iVar) {
        int i = iVar.f16325a;
        int length = this.f16422w.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (this.f16398M[i2] && this.f16422w[i2].m21362g() == i) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: j */
    private void m21721j() {
        for (SampleQueue wVar : this.f16422w) {
            wVar.m21375a(this.f16402Q);
        }
        this.f16402Q = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public void m21720k() {
        this.f16388C = true;
        m21719l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public void m21719l() {
        if (!this.f16392G && this.f16395J == null && this.f16388C) {
            for (SampleQueue wVar : this.f16422w) {
                if (wVar.m21361h() == null) {
                    return;
                }
            }
            if (this.f16393H != null) {
                m21718m();
                return;
            }
            m21717n();
            this.f16389D = true;
            this.f16409j.mo21713g();
        }
    }

    /* renamed from: m */
    private void m21718m() {
        int i = this.f16393H.f15755b;
        this.f16395J = new int[i];
        Arrays.fill(this.f16395J, -1);
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = 0;
            while (true) {
                SampleQueue[] wVarArr = this.f16422w;
                if (i3 >= wVarArr.length) {
                    break;
                } else if (m21746a(wVarArr[i3].m21361h(), this.f16393H.m22210a(i2).m22215a(0))) {
                    this.f16395J[i2] = i3;
                    break;
                } else {
                    i3++;
                }
            }
        }
        Iterator<HlsSampleStream> it = this.f16421v.iterator();
        while (it.hasNext()) {
            it.next().m21754a();
        }
    }

    /* renamed from: n */
    private void m21717n() {
        int length = this.f16422w.length;
        boolean z = false;
        int i = 0;
        char c = 0;
        int i2 = -1;
        while (true) {
            char c2 = 3;
            if (i >= length) {
                break;
            }
            String str = this.f16422w[i].m21361h().f13187h;
            if (!MimeTypes.m20246b(str)) {
                if (MimeTypes.m20248a(str)) {
                    c2 = 2;
                } else {
                    c2 = MimeTypes.m20245c(str) ? (char) 1 : (char) 0;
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
        TrackGroup b = this.f16410k.m21786b();
        int i3 = b.f15751a;
        this.f16396K = -1;
        this.f16395J = new int[length];
        for (int i4 = 0; i4 < length; i4++) {
            this.f16395J[i4] = i4;
        }
        TrackGroup[] trackGroupArr = new TrackGroup[length];
        for (int i5 = 0; i5 < length; i5++) {
            Format h = this.f16422w[i5].m21361h();
            if (i5 == i2) {
                Format[] formatArr = new Format[i3];
                for (int i6 = 0; i6 < i3; i6++) {
                    formatArr[i6] = m21745a(b.m22215a(i6), h, true);
                }
                trackGroupArr[i5] = new TrackGroup(formatArr);
                this.f16396K = i5;
            } else {
                trackGroupArr[i5] = new TrackGroup(m21745a((c != 3 || !MimeTypes.m20248a(h.f13187h)) ? null : this.f16412m, h, false));
            }
        }
        this.f16393H = new TrackGroupArray(trackGroupArr);
        if (this.f16394I == null) {
            z = true;
        }
        Assertions.m20400b(z);
        this.f16394I = TrackGroupArray.f15754a;
    }

    /* renamed from: o */
    private HlsMediaChunk m21716o() {
        ArrayList<HlsMediaChunk> arrayList = this.f16417r;
        return arrayList.get(arrayList.size() - 1);
    }

    /* renamed from: p */
    private boolean m21715p() {
        return this.f16401P != C2061C.f13111b;
    }

    /* renamed from: d */
    private boolean m21725d(long j) {
        int length = this.f16422w.length;
        int i = 0;
        while (true) {
            boolean z = true;
            if (i >= length) {
                return true;
            }
            SampleQueue wVar = this.f16422w[i];
            wVar.m21358k();
            if (wVar.m21371b(j, true, false) == -1) {
                z = false;
            }
            if (z || (!this.f16399N[i] && this.f16397L)) {
                i++;
            }
        }
        return false;
    }

    /* renamed from: a */
    private static Format m21745a(Format format, Format format2, boolean z) {
        if (format == null) {
            return format2;
        }
        int i = z ? format.f13183d : -1;
        String a = C2493ab.m20368a(format.f13184e, MimeTypes.m20240h(format2.f13187h));
        String g = MimeTypes.m20241g(a);
        return format2.m23781a(format.f13182c, g == null ? format2.f13187h : g, a, i, format.f13192m, format.f13193n, format.f13205z, format.f13179A);
    }

    /* renamed from: a */
    private static boolean m21743a(Chunk cVar) {
        return cVar instanceof HlsMediaChunk;
    }

    /* renamed from: a */
    private static boolean m21746a(Format format, Format format2) {
        String str = format.f13187h;
        String str2 = format2.f13187h;
        int h = MimeTypes.m20240h(str);
        if (h != 3) {
            return h == MimeTypes.m20240h(str2);
        }
        if (!C2493ab.m20370a((Object) str, (Object) str2)) {
            return false;
        }
        return (!MimeTypes.f18411W.equals(str) && !MimeTypes.f18412X.equals(str)) || format.f13180B == format2.f13180B;
    }

    /* renamed from: b */
    private static DummyTrackOutput m21731b(int i, int i2) {
        Log.w(f16381d, "Unmapped track with id " + i + " of type " + i2);
        return new DummyTrackOutput();
    }
}
