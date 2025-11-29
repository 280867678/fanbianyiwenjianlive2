package com.google.android.exoplayer2.source.dash;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.ExoPlayerLibraryInfo;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.source.BaseMediaSource;
import com.google.android.exoplayer2.source.CompositeSequenceableLoaderFactory;
import com.google.android.exoplayer2.source.DefaultCompositeSequenceableLoaderFactory;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.ads.AdsMediaSource;
import com.google.android.exoplayer2.source.dash.DashChunkSource;
import com.google.android.exoplayer2.source.dash.PlayerEmsgHandler;
import com.google.android.exoplayer2.source.dash.p170a.AdaptationSet;
import com.google.android.exoplayer2.source.dash.p170a.DashManifest;
import com.google.android.exoplayer2.source.dash.p170a.DashManifestParser;
import com.google.android.exoplayer2.source.dash.p170a.Period;
import com.google.android.exoplayer2.source.dash.p170a.UtcTimingElement;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.upstream.LoaderErrorThrower;
import com.google.android.exoplayer2.upstream.ParsingLoadable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2493ab;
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

/* renamed from: com.google.android.exoplayer2.source.dash.c */
/* loaded from: classes.dex */
public final class DashMediaSource extends BaseMediaSource {

    /* renamed from: a */
    public static final int f16089a = 3;

    /* renamed from: b */
    public static final long f16090b = -1;

    /* renamed from: c */
    public static final long f16091c = 30000;

    /* renamed from: d */
    private static final int f16092d = 5000;

    /* renamed from: e */
    private static final long f16093e = 5000000;

    /* renamed from: f */
    private static final String f16094f = "DashMediaSource";

    /* renamed from: A */
    private Uri f16095A;

    /* renamed from: B */
    private Uri f16096B;

    /* renamed from: C */
    private DashManifest f16097C;

    /* renamed from: D */
    private boolean f16098D;

    /* renamed from: E */
    private long f16099E;

    /* renamed from: F */
    private long f16100F;

    /* renamed from: G */
    private long f16101G;

    /* renamed from: H */
    private int f16102H;

    /* renamed from: I */
    private long f16103I;

    /* renamed from: J */
    private boolean f16104J;

    /* renamed from: K */
    private int f16105K;

    /* renamed from: g */
    private final boolean f16106g;

    /* renamed from: h */
    private final DataSource.AbstractC2486a f16107h;

    /* renamed from: i */
    private final DashChunkSource.AbstractC2307a f16108i;

    /* renamed from: j */
    private final CompositeSequenceableLoaderFactory f16109j;

    /* renamed from: k */
    private final int f16110k;

    /* renamed from: l */
    private final long f16111l;

    /* renamed from: m */
    private final MediaSourceEventListener.C2383a f16112m;

    /* renamed from: n */
    private final ParsingLoadable.AbstractC2491a<? extends DashManifest> f16113n;

    /* renamed from: o */
    private final C2315e f16114o;

    /* renamed from: p */
    private final Object f16115p;

    /* renamed from: q */
    private final SparseArray<DashMediaPeriod> f16116q;

    /* renamed from: r */
    private final Runnable f16117r;

    /* renamed from: s */
    private final Runnable f16118s;

    /* renamed from: t */
    private final PlayerEmsgHandler.AbstractC2323b f16119t;

    /* renamed from: u */
    private final LoaderErrorThrower f16120u;
    @Nullable

    /* renamed from: v */
    private final Object f16121v;

    /* renamed from: w */
    private DataSource f16122w;

    /* renamed from: x */
    private Loader f16123x;

    /* renamed from: y */
    private IOException f16124y;

    /* renamed from: z */
    private Handler f16125z;

    static {
        ExoPlayerLibraryInfo.m22622a("goog.exo.dash");
    }

    /* compiled from: DashMediaSource.java */
    /* renamed from: com.google.android.exoplayer2.source.dash.c$c */
    /* loaded from: classes.dex */
    public static final class C2313c implements AdsMediaSource.AbstractC2294d {

        /* renamed from: a */
        private final DashChunkSource.AbstractC2307a f16137a;
        @Nullable

        /* renamed from: b */
        private final DataSource.AbstractC2486a f16138b;
        @Nullable

        /* renamed from: c */
        private ParsingLoadable.AbstractC2491a<? extends DashManifest> f16139c;

        /* renamed from: g */
        private boolean f16143g;
        @Nullable

        /* renamed from: h */
        private Object f16144h;

        /* renamed from: e */
        private int f16141e = 3;

        /* renamed from: f */
        private long f16142f = -1;

        /* renamed from: d */
        private CompositeSequenceableLoaderFactory f16140d = new DefaultCompositeSequenceableLoaderFactory();

        public C2313c(DashChunkSource.AbstractC2307a aVar, @Nullable DataSource.AbstractC2486a aVar2) {
            this.f16137a = (DashChunkSource.AbstractC2307a) Assertions.m20406a(aVar);
            this.f16138b = aVar2;
        }

        /* renamed from: a */
        public C2313c m21929a(Object obj) {
            Assertions.m20400b(!this.f16143g);
            this.f16144h = obj;
            return this;
        }

        /* renamed from: a */
        public C2313c m21937a(int i) {
            Assertions.m20400b(!this.f16143g);
            this.f16141e = i;
            return this;
        }

        /* renamed from: a */
        public C2313c m21936a(long j) {
            Assertions.m20400b(!this.f16143g);
            this.f16142f = j;
            return this;
        }

        /* renamed from: a */
        public C2313c m21930a(ParsingLoadable.AbstractC2491a<? extends DashManifest> aVar) {
            Assertions.m20400b(!this.f16143g);
            this.f16139c = (ParsingLoadable.AbstractC2491a) Assertions.m20406a(aVar);
            return this;
        }

        /* renamed from: a */
        public C2313c m21931a(CompositeSequenceableLoaderFactory gVar) {
            Assertions.m20400b(!this.f16143g);
            this.f16140d = (CompositeSequenceableLoaderFactory) Assertions.m20406a(gVar);
            return this;
        }

        /* renamed from: a */
        public DashMediaSource m21933a(DashManifest bVar) {
            Assertions.m20402a(!bVar.f15999d);
            this.f16143g = true;
            return new DashMediaSource(bVar, null, null, null, this.f16137a, this.f16140d, this.f16141e, this.f16142f, this.f16144h);
        }

        @Deprecated
        /* renamed from: a */
        public DashMediaSource m21932a(DashManifest bVar, @Nullable Handler handler, @Nullable MediaSourceEventListener tVar) {
            DashMediaSource a = m21933a(bVar);
            if (!(handler == null || tVar == null)) {
                a.mo21551a(handler, tVar);
            }
            return a;
        }

        /* renamed from: a */
        public DashMediaSource mo21484b(Uri uri) {
            this.f16143g = true;
            if (this.f16139c == null) {
                this.f16139c = new DashManifestParser();
            }
            return new DashMediaSource(null, (Uri) Assertions.m20406a(uri), this.f16138b, this.f16139c, this.f16137a, this.f16140d, this.f16141e, this.f16142f, this.f16144h);
        }

        @Deprecated
        /* renamed from: a */
        public DashMediaSource m21934a(Uri uri, @Nullable Handler handler, @Nullable MediaSourceEventListener tVar) {
            DashMediaSource a = mo21484b(uri);
            if (!(handler == null || tVar == null)) {
                a.mo21551a(handler, tVar);
            }
            return a;
        }

        @Override // com.google.android.exoplayer2.source.ads.AdsMediaSource.AbstractC2294d
        /* renamed from: a */
        public int[] mo21494a() {
            return new int[]{0};
        }
    }

    @Deprecated
    public DashMediaSource(DashManifest bVar, DashChunkSource.AbstractC2307a aVar, Handler handler, MediaSourceEventListener tVar) {
        this(bVar, aVar, 3, handler, tVar);
    }

    @Deprecated
    public DashMediaSource(DashManifest bVar, DashChunkSource.AbstractC2307a aVar, int i, Handler handler, MediaSourceEventListener tVar) {
        this(bVar, null, null, null, aVar, new DefaultCompositeSequenceableLoaderFactory(), i, -1L, null);
        if (handler != null && tVar != null) {
            mo21551a(handler, tVar);
        }
    }

    @Deprecated
    public DashMediaSource(Uri uri, DataSource.AbstractC2486a aVar, DashChunkSource.AbstractC2307a aVar2, Handler handler, MediaSourceEventListener tVar) {
        this(uri, aVar, aVar2, 3, -1L, handler, tVar);
    }

    @Deprecated
    public DashMediaSource(Uri uri, DataSource.AbstractC2486a aVar, DashChunkSource.AbstractC2307a aVar2, int i, long j, Handler handler, MediaSourceEventListener tVar) {
        this(uri, aVar, new DashManifestParser(), aVar2, i, j, handler, tVar);
    }

    @Deprecated
    public DashMediaSource(Uri uri, DataSource.AbstractC2486a aVar, ParsingLoadable.AbstractC2491a<? extends DashManifest> aVar2, DashChunkSource.AbstractC2307a aVar3, int i, long j, Handler handler, MediaSourceEventListener tVar) {
        this(null, uri, aVar, aVar2, aVar3, new DefaultCompositeSequenceableLoaderFactory(), i, j, null);
        if (handler != null && tVar != null) {
            mo21551a(handler, tVar);
        }
    }

    private DashMediaSource(DashManifest bVar, Uri uri, DataSource.AbstractC2486a aVar, ParsingLoadable.AbstractC2491a<? extends DashManifest> aVar2, DashChunkSource.AbstractC2307a aVar3, CompositeSequenceableLoaderFactory gVar, int i, long j, @Nullable Object obj) {
        this.f16095A = uri;
        this.f16097C = bVar;
        this.f16096B = uri;
        this.f16107h = aVar;
        this.f16113n = aVar2;
        this.f16108i = aVar3;
        this.f16110k = i;
        this.f16111l = j;
        this.f16109j = gVar;
        this.f16121v = obj;
        this.f16106g = bVar != null;
        this.f16112m = m22091a((MediaSource.C2367a) null);
        this.f16115p = new Object();
        this.f16116q = new SparseArray<>();
        this.f16119t = new C2312b();
        this.f16103I = C2061C.f13111b;
        if (this.f16106g) {
            Assertions.m20400b(!bVar.f15999d);
            this.f16114o = null;
            this.f16117r = null;
            this.f16118s = null;
            this.f16120u = new LoaderErrorThrower.C2490a();
            return;
        }
        this.f16114o = new C2315e();
        this.f16120u = new C2316f();
        this.f16117r = new Runnable() { // from class: com.google.android.exoplayer2.source.dash.c.1
            @Override // java.lang.Runnable
            public void run() {
                DashMediaSource.this.m21941e();
            }
        };
        this.f16118s = new Runnable() { // from class: com.google.android.exoplayer2.source.dash.c.2
            @Override // java.lang.Runnable
            public void run() {
                DashMediaSource.this.m21952a(false);
            }
        };
    }

    /* renamed from: a */
    public void m21961a(Uri uri) {
        synchronized (this.f16115p) {
            this.f16096B = uri;
            this.f16095A = uri;
        }
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: a */
    public void mo21505a(ExoPlayer hVar, boolean z) {
        if (this.f16106g) {
            m21952a(false);
            return;
        }
        this.f16122w = this.f16107h.mo20430a();
        this.f16123x = new Loader("Loader:DashMediaSource");
        this.f16125z = new Handler();
        m21941e();
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: b */
    public void mo21498b() throws IOException {
        this.f16120u.mo20438a();
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public MediaPeriod mo21503a(MediaSource.C2367a aVar, Allocator bVar) {
        int i = aVar.f16663a;
        DashMediaPeriod dashMediaPeriod = new DashMediaPeriod(this.f16105K + i, this.f16097C, i, this.f16108i, this.f16110k, m22090a(aVar, this.f16097C.m22059a(i).f16029b), this.f16101G, this.f16120u, bVar, this.f16109j, this.f16119t);
        this.f16116q.put(dashMediaPeriod.f15954a, dashMediaPeriod);
        return dashMediaPeriod;
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public void mo21504a(MediaPeriod rVar) {
        DashMediaPeriod dashMediaPeriod = (DashMediaPeriod) rVar;
        dashMediaPeriod.m22065f();
        this.f16116q.remove(dashMediaPeriod.f15954a);
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: a */
    public void mo21506a() {
        this.f16098D = false;
        this.f16122w = null;
        Loader loader = this.f16123x;
        if (loader != null) {
            loader.m20639d();
            this.f16123x = null;
        }
        this.f16099E = 0L;
        this.f16100F = 0L;
        this.f16097C = this.f16106g ? this.f16097C : null;
        this.f16096B = this.f16095A;
        this.f16124y = null;
        Handler handler = this.f16125z;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f16125z = null;
        }
        this.f16101G = 0L;
        this.f16102H = 0;
        this.f16103I = C2061C.f13111b;
        this.f16104J = false;
        this.f16105K = 0;
        this.f16116q.clear();
    }

    /* renamed from: c */
    void m21946c() {
        this.f16125z.removeCallbacks(this.f16118s);
        m21941e();
    }

    /* renamed from: d */
    void m21942d() {
        this.f16104J = true;
    }

    /* renamed from: a */
    void m21962a(long j) {
        long j2 = this.f16103I;
        if (j2 == C2061C.f13111b || j2 < j) {
            this.f16103I = j;
        }
    }

    /* renamed from: a */
    void m21956a(ParsingLoadable<DashManifest> sVar, long j, long j2) {
        boolean z;
        this.f16112m.m21436a(sVar.f18290a, sVar.f18291b, j, j2, sVar.m20432d());
        DashManifest c = sVar.m20433c();
        DashManifest bVar = this.f16097C;
        int a = bVar == null ? 0 : bVar.m22060a();
        long j3 = c.m22059a(0).f16029b;
        int i = 0;
        while (i < a && this.f16097C.m22059a(i).f16029b < j3) {
            i++;
        }
        if (c.f15999d) {
            if (a - i > c.m22060a()) {
                Log.w(f16094f, "Loaded out of sync manifest");
                z = true;
            } else if (this.f16104J || (this.f16103I != C2061C.f13111b && c.f16003h * 1000 <= this.f16103I)) {
                Log.w(f16094f, "Loaded stale dynamic manifest: " + c.f16003h + ", " + this.f16104J + ", " + this.f16103I);
                z = true;
            } else {
                z = false;
            }
            if (z) {
                int i2 = this.f16102H;
                this.f16102H = i2 + 1;
                if (i2 < this.f16110k) {
                    m21945c(m21940f());
                    return;
                } else {
                    this.f16124y = new DashManifestStaleException();
                    return;
                }
            } else {
                this.f16102H = 0;
            }
        }
        this.f16097C = c;
        this.f16098D &= this.f16097C.f15999d;
        this.f16099E = j - j2;
        this.f16100F = j;
        if (this.f16097C.f16005j != null) {
            synchronized (this.f16115p) {
                if (sVar.f18290a.f18002c == this.f16096B) {
                    this.f16096B = this.f16097C.f16005j;
                }
            }
        }
        if (a != 0) {
            this.f16105K += i;
            m21952a(true);
        } else if (this.f16097C.f16004i != null) {
            m21960a(this.f16097C.f16004i);
        } else {
            m21952a(true);
        }
    }

    /* renamed from: a */
    int m21955a(ParsingLoadable<DashManifest> sVar, long j, long j2, IOException iOException) {
        boolean z = iOException instanceof ParserException;
        this.f16112m.m21435a(sVar.f18290a, sVar.f18291b, j, j2, sVar.m20432d(), iOException, z);
        return z ? 3 : 0;
    }

    /* renamed from: b */
    void m21948b(ParsingLoadable<Long> sVar, long j, long j2) {
        this.f16112m.m21436a(sVar.f18290a, sVar.f18291b, j, j2, sVar.m20432d());
        m21951b(sVar.m20433c().longValue() - j);
    }

    /* renamed from: b */
    int m21947b(ParsingLoadable<Long> sVar, long j, long j2, IOException iOException) {
        this.f16112m.m21435a(sVar.f18290a, sVar.f18291b, j, j2, sVar.m20432d(), iOException, true);
        m21953a(iOException);
        return 2;
    }

    /* renamed from: c */
    void m21943c(ParsingLoadable<?> sVar, long j, long j2) {
        this.f16112m.m21430b(sVar.f18290a, sVar.f18291b, j, j2, sVar.m20432d());
    }

    /* renamed from: a */
    private void m21960a(UtcTimingElement mVar) {
        String str = mVar.f16081a;
        if (C2493ab.m20370a((Object) str, (Object) "urn:mpeg:dash:utc:direct:2014") || C2493ab.m20370a((Object) str, (Object) "urn:mpeg:dash:utc:direct:2012")) {
            m21950b(mVar);
        } else if (C2493ab.m20370a((Object) str, (Object) "urn:mpeg:dash:utc:http-iso:2014") || C2493ab.m20370a((Object) str, (Object) "urn:mpeg:dash:utc:http-iso:2012")) {
            m21959a(mVar, new C2314d());
        } else if (C2493ab.m20370a((Object) str, (Object) "urn:mpeg:dash:utc:http-xsdate:2014") || C2493ab.m20370a((Object) str, (Object) "urn:mpeg:dash:utc:http-xsdate:2012")) {
            m21959a(mVar, new C2319i());
        } else {
            m21953a(new IOException("Unsupported UTC timing scheme"));
        }
    }

    /* renamed from: b */
    private void m21950b(UtcTimingElement mVar) {
        try {
            m21951b(C2493ab.m20323g(mVar.f16082b) - this.f16100F);
        } catch (ParserException e) {
            m21953a(e);
        }
    }

    /* renamed from: a */
    private void m21959a(UtcTimingElement mVar, ParsingLoadable.AbstractC2491a<Long> aVar) {
        m21954a(new ParsingLoadable(this.f16122w, Uri.parse(mVar.f16082b), 5, aVar), new C2318h(), 1);
    }

    /* renamed from: b */
    private void m21951b(long j) {
        this.f16101G = j;
        m21952a(true);
    }

    /* renamed from: a */
    private void m21953a(IOException iOException) {
        Log.e(f16094f, "Failed to resolve UtcTiming element.", iOException);
        m21952a(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m21952a(boolean z) {
        boolean z2;
        long j;
        for (int i = 0; i < this.f16116q.size(); i++) {
            int keyAt = this.f16116q.keyAt(i);
            if (keyAt >= this.f16105K) {
                this.f16116q.valueAt(i).m22078a(this.f16097C, keyAt - this.f16105K);
            }
        }
        int a = this.f16097C.m22060a() - 1;
        C2317g a2 = C2317g.m21923a(this.f16097C.m22059a(0), this.f16097C.m22055c(0));
        C2317g a3 = C2317g.m21923a(this.f16097C.m22059a(a), this.f16097C.m22055c(a));
        long j2 = a2.f16149b;
        long j3 = a3.f16150c;
        if (!this.f16097C.f15999d || a3.f16148a) {
            j2 = j2;
            z2 = false;
        } else {
            j3 = Math.min((m21939g() - C2061C.m23804b(this.f16097C.f15996a)) - C2061C.m23804b(this.f16097C.m22059a(a).f16029b), j3);
            if (this.f16097C.f16001f != C2061C.f13111b) {
                long b = j3 - C2061C.m23804b(this.f16097C.f16001f);
                while (b < 0 && a > 0) {
                    a--;
                    b += this.f16097C.m22055c(a);
                }
                if (a == 0) {
                    j2 = Math.max(j2, b);
                } else {
                    j2 = this.f16097C.m22055c(0);
                }
            }
            z2 = true;
        }
        long j4 = j3 - j2;
        for (int i2 = 0; i2 < this.f16097C.m22060a() - 1; i2++) {
            j4 += this.f16097C.m22055c(i2);
        }
        if (this.f16097C.f15999d) {
            long j5 = this.f16111l;
            if (j5 == -1) {
                j5 = this.f16097C.f16002g != C2061C.f13111b ? this.f16097C.f16002g : 30000L;
            }
            long b2 = j4 - C2061C.m23804b(j5);
            j = b2 < f16093e ? Math.min((long) f16093e, j4 / 2) : b2;
        } else {
            j = 0;
        }
        m22092a(new C2311a(this.f16097C.f15996a, this.f16097C.f15996a + this.f16097C.m22059a(0).f16029b + C2061C.m23806a(j2), this.f16105K, j2, j4, j, this.f16097C, this.f16121v), this.f16097C);
        if (!this.f16106g) {
            this.f16125z.removeCallbacks(this.f16118s);
            if (z2) {
                this.f16125z.postDelayed(this.f16118s, DefaultRenderersFactory.f13167a);
            }
            if (this.f16098D) {
                m21941e();
            } else if (z && this.f16097C.f15999d && this.f16097C.f16000e != C2061C.f13111b) {
                long j6 = this.f16097C.f16000e;
                if (j6 == 0) {
                    j6 = 5000;
                }
                m21945c(Math.max(0L, (this.f16099E + j6) - SystemClock.elapsedRealtime()));
            }
        }
    }

    /* renamed from: c */
    private void m21945c(long j) {
        this.f16125z.postDelayed(this.f16117r, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m21941e() {
        Uri uri;
        this.f16125z.removeCallbacks(this.f16117r);
        if (this.f16123x.m20642b()) {
            this.f16098D = true;
            return;
        }
        synchronized (this.f16115p) {
            uri = this.f16096B;
        }
        this.f16098D = false;
        m21954a(new ParsingLoadable(this.f16122w, uri, 4, this.f16113n), this.f16114o, this.f16110k);
    }

    /* renamed from: f */
    private long m21940f() {
        return Math.min((this.f16102H - 1) * 1000, 5000);
    }

    /* renamed from: a */
    private <T> void m21954a(ParsingLoadable<T> sVar, Loader.AbstractC2474a<ParsingLoadable<T>> aVar, int i) {
        this.f16112m.m21437a(sVar.f18290a, sVar.f18291b, this.f16123x.m20647a(sVar, aVar, i));
    }

    /* renamed from: g */
    private long m21939g() {
        if (this.f16101G != 0) {
            return C2061C.m23804b(SystemClock.elapsedRealtime() + this.f16101G);
        }
        return C2061C.m23804b(System.currentTimeMillis());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DashMediaSource.java */
    /* renamed from: com.google.android.exoplayer2.source.dash.c$g */
    /* loaded from: classes.dex */
    public static final class C2317g {

        /* renamed from: a */
        public final boolean f16148a;

        /* renamed from: b */
        public final long f16149b;

        /* renamed from: c */
        public final long f16150c;

        /* renamed from: a */
        public static C2317g m21923a(Period fVar, long j) {
            boolean z;
            Period fVar2 = fVar;
            int size = fVar2.f16030c.size();
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                int i3 = fVar2.f16030c.get(i2).f15992c;
                if (i3 == 1 || i3 == 2) {
                    z = true;
                    break;
                }
            }
            z = false;
            long j2 = Long.MAX_VALUE;
            int i4 = 0;
            boolean z2 = false;
            boolean z3 = false;
            long j3 = 0;
            while (i4 < size) {
                AdaptationSet aVar = fVar2.f16030c.get(i4);
                if (!z || aVar.f15992c != 3) {
                    DashSegmentIndex e = aVar.f15993d.get(i).mo21990e();
                    if (e == null) {
                        return new C2317g(true, 0L, j);
                    }
                    boolean b = e.mo21907b() | z3;
                    int c = e.mo21904c(j);
                    if (c == 0) {
                        size = size;
                        z = z;
                        z3 = b;
                        z2 = true;
                        j3 = 0;
                        j2 = 0;
                    } else if (!z2) {
                        z = z;
                        long a = e.mo21910a();
                        size = size;
                        long max = Math.max(j3, e.mo21909a(a));
                        if (c != -1) {
                            long j4 = (a + c) - 1;
                            j3 = max;
                            j2 = Math.min(j2, e.mo21909a(j4) + e.mo21905b(j4, j));
                            z3 = b;
                        } else {
                            j3 = max;
                            z3 = b;
                        }
                    } else {
                        size = size;
                        z = z;
                        z3 = b;
                    }
                } else {
                    size = size;
                    z = z;
                }
                i4++;
                fVar2 = fVar;
                i = 0;
            }
            return new C2317g(z3, j3, j2);
        }

        private C2317g(boolean z, long j, long j2) {
            this.f16148a = z;
            this.f16149b = j;
            this.f16150c = j2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DashMediaSource.java */
    /* renamed from: com.google.android.exoplayer2.source.dash.c$a */
    /* loaded from: classes.dex */
    public static final class C2311a extends Timeline {

        /* renamed from: b */
        private final long f16128b;

        /* renamed from: c */
        private final long f16129c;

        /* renamed from: d */
        private final int f16130d;

        /* renamed from: e */
        private final long f16131e;

        /* renamed from: f */
        private final long f16132f;

        /* renamed from: g */
        private final long f16133g;

        /* renamed from: h */
        private final DashManifest f16134h;
        @Nullable

        /* renamed from: i */
        private final Object f16135i;

        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: b */
        public int mo21559b() {
            return 1;
        }

        public C2311a(long j, long j2, int i, long j3, long j4, long j5, DashManifest bVar, @Nullable Object obj) {
            this.f16128b = j;
            this.f16129c = j2;
            this.f16130d = i;
            this.f16131e = j3;
            this.f16132f = j4;
            this.f16133g = j5;
            this.f16134h = bVar;
            this.f16135i = obj;
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: c */
        public int mo21556c() {
            return this.f16134h.m22060a();
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: a */
        public Timeline.C2079a mo21569a(int i, Timeline.C2079a aVar, boolean z) {
            Assertions.m20407a(i, 0, this.f16134h.m22060a());
            Integer num = null;
            String str = z ? this.f16134h.m22059a(i).f16028a : null;
            if (z) {
                num = Integer.valueOf(this.f16130d + Assertions.m20407a(i, 0, this.f16134h.m22060a()));
            }
            return aVar.m23653a(str, num, 0, this.f16134h.m22055c(i), C2061C.m23804b(this.f16134h.m22059a(i).f16029b - this.f16134h.m22059a(0).f16029b) - this.f16131e);
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: a */
        public Timeline.C2080b mo21568a(int i, Timeline.C2080b bVar, boolean z, long j) {
            Assertions.m20407a(i, 0, 1);
            return bVar.m23639a(z ? this.f16135i : null, this.f16128b, this.f16129c, true, this.f16134h.f15999d, m21938a(j), this.f16132f, 0, this.f16134h.m22060a() - 1, this.f16131e);
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: a */
        public int mo21567a(Object obj) {
            int intValue;
            int i;
            if ((obj instanceof Integer) && (intValue = ((Integer) obj).intValue()) >= (i = this.f16130d) && intValue < i + mo21556c()) {
                return intValue - this.f16130d;
            }
            return -1;
        }

        /* renamed from: a */
        private long m21938a(long j) {
            DashSegmentIndex e;
            long j2 = this.f16133g;
            if (!this.f16134h.f15999d) {
                return j2;
            }
            if (j > 0) {
                j2 += j;
                if (j2 > this.f16132f) {
                    return C2061C.f13111b;
                }
            }
            long j3 = this.f16131e + j2;
            long c = this.f16134h.m22055c(0);
            int i = 0;
            while (i < this.f16134h.m22060a() - 1 && j3 >= c) {
                j3 -= c;
                i++;
                c = this.f16134h.m22055c(i);
            }
            Period a = this.f16134h.m22059a(i);
            int a2 = a.m22000a(2);
            return (a2 == -1 || (e = a.f16030c.get(a2).f15993d.get(0).mo21990e()) == null || e.mo21904c(c) == 0) ? j2 : (j2 + e.mo21909a(e.mo21908a(j3, c))) - j3;
        }
    }

    /* compiled from: DashMediaSource.java */
    /* renamed from: com.google.android.exoplayer2.source.dash.c$b */
    /* loaded from: classes.dex */
    private final class C2312b implements PlayerEmsgHandler.AbstractC2323b {
        private C2312b() {
        }

        @Override // com.google.android.exoplayer2.source.dash.PlayerEmsgHandler.AbstractC2323b
        /* renamed from: a */
        public void mo21863a() {
            DashMediaSource.this.m21946c();
        }

        @Override // com.google.android.exoplayer2.source.dash.PlayerEmsgHandler.AbstractC2323b
        /* renamed from: a */
        public void mo21862a(long j) {
            DashMediaSource.this.m21962a(j);
        }

        @Override // com.google.android.exoplayer2.source.dash.PlayerEmsgHandler.AbstractC2323b
        /* renamed from: b */
        public void mo21861b() {
            DashMediaSource.this.m21942d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DashMediaSource.java */
    /* renamed from: com.google.android.exoplayer2.source.dash.c$e */
    /* loaded from: classes.dex */
    public final class C2315e implements Loader.AbstractC2474a<ParsingLoadable<DashManifest>> {
        private C2315e() {
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo20638a(ParsingLoadable<DashManifest> sVar, long j, long j2) {
            DashMediaSource.this.m21956a(sVar, j, j2);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo20636a(ParsingLoadable<DashManifest> sVar, long j, long j2, boolean z) {
            DashMediaSource.this.m21943c(sVar, j, j2);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public int mo20637a(ParsingLoadable<DashManifest> sVar, long j, long j2, IOException iOException) {
            return DashMediaSource.this.m21955a(sVar, j, j2, iOException);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DashMediaSource.java */
    /* renamed from: com.google.android.exoplayer2.source.dash.c$h */
    /* loaded from: classes.dex */
    public final class C2318h implements Loader.AbstractC2474a<ParsingLoadable<Long>> {
        private C2318h() {
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo20638a(ParsingLoadable<Long> sVar, long j, long j2) {
            DashMediaSource.this.m21948b(sVar, j, j2);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo20636a(ParsingLoadable<Long> sVar, long j, long j2, boolean z) {
            DashMediaSource.this.m21943c(sVar, j, j2);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public int mo20637a(ParsingLoadable<Long> sVar, long j, long j2, IOException iOException) {
            return DashMediaSource.this.m21947b(sVar, j, j2, iOException);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DashMediaSource.java */
    /* renamed from: com.google.android.exoplayer2.source.dash.c$i */
    /* loaded from: classes.dex */
    public static final class C2319i implements ParsingLoadable.AbstractC2491a<Long> {
        private C2319i() {
        }

        /* renamed from: a */
        public Long mo20431b(Uri uri, InputStream inputStream) throws IOException {
            return Long.valueOf(C2493ab.m20323g(new BufferedReader(new InputStreamReader(inputStream)).readLine()));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DashMediaSource.java */
    /* renamed from: com.google.android.exoplayer2.source.dash.c$d */
    /* loaded from: classes.dex */
    public static final class C2314d implements ParsingLoadable.AbstractC2491a<Long> {

        /* renamed from: a */
        private static final Pattern f16145a = Pattern.compile("(.+?)(Z|((\\+|-|−)(\\d\\d)(:?(\\d\\d))?))");

        C2314d() {
        }

        /* renamed from: a */
        public Long mo20431b(Uri uri, InputStream inputStream) throws IOException {
            String readLine = new BufferedReader(new InputStreamReader(inputStream, Charset.forName("UTF-8"))).readLine();
            try {
                Matcher matcher = f16145a.matcher(readLine);
                if (matcher.matches()) {
                    String group = matcher.group(1);
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US);
                    simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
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
    /* renamed from: com.google.android.exoplayer2.source.dash.c$f */
    /* loaded from: classes.dex */
    final class C2316f implements LoaderErrorThrower {
        C2316f() {
        }

        @Override // com.google.android.exoplayer2.upstream.LoaderErrorThrower
        /* renamed from: a */
        public void mo20438a() throws IOException {
            DashMediaSource.this.f16123x.mo20438a();
            m21924b();
        }

        @Override // com.google.android.exoplayer2.upstream.LoaderErrorThrower
        /* renamed from: a */
        public void mo20437a(int i) throws IOException {
            DashMediaSource.this.f16123x.mo20437a(i);
            m21924b();
        }

        /* renamed from: b */
        private void m21924b() throws IOException {
            if (DashMediaSource.this.f16124y != null) {
                throw DashMediaSource.this.f16124y;
            }
        }
    }
}
