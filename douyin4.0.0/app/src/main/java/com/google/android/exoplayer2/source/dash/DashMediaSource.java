package com.google.android.exoplayer2.source.dash;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2423C;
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
import com.google.android.exoplayer2.source.dash.p190a.AdaptationSet;
import com.google.android.exoplayer2.source.dash.p190a.DashManifest;
import com.google.android.exoplayer2.source.dash.p190a.DashManifestParser;
import com.google.android.exoplayer2.source.dash.p190a.Period;
import com.google.android.exoplayer2.source.dash.p190a.UtcTimingElement;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.upstream.LoaderErrorThrower;
import com.google.android.exoplayer2.upstream.ParsingLoadable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2855ab;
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
    public static final int f18115a = 3;

    /* renamed from: b */
    public static final long f18116b = -1;

    /* renamed from: c */
    public static final long f18117c = 30000;

    /* renamed from: d */
    private static final int f18118d = 5000;

    /* renamed from: e */
    private static final long f18119e = 5000000;

    /* renamed from: f */
    private static final String f18120f = "DashMediaSource";

    /* renamed from: A */
    private Uri f18121A;

    /* renamed from: B */
    private Uri f18122B;

    /* renamed from: C */
    private DashManifest f18123C;

    /* renamed from: D */
    private boolean f18124D;

    /* renamed from: E */
    private long f18125E;

    /* renamed from: F */
    private long f18126F;

    /* renamed from: G */
    private long f18127G;

    /* renamed from: H */
    private int f18128H;

    /* renamed from: I */
    private long f18129I;

    /* renamed from: J */
    private boolean f18130J;

    /* renamed from: K */
    private int f18131K;

    /* renamed from: g */
    private final boolean f18132g;

    /* renamed from: h */
    private final DataSource.AbstractC2848a f18133h;

    /* renamed from: i */
    private final DashChunkSource.AbstractC2669a f18134i;

    /* renamed from: j */
    private final CompositeSequenceableLoaderFactory f18135j;

    /* renamed from: k */
    private final int f18136k;

    /* renamed from: l */
    private final long f18137l;

    /* renamed from: m */
    private final MediaSourceEventListener.C2745a f18138m;

    /* renamed from: n */
    private final ParsingLoadable.AbstractC2853a<? extends DashManifest> f18139n;

    /* renamed from: o */
    private final C2677e f18140o;

    /* renamed from: p */
    private final Object f18141p;

    /* renamed from: q */
    private final SparseArray<DashMediaPeriod> f18142q;

    /* renamed from: r */
    private final Runnable f18143r;

    /* renamed from: s */
    private final Runnable f18144s;

    /* renamed from: t */
    private final PlayerEmsgHandler.AbstractC2685b f18145t;

    /* renamed from: u */
    private final LoaderErrorThrower f18146u;
    @Nullable

    /* renamed from: v */
    private final Object f18147v;

    /* renamed from: w */
    private DataSource f18148w;

    /* renamed from: x */
    private Loader f18149x;

    /* renamed from: y */
    private IOException f18150y;

    /* renamed from: z */
    private Handler f18151z;

    static {
        ExoPlayerLibraryInfo.m25207a("goog.exo.dash");
    }

    /* compiled from: DashMediaSource.java */
    /* renamed from: com.google.android.exoplayer2.source.dash.c$c */
    /* loaded from: classes.dex */
    public static final class C2675c implements AdsMediaSource.AbstractC2656d {

        /* renamed from: a */
        private final DashChunkSource.AbstractC2669a f18163a;
        @Nullable

        /* renamed from: b */
        private final DataSource.AbstractC2848a f18164b;
        @Nullable

        /* renamed from: c */
        private ParsingLoadable.AbstractC2853a<? extends DashManifest> f18165c;

        /* renamed from: g */
        private boolean f18169g;
        @Nullable

        /* renamed from: h */
        private Object f18170h;

        /* renamed from: e */
        private int f18167e = 3;

        /* renamed from: f */
        private long f18168f = -1;

        /* renamed from: d */
        private CompositeSequenceableLoaderFactory f18166d = new DefaultCompositeSequenceableLoaderFactory();

        public C2675c(DashChunkSource.AbstractC2669a aVar, @Nullable DataSource.AbstractC2848a aVar2) {
            this.f18163a = (DashChunkSource.AbstractC2669a) Assertions.m22991a(aVar);
            this.f18164b = aVar2;
        }

        /* renamed from: a */
        public C2675c m24514a(Object obj) {
            Assertions.m22985b(!this.f18169g);
            this.f18170h = obj;
            return this;
        }

        /* renamed from: a */
        public C2675c m24522a(int i) {
            Assertions.m22985b(!this.f18169g);
            this.f18167e = i;
            return this;
        }

        /* renamed from: a */
        public C2675c m24521a(long j) {
            Assertions.m22985b(!this.f18169g);
            this.f18168f = j;
            return this;
        }

        /* renamed from: a */
        public C2675c m24515a(ParsingLoadable.AbstractC2853a<? extends DashManifest> aVar) {
            Assertions.m22985b(!this.f18169g);
            this.f18165c = (ParsingLoadable.AbstractC2853a) Assertions.m22991a(aVar);
            return this;
        }

        /* renamed from: a */
        public C2675c m24516a(CompositeSequenceableLoaderFactory gVar) {
            Assertions.m22985b(!this.f18169g);
            this.f18166d = (CompositeSequenceableLoaderFactory) Assertions.m22991a(gVar);
            return this;
        }

        /* renamed from: a */
        public DashMediaSource m24518a(DashManifest bVar) {
            Assertions.m22987a(!bVar.f18025d);
            this.f18169g = true;
            return new DashMediaSource(bVar, null, null, null, this.f18163a, this.f18166d, this.f18167e, this.f18168f, this.f18170h);
        }

        @Deprecated
        /* renamed from: a */
        public DashMediaSource m24517a(DashManifest bVar, @Nullable Handler handler, @Nullable MediaSourceEventListener tVar) {
            DashMediaSource a = m24518a(bVar);
            if (!(handler == null || tVar == null)) {
                a.mo24136a(handler, tVar);
            }
            return a;
        }

        /* renamed from: a */
        public DashMediaSource mo24069b(Uri uri) {
            this.f18169g = true;
            if (this.f18165c == null) {
                this.f18165c = new DashManifestParser();
            }
            return new DashMediaSource(null, (Uri) Assertions.m22991a(uri), this.f18164b, this.f18165c, this.f18163a, this.f18166d, this.f18167e, this.f18168f, this.f18170h);
        }

        @Deprecated
        /* renamed from: a */
        public DashMediaSource m24519a(Uri uri, @Nullable Handler handler, @Nullable MediaSourceEventListener tVar) {
            DashMediaSource a = mo24069b(uri);
            if (!(handler == null || tVar == null)) {
                a.mo24136a(handler, tVar);
            }
            return a;
        }

        @Override // com.google.android.exoplayer2.source.ads.AdsMediaSource.AbstractC2656d
        /* renamed from: a */
        public int[] mo24079a() {
            return new int[]{0};
        }
    }

    @Deprecated
    public DashMediaSource(DashManifest bVar, DashChunkSource.AbstractC2669a aVar, Handler handler, MediaSourceEventListener tVar) {
        this(bVar, aVar, 3, handler, tVar);
    }

    @Deprecated
    public DashMediaSource(DashManifest bVar, DashChunkSource.AbstractC2669a aVar, int i, Handler handler, MediaSourceEventListener tVar) {
        this(bVar, null, null, null, aVar, new DefaultCompositeSequenceableLoaderFactory(), i, -1L, null);
        if (handler != null && tVar != null) {
            mo24136a(handler, tVar);
        }
    }

    @Deprecated
    public DashMediaSource(Uri uri, DataSource.AbstractC2848a aVar, DashChunkSource.AbstractC2669a aVar2, Handler handler, MediaSourceEventListener tVar) {
        this(uri, aVar, aVar2, 3, -1L, handler, tVar);
    }

    @Deprecated
    public DashMediaSource(Uri uri, DataSource.AbstractC2848a aVar, DashChunkSource.AbstractC2669a aVar2, int i, long j, Handler handler, MediaSourceEventListener tVar) {
        this(uri, aVar, new DashManifestParser(), aVar2, i, j, handler, tVar);
    }

    @Deprecated
    public DashMediaSource(Uri uri, DataSource.AbstractC2848a aVar, ParsingLoadable.AbstractC2853a<? extends DashManifest> aVar2, DashChunkSource.AbstractC2669a aVar3, int i, long j, Handler handler, MediaSourceEventListener tVar) {
        this(null, uri, aVar, aVar2, aVar3, new DefaultCompositeSequenceableLoaderFactory(), i, j, null);
        if (handler != null && tVar != null) {
            mo24136a(handler, tVar);
        }
    }

    private DashMediaSource(DashManifest bVar, Uri uri, DataSource.AbstractC2848a aVar, ParsingLoadable.AbstractC2853a<? extends DashManifest> aVar2, DashChunkSource.AbstractC2669a aVar3, CompositeSequenceableLoaderFactory gVar, int i, long j, @Nullable Object obj) {
        this.f18121A = uri;
        this.f18123C = bVar;
        this.f18122B = uri;
        this.f18133h = aVar;
        this.f18139n = aVar2;
        this.f18134i = aVar3;
        this.f18136k = i;
        this.f18137l = j;
        this.f18135j = gVar;
        this.f18147v = obj;
        this.f18132g = bVar != null;
        this.f18138m = m24676a((MediaSource.C2729a) null);
        this.f18141p = new Object();
        this.f18142q = new SparseArray<>();
        this.f18145t = new C2674b();
        this.f18129I = C2423C.f15137b;
        if (this.f18132g) {
            Assertions.m22985b(!bVar.f18025d);
            this.f18140o = null;
            this.f18143r = null;
            this.f18144s = null;
            this.f18146u = new LoaderErrorThrower.C2852a();
            return;
        }
        this.f18140o = new C2677e();
        this.f18146u = new C2678f();
        this.f18143r = new Runnable() { // from class: com.google.android.exoplayer2.source.dash.c.1
            @Override // java.lang.Runnable
            public void run() {
                DashMediaSource.this.m24526e();
            }
        };
        this.f18144s = new Runnable() { // from class: com.google.android.exoplayer2.source.dash.c.2
            @Override // java.lang.Runnable
            public void run() {
                DashMediaSource.this.m24537a(false);
            }
        };
    }

    /* renamed from: a */
    public void m24546a(Uri uri) {
        synchronized (this.f18141p) {
            this.f18122B = uri;
            this.f18121A = uri;
        }
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: a */
    public void mo24090a(ExoPlayer hVar, boolean z) {
        if (this.f18132g) {
            m24537a(false);
            return;
        }
        this.f18148w = this.f18133h.mo23015a();
        this.f18149x = new Loader("Loader:DashMediaSource");
        this.f18151z = new Handler();
        m24526e();
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: b */
    public void mo24083b() throws IOException {
        this.f18146u.mo23023a();
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public MediaPeriod mo24088a(MediaSource.C2729a aVar, Allocator bVar) {
        int i = aVar.f18689a;
        DashMediaPeriod dashMediaPeriod = new DashMediaPeriod(this.f18131K + i, this.f18123C, i, this.f18134i, this.f18136k, m24675a(aVar, this.f18123C.m24644a(i).f18055b), this.f18127G, this.f18146u, bVar, this.f18135j, this.f18145t);
        this.f18142q.put(dashMediaPeriod.f17980a, dashMediaPeriod);
        return dashMediaPeriod;
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public void mo24089a(MediaPeriod rVar) {
        DashMediaPeriod dashMediaPeriod = (DashMediaPeriod) rVar;
        dashMediaPeriod.m24650f();
        this.f18142q.remove(dashMediaPeriod.f17980a);
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: a */
    public void mo24091a() {
        this.f18124D = false;
        this.f18148w = null;
        Loader loader = this.f18149x;
        if (loader != null) {
            loader.m23224d();
            this.f18149x = null;
        }
        this.f18125E = 0L;
        this.f18126F = 0L;
        this.f18123C = this.f18132g ? this.f18123C : null;
        this.f18122B = this.f18121A;
        this.f18150y = null;
        Handler handler = this.f18151z;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f18151z = null;
        }
        this.f18127G = 0L;
        this.f18128H = 0;
        this.f18129I = C2423C.f15137b;
        this.f18130J = false;
        this.f18131K = 0;
        this.f18142q.clear();
    }

    /* renamed from: c */
    void m24531c() {
        this.f18151z.removeCallbacks(this.f18144s);
        m24526e();
    }

    /* renamed from: d */
    void m24527d() {
        this.f18130J = true;
    }

    /* renamed from: a */
    void m24547a(long j) {
        long j2 = this.f18129I;
        if (j2 == C2423C.f15137b || j2 < j) {
            this.f18129I = j;
        }
    }

    /* renamed from: a */
    void m24541a(ParsingLoadable<DashManifest> sVar, long j, long j2) {
        boolean z;
        this.f18138m.m24021a(sVar.f20316a, sVar.f20317b, j, j2, sVar.m23017d());
        DashManifest c = sVar.m23018c();
        DashManifest bVar = this.f18123C;
        int a = bVar == null ? 0 : bVar.m24645a();
        long j3 = c.m24644a(0).f18055b;
        int i = 0;
        while (i < a && this.f18123C.m24644a(i).f18055b < j3) {
            i++;
        }
        if (c.f18025d) {
            if (a - i > c.m24645a()) {
                Log.w(f18120f, "Loaded out of sync manifest");
                z = true;
            } else if (this.f18130J || (this.f18129I != C2423C.f15137b && c.f18029h * 1000 <= this.f18129I)) {
                Log.w(f18120f, "Loaded stale dynamic manifest: " + c.f18029h + ", " + this.f18130J + ", " + this.f18129I);
                z = true;
            } else {
                z = false;
            }
            if (z) {
                int i2 = this.f18128H;
                this.f18128H = i2 + 1;
                if (i2 < this.f18136k) {
                    m24530c(m24525f());
                    return;
                } else {
                    this.f18150y = new DashManifestStaleException();
                    return;
                }
            } else {
                this.f18128H = 0;
            }
        }
        this.f18123C = c;
        this.f18124D &= this.f18123C.f18025d;
        this.f18125E = j - j2;
        this.f18126F = j;
        if (this.f18123C.f18031j != null) {
            synchronized (this.f18141p) {
                if (sVar.f20316a.f20028c == this.f18122B) {
                    this.f18122B = this.f18123C.f18031j;
                }
            }
        }
        if (a != 0) {
            this.f18131K += i;
            m24537a(true);
        } else if (this.f18123C.f18030i != null) {
            m24545a(this.f18123C.f18030i);
        } else {
            m24537a(true);
        }
    }

    /* renamed from: a */
    int m24540a(ParsingLoadable<DashManifest> sVar, long j, long j2, IOException iOException) {
        boolean z = iOException instanceof ParserException;
        this.f18138m.m24020a(sVar.f20316a, sVar.f20317b, j, j2, sVar.m23017d(), iOException, z);
        return z ? 3 : 0;
    }

    /* renamed from: b */
    void m24533b(ParsingLoadable<Long> sVar, long j, long j2) {
        this.f18138m.m24021a(sVar.f20316a, sVar.f20317b, j, j2, sVar.m23017d());
        m24536b(sVar.m23018c().longValue() - j);
    }

    /* renamed from: b */
    int m24532b(ParsingLoadable<Long> sVar, long j, long j2, IOException iOException) {
        this.f18138m.m24020a(sVar.f20316a, sVar.f20317b, j, j2, sVar.m23017d(), iOException, true);
        m24538a(iOException);
        return 2;
    }

    /* renamed from: c */
    void m24528c(ParsingLoadable<?> sVar, long j, long j2) {
        this.f18138m.m24015b(sVar.f20316a, sVar.f20317b, j, j2, sVar.m23017d());
    }

    /* renamed from: a */
    private void m24545a(UtcTimingElement mVar) {
        String str = mVar.f18107a;
        if (C2855ab.m22955a((Object) str, (Object) "urn:mpeg:dash:utc:direct:2014") || C2855ab.m22955a((Object) str, (Object) "urn:mpeg:dash:utc:direct:2012")) {
            m24535b(mVar);
        } else if (C2855ab.m22955a((Object) str, (Object) "urn:mpeg:dash:utc:http-iso:2014") || C2855ab.m22955a((Object) str, (Object) "urn:mpeg:dash:utc:http-iso:2012")) {
            m24544a(mVar, new C2676d());
        } else if (C2855ab.m22955a((Object) str, (Object) "urn:mpeg:dash:utc:http-xsdate:2014") || C2855ab.m22955a((Object) str, (Object) "urn:mpeg:dash:utc:http-xsdate:2012")) {
            m24544a(mVar, new C2681i());
        } else {
            m24538a(new IOException("Unsupported UTC timing scheme"));
        }
    }

    /* renamed from: b */
    private void m24535b(UtcTimingElement mVar) {
        try {
            m24536b(C2855ab.m22908g(mVar.f18108b) - this.f18126F);
        } catch (ParserException e) {
            m24538a(e);
        }
    }

    /* renamed from: a */
    private void m24544a(UtcTimingElement mVar, ParsingLoadable.AbstractC2853a<Long> aVar) {
        m24539a(new ParsingLoadable(this.f18148w, Uri.parse(mVar.f18108b), 5, aVar), new C2680h(), 1);
    }

    /* renamed from: b */
    private void m24536b(long j) {
        this.f18127G = j;
        m24537a(true);
    }

    /* renamed from: a */
    private void m24538a(IOException iOException) {
        Log.e(f18120f, "Failed to resolve UtcTiming element.", iOException);
        m24537a(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m24537a(boolean z) {
        boolean z2;
        long j;
        for (int i = 0; i < this.f18142q.size(); i++) {
            int keyAt = this.f18142q.keyAt(i);
            if (keyAt >= this.f18131K) {
                this.f18142q.valueAt(i).m24663a(this.f18123C, keyAt - this.f18131K);
            }
        }
        int a = this.f18123C.m24645a() - 1;
        C2679g a2 = C2679g.m24508a(this.f18123C.m24644a(0), this.f18123C.m24640c(0));
        C2679g a3 = C2679g.m24508a(this.f18123C.m24644a(a), this.f18123C.m24640c(a));
        long j2 = a2.f18175b;
        long j3 = a3.f18176c;
        if (!this.f18123C.f18025d || a3.f18174a) {
            j2 = j2;
            z2 = false;
        } else {
            j3 = Math.min((m24524g() - C2423C.m26389b(this.f18123C.f18022a)) - C2423C.m26389b(this.f18123C.m24644a(a).f18055b), j3);
            if (this.f18123C.f18027f != C2423C.f15137b) {
                long b = j3 - C2423C.m26389b(this.f18123C.f18027f);
                while (b < 0 && a > 0) {
                    a--;
                    b += this.f18123C.m24640c(a);
                }
                if (a == 0) {
                    j2 = Math.max(j2, b);
                } else {
                    j2 = this.f18123C.m24640c(0);
                }
            }
            z2 = true;
        }
        long j4 = j3 - j2;
        for (int i2 = 0; i2 < this.f18123C.m24645a() - 1; i2++) {
            j4 += this.f18123C.m24640c(i2);
        }
        if (this.f18123C.f18025d) {
            long j5 = this.f18137l;
            if (j5 == -1) {
                j5 = this.f18123C.f18028g != C2423C.f15137b ? this.f18123C.f18028g : 30000L;
            }
            long b2 = j4 - C2423C.m26389b(j5);
            j = b2 < f18119e ? Math.min((long) f18119e, j4 / 2) : b2;
        } else {
            j = 0;
        }
        m24677a(new C2673a(this.f18123C.f18022a, this.f18123C.f18022a + this.f18123C.m24644a(0).f18055b + C2423C.m26391a(j2), this.f18131K, j2, j4, j, this.f18123C, this.f18147v), this.f18123C);
        if (!this.f18132g) {
            this.f18151z.removeCallbacks(this.f18144s);
            if (z2) {
                this.f18151z.postDelayed(this.f18144s, DefaultRenderersFactory.f15193a);
            }
            if (this.f18124D) {
                m24526e();
            } else if (z && this.f18123C.f18025d && this.f18123C.f18026e != C2423C.f15137b) {
                long j6 = this.f18123C.f18026e;
                if (j6 == 0) {
                    j6 = 5000;
                }
                m24530c(Math.max(0L, (this.f18125E + j6) - SystemClock.elapsedRealtime()));
            }
        }
    }

    /* renamed from: c */
    private void m24530c(long j) {
        this.f18151z.postDelayed(this.f18143r, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m24526e() {
        Uri uri;
        this.f18151z.removeCallbacks(this.f18143r);
        if (this.f18149x.m23227b()) {
            this.f18124D = true;
            return;
        }
        synchronized (this.f18141p) {
            uri = this.f18122B;
        }
        this.f18124D = false;
        m24539a(new ParsingLoadable(this.f18148w, uri, 4, this.f18139n), this.f18140o, this.f18136k);
    }

    /* renamed from: f */
    private long m24525f() {
        return Math.min((this.f18128H - 1) * 1000, 5000);
    }

    /* renamed from: a */
    private <T> void m24539a(ParsingLoadable<T> sVar, Loader.AbstractC2836a<ParsingLoadable<T>> aVar, int i) {
        this.f18138m.m24022a(sVar.f20316a, sVar.f20317b, this.f18149x.m23232a(sVar, aVar, i));
    }

    /* renamed from: g */
    private long m24524g() {
        if (this.f18127G != 0) {
            return C2423C.m26389b(SystemClock.elapsedRealtime() + this.f18127G);
        }
        return C2423C.m26389b(System.currentTimeMillis());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DashMediaSource.java */
    /* renamed from: com.google.android.exoplayer2.source.dash.c$g */
    /* loaded from: classes.dex */
    public static final class C2679g {

        /* renamed from: a */
        public final boolean f18174a;

        /* renamed from: b */
        public final long f18175b;

        /* renamed from: c */
        public final long f18176c;

        /* renamed from: a */
        public static C2679g m24508a(Period fVar, long j) {
            boolean z;
            Period fVar2 = fVar;
            int size = fVar2.f18056c.size();
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                int i3 = fVar2.f18056c.get(i2).f18018c;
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
                AdaptationSet aVar = fVar2.f18056c.get(i4);
                if (!z || aVar.f18018c != 3) {
                    DashSegmentIndex e = aVar.f18019d.get(i).mo24575e();
                    if (e == null) {
                        return new C2679g(true, 0L, j);
                    }
                    boolean b = e.mo24492b() | z3;
                    int c = e.mo24489c(j);
                    if (c == 0) {
                        size = size;
                        z = z;
                        z3 = b;
                        z2 = true;
                        j3 = 0;
                        j2 = 0;
                    } else if (!z2) {
                        z = z;
                        long a = e.mo24495a();
                        size = size;
                        long max = Math.max(j3, e.mo24494a(a));
                        if (c != -1) {
                            long j4 = (a + c) - 1;
                            j3 = max;
                            j2 = Math.min(j2, e.mo24494a(j4) + e.mo24490b(j4, j));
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
            return new C2679g(z3, j3, j2);
        }

        private C2679g(boolean z, long j, long j2) {
            this.f18174a = z;
            this.f18175b = j;
            this.f18176c = j2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DashMediaSource.java */
    /* renamed from: com.google.android.exoplayer2.source.dash.c$a */
    /* loaded from: classes.dex */
    public static final class C2673a extends Timeline {

        /* renamed from: b */
        private final long f18154b;

        /* renamed from: c */
        private final long f18155c;

        /* renamed from: d */
        private final int f18156d;

        /* renamed from: e */
        private final long f18157e;

        /* renamed from: f */
        private final long f18158f;

        /* renamed from: g */
        private final long f18159g;

        /* renamed from: h */
        private final DashManifest f18160h;
        @Nullable

        /* renamed from: i */
        private final Object f18161i;

        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: b */
        public int mo24144b() {
            return 1;
        }

        public C2673a(long j, long j2, int i, long j3, long j4, long j5, DashManifest bVar, @Nullable Object obj) {
            this.f18154b = j;
            this.f18155c = j2;
            this.f18156d = i;
            this.f18157e = j3;
            this.f18158f = j4;
            this.f18159g = j5;
            this.f18160h = bVar;
            this.f18161i = obj;
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: c */
        public int mo24141c() {
            return this.f18160h.m24645a();
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: a */
        public Timeline.C2441a mo24154a(int i, Timeline.C2441a aVar, boolean z) {
            Assertions.m22992a(i, 0, this.f18160h.m24645a());
            Integer num = null;
            String str = z ? this.f18160h.m24644a(i).f18054a : null;
            if (z) {
                num = Integer.valueOf(this.f18156d + Assertions.m22992a(i, 0, this.f18160h.m24645a()));
            }
            return aVar.m26238a(str, num, 0, this.f18160h.m24640c(i), C2423C.m26389b(this.f18160h.m24644a(i).f18055b - this.f18160h.m24644a(0).f18055b) - this.f18157e);
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: a */
        public Timeline.C2442b mo24153a(int i, Timeline.C2442b bVar, boolean z, long j) {
            Assertions.m22992a(i, 0, 1);
            return bVar.m26224a(z ? this.f18161i : null, this.f18154b, this.f18155c, true, this.f18160h.f18025d, m24523a(j), this.f18158f, 0, this.f18160h.m24645a() - 1, this.f18157e);
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: a */
        public int mo24152a(Object obj) {
            int intValue;
            int i;
            if ((obj instanceof Integer) && (intValue = ((Integer) obj).intValue()) >= (i = this.f18156d) && intValue < i + mo24141c()) {
                return intValue - this.f18156d;
            }
            return -1;
        }

        /* renamed from: a */
        private long m24523a(long j) {
            DashSegmentIndex e;
            long j2 = this.f18159g;
            if (!this.f18160h.f18025d) {
                return j2;
            }
            if (j > 0) {
                j2 += j;
                if (j2 > this.f18158f) {
                    return C2423C.f15137b;
                }
            }
            long j3 = this.f18157e + j2;
            long c = this.f18160h.m24640c(0);
            int i = 0;
            while (i < this.f18160h.m24645a() - 1 && j3 >= c) {
                j3 -= c;
                i++;
                c = this.f18160h.m24640c(i);
            }
            Period a = this.f18160h.m24644a(i);
            int a2 = a.m24585a(2);
            return (a2 == -1 || (e = a.f18056c.get(a2).f18019d.get(0).mo24575e()) == null || e.mo24489c(c) == 0) ? j2 : (j2 + e.mo24494a(e.mo24493a(j3, c))) - j3;
        }
    }

    /* compiled from: DashMediaSource.java */
    /* renamed from: com.google.android.exoplayer2.source.dash.c$b */
    /* loaded from: classes.dex */
    private final class C2674b implements PlayerEmsgHandler.AbstractC2685b {
        private C2674b() {
        }

        @Override // com.google.android.exoplayer2.source.dash.PlayerEmsgHandler.AbstractC2685b
        /* renamed from: a */
        public void mo24448a() {
            DashMediaSource.this.m24531c();
        }

        @Override // com.google.android.exoplayer2.source.dash.PlayerEmsgHandler.AbstractC2685b
        /* renamed from: a */
        public void mo24447a(long j) {
            DashMediaSource.this.m24547a(j);
        }

        @Override // com.google.android.exoplayer2.source.dash.PlayerEmsgHandler.AbstractC2685b
        /* renamed from: b */
        public void mo24446b() {
            DashMediaSource.this.m24527d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DashMediaSource.java */
    /* renamed from: com.google.android.exoplayer2.source.dash.c$e */
    /* loaded from: classes.dex */
    public final class C2677e implements Loader.AbstractC2836a<ParsingLoadable<DashManifest>> {
        private C2677e() {
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo23223a(ParsingLoadable<DashManifest> sVar, long j, long j2) {
            DashMediaSource.this.m24541a(sVar, j, j2);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo23221a(ParsingLoadable<DashManifest> sVar, long j, long j2, boolean z) {
            DashMediaSource.this.m24528c(sVar, j, j2);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public int mo23222a(ParsingLoadable<DashManifest> sVar, long j, long j2, IOException iOException) {
            return DashMediaSource.this.m24540a(sVar, j, j2, iOException);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DashMediaSource.java */
    /* renamed from: com.google.android.exoplayer2.source.dash.c$h */
    /* loaded from: classes.dex */
    public final class C2680h implements Loader.AbstractC2836a<ParsingLoadable<Long>> {
        private C2680h() {
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo23223a(ParsingLoadable<Long> sVar, long j, long j2) {
            DashMediaSource.this.m24533b(sVar, j, j2);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo23221a(ParsingLoadable<Long> sVar, long j, long j2, boolean z) {
            DashMediaSource.this.m24528c(sVar, j, j2);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public int mo23222a(ParsingLoadable<Long> sVar, long j, long j2, IOException iOException) {
            return DashMediaSource.this.m24532b(sVar, j, j2, iOException);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DashMediaSource.java */
    /* renamed from: com.google.android.exoplayer2.source.dash.c$i */
    /* loaded from: classes.dex */
    public static final class C2681i implements ParsingLoadable.AbstractC2853a<Long> {
        private C2681i() {
        }

        /* renamed from: a */
        public Long mo23016b(Uri uri, InputStream inputStream) throws IOException {
            return Long.valueOf(C2855ab.m22908g(new BufferedReader(new InputStreamReader(inputStream)).readLine()));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DashMediaSource.java */
    /* renamed from: com.google.android.exoplayer2.source.dash.c$d */
    /* loaded from: classes.dex */
    public static final class C2676d implements ParsingLoadable.AbstractC2853a<Long> {

        /* renamed from: a */
        private static final Pattern f18171a = Pattern.compile("(.+?)(Z|((\\+|-|−)(\\d\\d)(:?(\\d\\d))?))");

        C2676d() {
        }

        /* renamed from: a */
        public Long mo23016b(Uri uri, InputStream inputStream) throws IOException {
            String readLine = new BufferedReader(new InputStreamReader(inputStream, Charset.forName("UTF-8"))).readLine();
            try {
                Matcher matcher = f18171a.matcher(readLine);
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
    final class C2678f implements LoaderErrorThrower {
        C2678f() {
        }

        @Override // com.google.android.exoplayer2.upstream.LoaderErrorThrower
        /* renamed from: a */
        public void mo23023a() throws IOException {
            DashMediaSource.this.f18149x.mo23023a();
            m24509b();
        }

        @Override // com.google.android.exoplayer2.upstream.LoaderErrorThrower
        /* renamed from: a */
        public void mo23022a(int i) throws IOException {
            DashMediaSource.this.f18149x.mo23022a(i);
            m24509b();
        }

        /* renamed from: b */
        private void m24509b() throws IOException {
            if (DashMediaSource.this.f18150y != null) {
                throw DashMediaSource.this.f18150y;
            }
        }
    }
}
