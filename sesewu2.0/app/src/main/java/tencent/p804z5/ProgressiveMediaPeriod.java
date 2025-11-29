package tencent.p804z5;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import androidx.recyclerview.widget.RecyclerView;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import tencent.p056b5.DrmSessionEventListener;
import tencent.p056b5.DrmSessionManager;
import tencent.p120d5.Extractor;
import tencent.p120d5.ExtractorInput;
import tencent.p120d5.ExtractorOutput;
import tencent.p120d5.PositionHolder;
import tencent.p120d5.SeekMap;
import tencent.p120d5.TrackOutput;
import tencent.p308j5.Mp3Extractor;
import tencent.p525q5.Metadata;
import tencent.p583s1.outline;
import tencent.p649u5.IcyHeaders;
import tencent.p650u6.ExoTrackSelection;
import tencent.p679v4.C;
import tencent.p679v4.Format;
import tencent.p679v4.FormatHolder;
import tencent.p679v4.ParserException;
import tencent.p679v4.SeekParameters;
import tencent.p681v6.C5817h0;
import tencent.p712w6.AbstractC6127k;
import tencent.p712w6.DataReader;
import tencent.p712w6.DataSpec;
import tencent.p712w6.DefaultAllocator;
import tencent.p712w6.DefaultLoadErrorHandlingPolicy;
import tencent.p712w6.HttpDataSource;
import tencent.p712w6.LoadErrorHandlingPolicy;
import tencent.p712w6.Loader;
import tencent.p712w6.StatsDataSource;
import tencent.p774y6.C6958m0;
import tencent.p774y6.ConditionVariable;
import tencent.p774y6.MimeTypes;
import tencent.p803z4.DecoderInputBuffer;
import tencent.p804z5.IcyDataSource;
import tencent.p804z5.MediaPeriod;
import tencent.p804z5.MediaSourceEventListener;
import tencent.p804z5.SampleQueue;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: tencent.z5.h0 */
/* loaded from: classes.dex */
public final class ProgressiveMediaPeriod implements MediaPeriod, ExtractorOutput, Loader.AbstractC6143b<C7144a>, Loader.AbstractC6147f, SampleQueue.AbstractC7158d {

    /* renamed from: W */
    public static final Map<String, String> f27026W;

    /* renamed from: X */
    public static final Format f27027X;

    /* renamed from: A */
    public boolean f27028A;

    /* renamed from: C */
    public boolean f27030C;

    /* renamed from: D */
    public boolean f27031D;

    /* renamed from: O */
    public int f27032O;

    /* renamed from: Q */
    public long f27034Q;

    /* renamed from: S */
    public boolean f27036S;

    /* renamed from: T */
    public int f27037T;

    /* renamed from: U */
    public boolean f27038U;

    /* renamed from: V */
    public boolean f27039V;

    /* renamed from: a */
    public final Uri f27040a;

    /* renamed from: b */
    public final AbstractC6127k f27041b;

    /* renamed from: c */
    public final DrmSessionManager f27042c;

    /* renamed from: d */
    public final LoadErrorHandlingPolicy f27043d;

    /* renamed from: e */
    public final MediaSourceEventListener.C7138a f27044e;

    /* renamed from: f */
    public final DrmSessionEventListener.C1030a f27045f;

    /* renamed from: g */
    public final AbstractC7145b f27046g;

    /* renamed from: h */
    public final DefaultAllocator f27047h;

    /* renamed from: i */
    public final String f27048i;

    /* renamed from: j */
    public final long f27049j;

    /* renamed from: l */
    public final ProgressiveMediaExtractor f27051l;

    /* renamed from: q */
    public MediaPeriod.AbstractC7131a f27056q;

    /* renamed from: r */
    public IcyHeaders f27057r;

    /* renamed from: u */
    public boolean f27060u;

    /* renamed from: v */
    public boolean f27061v;

    /* renamed from: w */
    public boolean f27062w;

    /* renamed from: x */
    public C7148e f27063x;

    /* renamed from: y */
    public SeekMap f27064y;

    /* renamed from: k */
    public final Loader f27050k = new Loader("ProgressiveMediaPeriod");

    /* renamed from: m */
    public final ConditionVariable f27052m = new ConditionVariable();

    /* renamed from: n */
    public final Runnable f27053n = new Runnable() { // from class: tencent.z5.h
        @Override // java.lang.Runnable
        public final void run() {
            ProgressiveMediaPeriod.this.m322z();
        }
    };

    /* renamed from: o */
    public final Runnable f27054o = new Runnable() { // from class: tencent.z5.j
        @Override // java.lang.Runnable
        public final void run() {
            ProgressiveMediaPeriod h0Var = ProgressiveMediaPeriod.this;
            if (!h0Var.f27039V) {
                MediaPeriod.AbstractC7131a aVar = h0Var.f27056q;
                Objects.requireNonNull(aVar);
                aVar.mo212j(h0Var);
            }
        }
    };

    /* renamed from: p */
    public final Handler f27055p = C6958m0.m617l();

    /* renamed from: t */
    public C7147d[] f27059t = new C7147d[0];

    /* renamed from: s */
    public SampleQueue[] f27058s = new SampleQueue[0];

    /* renamed from: R */
    public long f27035R = -9223372036854775807L;

    /* renamed from: P */
    public long f27033P = -1;

    /* renamed from: z */
    public long f27065z = -9223372036854775807L;

    /* renamed from: B */
    public int f27029B = 1;

    /* compiled from: ProgressiveMediaPeriod.java */
    /* renamed from: tencent.z5.h0$a */
    /* loaded from: classes.dex */
    public final class C7144a implements Loader.AbstractC6146e, IcyDataSource.AbstractC7167a {

        /* renamed from: b */
        public final Uri f27067b;

        /* renamed from: c */
        public final StatsDataSource f27068c;

        /* renamed from: d */
        public final ProgressiveMediaExtractor f27069d;

        /* renamed from: e */
        public final ExtractorOutput f27070e;

        /* renamed from: f */
        public final ConditionVariable f27071f;

        /* renamed from: h */
        public volatile boolean f27073h;

        /* renamed from: j */
        public long f27075j;

        /* renamed from: m */
        public TrackOutput f27078m;

        /* renamed from: n */
        public boolean f27079n;

        /* renamed from: g */
        public final PositionHolder f27072g = new PositionHolder();

        /* renamed from: i */
        public boolean f27074i = true;

        /* renamed from: l */
        public long f27077l = -1;

        /* renamed from: a */
        public final long f27066a = LoadEventInfo.m221a();

        /* renamed from: k */
        public DataSpec f27076k = m319c(0);

        public C7144a(Uri uri, AbstractC6127k kVar, ProgressiveMediaExtractor g0Var, ExtractorOutput iVar, ConditionVariable kVar2) {
            this.f27067b = uri;
            this.f27068c = new StatsDataSource(kVar);
            this.f27069d = g0Var;
            this.f27070e = iVar;
            this.f27071f = kVar2;
        }

        @Override // tencent.p712w6.Loader.AbstractC6146e
        /* renamed from: a */
        public void mo321a() {
            DataReader hVar;
            int i;
            int i2 = 0;
            while (i2 == 0 && !this.f27073h) {
                try {
                    long j = this.f27072g.f7289a;
                    DataSpec c = m319c(j);
                    this.f27076k = c;
                    long a = this.f27068c.mo226a(c);
                    this.f27077l = a;
                    if (a != -1) {
                        this.f27077l = a + j;
                    }
                    ProgressiveMediaPeriod.this.f27057r = IcyHeaders.m3127a(this.f27068c.mo224i());
                    StatsDataSource b0Var = this.f27068c;
                    IcyHeaders bVar = ProgressiveMediaPeriod.this.f27057r;
                    if (bVar == null || (i = bVar.f21049f) == -1) {
                        hVar = b0Var;
                    } else {
                        hVar = new IcyDataSource(b0Var, i, this);
                        TrackOutput C = ProgressiveMediaPeriod.this.m336C(new C7147d(0, true));
                        this.f27078m = C;
                        ((SampleQueue) C).mo297d(ProgressiveMediaPeriod.f27027X);
                    }
                    long j2 = j;
                    ((BundledExtractorsAdapter) this.f27069d).m254b(hVar, this.f27067b, this.f27068c.mo224i(), j, this.f27077l, this.f27070e);
                    if (ProgressiveMediaPeriod.this.f27057r != null) {
                        Extractor gVar = ((BundledExtractorsAdapter) this.f27069d).f27170b;
                        if (gVar instanceof Mp3Extractor) {
                            ((Mp3Extractor) gVar).f11524r = true;
                        }
                    }
                    if (this.f27074i) {
                        ProgressiveMediaExtractor g0Var = this.f27069d;
                        long j3 = this.f27075j;
                        Extractor gVar2 = ((BundledExtractorsAdapter) g0Var).f27170b;
                        Objects.requireNonNull(gVar2);
                        gVar2.mo6425a(j2, j3);
                        this.f27074i = false;
                    }
                    while (true) {
                        long j4 = j2;
                        while (i2 == 0 && !this.f27073h) {
                            try {
                                ConditionVariable kVar = this.f27071f;
                                synchronized (kVar) {
                                    while (!kVar.f26332b) {
                                        kVar.wait();
                                    }
                                }
                                ProgressiveMediaExtractor g0Var2 = this.f27069d;
                                PositionHolder qVar = this.f27072g;
                                BundledExtractorsAdapter oVar = (BundledExtractorsAdapter) g0Var2;
                                Extractor gVar3 = oVar.f27170b;
                                Objects.requireNonNull(gVar3);
                                ExtractorInput hVar2 = oVar.f27171c;
                                Objects.requireNonNull(hVar2);
                                i2 = gVar3.mo6422h(hVar2, qVar);
                                j2 = ((BundledExtractorsAdapter) this.f27069d).m255a();
                                if (j2 > ProgressiveMediaPeriod.this.f27049j + j4) {
                                    break;
                                }
                            } catch (InterruptedException unused) {
                                throw new InterruptedIOException();
                            }
                        }
                        this.f27071f.m666a();
                        ProgressiveMediaPeriod h0Var = ProgressiveMediaPeriod.this;
                        h0Var.f27055p.post(h0Var.f27054o);
                    }
                    if (i2 == 1) {
                        i2 = 0;
                    } else if (((BundledExtractorsAdapter) this.f27069d).m255a() != -1) {
                        this.f27072g.f7289a = ((BundledExtractorsAdapter) this.f27069d).m255a();
                    }
                    StatsDataSource b0Var2 = this.f27068c;
                    if (b0Var2 != null) {
                        try {
                            b0Var2.f23431a.close();
                        } catch (IOException unused2) {
                        }
                    }
                } catch (Throwable th) {
                    if (!(i2 == 1 || ((BundledExtractorsAdapter) this.f27069d).m255a() == -1)) {
                        this.f27072g.f7289a = ((BundledExtractorsAdapter) this.f27069d).m255a();
                    }
                    StatsDataSource b0Var3 = this.f27068c;
                    int i3 = C6958m0.f26345a;
                    if (b0Var3 != null) {
                        try {
                            b0Var3.f23431a.close();
                        } catch (IOException unused3) {
                        }
                    }
                    throw th;
                }
            }
        }

        @Override // tencent.p712w6.Loader.AbstractC6146e
        /* renamed from: b */
        public void mo320b() {
            this.f27073h = true;
        }

        /* renamed from: c */
        public final DataSpec m319c(long j) {
            Collections.emptyMap();
            Uri uri = this.f27067b;
            String str = ProgressiveMediaPeriod.this.f27048i;
            Map<String, String> map = ProgressiveMediaPeriod.f27026W;
            C5817h0.m2416w(uri, "The uri must be set.");
            return new DataSpec(uri, 0L, 1, null, map, j, -1L, str, 6, null);
        }
    }

    /* compiled from: ProgressiveMediaPeriod.java */
    /* renamed from: tencent.z5.h0$b */
    /* loaded from: classes.dex */
    public interface AbstractC7145b {
    }

    /* compiled from: ProgressiveMediaPeriod.java */
    /* renamed from: tencent.z5.h0$c */
    /* loaded from: classes.dex */
    public final class C7146c implements SampleStream {

        /* renamed from: a */
        public final int f27080a;

        public C7146c(int i) {
            this.f27080a = i;
        }

        @Override // tencent.p804z5.SampleStream
        /* renamed from: a */
        public void mo234a() {
            ProgressiveMediaPeriod h0Var = ProgressiveMediaPeriod.this;
            h0Var.f27058s[this.f27080a].m277y();
            h0Var.f27050k.m1849f(((DefaultLoadErrorHandlingPolicy) h0Var.f27043d).m1860a(h0Var.f27029B));
        }

        @Override // tencent.p804z5.SampleStream
        /* renamed from: g */
        public boolean mo233g() {
            ProgressiveMediaPeriod h0Var = ProgressiveMediaPeriod.this;
            return !h0Var.m334E() && h0Var.f27058s[this.f27080a].m279w(h0Var.f27038U);
        }

        @Override // tencent.p804z5.SampleStream
        /* renamed from: i */
        public int mo232i(FormatHolder z0Var, DecoderInputBuffer fVar, int i) {
            ProgressiveMediaPeriod h0Var = ProgressiveMediaPeriod.this;
            int i2 = this.f27080a;
            if (h0Var.m334E()) {
                return -3;
            }
            h0Var.m338A(i2);
            int C = h0Var.f27058s[i2].m306C(z0Var, fVar, i, h0Var.f27038U);
            if (C == -3) {
                h0Var.m337B(i2);
            }
            return C;
        }

        @Override // tencent.p804z5.SampleStream
        /* renamed from: q */
        public int mo231q(long j) {
            ProgressiveMediaPeriod h0Var = ProgressiveMediaPeriod.this;
            int i = this.f27080a;
            if (h0Var.m334E()) {
                return 0;
            }
            h0Var.m338A(i);
            SampleQueue k0Var = h0Var.f27058s[i];
            int s = k0Var.m283s(j, h0Var.f27038U);
            k0Var.m300I(s);
            if (s != 0) {
                return s;
            }
            h0Var.m337B(i);
            return s;
        }
    }

    /* compiled from: ProgressiveMediaPeriod.java */
    /* renamed from: tencent.z5.h0$d */
    /* loaded from: classes.dex */
    public static final class C7147d {

        /* renamed from: a */
        public final int f27081a;

        /* renamed from: b */
        public final boolean f27082b;

        public C7147d(int i, boolean z) {
            this.f27081a = i;
            this.f27082b = z;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C7147d.class != obj.getClass()) {
                return false;
            }
            C7147d dVar = (C7147d) obj;
            return this.f27081a == dVar.f27081a && this.f27082b == dVar.f27082b;
        }

        public int hashCode() {
            return (this.f27081a * 31) + (this.f27082b ? 1 : 0);
        }
    }

    /* compiled from: ProgressiveMediaPeriod.java */
    /* renamed from: tencent.z5.h0$e */
    /* loaded from: classes.dex */
    public static final class C7148e {

        /* renamed from: a */
        public final TrackGroupArray f27083a;

        /* renamed from: b */
        public final boolean[] f27084b;

        /* renamed from: c */
        public final boolean[] f27085c;

        /* renamed from: d */
        public final boolean[] f27086d;

        public C7148e(TrackGroupArray r0Var, boolean[] zArr) {
            this.f27083a = r0Var;
            this.f27084b = zArr;
            int i = r0Var.f27210a;
            this.f27085c = new boolean[i];
            this.f27086d = new boolean[i];
        }
    }

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("Icy-MetaData", "1");
        f27026W = Collections.unmodifiableMap(hashMap);
        Format.C5784b bVar = new Format.C5784b();
        bVar.f22224a = "icy";
        bVar.f22234k = "application/x-icy";
        f27027X = bVar.m2579a();
    }

    public ProgressiveMediaPeriod(Uri uri, AbstractC6127k kVar, ProgressiveMediaExtractor g0Var, DrmSessionManager xVar, DrmSessionEventListener.C1030a aVar, LoadErrorHandlingPolicy wVar, MediaSourceEventListener.C7138a aVar2, AbstractC7145b bVar, DefaultAllocator nVar, String str, int i) {
        this.f27040a = uri;
        this.f27041b = kVar;
        this.f27042c = xVar;
        this.f27045f = aVar;
        this.f27043d = wVar;
        this.f27044e = aVar2;
        this.f27046g = bVar;
        this.f27047h = nVar;
        this.f27048i = str;
        this.f27049j = i;
        this.f27051l = g0Var;
    }

    /* renamed from: A */
    public final void m338A(int i) {
        m326v();
        C7148e eVar = this.f27063x;
        boolean[] zArr = eVar.f27086d;
        if (!zArr[i]) {
            Format y0Var = eVar.f27083a.f27211b[i].f27206b[0];
            this.f27044e.m355b(MimeTypes.m569i(y0Var.f22205l), y0Var, 0, null, this.f27034Q);
            zArr[i] = true;
        }
    }

    /* renamed from: B */
    public final void m337B(int i) {
        m326v();
        boolean[] zArr = this.f27063x.f27084b;
        if (this.f27036S && zArr[i] && !this.f27058s[i].m279w(false)) {
            this.f27035R = 0L;
            this.f27036S = false;
            this.f27031D = true;
            this.f27034Q = 0L;
            this.f27037T = 0;
            for (SampleQueue k0Var : this.f27058s) {
                k0Var.m304E(false);
            }
            MediaPeriod.AbstractC7131a aVar = this.f27056q;
            Objects.requireNonNull(aVar);
            aVar.mo212j(this);
        }
    }

    /* renamed from: C */
    public final TrackOutput m336C(C7147d dVar) {
        int length = this.f27058s.length;
        for (int i = 0; i < length; i++) {
            if (dVar.equals(this.f27059t[i])) {
                return this.f27058s[i];
            }
        }
        DefaultAllocator nVar = this.f27047h;
        Looper looper = this.f27055p.getLooper();
        DrmSessionManager xVar = this.f27042c;
        DrmSessionEventListener.C1030a aVar = this.f27045f;
        Objects.requireNonNull(looper);
        Objects.requireNonNull(xVar);
        Objects.requireNonNull(aVar);
        SampleQueue k0Var = new SampleQueue(nVar, looper, xVar, aVar);
        k0Var.f27134g = this;
        int i2 = length + 1;
        C7147d[] dVarArr = (C7147d[]) Arrays.copyOf(this.f27059t, i2);
        dVarArr[length] = dVar;
        int i3 = C6958m0.f26345a;
        this.f27059t = dVarArr;
        SampleQueue[] k0VarArr = (SampleQueue[]) Arrays.copyOf(this.f27058s, i2);
        k0VarArr[length] = k0Var;
        this.f27058s = k0VarArr;
        return k0Var;
    }

    /* renamed from: D */
    public final void m335D() {
        C7144a aVar = new C7144a(this.f27040a, this.f27041b, this.f27051l, this, this.f27052m);
        if (this.f27061v) {
            C5817h0.m2426r(m323y());
            long j = this.f27065z;
            if (j == -9223372036854775807L || this.f27035R <= j) {
                SeekMap rVar = this.f27064y;
                Objects.requireNonNull(rVar);
                long j2 = rVar.mo6413g(this.f27035R).f7290a.f7296b;
                long j3 = this.f27035R;
                aVar.f27072g.f7289a = j2;
                aVar.f27075j = j3;
                aVar.f27074i = true;
                aVar.f27079n = false;
                for (SampleQueue k0Var : this.f27058s) {
                    k0Var.f27148u = this.f27035R;
                }
                this.f27035R = -9223372036854775807L;
            } else {
                this.f27038U = true;
                this.f27035R = -9223372036854775807L;
                return;
            }
        }
        this.f27037T = m325w();
        this.f27044e.m343n(new LoadEventInfo(aVar.f27066a, aVar.f27076k, this.f27050k.m1847h(aVar, this, ((DefaultLoadErrorHandlingPolicy) this.f27043d).m1860a(this.f27029B))), 1, -1, null, 0, null, aVar.f27075j, this.f27065z);
    }

    /* renamed from: E */
    public final boolean m334E() {
        return this.f27031D || m323y();
    }

    @Override // tencent.p120d5.ExtractorOutput
    /* renamed from: a */
    public void mo333a(final SeekMap rVar) {
        this.f27055p.post(new Runnable() { // from class: tencent.z5.i
            @Override // java.lang.Runnable
            public final void run() {
                ProgressiveMediaPeriod h0Var = ProgressiveMediaPeriod.this;
                SeekMap rVar2 = rVar;
                h0Var.f27064y = h0Var.f27057r == null ? rVar2 : new SeekMap.C1491b(-9223372036854775807L, 0L);
                h0Var.f27065z = rVar2.mo6412i();
                int i = 1;
                boolean z = h0Var.f27033P == -1 && rVar2.mo6412i() == -9223372036854775807L;
                h0Var.f27028A = z;
                if (z) {
                    i = 7;
                }
                h0Var.f27029B = i;
                ((ProgressiveMediaSource) h0Var.f27046g).m318A(h0Var.f27065z, rVar2.mo6414f(), h0Var.f27028A);
                if (!h0Var.f27061v) {
                    h0Var.m322z();
                }
            }
        });
    }

    @Override // tencent.p804z5.MediaPeriod, tencent.p804z5.SequenceableLoader
    /* renamed from: b */
    public boolean mo219b() {
        boolean z;
        if (this.f27050k.m1850e()) {
            ConditionVariable kVar = this.f27052m;
            synchronized (kVar) {
                z = kVar.f26332b;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    @Override // tencent.p804z5.MediaPeriod
    /* renamed from: c */
    public long mo218c(long j, SeekParameters w1Var) {
        m326v();
        if (!this.f27064y.mo6414f()) {
            return 0L;
        }
        SeekMap.C1490a g = this.f27064y.mo6413g(j);
        return w1Var.m2646a(j, g.f7290a.f7295a, g.f7291b.f7295a);
    }

    @Override // tencent.p804z5.MediaPeriod, tencent.p804z5.SequenceableLoader
    /* renamed from: d */
    public long mo217d() {
        if (this.f27032O == 0) {
            return Long.MIN_VALUE;
        }
        return mo216e();
    }

    @Override // tencent.p804z5.MediaPeriod, tencent.p804z5.SequenceableLoader
    /* renamed from: e */
    public long mo216e() {
        long j;
        boolean z;
        m326v();
        boolean[] zArr = this.f27063x.f27084b;
        if (this.f27038U) {
            return Long.MIN_VALUE;
        }
        if (m323y()) {
            return this.f27035R;
        }
        if (this.f27062w) {
            int length = this.f27058s.length;
            j = Long.MAX_VALUE;
            for (int i = 0; i < length; i++) {
                if (zArr[i]) {
                    SampleQueue k0Var = this.f27058s[i];
                    synchronized (k0Var) {
                        z = k0Var.f27151x;
                    }
                    if (!z) {
                        j = Math.min(j, this.f27058s[i].m287o());
                    }
                }
            }
        } else {
            j = Long.MAX_VALUE;
        }
        if (j == RecyclerView.FOREVER_NS) {
            j = m324x();
        }
        return j == Long.MIN_VALUE ? this.f27034Q : j;
    }

    @Override // tencent.p804z5.MediaPeriod, tencent.p804z5.SequenceableLoader
    /* renamed from: f */
    public boolean mo215f(long j) {
        if (this.f27038U || this.f27050k.m1851d() || this.f27036S) {
            return false;
        }
        if (this.f27061v && this.f27032O == 0) {
            return false;
        }
        boolean b = this.f27052m.m665b();
        if (this.f27050k.m1850e()) {
            return b;
        }
        m335D();
        return true;
    }

    @Override // tencent.p120d5.ExtractorOutput
    /* renamed from: g */
    public void mo332g() {
        this.f27060u = true;
        this.f27055p.post(this.f27053n);
    }

    @Override // tencent.p804z5.MediaPeriod, tencent.p804z5.SequenceableLoader
    /* renamed from: h */
    public void mo214h(long j) {
    }

    @Override // tencent.p804z5.SampleQueue.AbstractC7158d
    /* renamed from: i */
    public void mo275i(Format y0Var) {
        this.f27055p.post(this.f27053n);
    }

    @Override // tencent.p712w6.Loader.AbstractC6147f
    /* renamed from: j */
    public void mo331j() {
        for (SampleQueue k0Var : this.f27058s) {
            k0Var.m305D();
        }
        BundledExtractorsAdapter oVar = (BundledExtractorsAdapter) this.f27051l;
        Extractor gVar = oVar.f27170b;
        if (gVar != null) {
            gVar.release();
            oVar.f27170b = null;
        }
        oVar.f27171c = null;
    }

    @Override // tencent.p712w6.Loader.AbstractC6143b
    /* renamed from: k */
    public void mo330k(C7144a aVar, long j, long j2, boolean z) {
        C7144a aVar2 = aVar;
        StatsDataSource b0Var = aVar2.f27068c;
        LoadEventInfo xVar = new LoadEventInfo(aVar2.f27066a, aVar2.f27076k, b0Var.f23433c, b0Var.f23434d, j, j2, b0Var.f23432b);
        Objects.requireNonNull(this.f27043d);
        this.f27044e.m352e(xVar, 1, -1, null, 0, null, aVar2.f27075j, this.f27065z);
        if (!z) {
            if (this.f27033P == -1) {
                this.f27033P = aVar2.f27077l;
            }
            for (SampleQueue k0Var : this.f27058s) {
                k0Var.m304E(false);
            }
            if (this.f27032O > 0) {
                MediaPeriod.AbstractC7131a aVar3 = this.f27056q;
                Objects.requireNonNull(aVar3);
                aVar3.mo212j(this);
            }
        }
    }

    @Override // tencent.p804z5.MediaPeriod
    /* renamed from: l */
    public long mo211l() {
        if (!this.f27031D) {
            return -9223372036854775807L;
        }
        if (!this.f27038U && m325w() <= this.f27037T) {
            return -9223372036854775807L;
        }
        this.f27031D = false;
        return this.f27034Q;
    }

    @Override // tencent.p804z5.MediaPeriod
    /* renamed from: m */
    public void mo210m(MediaPeriod.AbstractC7131a aVar, long j) {
        this.f27056q = aVar;
        this.f27052m.m665b();
        m335D();
    }

    @Override // tencent.p804z5.MediaPeriod
    /* renamed from: n */
    public long mo209n(ExoTrackSelection[] gVarArr, boolean[] zArr, SampleStream[] l0VarArr, boolean[] zArr2, long j) {
        m326v();
        C7148e eVar = this.f27063x;
        TrackGroupArray r0Var = eVar.f27083a;
        boolean[] zArr3 = eVar.f27085c;
        int i = this.f27032O;
        int i2 = 0;
        for (int i3 = 0; i3 < gVarArr.length; i3++) {
            if (l0VarArr[i3] != null && (gVarArr[i3] == null || !zArr[i3])) {
                int i4 = ((C7146c) l0VarArr[i3]).f27080a;
                C5817h0.m2426r(zArr3[i4]);
                this.f27032O--;
                zArr3[i4] = false;
                l0VarArr[i3] = null;
            }
        }
        boolean z = !this.f27030C ? j != 0 : i == 0;
        for (int i5 = 0; i5 < gVarArr.length; i5++) {
            if (l0VarArr[i5] == null && gVarArr[i5] != null) {
                ExoTrackSelection gVar = gVarArr[i5];
                C5817h0.m2426r(gVar.length() == 1);
                C5817h0.m2426r(gVar.mo3086g(0) == 0);
                int a = r0Var.m236a(gVar.mo3084l());
                C5817h0.m2426r(!zArr3[a]);
                this.f27032O++;
                zArr3[a] = true;
                l0VarArr[i5] = new C7146c(a);
                zArr2[i5] = true;
                if (!z) {
                    SampleQueue k0Var = this.f27058s[a];
                    z = !k0Var.m302G(j, true) && k0Var.m285q() != 0;
                }
            }
        }
        if (this.f27032O == 0) {
            this.f27036S = false;
            this.f27031D = false;
            if (this.f27050k.m1850e()) {
                SampleQueue[] k0VarArr = this.f27058s;
                int length = k0VarArr.length;
                while (i2 < length) {
                    k0VarArr[i2].m292j();
                    i2++;
                }
                this.f27050k.m1853b();
            } else {
                for (SampleQueue k0Var2 : this.f27058s) {
                    k0Var2.m304E(false);
                }
            }
        } else if (z) {
            j = mo205u(j);
            while (i2 < l0VarArr.length) {
                if (l0VarArr[i2] != null) {
                    zArr2[i2] = true;
                }
                i2++;
            }
        }
        this.f27030C = true;
        return j;
    }

    @Override // tencent.p804z5.MediaPeriod
    /* renamed from: o */
    public TrackGroupArray mo208o() {
        m326v();
        return this.f27063x.f27083a;
    }

    @Override // tencent.p712w6.Loader.AbstractC6143b
    /* renamed from: p */
    public Loader.C6144c mo329p(C7144a aVar, long j, long j2, IOException iOException, int i) {
        Loader.C6144c cVar;
        SeekMap rVar;
        C7144a aVar2 = aVar;
        if (this.f27033P == -1) {
            this.f27033P = aVar2.f27077l;
        }
        StatsDataSource b0Var = aVar2.f27068c;
        LoadEventInfo xVar = new LoadEventInfo(aVar2.f27066a, aVar2.f27076k, b0Var.f23433c, b0Var.f23434d, j, j2, b0Var.f23432b);
        C.m2787c(aVar2.f27075j);
        C.m2787c(this.f27065z);
        DefaultLoadErrorHandlingPolicy rVar2 = (DefaultLoadErrorHandlingPolicy) this.f27043d;
        long m = ((iOException instanceof ParserException) || (iOException instanceof FileNotFoundException) || (iOException instanceof HttpDataSource.C6136b) || (iOException instanceof Loader.C6149h)) ? -9223372036854775807L : outline.m3615m(i, -1, IjkMediaCodecInfo.RANK_MAX, 5000);
        boolean z = true;
        if (m == -9223372036854775807L) {
            cVar = Loader.f23553f;
        } else {
            int w = m325w();
            boolean z2 = w > this.f27037T;
            if (this.f27033P != -1 || ((rVar = this.f27064y) != null && rVar.mo6412i() != -9223372036854775807L)) {
                this.f27037T = w;
            } else if (!this.f27061v || m334E()) {
                this.f27031D = this.f27061v;
                this.f27034Q = 0L;
                this.f27037T = 0;
                for (SampleQueue k0Var : this.f27058s) {
                    k0Var.m304E(false);
                }
                aVar2.f27072g.f7289a = 0L;
                aVar2.f27075j = 0L;
                aVar2.f27074i = true;
                aVar2.f27079n = false;
            } else {
                this.f27036S = true;
                z = false;
            }
            if (z) {
                cVar = Loader.m1852c(z2, m);
            } else {
                cVar = Loader.f23552e;
            }
        }
        Loader.C6144c cVar2 = cVar;
        boolean z3 = !cVar2.m1846a();
        this.f27044e.m347j(xVar, 1, -1, null, 0, null, aVar2.f27075j, this.f27065z, iOException, z3);
        if (z3) {
            Objects.requireNonNull(this.f27043d);
        }
        return cVar2;
    }

    @Override // tencent.p120d5.ExtractorOutput
    /* renamed from: q */
    public TrackOutput mo328q(int i, int i2) {
        return m336C(new C7147d(i, false));
    }

    @Override // tencent.p712w6.Loader.AbstractC6143b
    /* renamed from: r */
    public void mo327r(C7144a aVar, long j, long j2) {
        SeekMap rVar;
        C7144a aVar2 = aVar;
        if (this.f27065z == -9223372036854775807L && (rVar = this.f27064y) != null) {
            boolean f = rVar.mo6414f();
            long x = m324x();
            long j3 = x == Long.MIN_VALUE ? 0L : x + 10000;
            this.f27065z = j3;
            ((ProgressiveMediaSource) this.f27046g).m318A(j3, f, this.f27028A);
        }
        StatsDataSource b0Var = aVar2.f27068c;
        LoadEventInfo xVar = new LoadEventInfo(aVar2.f27066a, aVar2.f27076k, b0Var.f23433c, b0Var.f23434d, j, j2, b0Var.f23432b);
        Objects.requireNonNull(this.f27043d);
        this.f27044e.m349h(xVar, 1, -1, null, 0, null, aVar2.f27075j, this.f27065z);
        if (this.f27033P == -1) {
            this.f27033P = aVar2.f27077l;
        }
        this.f27038U = true;
        MediaPeriod.AbstractC7131a aVar3 = this.f27056q;
        Objects.requireNonNull(aVar3);
        aVar3.mo212j(this);
    }

    @Override // tencent.p804z5.MediaPeriod
    /* renamed from: s */
    public void mo207s() {
        this.f27050k.m1849f(((DefaultLoadErrorHandlingPolicy) this.f27043d).m1860a(this.f27029B));
        if (this.f27038U && !this.f27061v) {
            throw new ParserException("Loading finished before preparation is complete.");
        }
    }

    @Override // tencent.p804z5.MediaPeriod
    /* renamed from: t */
    public void mo206t(long j, boolean z) {
        m326v();
        if (!m323y()) {
            boolean[] zArr = this.f27063x.f27085c;
            int length = this.f27058s.length;
            for (int i = 0; i < length; i++) {
                this.f27058s[i].m293i(j, z, zArr[i]);
            }
        }
    }

    @Override // tencent.p804z5.MediaPeriod
    /* renamed from: u */
    public long mo205u(long j) {
        boolean z;
        m326v();
        boolean[] zArr = this.f27063x.f27084b;
        if (!this.f27064y.mo6414f()) {
            j = 0;
        }
        this.f27031D = false;
        this.f27034Q = j;
        if (m323y()) {
            this.f27035R = j;
            return j;
        }
        if (this.f27029B != 7) {
            int length = this.f27058s.length;
            for (int i = 0; i < length; i++) {
                if (!this.f27058s[i].m302G(j, false) && (zArr[i] || !this.f27062w)) {
                    z = false;
                    break;
                }
            }
            z = true;
            if (z) {
                return j;
            }
        }
        this.f27036S = false;
        this.f27035R = j;
        this.f27038U = false;
        if (this.f27050k.m1850e()) {
            for (SampleQueue k0Var : this.f27058s) {
                k0Var.m292j();
            }
            this.f27050k.m1853b();
        } else {
            this.f27050k.f23556c = null;
            for (SampleQueue k0Var2 : this.f27058s) {
                k0Var2.m304E(false);
            }
        }
        return j;
    }

    @EnsuresNonNull({"trackState", "seekMap"})
    /* renamed from: v */
    public final void m326v() {
        C5817h0.m2426r(this.f27061v);
        Objects.requireNonNull(this.f27063x);
        Objects.requireNonNull(this.f27064y);
    }

    /* renamed from: w */
    public final int m325w() {
        int i = 0;
        for (SampleQueue k0Var : this.f27058s) {
            i += k0Var.m281u();
        }
        return i;
    }

    /* renamed from: x */
    public final long m324x() {
        long j = Long.MIN_VALUE;
        for (SampleQueue k0Var : this.f27058s) {
            j = Math.max(j, k0Var.m287o());
        }
        return j;
    }

    /* renamed from: y */
    public final boolean m323y() {
        return this.f27035R != -9223372036854775807L;
    }

    /* renamed from: z */
    public final void m322z() {
        Metadata aVar;
        if (!(this.f27039V || this.f27061v || !this.f27060u || this.f27064y == null)) {
            for (SampleQueue k0Var : this.f27058s) {
                if (k0Var.m282t() == null) {
                    return;
                }
            }
            this.f27052m.m666a();
            int length = this.f27058s.length;
            TrackGroup[] q0VarArr = new TrackGroup[length];
            boolean[] zArr = new boolean[length];
            for (int i = 0; i < length; i++) {
                Format t = this.f27058s[i].m282t();
                Objects.requireNonNull(t);
                String str = t.f22205l;
                boolean k = MimeTypes.m567k(str);
                boolean z = k || MimeTypes.m565m(str);
                zArr[i] = z;
                this.f27062w = z | this.f27062w;
                IcyHeaders bVar = this.f27057r;
                if (bVar != null) {
                    if (k || this.f27059t[i].f27082b) {
                        Metadata aVar2 = t.f22203j;
                        if (aVar2 == null) {
                            aVar = new Metadata(bVar);
                        } else {
                            aVar = aVar2.m4720a(bVar);
                        }
                        Format.C5784b a = t.m2584a();
                        a.f22232i = aVar;
                        t = a.m2579a();
                    }
                    if (k && t.f22199f == -1 && t.f22200g == -1 && bVar.f21044a != -1) {
                        Format.C5784b a2 = t.m2584a();
                        a2.f22229f = bVar.f21044a;
                        t = a2.m2579a();
                    }
                }
                q0VarArr[i] = new TrackGroup(t.m2583b(this.f27042c.mo9748c(t)));
            }
            this.f27063x = new C7148e(new TrackGroupArray(q0VarArr), zArr);
            this.f27061v = true;
            MediaPeriod.AbstractC7131a aVar3 = this.f27056q;
            Objects.requireNonNull(aVar3);
            aVar3.mo213i(this);
        }
    }
}
