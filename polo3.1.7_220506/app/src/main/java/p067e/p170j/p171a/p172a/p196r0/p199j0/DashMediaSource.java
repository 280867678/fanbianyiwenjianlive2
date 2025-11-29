package p067e.p170j.p171a.p172a.p196r0.p199j0;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import android.support.annotation.Nullable;
import android.support.p004v7.widget.RecyclerView;
import android.text.TextUtils;
import android.util.SparseArray;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.source.dash.DashManifestStaleException;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.gson.internal.bind.util.ISO8601Utils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p067e.p170j.p171a.p172a.C;
import p067e.p170j.p171a.p172a.ExoPlayer;
import p067e.p170j.p171a.p172a.ExoPlayerLibraryInfo;
import p067e.p170j.p171a.p172a.Timeline;
import p067e.p170j.p171a.p172a.p196r0.BaseMediaSource;
import p067e.p170j.p171a.p172a.p196r0.CompositeSequenceableLoaderFactory;
import p067e.p170j.p171a.p172a.p196r0.DefaultCompositeSequenceableLoaderFactory;
import p067e.p170j.p171a.p172a.p196r0.MediaPeriod;
import p067e.p170j.p171a.p172a.p196r0.MediaSource;
import p067e.p170j.p171a.p172a.p196r0.MediaSourceEventListener;
import p067e.p170j.p171a.p172a.p196r0.p197h0.AdsMediaSource;
import p067e.p170j.p171a.p172a.p196r0.p199j0.DashChunkSource;
import p067e.p170j.p171a.p172a.p196r0.p199j0.PlayerEmsgHandler;
import p067e.p170j.p171a.p172a.p196r0.p199j0.p200k.AdaptationSet;
import p067e.p170j.p171a.p172a.p196r0.p199j0.p200k.DashManifest;
import p067e.p170j.p171a.p172a.p196r0.p199j0.p200k.DashManifestParser;
import p067e.p170j.p171a.p172a.p196r0.p199j0.p200k.Period;
import p067e.p170j.p171a.p172a.p196r0.p199j0.p200k.UtcTimingElement;
import p067e.p170j.p171a.p172a.p217v0.AbstractC4617a0;
import p067e.p170j.p171a.p172a.p217v0.AbstractC4625j;
import p067e.p170j.p171a.p172a.p217v0.Allocator;
import p067e.p170j.p171a.p172a.p217v0.DefaultLoadErrorHandlingPolicy;
import p067e.p170j.p171a.p172a.p217v0.LoadErrorHandlingPolicy;
import p067e.p170j.p171a.p172a.p217v0.LoaderErrorThrower;
import p067e.p170j.p171a.p172a.p217v0.ParsingLoadable;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.C4646o;

/* renamed from: e.j.a.a.r0.j0.e */
/* loaded from: classes.dex */
public final class DashMediaSource extends BaseMediaSource {

    /* renamed from: A */
    public IOException f15086A;

    /* renamed from: B */
    public Handler f15087B;

    /* renamed from: C */
    public Uri f15088C;

    /* renamed from: D */
    public Uri f15089D;

    /* renamed from: E */
    public DashManifest f15090E;

    /* renamed from: F */
    public boolean f15091F;

    /* renamed from: G */
    public long f15092G;

    /* renamed from: H */
    public long f15093H;

    /* renamed from: I */
    public long f15094I;

    /* renamed from: J */
    public int f15095J;

    /* renamed from: K */
    public long f15096K;

    /* renamed from: L */
    public int f15097L;

    /* renamed from: g */
    public final boolean f15098g;

    /* renamed from: h */
    public final AbstractC4625j.AbstractC4626a f15099h;

    /* renamed from: i */
    public final DashChunkSource.AbstractC4509a f15100i;

    /* renamed from: j */
    public final CompositeSequenceableLoaderFactory f15101j;

    /* renamed from: k */
    public final LoadErrorHandlingPolicy f15102k;

    /* renamed from: l */
    public final long f15103l;

    /* renamed from: m */
    public final boolean f15104m;

    /* renamed from: n */
    public final MediaSourceEventListener.C4483a f15105n;

    /* renamed from: o */
    public final ParsingLoadable.AbstractC4630a<? extends DashManifest> f15106o;

    /* renamed from: p */
    public final C4516f f15107p;

    /* renamed from: q */
    public final Object f15108q;

    /* renamed from: r */
    public final SparseArray<DashMediaPeriod> f15109r;

    /* renamed from: s */
    public final Runnable f15110s;

    /* renamed from: t */
    public final Runnable f15111t;

    /* renamed from: u */
    public final PlayerEmsgHandler.AbstractC4525b f15112u;

    /* renamed from: v */
    public final LoaderErrorThrower f15113v;
    @Nullable

    /* renamed from: w */
    public final Object f15114w;

    /* renamed from: x */
    public AbstractC4625j f15115x;

    /* renamed from: y */
    public Loader f15116y;
    @Nullable

    /* renamed from: z */
    public AbstractC4617a0 f15117z;

    /* compiled from: DashMediaSource.java */
    /* renamed from: e.j.a.a.r0.j0.e$b */
    /* loaded from: classes.dex */
    public static final class C4512b extends Timeline {

        /* renamed from: b */
        public final long f15118b;

        /* renamed from: c */
        public final long f15119c;

        /* renamed from: d */
        public final int f15120d;

        /* renamed from: e */
        public final long f15121e;

        /* renamed from: f */
        public final long f15122f;

        /* renamed from: g */
        public final long f15123g;

        /* renamed from: h */
        public final DashManifest f15124h;
        @Nullable

        /* renamed from: i */
        public final Object f15125i;

        public C4512b(long j, long j2, int i, long j3, long j4, long j5, DashManifest bVar, @Nullable Object obj) {
            this.f15118b = j;
            this.f15119c = j2;
            this.f15120d = i;
            this.f15121e = j3;
            this.f15122f = j4;
            this.f15123g = j5;
            this.f15124h = bVar;
            this.f15125i = obj;
        }

        @Override // p067e.p170j.p171a.p172a.Timeline
        /* renamed from: a */
        public int mo7037a() {
            return this.f15124h.m7417a();
        }

        @Override // p067e.p170j.p171a.p172a.Timeline
        /* renamed from: b */
        public int mo7036b() {
            return 1;
        }

        @Override // p067e.p170j.p171a.p172a.Timeline
        /* renamed from: a */
        public Timeline.C4352b mo7049a(int i, Timeline.C4352b bVar, boolean z) {
            Assertions.m6346a(i, 0, mo7037a());
            Integer num = null;
            String str = z ? this.f15124h.m7416a(i).f15227a : null;
            if (z) {
                num = Integer.valueOf(this.f15120d + i);
            }
            bVar.m8752a(str, num, 0, this.f15124h.m7413c(i), C.m8807a(this.f15124h.m7416a(i).f15228b - this.f15124h.m7416a(0).f15228b) - this.f15121e);
            return bVar;
        }

        @Override // p067e.p170j.p171a.p172a.Timeline
        /* renamed from: a */
        public Timeline.C4353c mo7048a(int i, Timeline.C4353c cVar, boolean z, long j) {
            Assertions.m6346a(i, 0, 1);
            long a = m7482a(j);
            Object obj = z ? this.f15125i : null;
            DashManifest bVar = this.f15124h;
            cVar.m8738a(obj, this.f15118b, this.f15119c, true, bVar.f15198d && bVar.f15199e != -9223372036854775807L && bVar.f15196b == -9223372036854775807L, a, this.f15122f, 0, mo7037a() - 1, this.f15121e);
            return cVar;
        }

        @Override // p067e.p170j.p171a.p172a.Timeline
        /* renamed from: a */
        public int mo7047a(Object obj) {
            int intValue;
            if ((obj instanceof Integer) && (intValue = ((Integer) obj).intValue() - this.f15120d) >= 0 && intValue < mo7037a()) {
                return intValue;
            }
            return -1;
        }

        /* renamed from: a */
        public final long m7482a(long j) {
            DashSegmentIndex d;
            long j2 = this.f15123g;
            if (!this.f15124h.f15198d) {
                return j2;
            }
            if (j > 0) {
                j2 += j;
                if (j2 > this.f15122f) {
                    return -9223372036854775807L;
                }
            }
            long j3 = this.f15121e + j2;
            long c = this.f15124h.m7413c(0);
            int i = 0;
            while (i < this.f15124h.m7417a() - 1 && j3 >= c) {
                j3 -= c;
                i++;
                c = this.f15124h.m7413c(i);
            }
            Period a = this.f15124h.m7416a(i);
            int a2 = a.m7357a(2);
            return (a2 == -1 || (d = a.f15229c.get(a2).f15192c.get(0).mo7349d()) == null || d.mo7331c(c) == 0) ? j2 : (j2 + d.mo7336a(d.mo7332b(j3, c))) - j3;
        }

        @Override // p067e.p170j.p171a.p172a.Timeline
        /* renamed from: a */
        public Object mo7050a(int i) {
            Assertions.m6346a(i, 0, mo7037a());
            return Integer.valueOf(this.f15120d + i);
        }
    }

    /* compiled from: DashMediaSource.java */
    /* renamed from: e.j.a.a.r0.j0.e$c */
    /* loaded from: classes.dex */
    public final class C4513c implements PlayerEmsgHandler.AbstractC4525b {
        public C4513c() {
        }

        @Override // p067e.p170j.p171a.p172a.p196r0.p199j0.PlayerEmsgHandler.AbstractC4525b
        /* renamed from: a */
        public void mo7430a() {
            DashMediaSource.this.m7484f();
        }

        @Override // p067e.p170j.p171a.p172a.p196r0.p199j0.PlayerEmsgHandler.AbstractC4525b
        /* renamed from: a */
        public void mo7429a(long j) {
            DashMediaSource.this.m7503a(j);
        }
    }

    /* compiled from: DashMediaSource.java */
    /* renamed from: e.j.a.a.r0.j0.e$d */
    /* loaded from: classes.dex */
    public static final class C4514d implements AdsMediaSource {

        /* renamed from: a */
        public final DashChunkSource.AbstractC4509a f15127a;
        @Nullable

        /* renamed from: b */
        public final AbstractC4625j.AbstractC4626a f15128b;
        @Nullable

        /* renamed from: c */
        public ParsingLoadable.AbstractC4630a<? extends DashManifest> f15129c;

        /* renamed from: g */
        public boolean f15133g;
        @Nullable

        /* renamed from: h */
        public Object f15134h;

        /* renamed from: e */
        public LoadErrorHandlingPolicy f15131e = new DefaultLoadErrorHandlingPolicy();

        /* renamed from: f */
        public long f15132f = 30000;

        /* renamed from: d */
        public CompositeSequenceableLoaderFactory f15130d = new DefaultCompositeSequenceableLoaderFactory();

        public C4514d(DashChunkSource.AbstractC4509a aVar, @Nullable AbstractC4625j.AbstractC4626a aVar2) {
            Assertions.m6345a(aVar);
            this.f15127a = aVar;
            this.f15128b = aVar2;
        }

        /* renamed from: a */
        public DashMediaSource m7481a(Uri uri) {
            if (this.f15129c == null) {
                this.f15129c = new DashManifestParser();
            }
            Assertions.m6345a(uri);
            return new DashMediaSource(null, uri, this.f15128b, this.f15129c, this.f15127a, this.f15130d, this.f15131e, this.f15132f, this.f15133g, this.f15134h);
        }
    }

    /* compiled from: DashMediaSource.java */
    /* renamed from: e.j.a.a.r0.j0.e$e */
    /* loaded from: classes.dex */
    public static final class C4515e implements ParsingLoadable.AbstractC4630a<Long> {

        /* renamed from: b */
        public static final Pattern f15135b = Pattern.compile("(.+?)(Z|((\\+|-|−)(\\d\\d)(:?(\\d\\d))?))");

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p067e.p170j.p171a.p172a.p217v0.ParsingLoadable.AbstractC4630a
        /* renamed from: a */
        public Long mo6405a(Uri uri, InputStream inputStream) throws IOException {
            String readLine = new BufferedReader(new InputStreamReader(inputStream, Charset.forName("UTF-8"))).readLine();
            try {
                Matcher matcher = f15135b.matcher(readLine);
                if (matcher.matches()) {
                    String group = matcher.group(1);
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US);
                    simpleDateFormat.setTimeZone(TimeZone.getTimeZone(ISO8601Utils.UTC_ID));
                    long time = simpleDateFormat.parse(group).getTime();
                    if (!"Z".equals(matcher.group(2))) {
                        long j = "+".equals(matcher.group(4)) ? 1L : -1L;
                        long parseLong = Long.parseLong(matcher.group(5));
                        String group2 = matcher.group(7);
                        time -= j * ((((parseLong * 60) + (TextUtils.isEmpty(group2) ? 0L : Long.parseLong(group2))) * 60) * 1000);
                    }
                    return Long.valueOf(time);
                }
                throw new ParserException("Couldn't parse timestamp: " + readLine);
            } catch (ParseException e) {
                throw new ParserException(e);
            }
        }
    }

    /* compiled from: DashMediaSource.java */
    /* renamed from: e.j.a.a.r0.j0.e$g */
    /* loaded from: classes.dex */
    public final class C4517g implements LoaderErrorThrower {
        public C4517g() {
        }

        @Override // p067e.p170j.p171a.p172a.p217v0.LoaderErrorThrower
        /* renamed from: a */
        public void mo6412a() throws IOException {
            DashMediaSource.this.f15116y.mo6412a();
            m7477b();
        }

        /* renamed from: b */
        public final void m7477b() throws IOException {
            if (DashMediaSource.this.f15086A != null) {
                throw DashMediaSource.this.f15086A;
            }
        }
    }

    /* compiled from: DashMediaSource.java */
    /* renamed from: e.j.a.a.r0.j0.e$h */
    /* loaded from: classes.dex */
    public static final class C4518h {

        /* renamed from: a */
        public final boolean f15138a;

        /* renamed from: b */
        public final long f15139b;

        /* renamed from: c */
        public final long f15140c;

        public C4518h(boolean z, long j, long j2) {
            this.f15138a = z;
            this.f15139b = j;
            this.f15140c = j2;
        }

        /* renamed from: a */
        public static C4518h m7476a(Period fVar, long j) {
            boolean z;
            Period fVar2 = fVar;
            int size = fVar2.f15229c.size();
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                int i3 = fVar2.f15229c.get(i2).f15191b;
                if (i3 == 1 || i3 == 2) {
                    z = true;
                    break;
                }
            }
            z = false;
            long j2 = RecyclerView.FOREVER_NS;
            int i4 = 0;
            boolean z2 = false;
            boolean z3 = false;
            long j3 = 0;
            while (i4 < size) {
                AdaptationSet aVar = fVar2.f15229c.get(i4);
                if (!z || aVar.f15191b != 3) {
                    DashSegmentIndex d = aVar.f15192c.get(i).mo7349d();
                    if (d == null) {
                        return new C4518h(true, 0L, j);
                    }
                    boolean a = d.mo7337a() | z3;
                    int c = d.mo7331c(j);
                    if (c == 0) {
                        size = size;
                        z = z;
                        z3 = a;
                        z2 = true;
                        j3 = 0;
                        j2 = 0;
                    } else {
                        if (!z2) {
                            z = z;
                            long b = d.mo7334b();
                            size = size;
                            long max = Math.max(j3, d.mo7336a(b));
                            if (c != -1) {
                                long j4 = (b + c) - 1;
                                j3 = max;
                                j2 = Math.min(j2, d.mo7336a(j4) + d.mo7335a(j4, j));
                            } else {
                                j3 = max;
                            }
                        } else {
                            size = size;
                            z = z;
                        }
                        z3 = a;
                    }
                } else {
                    size = size;
                    z = z;
                }
                i4++;
                i = 0;
                fVar2 = fVar;
            }
            return new C4518h(z3, j3, j2);
        }
    }

    /* compiled from: DashMediaSource.java */
    /* renamed from: e.j.a.a.r0.j0.e$j */
    /* loaded from: classes.dex */
    public static final class C4520j implements ParsingLoadable.AbstractC4630a<Long> {
        public C4520j() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p067e.p170j.p171a.p172a.p217v0.ParsingLoadable.AbstractC4630a
        /* renamed from: a */
        public Long mo6405a(Uri uri, InputStream inputStream) throws IOException {
            return Long.valueOf(C4643i0.m6222g(new BufferedReader(new InputStreamReader(inputStream)).readLine()));
        }
    }

    static {
        ExoPlayerLibraryInfo.m7788a("goog.exo.dash");
    }

    /* renamed from: c */
    public void m7487c(ParsingLoadable<Long> xVar, long j, long j2) {
        this.f15105n.m7648b(xVar.f16368a, xVar.m6406f(), xVar.m6408d(), xVar.f16369b, j, j2, xVar.m6409c());
        m7494b(xVar.m6407e().longValue() - j);
    }

    /* renamed from: d */
    public final long m7486d() {
        if (this.f15094I != 0) {
            return C.m8807a(SystemClock.elapsedRealtime() + this.f15094I);
        }
        return C.m8807a(System.currentTimeMillis());
    }

    /* renamed from: e */
    public /* synthetic */ void m7485e() {
        m7495a(false);
    }

    /* renamed from: f */
    public void m7484f() {
        this.f15087B.removeCallbacks(this.f15111t);
        m7483g();
    }

    /* renamed from: g */
    public final void m7483g() {
        Uri uri;
        this.f15087B.removeCallbacks(this.f15110s);
        if (this.f15116y.m18888c()) {
            this.f15091F = true;
            return;
        }
        synchronized (this.f15108q) {
            uri = this.f15089D;
        }
        this.f15091F = false;
        m7497a(new ParsingLoadable(this.f15115x, uri, 4, this.f15106o), this.f15107p, this.f15102k.mo6415a(4));
    }

    public DashMediaSource(DashManifest bVar, Uri uri, AbstractC4625j.AbstractC4626a aVar, ParsingLoadable.AbstractC4630a<? extends DashManifest> aVar2, DashChunkSource.AbstractC4509a aVar3, CompositeSequenceableLoaderFactory rVar, LoadErrorHandlingPolicy vVar, long j, boolean z, @Nullable Object obj) {
        this.f15088C = uri;
        this.f15090E = bVar;
        this.f15089D = uri;
        this.f15099h = aVar;
        this.f15106o = aVar2;
        this.f15100i = aVar3;
        this.f15102k = vVar;
        this.f15103l = j;
        this.f15104m = z;
        this.f15101j = rVar;
        this.f15114w = obj;
        this.f15098g = bVar != null;
        this.f15105n = m7115a((MediaSource.C4574a) null);
        this.f15108q = new Object();
        this.f15109r = new SparseArray<>();
        this.f15112u = new C4513c();
        this.f15096K = -9223372036854775807L;
        if (this.f15098g) {
            Assertions.m6341b(!bVar.f15198d);
            this.f15107p = null;
            this.f15110s = null;
            this.f15111t = null;
            this.f15113v = new LoaderErrorThrower.C4629a();
            return;
        }
        this.f15107p = new C4516f();
        this.f15113v = new C4517g();
        this.f15110s = new Runnable() { // from class: e.j.a.a.r0.j0.b
            @Override // java.lang.Runnable
            public final void run() {
                DashMediaSource.this.m7483g();
            }
        };
        this.f15111t = new Runnable() { // from class: e.j.a.a.r0.j0.a
            @Override // java.lang.Runnable
            public final void run() {
                DashMediaSource.this.m7485e();
            }
        };
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.BaseMediaSource
    /* renamed from: a */
    public void mo7044a(ExoPlayer jVar, boolean z, @Nullable AbstractC4617a0 a0Var) {
        this.f15117z = a0Var;
        if (this.f15098g) {
            m7495a(false);
            return;
        }
        this.f15115x = this.f15099h.mo6417a();
        this.f15116y = new Loader("Loader:DashMediaSource");
        this.f15087B = new Handler();
        m7483g();
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.BaseMediaSource
    /* renamed from: b */
    public void mo7054b() {
        this.f15091F = false;
        this.f15115x = null;
        Loader loader = this.f15116y;
        if (loader != null) {
            loader.m18887d();
            this.f15116y = null;
        }
        this.f15092G = 0L;
        this.f15093H = 0L;
        this.f15090E = this.f15098g ? this.f15090E : null;
        this.f15089D = this.f15088C;
        this.f15086A = null;
        Handler handler = this.f15087B;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f15087B = null;
        }
        this.f15094I = 0L;
        this.f15095J = 0;
        this.f15096K = -9223372036854775807L;
        this.f15097L = 0;
        this.f15109r.clear();
    }

    /* compiled from: DashMediaSource.java */
    /* renamed from: e.j.a.a.r0.j0.e$f */
    /* loaded from: classes.dex */
    public final class C4516f implements Loader.AbstractC1510b<ParsingLoadable<DashManifest>> {
        public C4516f() {
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo7094a(ParsingLoadable<DashManifest> xVar, long j, long j2) {
            DashMediaSource.this.m7491b(xVar, j, j2);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo7092a(ParsingLoadable<DashManifest> xVar, long j, long j2, boolean z) {
            DashMediaSource.this.m7499a(xVar, j, j2);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public Loader.C1511c mo7093a(ParsingLoadable<DashManifest> xVar, long j, long j2, IOException iOException, int i) {
            return DashMediaSource.this.m7498a(xVar, j, j2, iOException);
        }
    }

    /* compiled from: DashMediaSource.java */
    /* renamed from: e.j.a.a.r0.j0.e$i */
    /* loaded from: classes.dex */
    public final class C4519i implements Loader.AbstractC1510b<ParsingLoadable<Long>> {
        public C4519i() {
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo7094a(ParsingLoadable<Long> xVar, long j, long j2) {
            DashMediaSource.this.m7487c(xVar, j, j2);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo7092a(ParsingLoadable<Long> xVar, long j, long j2, boolean z) {
            DashMediaSource.this.m7499a(xVar, j, j2);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public Loader.C1511c mo7093a(ParsingLoadable<Long> xVar, long j, long j2, IOException iOException, int i) {
            return DashMediaSource.this.m7490b(xVar, j, j2, iOException);
        }
    }

    /* renamed from: c */
    public final void m7488c(long j) {
        this.f15087B.postDelayed(this.f15110s, j);
    }

    /* renamed from: c */
    public final long m7489c() {
        return Math.min((this.f15095J - 1) * 1000, 5000);
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaSource
    /* renamed from: a */
    public void mo7015a() throws IOException {
        this.f15113v.mo6412a();
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaSource
    /* renamed from: a */
    public MediaPeriod mo7010a(MediaSource.C4574a aVar, Allocator dVar) {
        int intValue = ((Integer) aVar.f15708a).intValue() - this.f15097L;
        DashMediaPeriod dVar2 = new DashMediaPeriod(this.f15097L + intValue, this.f15090E, intValue, this.f15100i, this.f15117z, this.f15102k, m7114a(aVar, this.f15090E.m7416a(intValue).f15228b), this.f15094I, this.f15113v, dVar, this.f15101j, this.f15112u);
        this.f15109r.put(dVar2.f15058b, dVar2);
        return dVar2;
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaSource
    /* renamed from: a */
    public void mo7011a(MediaPeriod yVar) {
        DashMediaPeriod dVar = (DashMediaPeriod) yVar;
        dVar.m7526a();
        this.f15109r.remove(dVar.f15058b);
    }

    /* renamed from: a */
    public void m7503a(long j) {
        long j2 = this.f15096K;
        if (j2 == -9223372036854775807L || j2 < j) {
            this.f15096K = j;
        }
    }

    /* renamed from: a */
    public Loader.C1511c m7498a(ParsingLoadable<DashManifest> xVar, long j, long j2, IOException iOException) {
        boolean z = iOException instanceof ParserException;
        this.f15105n.m7655a(xVar.f16368a, xVar.m6406f(), xVar.m6408d(), xVar.f16369b, j, j2, xVar.m6409c(), iOException, z);
        return z ? Loader.f3772f : Loader.f3770d;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b9  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m7491b(ParsingLoadable<DashManifest> xVar, long j, long j2) {
        boolean z;
        this.f15105n.m7648b(xVar.f16368a, xVar.m6406f(), xVar.m6408d(), xVar.f16369b, j, j2, xVar.m6409c());
        DashManifest e = xVar.m6407e();
        DashManifest bVar = this.f15090E;
        boolean z2 = false;
        int a = bVar == null ? 0 : bVar.m7417a();
        long j3 = e.m7416a(0).f15228b;
        int i = 0;
        while (i < a && this.f15090E.m7416a(i).f15228b < j3) {
            i++;
        }
        if (e.f15198d) {
            if (a - i > e.m7417a()) {
                C4646o.m6182d("DashMediaSource", "Loaded out of sync manifest");
            } else {
                long j4 = this.f15096K;
                if (j4 == -9223372036854775807L || e.f15202h * 1000 > j4) {
                    z = false;
                    if (!z) {
                        int i2 = this.f15095J;
                        this.f15095J = i2 + 1;
                        if (i2 < this.f15102k.mo6415a(xVar.f16369b)) {
                            m7488c(m7489c());
                            return;
                        } else {
                            this.f15086A = new DashManifestStaleException();
                            return;
                        }
                    } else {
                        this.f15095J = 0;
                    }
                } else {
                    C4646o.m6182d("DashMediaSource", "Loaded stale dynamic manifest: " + e.f15202h + ", " + this.f15096K);
                }
            }
            z = true;
            if (!z) {
            }
        }
        this.f15090E = e;
        boolean z3 = this.f15091F;
        DashManifest bVar2 = this.f15090E;
        this.f15091F = z3 & bVar2.f15198d;
        this.f15092G = j - j2;
        this.f15093H = j;
        if (bVar2.f15204j != null) {
            synchronized (this.f15108q) {
                if (xVar.f16368a.f16295a == this.f15089D) {
                    z2 = true;
                }
                if (z2) {
                    this.f15089D = this.f15090E.f15204j;
                }
            }
        }
        if (a == 0) {
            UtcTimingElement mVar = this.f15090E.f15203i;
            if (mVar != null) {
                m7501a(mVar);
            } else {
                m7495a(true);
            }
        } else {
            this.f15097L += i;
            m7495a(true);
        }
    }

    /* renamed from: a */
    public void m7499a(ParsingLoadable<?> xVar, long j, long j2) {
        this.f15105n.m7656a(xVar.f16368a, xVar.m6406f(), xVar.m6408d(), xVar.f16369b, j, j2, xVar.m6409c());
    }

    /* renamed from: a */
    public final void m7501a(UtcTimingElement mVar) {
        String str = mVar.f15267a;
        if (C4643i0.m6264a((Object) str, (Object) "urn:mpeg:dash:utc:direct:2014") || C4643i0.m6264a((Object) str, (Object) "urn:mpeg:dash:utc:direct:2012")) {
            m7492b(mVar);
        } else if (C4643i0.m6264a((Object) str, (Object) "urn:mpeg:dash:utc:http-iso:2014") || C4643i0.m6264a((Object) str, (Object) "urn:mpeg:dash:utc:http-iso:2012")) {
            m7500a(mVar, new C4515e());
        } else if (C4643i0.m6264a((Object) str, (Object) "urn:mpeg:dash:utc:http-xsdate:2014") || C4643i0.m6264a((Object) str, (Object) "urn:mpeg:dash:utc:http-xsdate:2012")) {
            m7500a(mVar, new C4520j());
        } else {
            m7496a(new IOException("Unsupported UTC timing scheme"));
        }
    }

    /* renamed from: a */
    public final void m7500a(UtcTimingElement mVar, ParsingLoadable.AbstractC4630a<Long> aVar) {
        m7497a(new ParsingLoadable(this.f15115x, Uri.parse(mVar.f15268b), 5, aVar), new C4519i(), 1);
    }

    /* renamed from: a */
    public final void m7496a(IOException iOException) {
        C4646o.m6187a("DashMediaSource", "Failed to resolve UtcTiming element.", iOException);
        m7495a(true);
    }

    /* renamed from: a */
    public final void m7495a(boolean z) {
        boolean z2;
        long j;
        for (int i = 0; i < this.f15109r.size(); i++) {
            int keyAt = this.f15109r.keyAt(i);
            if (keyAt >= this.f15097L) {
                this.f15109r.valueAt(i).m7520a(this.f15090E, keyAt - this.f15097L);
            }
        }
        int a = this.f15090E.m7417a() - 1;
        C4518h a2 = C4518h.m7476a(this.f15090E.m7416a(0), this.f15090E.m7413c(0));
        C4518h a3 = C4518h.m7476a(this.f15090E.m7416a(a), this.f15090E.m7413c(a));
        long j2 = a2.f15139b;
        long j3 = a3.f15140c;
        if (!this.f15090E.f15198d || a3.f15138a) {
            j2 = j2;
            z2 = false;
        } else {
            j3 = Math.min((m7486d() - C.m8807a(this.f15090E.f15195a)) - C.m8807a(this.f15090E.m7416a(a).f15228b), j3);
            long j4 = this.f15090E.f15200f;
            if (j4 != -9223372036854775807L) {
                long a4 = j3 - C.m8807a(j4);
                while (a4 < 0 && a > 0) {
                    a--;
                    a4 += this.f15090E.m7413c(a);
                }
                if (a == 0) {
                    j2 = Math.max(j2, a4);
                } else {
                    j2 = this.f15090E.m7413c(0);
                }
            }
            z2 = true;
        }
        long j5 = j3 - j2;
        for (int i2 = 0; i2 < this.f15090E.m7417a() - 1; i2++) {
            j5 += this.f15090E.m7413c(i2);
        }
        DashManifest bVar = this.f15090E;
        if (bVar.f15198d) {
            long j6 = this.f15103l;
            if (!this.f15104m) {
                long j7 = bVar.f15201g;
                if (j7 != -9223372036854775807L) {
                    j6 = j7;
                }
            }
            j = j5 - C.m8807a(j6);
            if (j < 5000000) {
                j = Math.min(5000000L, j5 / 2);
            }
        } else {
            j = 0;
        }
        DashManifest bVar2 = this.f15090E;
        long b = bVar2.f15195a + bVar2.m7416a(0).f15228b + C.m8806b(j2);
        DashManifest bVar3 = this.f15090E;
        m7116a(new C4512b(bVar3.f15195a, b, this.f15097L, j2, j5, j, bVar3, this.f15114w), this.f15090E);
        if (!this.f15098g) {
            this.f15087B.removeCallbacks(this.f15111t);
            if (z2) {
                this.f15087B.postDelayed(this.f15111t, 5000L);
            }
            if (this.f15091F) {
                m7483g();
            } else if (z) {
                DashManifest bVar4 = this.f15090E;
                if (bVar4.f15198d) {
                    long j8 = bVar4.f15199e;
                    if (j8 != -9223372036854775807L) {
                        if (j8 == 0) {
                            j8 = 5000;
                        }
                        m7488c(Math.max(0L, (this.f15092G + j8) - SystemClock.elapsedRealtime()));
                    }
                }
            }
        }
    }

    /* renamed from: b */
    public Loader.C1511c m7490b(ParsingLoadable<Long> xVar, long j, long j2, IOException iOException) {
        this.f15105n.m7655a(xVar.f16368a, xVar.m6406f(), xVar.m6408d(), xVar.f16369b, j, j2, xVar.m6409c(), iOException, true);
        m7496a(iOException);
        return Loader.f3771e;
    }

    /* renamed from: b */
    public final void m7492b(UtcTimingElement mVar) {
        try {
            m7494b(C4643i0.m6222g(mVar.f15268b) - this.f15093H);
        } catch (ParserException e) {
            m7496a(e);
        }
    }

    /* renamed from: b */
    public final void m7494b(long j) {
        this.f15094I = j;
        m7495a(true);
    }

    /* renamed from: a */
    public final <T> void m7497a(ParsingLoadable<T> xVar, Loader.AbstractC1510b<ParsingLoadable<T>> bVar, int i) {
        this.f15105n.m7659a(xVar.f16368a, xVar.f16369b, this.f15116y.m18896a(xVar, bVar, i));
    }
}
