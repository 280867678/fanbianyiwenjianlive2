package p067e.p170j.p171a.p172a.p196r0;

import android.net.Uri;
import android.os.Handler;
import android.support.annotation.Nullable;
import android.support.p004v7.widget.RecyclerView;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.UnrecognizedInputFormatException;
import com.google.android.exoplayer2.upstream.Loader;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import p067e.p170j.p171a.p172a.FormatHolder;
import p067e.p170j.p171a.p172a.SeekParameters;
import p067e.p170j.p171a.p172a.p175j0.DecoderInputBuffer;
import p067e.p170j.p171a.p172a.p179m0.DefaultExtractorInput;
import p067e.p170j.p171a.p172a.p179m0.Extractor;
import p067e.p170j.p171a.p172a.p179m0.ExtractorInput;
import p067e.p170j.p171a.p172a.p179m0.ExtractorOutput;
import p067e.p170j.p171a.p172a.p179m0.PositionHolder;
import p067e.p170j.p171a.p172a.p179m0.SeekMap;
import p067e.p170j.p171a.p172a.p179m0.TrackOutput;
import p067e.p170j.p171a.p172a.p196r0.MediaPeriod;
import p067e.p170j.p171a.p172a.p196r0.MediaSourceEventListener;
import p067e.p170j.p171a.p172a.p196r0.SampleQueue;
import p067e.p170j.p171a.p172a.p214t0.AbstractC4604f;
import p067e.p170j.p171a.p172a.p217v0.AbstractC4625j;
import p067e.p170j.p171a.p172a.p217v0.Allocator;
import p067e.p170j.p171a.p172a.p217v0.DataSpec;
import p067e.p170j.p171a.p172a.p217v0.LoadErrorHandlingPolicy;
import p067e.p170j.p171a.p172a.p217v0.StatsDataSource;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.ConditionVariable;
import p067e.p170j.p171a.p172a.p219w0.MimeTypes;

/* renamed from: e.j.a.a.r0.u */
/* loaded from: classes.dex */
public final class ExtractorMediaPeriod implements MediaPeriod, ExtractorOutput, Loader.AbstractC1510b<C4564a>, Loader.AbstractC1514f, SampleQueue.AbstractC4491b {

    /* renamed from: A */
    public boolean f15626A;

    /* renamed from: B */
    public int f15627B;

    /* renamed from: E */
    public long f15630E;

    /* renamed from: G */
    public boolean f15632G;

    /* renamed from: H */
    public int f15633H;

    /* renamed from: I */
    public boolean f15634I;

    /* renamed from: J */
    public boolean f15635J;

    /* renamed from: b */
    public final Uri f15636b;

    /* renamed from: c */
    public final AbstractC4625j f15637c;

    /* renamed from: d */
    public final LoadErrorHandlingPolicy f15638d;

    /* renamed from: e */
    public final MediaSourceEventListener.C4483a f15639e;

    /* renamed from: f */
    public final AbstractC4566c f15640f;

    /* renamed from: g */
    public final Allocator f15641g;
    @Nullable

    /* renamed from: h */
    public final String f15642h;

    /* renamed from: i */
    public final long f15643i;

    /* renamed from: k */
    public final C4565b f15645k;
    @Nullable

    /* renamed from: p */
    public MediaPeriod.AbstractC4573a f15650p;
    @Nullable

    /* renamed from: q */
    public SeekMap f15651q;

    /* renamed from: t */
    public boolean f15654t;

    /* renamed from: u */
    public boolean f15655u;
    @Nullable

    /* renamed from: v */
    public C4567d f15656v;

    /* renamed from: w */
    public boolean f15657w;

    /* renamed from: y */
    public boolean f15659y;

    /* renamed from: z */
    public boolean f15660z;

    /* renamed from: j */
    public final Loader f15644j = new Loader("Loader:ExtractorMediaPeriod");

    /* renamed from: l */
    public final ConditionVariable f15646l = new ConditionVariable();

    /* renamed from: m */
    public final Runnable f15647m = new Runnable() { // from class: e.j.a.a.r0.l
        @Override // java.lang.Runnable
        public final void run() {
            ExtractorMediaPeriod.this.m7072m();
        }
    };

    /* renamed from: n */
    public final Runnable f15648n = new Runnable() { // from class: e.j.a.a.r0.b
        @Override // java.lang.Runnable
        public final void run() {
            ExtractorMediaPeriod.this.m7073l();
        }
    };

    /* renamed from: o */
    public final Handler f15649o = new Handler();

    /* renamed from: s */
    public int[] f15653s = new int[0];

    /* renamed from: r */
    public SampleQueue[] f15652r = new SampleQueue[0];

    /* renamed from: F */
    public long f15631F = -9223372036854775807L;

    /* renamed from: D */
    public long f15629D = -1;

    /* renamed from: C */
    public long f15628C = -9223372036854775807L;

    /* renamed from: x */
    public int f15658x = 1;

    /* compiled from: ExtractorMediaPeriod.java */
    /* renamed from: e.j.a.a.r0.u$a */
    /* loaded from: classes.dex */
    public final class C4564a implements Loader.AbstractC1513e {

        /* renamed from: a */
        public final Uri f15661a;

        /* renamed from: b */
        public final StatsDataSource f15662b;

        /* renamed from: c */
        public final C4565b f15663c;

        /* renamed from: d */
        public final ExtractorOutput f15664d;

        /* renamed from: e */
        public final ConditionVariable f15665e;

        /* renamed from: g */
        public volatile boolean f15667g;

        /* renamed from: i */
        public long f15669i;

        /* renamed from: j */
        public DataSpec f15670j;

        /* renamed from: f */
        public final PositionHolder f15666f = new PositionHolder();

        /* renamed from: h */
        public boolean f15668h = true;

        /* renamed from: k */
        public long f15671k = -1;

        public C4564a(Uri uri, AbstractC4625j jVar, C4565b bVar, ExtractorOutput iVar, ConditionVariable jVar2) {
            this.f15661a = uri;
            this.f15662b = new StatsDataSource(jVar);
            this.f15663c = bVar;
            this.f15664d = iVar;
            this.f15665e = jVar2;
            this.f15670j = new DataSpec(uri, this.f15666f.f13873a, -1L, ExtractorMediaPeriod.this.f15642h);
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC1513e
        /* renamed from: b */
        public void mo6410b() {
            this.f15667g = true;
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC1513e
        /* renamed from: a */
        public void mo6411a() throws IOException, InterruptedException {
            Throwable th;
            long j;
            Uri uri;
            DefaultExtractorInput dVar;
            int i = 0;
            while (i == 0 && !this.f15667g) {
                DefaultExtractorInput dVar2 = null;
                try {
                    j = this.f15666f.f13873a;
                    this.f15670j = new DataSpec(this.f15661a, j, -1L, ExtractorMediaPeriod.this.f15642h);
                    this.f15671k = this.f15662b.mo6398a(this.f15670j);
                    if (this.f15671k != -1) {
                        this.f15671k += j;
                    }
                    Uri b = this.f15662b.mo6397b();
                    Assertions.m6345a(b);
                    uri = b;
                    dVar = new DefaultExtractorInput(this.f15662b, j, this.f15671k);
                } catch (Throwable th2) {
                    th = th2;
                }
                try {
                    Extractor a = this.f15663c.m7060a(dVar, this.f15664d, uri);
                    if (this.f15668h) {
                        a.mo7236a(j, this.f15669i);
                        this.f15668h = false;
                    }
                    while (i == 0 && !this.f15667g) {
                        this.f15665e.m6216a();
                        i = a.mo7234a(dVar, this.f15666f);
                        if (dVar.getPosition() > ExtractorMediaPeriod.this.f15643i + j) {
                            j = dVar.getPosition();
                            this.f15665e.m6215b();
                            ExtractorMediaPeriod.this.f15649o.post(ExtractorMediaPeriod.this.f15648n);
                        }
                    }
                    if (i == 1) {
                        i = 0;
                    } else {
                        this.f15666f.f13873a = dVar.getPosition();
                    }
                    C4643i0.m6268a((AbstractC4625j) this.f15662b);
                } catch (Throwable th3) {
                    th = th3;
                    dVar2 = dVar;
                    if (!(i == 1 || dVar2 == null)) {
                        this.f15666f.f13873a = dVar2.getPosition();
                    }
                    C4643i0.m6268a((AbstractC4625j) this.f15662b);
                    throw th;
                }
            }
        }

        /* renamed from: a */
        public final void m7067a(long j, long j2) {
            this.f15666f.f13873a = j;
            this.f15669i = j2;
            this.f15668h = true;
        }
    }

    /* compiled from: ExtractorMediaPeriod.java */
    /* renamed from: e.j.a.a.r0.u$c */
    /* loaded from: classes.dex */
    public interface AbstractC4566c {
        /* renamed from: a */
        void mo7055a(long j, boolean z);
    }

    /* compiled from: ExtractorMediaPeriod.java */
    /* renamed from: e.j.a.a.r0.u$d */
    /* loaded from: classes.dex */
    public static final class C4567d {

        /* renamed from: a */
        public final SeekMap f15675a;

        /* renamed from: b */
        public final TrackGroupArray f15676b;

        /* renamed from: c */
        public final boolean[] f15677c;

        /* renamed from: d */
        public final boolean[] f15678d;

        /* renamed from: e */
        public final boolean[] f15679e;

        public C4567d(SeekMap oVar, TrackGroupArray trackGroupArray, boolean[] zArr) {
            this.f15675a = oVar;
            this.f15676b = trackGroupArray;
            this.f15677c = zArr;
            int i = trackGroupArray.f3518b;
            this.f15678d = new boolean[i];
            this.f15679e = new boolean[i];
        }
    }

    /* compiled from: ExtractorMediaPeriod.java */
    /* renamed from: e.j.a.a.r0.u$e */
    /* loaded from: classes.dex */
    public final class C4568e implements SampleStream {

        /* renamed from: b */
        public final int f15680b;

        public C4568e(int i) {
            this.f15680b = i;
        }

        @Override // p067e.p170j.p171a.p172a.p196r0.SampleStream
        /* renamed from: d */
        public int mo7056d(long j) {
            return ExtractorMediaPeriod.this.m7097a(this.f15680b, j);
        }

        @Override // p067e.p170j.p171a.p172a.p196r0.SampleStream
        public boolean isReady() {
            return ExtractorMediaPeriod.this.m7099a(this.f15680b);
        }

        @Override // p067e.p170j.p171a.p172a.p196r0.SampleStream
        /* renamed from: a */
        public void mo7059a() throws IOException {
            ExtractorMediaPeriod.this.m7071n();
        }

        @Override // p067e.p170j.p171a.p172a.p196r0.SampleStream
        /* renamed from: a */
        public int mo7058a(FormatHolder oVar, DecoderInputBuffer eVar, boolean z) {
            return ExtractorMediaPeriod.this.m7096a(this.f15680b, oVar, eVar, z);
        }
    }

    public ExtractorMediaPeriod(Uri uri, AbstractC4625j jVar, Extractor[] gVarArr, LoadErrorHandlingPolicy vVar, MediaSourceEventListener.C4483a aVar, AbstractC4566c cVar, Allocator dVar, @Nullable String str, int i) {
        this.f15636b = uri;
        this.f15637c = jVar;
        this.f15638d = vVar;
        this.f15639e = aVar;
        this.f15640f = cVar;
        this.f15641g = dVar;
        this.f15642h = str;
        this.f15643i = i;
        this.f15645k = new C4565b(gVarArr);
        aVar.m7676a();
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaPeriod, p067e.p170j.p171a.p172a.p196r0.SequenceableLoader
    /* renamed from: c */
    public void mo7020c(long j) {
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaPeriod
    /* renamed from: e */
    public TrackGroupArray mo7018e() {
        return m7075j().f15676b;
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaPeriod, p067e.p170j.p171a.p172a.p196r0.SequenceableLoader
    /* renamed from: f */
    public long mo7017f() {
        long j;
        boolean[] zArr = m7075j().f15677c;
        if (this.f15634I) {
            return Long.MIN_VALUE;
        }
        if (m7074k()) {
            return this.f15631F;
        }
        if (this.f15657w) {
            j = RecyclerView.FOREVER_NS;
            int length = this.f15652r.length;
            for (int i = 0; i < length; i++) {
                if (zArr[i]) {
                    j = Math.min(j, this.f15652r[i].m7593f());
                }
            }
        } else {
            j = m7076i();
        }
        return j == Long.MIN_VALUE ? this.f15630E : j;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC1514f
    /* renamed from: g */
    public void mo7078g() {
        for (SampleQueue c0Var : this.f15652r) {
            c0Var.m7587l();
        }
        this.f15645k.m7061a();
    }

    /* renamed from: h */
    public final int m7077h() {
        int i = 0;
        for (SampleQueue c0Var : this.f15652r) {
            i += c0Var.m7590i();
        }
        return i;
    }

    /* renamed from: i */
    public final long m7076i() {
        long j = Long.MIN_VALUE;
        for (SampleQueue c0Var : this.f15652r) {
            j = Math.max(j, c0Var.m7593f());
        }
        return j;
    }

    /* renamed from: j */
    public final C4567d m7075j() {
        C4567d dVar = this.f15656v;
        Assertions.m6345a(dVar);
        return dVar;
    }

    /* renamed from: k */
    public final boolean m7074k() {
        return this.f15631F != -9223372036854775807L;
    }

    /* renamed from: l */
    public /* synthetic */ void m7073l() {
        if (!this.f15635J) {
            MediaPeriod.AbstractC4573a aVar = this.f15650p;
            Assertions.m6345a(aVar);
            aVar.mo7111a((MediaPeriod.AbstractC4573a) this);
        }
    }

    /* renamed from: m */
    public final void m7072m() {
        SeekMap oVar = this.f15651q;
        if (!(this.f15635J || this.f15655u || !this.f15654t || oVar == null)) {
            for (SampleQueue c0Var : this.f15652r) {
                if (c0Var.m7591h() == null) {
                    return;
                }
            }
            this.f15646l.m6215b();
            int length = this.f15652r.length;
            TrackGroup[] trackGroupArr = new TrackGroup[length];
            boolean[] zArr = new boolean[length];
            this.f15628C = oVar.mo7800c();
            int i = 0;
            while (true) {
                boolean z = true;
                if (i >= length) {
                    break;
                }
                Format h = this.f15652r[i].m7591h();
                trackGroupArr[i] = new TrackGroup(h);
                String str = h.f3250h;
                if (!MimeTypes.m6162l(str) && !MimeTypes.m6164j(str)) {
                    z = false;
                }
                zArr[i] = z;
                this.f15657w = z | this.f15657w;
                i++;
            }
            this.f15658x = (this.f15629D == -1 && oVar.mo7800c() == -9223372036854775807L) ? 7 : 1;
            this.f15656v = new C4567d(oVar, new TrackGroupArray(trackGroupArr), zArr);
            this.f15655u = true;
            this.f15640f.mo7055a(this.f15628C, oVar.mo7802b());
            MediaPeriod.AbstractC4573a aVar = this.f15650p;
            Assertions.m6345a(aVar);
            aVar.mo7016a((MediaPeriod) this);
        }
    }

    /* renamed from: n */
    public void m7071n() throws IOException {
        this.f15644j.m18897a(this.f15638d.mo6415a(this.f15658x));
    }

    /* renamed from: o */
    public void m7070o() {
        if (this.f15655u) {
            for (SampleQueue c0Var : this.f15652r) {
                c0Var.m7604b();
            }
        }
        this.f15644j.m18895a(this);
        this.f15649o.removeCallbacksAndMessages(null);
        this.f15650p = null;
        this.f15635J = true;
        this.f15639e.m7654b();
    }

    /* renamed from: p */
    public final void m7069p() {
        C4564a aVar = new C4564a(this.f15636b, this.f15637c, this.f15645k, this, this.f15646l);
        if (this.f15655u) {
            SeekMap oVar = m7075j().f15675a;
            Assertions.m6341b(m7074k());
            long j = this.f15628C;
            if (j == -9223372036854775807L || this.f15631F < j) {
                aVar.m7067a(oVar.mo7801b(this.f15631F).f13874a.f13880b, this.f15631F);
                this.f15631F = -9223372036854775807L;
            } else {
                this.f15634I = true;
                this.f15631F = -9223372036854775807L;
                return;
            }
        }
        this.f15633H = m7077h();
        this.f15639e.m7660a(aVar.f15670j, 1, -1, (Format) null, 0, (Object) null, aVar.f15669i, this.f15628C, this.f15644j.m18896a(aVar, this, this.f15638d.mo6415a(this.f15658x)));
    }

    /* renamed from: q */
    public final boolean m7068q() {
        return this.f15660z || m7074k();
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaPeriod, p067e.p170j.p171a.p172a.p196r0.SequenceableLoader
    /* renamed from: b */
    public boolean mo7022b(long j) {
        if (this.f15634I || this.f15632G) {
            return false;
        }
        if (this.f15655u && this.f15627B == 0) {
            return false;
        }
        boolean c = this.f15646l.m6214c();
        if (this.f15644j.m18888c()) {
            return c;
        }
        m7069p();
        return true;
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaPeriod
    /* renamed from: c */
    public void mo7021c() throws IOException {
        m7071n();
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaPeriod
    /* renamed from: d */
    public long mo7019d() {
        if (!this.f15626A) {
            this.f15639e.m7647c();
            this.f15626A = true;
        }
        if (!this.f15660z) {
            return -9223372036854775807L;
        }
        if (!this.f15634I && m7077h() <= this.f15633H) {
            return -9223372036854775807L;
        }
        this.f15660z = false;
        return this.f15630E;
    }

    /* renamed from: c */
    public final void m7081c(int i) {
        boolean[] zArr = m7075j().f15677c;
        if (this.f15632G && zArr[i] && !this.f15652r[i].m7589j()) {
            this.f15631F = 0L;
            this.f15632G = false;
            this.f15660z = true;
            this.f15630E = 0L;
            this.f15633H = 0;
            for (SampleQueue c0Var : this.f15652r) {
                c0Var.m7587l();
            }
            MediaPeriod.AbstractC4573a aVar = this.f15650p;
            Assertions.m6345a(aVar);
            aVar.mo7111a((MediaPeriod.AbstractC4573a) this);
        }
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaPeriod
    /* renamed from: a */
    public void mo7025a(MediaPeriod.AbstractC4573a aVar, long j) {
        this.f15650p = aVar;
        this.f15646l.m6214c();
        m7069p();
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaPeriod, p067e.p170j.p171a.p172a.p196r0.SequenceableLoader
    /* renamed from: b */
    public long mo7023b() {
        if (this.f15627B == 0) {
            return Long.MIN_VALUE;
        }
        return mo7017f();
    }

    /* renamed from: b */
    public final void m7083b(int i) {
        C4567d j = m7075j();
        boolean[] zArr = j.f15679e;
        if (!zArr[i]) {
            Format a = j.f15676b.m19093a(i).m19095a(0);
            this.f15639e.m7674a(MimeTypes.m6168f(a.f3250h), a, 0, (Object) null, this.f15630E);
            zArr[i] = true;
        }
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaPeriod
    /* renamed from: a */
    public long mo7024a(AbstractC4604f[] fVarArr, boolean[] zArr, SampleStream[] d0VarArr, boolean[] zArr2, long j) {
        C4567d j2 = m7075j();
        TrackGroupArray trackGroupArray = j2.f15676b;
        boolean[] zArr3 = j2.f15678d;
        int i = this.f15627B;
        int i2 = 0;
        for (int i3 = 0; i3 < fVarArr.length; i3++) {
            if (d0VarArr[i3] != null && (fVarArr[i3] == null || !zArr[i3])) {
                int i4 = ((C4568e) d0VarArr[i3]).f15680b;
                Assertions.m6341b(zArr3[i4]);
                this.f15627B--;
                zArr3[i4] = false;
                d0VarArr[i3] = null;
            }
        }
        boolean z = !this.f15659y ? j != 0 : i == 0;
        for (int i5 = 0; i5 < fVarArr.length; i5++) {
            if (d0VarArr[i5] == null && fVarArr[i5] != null) {
                AbstractC4604f fVar = fVarArr[i5];
                Assertions.m6341b(fVar.length() == 1);
                Assertions.m6341b(fVar.mo6645b(0) == 0);
                int a = trackGroupArray.m19092a(fVar.mo6654a());
                Assertions.m6341b(!zArr3[a]);
                this.f15627B++;
                zArr3[a] = true;
                d0VarArr[i5] = new C4568e(a);
                zArr2[i5] = true;
                if (!z) {
                    SampleQueue c0Var = this.f15652r[a];
                    c0Var.m7586m();
                    z = c0Var.m7612a(j, true, true) == -1 && c0Var.m7592g() != 0;
                }
            }
        }
        if (this.f15627B == 0) {
            this.f15632G = false;
            this.f15660z = false;
            if (this.f15644j.m18888c()) {
                SampleQueue[] c0VarArr = this.f15652r;
                int length = c0VarArr.length;
                while (i2 < length) {
                    c0VarArr[i2].m7604b();
                    i2++;
                }
                this.f15644j.m18890b();
            } else {
                SampleQueue[] c0VarArr2 = this.f15652r;
                int length2 = c0VarArr2.length;
                while (i2 < length2) {
                    c0VarArr2[i2].m7587l();
                    i2++;
                }
            }
        } else if (z) {
            j = mo7028a(j);
            while (i2 < d0VarArr.length) {
                if (d0VarArr[i2] != null) {
                    zArr2[i2] = true;
                }
                i2++;
            }
        }
        this.f15659y = true;
        return j;
    }

    /* compiled from: ExtractorMediaPeriod.java */
    /* renamed from: e.j.a.a.r0.u$b */
    /* loaded from: classes.dex */
    public static final class C4565b {

        /* renamed from: a */
        public final Extractor[] f15673a;
        @Nullable

        /* renamed from: b */
        public Extractor f15674b;

        public C4565b(Extractor[] gVarArr) {
            this.f15673a = gVarArr;
        }

        /* renamed from: a */
        public Extractor m7060a(ExtractorInput hVar, ExtractorOutput iVar, Uri uri) throws IOException, InterruptedException {
            Extractor gVar = this.f15674b;
            if (gVar != null) {
                return gVar;
            }
            Extractor[] gVarArr = this.f15673a;
            int length = gVarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                Extractor gVar2 = gVarArr[i];
                try {
                } catch (EOFException unused) {
                } catch (Throwable th) {
                    hVar.mo8290c();
                    throw th;
                }
                if (gVar2.mo7235a(hVar)) {
                    this.f15674b = gVar2;
                    hVar.mo8290c();
                    break;
                }
                continue;
                hVar.mo8290c();
                i++;
            }
            Extractor gVar3 = this.f15674b;
            if (gVar3 != null) {
                gVar3.mo7233a(iVar);
                return this.f15674b;
            }
            throw new UnrecognizedInputFormatException("None of the available extractors (" + C4643i0.m6234b(this.f15673a) + ") could read the stream.", uri);
        }

        /* renamed from: a */
        public void m7061a() {
            Extractor gVar = this.f15674b;
            if (gVar != null) {
                gVar.release();
                this.f15674b = null;
            }
        }
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaPeriod
    /* renamed from: a */
    public void mo7026a(long j, boolean z) {
        if (!m7074k()) {
            boolean[] zArr = m7075j().f15678d;
            int length = this.f15652r.length;
            for (int i = 0; i < length; i++) {
                this.f15652r[i].m7601b(j, z, zArr[i]);
            }
        }
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaPeriod
    /* renamed from: a */
    public long mo7028a(long j) {
        C4567d j2 = m7075j();
        SeekMap oVar = j2.f15675a;
        boolean[] zArr = j2.f15677c;
        if (!oVar.mo7802b()) {
            j = 0;
        }
        this.f15660z = false;
        this.f15630E = j;
        if (m7074k()) {
            this.f15631F = j;
            return j;
        } else if (this.f15658x != 7 && m7084a(zArr, j)) {
            return j;
        } else {
            this.f15632G = false;
            this.f15631F = j;
            this.f15634I = false;
            if (this.f15644j.m18888c()) {
                this.f15644j.m18890b();
            } else {
                for (SampleQueue c0Var : this.f15652r) {
                    c0Var.m7587l();
                }
            }
            return j;
        }
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaPeriod
    /* renamed from: a */
    public long mo7027a(long j, SeekParameters e0Var) {
        SeekMap oVar = m7075j().f15675a;
        if (!oVar.mo7802b()) {
            return 0L;
        }
        SeekMap.C4409a b = oVar.mo7801b(j);
        return C4643i0.m6279a(j, e0Var, b.f13874a.f13879a, b.f13875b.f13879a);
    }

    /* renamed from: a */
    public boolean m7099a(int i) {
        return !m7068q() && (this.f15634I || this.f15652r[i].m7589j());
    }

    /* renamed from: a */
    public int m7096a(int i, FormatHolder oVar, DecoderInputBuffer eVar, boolean z) {
        if (m7068q()) {
            return -3;
        }
        m7083b(i);
        int a = this.f15652r[i].m7608a(oVar, eVar, z, this.f15634I, this.f15630E);
        if (a == -3) {
            m7081c(i);
        }
        return a;
    }

    /* renamed from: a */
    public int m7097a(int i, long j) {
        int i2 = 0;
        if (m7068q()) {
            return 0;
        }
        m7083b(i);
        SampleQueue c0Var = this.f15652r[i];
        if (!this.f15634I || j <= c0Var.m7593f()) {
            int a = c0Var.m7612a(j, true, true);
            if (a != -1) {
                i2 = a;
            }
        } else {
            i2 = c0Var.m7616a();
        }
        if (i2 == 0) {
            m7081c(i);
        }
        return i2;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo7094a(C4564a aVar, long j, long j2) {
        if (this.f15628C == -9223372036854775807L) {
            SeekMap oVar = this.f15651q;
            Assertions.m6345a(oVar);
            SeekMap oVar2 = oVar;
            long i = m7076i();
            this.f15628C = i == Long.MIN_VALUE ? 0L : i + 10000;
            this.f15640f.mo7055a(this.f15628C, oVar2.mo7802b());
        }
        this.f15639e.m7649b(aVar.f15670j, aVar.f15662b.m6403d(), aVar.f15662b.m6402e(), 1, -1, null, 0, null, aVar.f15669i, this.f15628C, j, j2, aVar.f15662b.m6404c());
        m7090a(aVar);
        this.f15634I = true;
        MediaPeriod.AbstractC4573a aVar2 = this.f15650p;
        Assertions.m6345a(aVar2);
        aVar2.mo7111a((MediaPeriod.AbstractC4573a) this);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo7092a(C4564a aVar, long j, long j2, boolean z) {
        this.f15639e.m7658a(aVar.f15670j, aVar.f15662b.m6403d(), aVar.f15662b.m6402e(), 1, -1, null, 0, null, aVar.f15669i, this.f15628C, j, j2, aVar.f15662b.m6404c());
        if (!z) {
            m7090a(aVar);
            for (SampleQueue c0Var : this.f15652r) {
                c0Var.m7587l();
            }
            if (this.f15627B > 0) {
                MediaPeriod.AbstractC4573a aVar2 = this.f15650p;
                Assertions.m6345a(aVar2);
                aVar2.mo7111a((MediaPeriod.AbstractC4573a) this);
            }
        }
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Loader.C1511c mo7093a(C4564a aVar, long j, long j2, IOException iOException, int i) {
        Loader.C1511c cVar;
        boolean z;
        C4564a aVar2;
        m7090a(aVar);
        long a = this.f15638d.mo6414a(this.f15658x, this.f15628C, iOException, i);
        if (a == -9223372036854775807L) {
            cVar = Loader.f3772f;
        } else {
            int h = m7077h();
            if (h > this.f15633H) {
                aVar2 = aVar;
                z = true;
            } else {
                aVar2 = aVar;
                z = false;
            }
            cVar = m7089a(aVar2, h) ? Loader.m18891a(z, a) : Loader.f3771e;
        }
        this.f15639e.m7657a(aVar.f15670j, aVar.f15662b.m6403d(), aVar.f15662b.m6402e(), 1, -1, null, 0, null, aVar.f15669i, this.f15628C, j, j2, aVar.f15662b.m6404c(), iOException, !cVar.m18886a());
        return cVar;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.ExtractorOutput
    /* renamed from: a */
    public TrackOutput mo7098a(int i, int i2) {
        int length = this.f15652r.length;
        for (int i3 = 0; i3 < length; i3++) {
            if (this.f15653s[i3] == i) {
                return this.f15652r[i3];
            }
        }
        SampleQueue c0Var = new SampleQueue(this.f15641g);
        c0Var.m7606a(this);
        int i4 = length + 1;
        this.f15653s = Arrays.copyOf(this.f15653s, i4);
        this.f15653s[length] = i;
        SampleQueue[] c0VarArr = (SampleQueue[]) Arrays.copyOf(this.f15652r, i4);
        c0VarArr[length] = c0Var;
        C4643i0.m6247a((Object[]) c0VarArr);
        this.f15652r = c0VarArr;
        return c0Var;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.ExtractorOutput
    /* renamed from: a */
    public void mo7100a() {
        this.f15654t = true;
        this.f15649o.post(this.f15647m);
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.ExtractorOutput
    /* renamed from: a */
    public void mo7091a(SeekMap oVar) {
        this.f15651q = oVar;
        this.f15649o.post(this.f15647m);
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.SampleQueue.AbstractC4491b
    /* renamed from: a */
    public void mo7095a(Format format) {
        this.f15649o.post(this.f15647m);
    }

    /* renamed from: a */
    public final void m7090a(C4564a aVar) {
        if (this.f15629D == -1) {
            this.f15629D = aVar.f15671k;
        }
    }

    /* renamed from: a */
    public final boolean m7089a(C4564a aVar, int i) {
        SeekMap oVar;
        if (this.f15629D == -1 && ((oVar = this.f15651q) == null || oVar.mo7800c() == -9223372036854775807L)) {
            if (!this.f15655u || m7068q()) {
                this.f15660z = this.f15655u;
                this.f15630E = 0L;
                this.f15633H = 0;
                for (SampleQueue c0Var : this.f15652r) {
                    c0Var.m7587l();
                }
                aVar.m7067a(0L, 0L);
                return true;
            }
            this.f15632G = true;
            return false;
        }
        this.f15633H = i;
        return true;
    }

    /* renamed from: a */
    public final boolean m7084a(boolean[] zArr, long j) {
        int length = this.f15652r.length;
        int i = 0;
        while (true) {
            boolean z = true;
            if (i >= length) {
                return true;
            }
            SampleQueue c0Var = this.f15652r[i];
            c0Var.m7586m();
            if (c0Var.m7612a(j, true, false) == -1) {
                z = false;
            }
            if (z || (!zArr[i] && this.f15657w)) {
                i++;
            }
        }
        return false;
    }
}
