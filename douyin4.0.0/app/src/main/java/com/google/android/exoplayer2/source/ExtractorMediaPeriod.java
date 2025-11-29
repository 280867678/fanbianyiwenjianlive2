package com.google.android.exoplayer2.source;

import android.net.Uri;
import android.os.Handler;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.extractor.DefaultExtractorInput;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.SampleQueue;
import com.google.android.exoplayer2.trackselection.TrackSelection;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2855ab;
import com.google.android.exoplayer2.util.ConditionVariable;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;

/* renamed from: com.google.android.exoplayer2.source.n */
/* loaded from: classes.dex */
final class ExtractorMediaPeriod implements ExtractorOutput, MediaPeriod, SampleQueue.AbstractC2760b, Loader.AbstractC2836a<C2718a>, Loader.AbstractC2839d {

    /* renamed from: a */
    private static final long f18602a = 10000;

    /* renamed from: A */
    private TrackGroupArray f18603A;

    /* renamed from: C */
    private boolean[] f18605C;

    /* renamed from: D */
    private boolean[] f18606D;

    /* renamed from: E */
    private boolean[] f18607E;

    /* renamed from: F */
    private boolean f18608F;

    /* renamed from: H */
    private long f18610H;

    /* renamed from: J */
    private boolean f18612J;

    /* renamed from: K */
    private int f18613K;

    /* renamed from: L */
    private boolean f18614L;

    /* renamed from: M */
    private boolean f18615M;

    /* renamed from: b */
    private final Uri f18616b;

    /* renamed from: c */
    private final DataSource f18617c;

    /* renamed from: d */
    private final int f18618d;

    /* renamed from: e */
    private final MediaSourceEventListener.C2745a f18619e;

    /* renamed from: f */
    private final AbstractC2720c f18620f;

    /* renamed from: g */
    private final Allocator f18621g;
    @Nullable

    /* renamed from: h */
    private final String f18622h;

    /* renamed from: i */
    private final long f18623i;

    /* renamed from: k */
    private final C2719b f18625k;
    @Nullable

    /* renamed from: p */
    private MediaPeriod.AbstractC2728a f18630p;

    /* renamed from: q */
    private SeekMap f18631q;

    /* renamed from: t */
    private boolean f18634t;

    /* renamed from: u */
    private boolean f18635u;

    /* renamed from: v */
    private int f18636v;

    /* renamed from: w */
    private boolean f18637w;

    /* renamed from: x */
    private boolean f18638x;

    /* renamed from: y */
    private boolean f18639y;

    /* renamed from: z */
    private int f18640z;

    /* renamed from: j */
    private final Loader f18624j = new Loader("Loader:ExtractorMediaPeriod");

    /* renamed from: l */
    private final ConditionVariable f18626l = new ConditionVariable();

    /* renamed from: m */
    private final Runnable f18627m = new Runnable() { // from class: com.google.android.exoplayer2.source.n.1
        @Override // java.lang.Runnable
        public void run() {
            ExtractorMediaPeriod.this.m24177j();
        }
    };

    /* renamed from: n */
    private final Runnable f18628n = new Runnable() { // from class: com.google.android.exoplayer2.source.n.2
        @Override // java.lang.Runnable
        public void run() {
            if (!ExtractorMediaPeriod.this.f18615M) {
                ExtractorMediaPeriod.this.f18630p.mo23927a((MediaPeriod.AbstractC2728a) ExtractorMediaPeriod.this);
            }
        }
    };

    /* renamed from: o */
    private final Handler f18629o = new Handler();

    /* renamed from: s */
    private int[] f18633s = new int[0];

    /* renamed from: r */
    private SampleQueue[] f18632r = new SampleQueue[0];

    /* renamed from: I */
    private long f18611I = C2423C.f15137b;

    /* renamed from: G */
    private long f18609G = -1;

    /* renamed from: B */
    private long f18604B = C2423C.f15137b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ExtractorMediaPeriod.java */
    /* renamed from: com.google.android.exoplayer2.source.n$c */
    /* loaded from: classes.dex */
    public interface AbstractC2720c {
        /* renamed from: a */
        void mo24164a(long j, boolean z);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: a */
    public void mo23931a(long j) {
    }

    public ExtractorMediaPeriod(Uri uri, DataSource hVar, Extractor[] eVarArr, int i, MediaSourceEventListener.C2745a aVar, AbstractC2720c cVar, Allocator bVar, @Nullable String str, int i2) {
        this.f18616b = uri;
        this.f18617c = hVar;
        this.f18618d = i;
        this.f18619e = aVar;
        this.f18620f = cVar;
        this.f18621g = bVar;
        this.f18622h = str;
        this.f18623i = i2;
        this.f18625k = new C2719b(eVarArr, this);
        this.f18636v = i == -1 ? 3 : i;
        aVar.m24036a();
    }

    /* renamed from: f */
    public void m24182f() {
        if (this.f18635u) {
            for (SampleQueue wVar : this.f18632r) {
                wVar.m23941m();
            }
        }
        this.f18624j.m23231a(this);
        this.f18629o.removeCallbacksAndMessages(null);
        this.f18630p = null;
        this.f18615M = true;
        this.f18619e.m24019b();
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC2839d
    /* renamed from: g */
    public void mo23214g() {
        for (SampleQueue wVar : this.f18632r) {
            wVar.m23975a();
        }
        this.f18625k.m24167a();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public void mo24010a(MediaPeriod.AbstractC2728a aVar, long j) {
        this.f18630p = aVar;
        this.f18626l.m22871a();
        m24176k();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: i_ */
    public void mo24003i_() throws IOException {
        m24179h();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: b */
    public TrackGroupArray mo24007b() {
        return this.f18603A;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public long mo24008a(TrackSelection[] fVarArr, boolean[] zArr, SampleStream[] xVarArr, boolean[] zArr2, long j) {
        Assertions.m22985b(this.f18635u);
        int i = this.f18640z;
        int i2 = 0;
        for (int i3 = 0; i3 < fVarArr.length; i3++) {
            if (xVarArr[i3] != null && (fVarArr[i3] == null || !zArr[i3])) {
                int i4 = ((C2721d) xVarArr[i3]).f18659b;
                Assertions.m22985b(this.f18605C[i4]);
                this.f18640z--;
                this.f18605C[i4] = false;
                xVarArr[i3] = null;
            }
        }
        boolean z = !this.f18637w ? j != 0 : i == 0;
        for (int i5 = 0; i5 < fVarArr.length; i5++) {
            if (xVarArr[i5] == null && fVarArr[i5] != null) {
                TrackSelection fVar = fVarArr[i5];
                Assertions.m22985b(fVar.mo23486g() == 1);
                Assertions.m22985b(fVar.mo23492b(0) == 0);
                int a = this.f18603A.m24794a(fVar.mo23487f());
                Assertions.m22985b(!this.f18605C[a]);
                this.f18640z++;
                this.f18605C[a] = true;
                xVarArr[i5] = new C2721d(a);
                zArr2[i5] = true;
                if (!z) {
                    SampleQueue wVar = this.f18632r[a];
                    wVar.m23943k();
                    z = wVar.m23956b(j, true, true) == -1 && wVar.m23948f() != 0;
                }
            }
        }
        if (this.f18640z == 0) {
            this.f18612J = false;
            this.f18638x = false;
            if (this.f18624j.m23227b()) {
                SampleQueue[] wVarArr = this.f18632r;
                int length = wVarArr.length;
                while (i2 < length) {
                    wVarArr[i2].m23941m();
                    i2++;
                }
                this.f18624j.m23225c();
            } else {
                SampleQueue[] wVarArr2 = this.f18632r;
                int length2 = wVarArr2.length;
                while (i2 < length2) {
                    wVarArr2[i2].m23975a();
                    i2++;
                }
            }
        } else if (z) {
            j = mo24006b(j);
            while (i2 < xVarArr.length) {
                if (xVarArr[i2] != null) {
                    zArr2[i2] = true;
                }
                i2++;
            }
        }
        this.f18637w = true;
        return j;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public void mo24011a(long j, boolean z) {
        int length = this.f18632r.length;
        for (int i = 0; i < length; i++) {
            this.f18632r[i].m23970a(j, z, this.f18605C[i]);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: c */
    public boolean mo23930c(long j) {
        if (this.f18614L || this.f18612J) {
            return false;
        }
        if (this.f18635u && this.f18640z == 0) {
            return false;
        }
        boolean a = this.f18626l.m22871a();
        if (this.f18624j.m23227b()) {
            return a;
        }
        m24176k();
        return true;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: e */
    public long mo23928e() {
        if (this.f18640z == 0) {
            return Long.MIN_VALUE;
        }
        return mo23929d();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: c */
    public long mo24004c() {
        if (!this.f18639y) {
            this.f18619e.m24014c();
            this.f18639y = true;
        }
        if (!this.f18638x) {
            return C2423C.f15137b;
        }
        if (!this.f18614L && m24175l() <= this.f18613K) {
            return C2423C.f15137b;
        }
        this.f18638x = false;
        return this.f18610H;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: d */
    public long mo23929d() {
        long j;
        if (this.f18614L) {
            return Long.MIN_VALUE;
        }
        if (m24173n()) {
            return this.f18611I;
        }
        if (this.f18608F) {
            j = Long.MAX_VALUE;
            int length = this.f18632r.length;
            for (int i = 0; i < length; i++) {
                if (this.f18606D[i]) {
                    j = Math.min(j, this.f18632r[i].m23945i());
                }
            }
        } else {
            j = m24174m();
        }
        return j == Long.MIN_VALUE ? this.f18610H : j;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: b */
    public long mo24006b(long j) {
        if (!this.f18631q.mo25540a()) {
            j = 0;
        }
        this.f18610H = j;
        this.f18638x = false;
        if (!m24173n() && m24185d(j)) {
            return j;
        }
        this.f18612J = false;
        this.f18611I = j;
        this.f18614L = false;
        if (this.f18624j.m23227b()) {
            this.f18624j.m23225c();
        } else {
            for (SampleQueue wVar : this.f18632r) {
                wVar.m23975a();
            }
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public long mo24012a(long j, SeekParameters aaVar) {
        if (!this.f18631q.mo25540a()) {
            return 0L;
        }
        SeekMap.C2520a b = this.f18631q.mo25529b(j);
        return C2855ab.m22970a(j, aaVar, b.f16128a.f16777b, b.f16129b.f16777b);
    }

    /* renamed from: a */
    boolean m24201a(int i) {
        return !m24178i() && (this.f18614L || this.f18632r[i].m23952d());
    }

    /* renamed from: h */
    void m24179h() throws IOException {
        this.f18624j.mo23022a(this.f18636v);
    }

    /* renamed from: a */
    int m24198a(int i, FormatHolder mVar, DecoderInputBuffer decoderInputBuffer, boolean z) {
        if (m24178i()) {
            return -3;
        }
        int a = this.f18632r[i].m23964a(mVar, decoderInputBuffer, z, this.f18614L, this.f18610H);
        if (a == -4) {
            m24189b(i);
        } else if (a == -3) {
            m24187c(i);
        }
        return a;
    }

    /* renamed from: a */
    int m24199a(int i, long j) {
        int i2 = 0;
        if (m24178i()) {
            return 0;
        }
        SampleQueue wVar = this.f18632r[i];
        if (!this.f18614L || j <= wVar.m23945i()) {
            int b = wVar.m23956b(j, true, true);
            if (b != -1) {
                i2 = b;
            }
        } else {
            i2 = wVar.m23940n();
        }
        if (i2 > 0) {
            m24189b(i);
        } else {
            m24187c(i);
        }
        return i2;
    }

    /* renamed from: b */
    private void m24189b(int i) {
        if (!this.f18607E[i]) {
            Format a = this.f18603A.m24795a(i).m24800a(0);
            this.f18619e.m24034a(MimeTypes.m22825h(a.f15213h), a, 0, (Object) null, this.f18610H);
            this.f18607E[i] = true;
        }
    }

    /* renamed from: c */
    private void m24187c(int i) {
        if (this.f18612J && this.f18606D[i] && !this.f18632r[i].m23952d()) {
            this.f18611I = 0L;
            this.f18612J = false;
            this.f18638x = true;
            this.f18610H = 0L;
            this.f18613K = 0;
            for (SampleQueue wVar : this.f18632r) {
                wVar.m23975a();
            }
            this.f18630p.mo23927a((MediaPeriod.AbstractC2728a) this);
        }
    }

    /* renamed from: i */
    private boolean m24178i() {
        return this.f18638x || m24173n();
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo23223a(C2718a aVar, long j, long j2) {
        if (this.f18604B == C2423C.f15137b) {
            long m = m24174m();
            this.f18604B = m == Long.MIN_VALUE ? 0L : m + 10000;
            this.f18620f.mo24164a(this.f18604B, this.f18631q.mo25540a());
        }
        this.f18619e.m24024a(aVar.f18652j, 1, -1, null, 0, null, aVar.f18651i, this.f18604B, j, j2, aVar.f18654l);
        m24196a(aVar);
        this.f18614L = true;
        this.f18630p.mo23927a((MediaPeriod.AbstractC2728a) this);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo23221a(C2718a aVar, long j, long j2, boolean z) {
        this.f18619e.m24016b(aVar.f18652j, 1, -1, null, 0, null, aVar.f18651i, this.f18604B, j, j2, aVar.f18654l);
        if (!z) {
            m24196a(aVar);
            for (SampleQueue wVar : this.f18632r) {
                wVar.m23975a();
            }
            if (this.f18640z > 0) {
                this.f18630p.mo23927a((MediaPeriod.AbstractC2728a) this);
            }
        }
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public int mo23222a(C2718a aVar, long j, long j2, IOException iOException) {
        boolean z;
        C2718a aVar2;
        boolean a = m24190a(iOException);
        this.f18619e.m24023a(aVar.f18652j, 1, -1, null, 0, null, aVar.f18651i, this.f18604B, j, j2, aVar.f18654l, iOException, a);
        m24196a(aVar);
        if (a) {
            return 3;
        }
        int l = m24175l();
        if (l > this.f18613K) {
            aVar2 = aVar;
            z = true;
        } else {
            aVar2 = aVar;
            z = false;
        }
        if (m24195a(aVar2, l)) {
            return z ? 1 : 0;
        }
        return 2;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
    /* renamed from: a */
    public TrackOutput mo24200a(int i, int i2) {
        int length = this.f18632r.length;
        for (int i3 = 0; i3 < length; i3++) {
            if (this.f18633s[i3] == i) {
                return this.f18632r[i3];
            }
        }
        SampleQueue wVar = new SampleQueue(this.f18621g);
        wVar.m23962a(this);
        int i4 = length + 1;
        this.f18633s = Arrays.copyOf(this.f18633s, i4);
        this.f18633s[length] = i;
        this.f18632r = (SampleQueue[]) Arrays.copyOf(this.f18632r, i4);
        this.f18632r[length] = wVar;
        return wVar;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
    /* renamed from: a */
    public void mo24202a() {
        this.f18634t = true;
        this.f18629o.post(this.f18627m);
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
    /* renamed from: a */
    public void mo24197a(SeekMap mVar) {
        this.f18631q = mVar;
        this.f18629o.post(this.f18627m);
    }

    @Override // com.google.android.exoplayer2.source.SampleQueue.AbstractC2760b
    /* renamed from: a */
    public void mo23936a(Format format) {
        this.f18629o.post(this.f18627m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public void m24177j() {
        if (!(this.f18615M || this.f18635u || this.f18631q == null || !this.f18634t)) {
            for (SampleQueue wVar : this.f18632r) {
                if (wVar.m23946h() == null) {
                    return;
                }
            }
            this.f18626l.m22869b();
            int length = this.f18632r.length;
            TrackGroup[] trackGroupArr = new TrackGroup[length];
            this.f18606D = new boolean[length];
            this.f18605C = new boolean[length];
            this.f18607E = new boolean[length];
            this.f18604B = this.f18631q.mo25531b();
            int i = 0;
            while (true) {
                boolean z = true;
                if (i >= length) {
                    break;
                }
                Format h = this.f18632r[i].m23946h();
                trackGroupArr[i] = new TrackGroup(h);
                String str = h.f15213h;
                if (!MimeTypes.m22831b(str) && !MimeTypes.m22833a(str)) {
                    z = false;
                }
                this.f18606D[i] = z;
                this.f18608F = z | this.f18608F;
                i++;
            }
            this.f18603A = new TrackGroupArray(trackGroupArr);
            if (this.f18618d == -1 && this.f18609G == -1 && this.f18631q.mo25531b() == C2423C.f15137b) {
                this.f18636v = 6;
            }
            this.f18635u = true;
            this.f18620f.mo24164a(this.f18604B, this.f18631q.mo25540a());
            this.f18630p.mo24009a((MediaPeriod) this);
        }
    }

    /* renamed from: a */
    private void m24196a(C2718a aVar) {
        if (this.f18609G == -1) {
            this.f18609G = aVar.f18653k;
        }
    }

    /* renamed from: k */
    private void m24176k() {
        C2718a aVar = new C2718a(this.f18616b, this.f18617c, this.f18625k, this.f18626l);
        if (this.f18635u) {
            Assertions.m22985b(m24173n());
            long j = this.f18604B;
            if (j == C2423C.f15137b || this.f18611I < j) {
                aVar.m24172a(this.f18631q.mo25529b(this.f18611I).f16128a.f16778c, this.f18611I);
                this.f18611I = C2423C.f15137b;
            } else {
                this.f18614L = true;
                this.f18611I = C2423C.f15137b;
                return;
            }
        }
        this.f18613K = m24175l();
        this.f18619e.m24025a(aVar.f18652j, 1, -1, null, 0, null, aVar.f18651i, this.f18604B, this.f18624j.m23232a(aVar, this, this.f18636v));
    }

    /* renamed from: a */
    private boolean m24195a(C2718a aVar, int i) {
        SeekMap mVar;
        if (this.f18609G == -1 && ((mVar = this.f18631q) == null || mVar.mo25531b() == C2423C.f15137b)) {
            if (!this.f18635u || m24178i()) {
                this.f18638x = this.f18635u;
                this.f18610H = 0L;
                this.f18613K = 0;
                for (SampleQueue wVar : this.f18632r) {
                    wVar.m23975a();
                }
                aVar.m24172a(0L, 0L);
                return true;
            }
            this.f18612J = true;
            return false;
        }
        this.f18613K = i;
        return true;
    }

    /* renamed from: d */
    private boolean m24185d(long j) {
        int length = this.f18632r.length;
        int i = 0;
        while (true) {
            boolean z = true;
            if (i >= length) {
                return true;
            }
            SampleQueue wVar = this.f18632r[i];
            wVar.m23943k();
            if (wVar.m23956b(j, true, false) == -1) {
                z = false;
            }
            if (z || (!this.f18606D[i] && this.f18608F)) {
                i++;
            }
        }
        return false;
    }

    /* renamed from: l */
    private int m24175l() {
        int i = 0;
        for (SampleQueue wVar : this.f18632r) {
            i += wVar.m23955c();
        }
        return i;
    }

    /* renamed from: m */
    private long m24174m() {
        long j = Long.MIN_VALUE;
        for (SampleQueue wVar : this.f18632r) {
            j = Math.max(j, wVar.m23945i());
        }
        return j;
    }

    /* renamed from: n */
    private boolean m24173n() {
        return this.f18611I != C2423C.f15137b;
    }

    /* renamed from: a */
    private static boolean m24190a(IOException iOException) {
        return iOException instanceof UnrecognizedInputFormatException;
    }

    /* compiled from: ExtractorMediaPeriod.java */
    /* renamed from: com.google.android.exoplayer2.source.n$d */
    /* loaded from: classes.dex */
    private final class C2721d implements SampleStream {

        /* renamed from: b */
        private final int f18659b;

        public C2721d(int i) {
            this.f18659b = i;
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* renamed from: b */
        public boolean mo23933b() {
            return ExtractorMediaPeriod.this.m24201a(this.f18659b);
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* renamed from: c */
        public void mo23932c() throws IOException {
            ExtractorMediaPeriod.this.m24179h();
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* renamed from: a */
        public int mo23935a(FormatHolder mVar, DecoderInputBuffer decoderInputBuffer, boolean z) {
            return ExtractorMediaPeriod.this.m24198a(this.f18659b, mVar, decoderInputBuffer, z);
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* renamed from: a_ */
        public int mo23934a_(long j) {
            return ExtractorMediaPeriod.this.m24199a(this.f18659b, j);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ExtractorMediaPeriod.java */
    /* renamed from: com.google.android.exoplayer2.source.n$a */
    /* loaded from: classes.dex */
    public final class C2718a implements Loader.AbstractC2838c {

        /* renamed from: b */
        private final Uri f18644b;

        /* renamed from: c */
        private final DataSource f18645c;

        /* renamed from: d */
        private final C2719b f18646d;

        /* renamed from: e */
        private final ConditionVariable f18647e;

        /* renamed from: g */
        private volatile boolean f18649g;

        /* renamed from: i */
        private long f18651i;

        /* renamed from: j */
        private DataSpec f18652j;

        /* renamed from: l */
        private long f18654l;

        /* renamed from: f */
        private final PositionHolder f18648f = new PositionHolder();

        /* renamed from: h */
        private boolean f18650h = true;

        /* renamed from: k */
        private long f18653k = -1;

        public C2718a(Uri uri, DataSource hVar, C2719b bVar, ConditionVariable fVar) {
            this.f18644b = (Uri) Assertions.m22991a(uri);
            this.f18645c = (DataSource) Assertions.m22991a(hVar);
            this.f18646d = (C2719b) Assertions.m22991a(bVar);
            this.f18647e = fVar;
        }

        /* renamed from: a */
        public void m24172a(long j, long j2) {
            this.f18648f.f16127a = j;
            this.f18651i = j2;
            this.f18650h = true;
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC2838c
        /* renamed from: a */
        public void mo23021a() {
            this.f18649g = true;
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC2838c
        /* renamed from: b */
        public void mo23019b() throws IOException, InterruptedException {
            Throwable th;
            int i = 0;
            while (i == 0 && !this.f18649g) {
                DefaultExtractorInput bVar = null;
                try {
                    long j = this.f18648f.f16127a;
                    this.f18652j = new DataSpec(this.f18644b, j, -1L, ExtractorMediaPeriod.this.f18622h);
                    this.f18653k = this.f18645c.mo11334a(this.f18652j);
                    if (this.f18653k != -1) {
                        this.f18653k += j;
                    }
                    bVar = new DefaultExtractorInput(this.f18645c, j, this.f18653k);
                    try {
                        Extractor a = this.f18646d.m24166a(bVar, this.f18645c.mo11330b());
                        if (this.f18650h) {
                            a.mo24293a(j, this.f18651i);
                            this.f18650h = false;
                        }
                        while (i == 0 && !this.f18649g) {
                            this.f18647e.m22868c();
                            i = a.mo24291a(bVar, this.f18648f);
                            if (bVar.mo25713c() > ExtractorMediaPeriod.this.f18623i + j) {
                                j = bVar.mo25713c();
                                this.f18647e.m22869b();
                                ExtractorMediaPeriod.this.f18629o.post(ExtractorMediaPeriod.this.f18628n);
                            }
                        }
                        if (i == 1) {
                            i = 0;
                        } else {
                            this.f18648f.f16127a = bVar.mo25713c();
                            this.f18654l = this.f18648f.f16127a - this.f18652j.f20030e;
                        }
                        C2855ab.m22959a(this.f18645c);
                    } catch (Throwable th2) {
                        th = th2;
                        if (!(i == 1 || bVar == null)) {
                            this.f18648f.f16127a = bVar.mo25713c();
                            this.f18654l = this.f18648f.f16127a - this.f18652j.f20030e;
                        }
                        C2855ab.m22959a(this.f18645c);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ExtractorMediaPeriod.java */
    /* renamed from: com.google.android.exoplayer2.source.n$b */
    /* loaded from: classes.dex */
    public static final class C2719b {

        /* renamed from: a */
        private final Extractor[] f18655a;

        /* renamed from: b */
        private final ExtractorOutput f18656b;

        /* renamed from: c */
        private Extractor f18657c;

        public C2719b(Extractor[] eVarArr, ExtractorOutput gVar) {
            this.f18655a = eVarArr;
            this.f18656b = gVar;
        }

        /* renamed from: a */
        public Extractor m24166a(ExtractorInput fVar, Uri uri) throws IOException, InterruptedException {
            Extractor eVar = this.f18657c;
            if (eVar != null) {
                return eVar;
            }
            Extractor[] eVarArr = this.f18655a;
            int length = eVarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                Extractor eVar2 = eVarArr[i];
                try {
                } catch (EOFException unused) {
                } catch (Throwable th) {
                    fVar.mo25724a();
                    throw th;
                }
                if (eVar2.mo24292a(fVar)) {
                    this.f18657c = eVar2;
                    fVar.mo25724a();
                    break;
                }
                continue;
                fVar.mo25724a();
                i++;
            }
            Extractor eVar3 = this.f18657c;
            if (eVar3 != null) {
                eVar3.mo24290a(this.f18656b);
                return this.f18657c;
            }
            throw new UnrecognizedInputFormatException("None of the available extractors (" + C2855ab.m22938a(this.f18655a) + ") could read the stream.", uri);
        }

        /* renamed from: a */
        public void m24167a() {
            Extractor eVar = this.f18657c;
            if (eVar != null) {
                eVar.mo24289c();
                this.f18657c = null;
            }
        }
    }
}
