package com.google.android.exoplayer2.source.dash;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import android.support.annotation.AbstractC0209ag;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import com.google.android.exoplayer2.AbstractC5959af;
import com.google.android.exoplayer2.AbstractC6242i;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.C6240h;
import com.google.android.exoplayer2.C6256m;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.source.AbstractC6402c;
import com.google.android.exoplayer2.source.AbstractC6466g;
import com.google.android.exoplayer2.source.AbstractC6539r;
import com.google.android.exoplayer2.source.AbstractC6541s;
import com.google.android.exoplayer2.source.AbstractC6568t;
import com.google.android.exoplayer2.source.C6517i;
import com.google.android.exoplayer2.source.ads.AdsMediaSource;
import com.google.android.exoplayer2.source.dash.AbstractC6428b;
import com.google.android.exoplayer2.source.dash.C6456j;
import com.google.android.exoplayer2.source.dash.p205a.C6406a;
import com.google.android.exoplayer2.source.dash.p205a.C6407b;
import com.google.android.exoplayer2.source.dash.p205a.C6408c;
import com.google.android.exoplayer2.source.dash.p205a.C6412f;
import com.google.android.exoplayer2.source.dash.p205a.C6427m;
import com.google.android.exoplayer2.upstream.AbstractC6750b;
import com.google.android.exoplayer2.upstream.AbstractC6782h;
import com.google.android.exoplayer2.upstream.AbstractC6798s;
import com.google.android.exoplayer2.upstream.C6800t;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.C6812ad;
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
import org.slf4j.Marker;

/* renamed from: com.google.android.exoplayer2.source.dash.d */
/* loaded from: classes4.dex */
public final class C6437d extends AbstractC6402c {

    /* renamed from: a */
    public static final int f20238a = 3;

    /* renamed from: b */
    public static final long f20239b = -1;

    /* renamed from: c */
    public static final long f20240c = 30000;

    /* renamed from: d */
    private static final int f20241d = 5000;

    /* renamed from: e */
    private static final long f20242e = 5000000;

    /* renamed from: f */
    private static final String f20243f = "DashMediaSource";

    /* renamed from: A */
    private Uri f20244A;

    /* renamed from: B */
    private Uri f20245B;

    /* renamed from: C */
    private C6407b f20246C;

    /* renamed from: D */
    private boolean f20247D;

    /* renamed from: E */
    private long f20248E;

    /* renamed from: F */
    private long f20249F;

    /* renamed from: G */
    private long f20250G;

    /* renamed from: H */
    private int f20251H;

    /* renamed from: I */
    private long f20252I;

    /* renamed from: J */
    private boolean f20253J;

    /* renamed from: K */
    private int f20254K;

    /* renamed from: g */
    private final boolean f20255g;

    /* renamed from: h */
    private final AbstractC6782h.AbstractC6783a f20256h;

    /* renamed from: i */
    private final AbstractC6428b.AbstractC6429a f20257i;

    /* renamed from: j */
    private final AbstractC6466g f20258j;

    /* renamed from: k */
    private final int f20259k;

    /* renamed from: l */
    private final long f20260l;

    /* renamed from: m */
    private final AbstractC6568t.C6569a f20261m;

    /* renamed from: n */
    private final C6800t.AbstractC6801a<? extends C6407b> f20262n;

    /* renamed from: o */
    private final C6444e f20263o;

    /* renamed from: p */
    private final Object f20264p;

    /* renamed from: q */
    private final SparseArray<C6434c> f20265q;

    /* renamed from: r */
    private final Runnable f20266r;

    /* renamed from: s */
    private final Runnable f20267s;

    /* renamed from: t */
    private final C6456j.AbstractC6458b f20268t;

    /* renamed from: u */
    private final AbstractC6798s f20269u;
    @AbstractC0209ag

    /* renamed from: v */
    private final Object f20270v;

    /* renamed from: w */
    private AbstractC6782h f20271w;

    /* renamed from: x */
    private Loader f20272x;

    /* renamed from: y */
    private IOException f20273y;

    /* renamed from: z */
    private Handler f20274z;

    static {
        C6256m.m50023a("goog.exo.dash");
    }

    /* renamed from: com.google.android.exoplayer2.source.dash.d$c */
    /* loaded from: classes4.dex */
    public static final class C6442c implements AdsMediaSource.AbstractC6394d {

        /* renamed from: a */
        private final AbstractC6428b.AbstractC6429a f20286a;
        @AbstractC0209ag

        /* renamed from: b */
        private final AbstractC6782h.AbstractC6783a f20287b;
        @AbstractC0209ag

        /* renamed from: c */
        private C6800t.AbstractC6801a<? extends C6407b> f20288c;

        /* renamed from: g */
        private boolean f20292g;
        @AbstractC0209ag

        /* renamed from: h */
        private Object f20293h;

        /* renamed from: e */
        private int f20290e = 3;

        /* renamed from: f */
        private long f20291f = -1;

        /* renamed from: d */
        private AbstractC6466g f20289d = new C6517i();

        public C6442c(AbstractC6428b.AbstractC6429a aVar, @AbstractC0209ag AbstractC6782h.AbstractC6783a aVar2) {
            this.f20286a = (AbstractC6428b.AbstractC6429a) C6808a.m47828a(aVar);
            this.f20287b = aVar2;
        }

        /* renamed from: a */
        public C6442c m49353a(Object obj) {
            C6808a.m47822b(!this.f20292g);
            this.f20293h = obj;
            return this;
        }

        /* renamed from: a */
        public C6442c m49361a(int i) {
            C6808a.m47822b(!this.f20292g);
            this.f20290e = i;
            return this;
        }

        /* renamed from: a */
        public C6442c m49360a(long j) {
            C6808a.m47822b(!this.f20292g);
            this.f20291f = j;
            return this;
        }

        /* renamed from: a */
        public C6442c m49354a(C6800t.AbstractC6801a<? extends C6407b> aVar) {
            C6808a.m47822b(!this.f20292g);
            this.f20288c = (C6800t.AbstractC6801a) C6808a.m47828a(aVar);
            return this;
        }

        /* renamed from: a */
        public C6442c m49355a(AbstractC6466g gVar) {
            C6808a.m47822b(!this.f20292g);
            this.f20289d = (AbstractC6466g) C6808a.m47828a(gVar);
            return this;
        }

        /* renamed from: a */
        public C6437d m49357a(C6407b bVar) {
            C6808a.m47824a(!bVar.f20118d);
            this.f20292g = true;
            return new C6437d(bVar, null, null, null, this.f20286a, this.f20289d, this.f20290e, this.f20291f, this.f20293h);
        }

        @Deprecated
        /* renamed from: a */
        public C6437d m49356a(C6407b bVar, @AbstractC0209ag Handler handler, @AbstractC0209ag AbstractC6568t tVar) {
            C6437d a = m49357a(bVar);
            if (!(handler == null || tVar == null)) {
                a.mo48976a(handler, tVar);
            }
            return a;
        }

        /* renamed from: a */
        public C6437d mo48909b(Uri uri) {
            this.f20292g = true;
            if (this.f20288c == null) {
                this.f20288c = new C6408c();
            }
            return new C6437d(null, (Uri) C6808a.m47828a(uri), this.f20287b, this.f20288c, this.f20286a, this.f20289d, this.f20290e, this.f20291f, this.f20293h);
        }

        @Deprecated
        /* renamed from: a */
        public C6437d m49358a(Uri uri, @AbstractC0209ag Handler handler, @AbstractC0209ag AbstractC6568t tVar) {
            C6437d a = mo48909b(uri);
            if (!(handler == null || tVar == null)) {
                a.mo48976a(handler, tVar);
            }
            return a;
        }

        @Override // com.google.android.exoplayer2.source.ads.AdsMediaSource.AbstractC6394d
        /* renamed from: a */
        public int[] mo48919a() {
            return new int[]{0};
        }
    }

    @Deprecated
    public C6437d(C6407b bVar, AbstractC6428b.AbstractC6429a aVar, Handler handler, AbstractC6568t tVar) {
        this(bVar, aVar, 3, handler, tVar);
    }

    @Deprecated
    public C6437d(C6407b bVar, AbstractC6428b.AbstractC6429a aVar, int i, Handler handler, AbstractC6568t tVar) {
        this(bVar, null, null, null, aVar, new C6517i(), i, -1L, null);
        if (handler != null && tVar != null) {
            mo48976a(handler, tVar);
        }
    }

    @Deprecated
    public C6437d(Uri uri, AbstractC6782h.AbstractC6783a aVar, AbstractC6428b.AbstractC6429a aVar2, Handler handler, AbstractC6568t tVar) {
        this(uri, aVar, aVar2, 3, -1L, handler, tVar);
    }

    @Deprecated
    public C6437d(Uri uri, AbstractC6782h.AbstractC6783a aVar, AbstractC6428b.AbstractC6429a aVar2, int i, long j, Handler handler, AbstractC6568t tVar) {
        this(uri, aVar, new C6408c(), aVar2, i, j, handler, tVar);
    }

    @Deprecated
    public C6437d(Uri uri, AbstractC6782h.AbstractC6783a aVar, C6800t.AbstractC6801a<? extends C6407b> aVar2, AbstractC6428b.AbstractC6429a aVar3, int i, long j, Handler handler, AbstractC6568t tVar) {
        this(null, uri, aVar, aVar2, aVar3, new C6517i(), i, j, null);
        if (handler != null && tVar != null) {
            mo48976a(handler, tVar);
        }
    }

    private C6437d(C6407b bVar, Uri uri, AbstractC6782h.AbstractC6783a aVar, C6800t.AbstractC6801a<? extends C6407b> aVar2, AbstractC6428b.AbstractC6429a aVar3, AbstractC6466g gVar, int i, long j, @AbstractC0209ag Object obj) {
        this.f20244A = uri;
        this.f20246C = bVar;
        this.f20245B = uri;
        this.f20256h = aVar;
        this.f20262n = aVar2;
        this.f20257i = aVar3;
        this.f20259k = i;
        this.f20260l = j;
        this.f20258j = gVar;
        this.f20270v = obj;
        this.f20255g = bVar != null;
        this.f20261m = m49515a((AbstractC6541s.C6542a) null);
        this.f20264p = new Object();
        this.f20265q = new SparseArray<>();
        this.f20268t = new C6441b();
        this.f20252I = C6011c.f17743b;
        if (this.f20255g) {
            C6808a.m47822b(!bVar.f20118d);
            this.f20263o = null;
            this.f20266r = null;
            this.f20267s = null;
            this.f20269u = new AbstractC6798s.C6799a();
            return;
        }
        this.f20263o = new C6444e();
        this.f20269u = new C6445f();
        this.f20266r = new Runnable() { // from class: com.google.android.exoplayer2.source.dash.d.1
            @Override // java.lang.Runnable
            public void run() {
                C6437d.this.m49365e();
            }
        };
        this.f20267s = new Runnable() { // from class: com.google.android.exoplayer2.source.dash.d.2
            @Override // java.lang.Runnable
            public void run() {
                C6437d.this.m49376a(false);
            }
        };
    }

    /* renamed from: a */
    public void m49385a(Uri uri) {
        synchronized (this.f20264p) {
            this.f20245B = uri;
            this.f20244A = uri;
        }
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6402c
    /* renamed from: a */
    public void mo48930a(AbstractC6242i iVar, boolean z) {
        if (this.f20255g) {
            m49376a(false);
            return;
        }
        this.f20271w = this.f20256h.mo47852a();
        this.f20272x = new Loader("Loader:DashMediaSource");
        this.f20274z = new Handler();
        m49365e();
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6541s
    /* renamed from: b */
    public void mo48923b() throws IOException {
        this.f20269u.mo47860a();
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6541s
    /* renamed from: a */
    public AbstractC6539r mo48928a(AbstractC6541s.C6542a aVar, AbstractC6750b bVar) {
        int i = aVar.f20812a;
        C6434c cVar = new C6434c(this.f20254K + i, this.f20246C, i, this.f20257i, this.f20259k, m49514a(aVar, this.f20246C.m49506a(i).f20148b), this.f20250G, this.f20269u, bVar, this.f20258j, this.f20268t);
        this.f20265q.put(cVar.f20208a, cVar);
        return cVar;
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6541s
    /* renamed from: a */
    public void mo48929a(AbstractC6539r rVar) {
        C6434c cVar = (C6434c) rVar;
        cVar.m49391f();
        this.f20265q.remove(cVar.f20208a);
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6402c
    /* renamed from: a */
    public void mo48931a() {
        this.f20247D = false;
        this.f20271w = null;
        Loader loader = this.f20272x;
        if (loader != null) {
            loader.m48070d();
            this.f20272x = null;
        }
        this.f20248E = 0L;
        this.f20249F = 0L;
        this.f20246C = this.f20255g ? this.f20246C : null;
        this.f20245B = this.f20244A;
        this.f20273y = null;
        Handler handler = this.f20274z;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f20274z = null;
        }
        this.f20250G = 0L;
        this.f20251H = 0;
        this.f20252I = C6011c.f17743b;
        this.f20253J = false;
        this.f20254K = 0;
        this.f20265q.clear();
    }

    /* renamed from: c */
    void m49370c() {
        this.f20274z.removeCallbacks(this.f20267s);
        m49365e();
    }

    /* renamed from: d */
    void m49366d() {
        this.f20253J = true;
    }

    /* renamed from: a */
    void m49386a(long j) {
        long j2 = this.f20252I;
        if (j2 == C6011c.f17743b || j2 < j) {
            this.f20252I = j;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b5  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void m49380a(com.google.android.exoplayer2.upstream.C6800t<com.google.android.exoplayer2.source.dash.p205a.C6407b> r11, long r12, long r14) {
        /*
            Method dump skipped, instructions count: 257
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.dash.C6437d.m49380a(com.google.android.exoplayer2.upstream.t, long, long):void");
    }

    /* renamed from: a */
    int m49379a(C6800t<C6407b> tVar, long j, long j2, IOException iOException) {
        boolean z = iOException instanceof ParserException;
        this.f20261m.m48860a(tVar.f22439a, tVar.f22440b, j, j2, tVar.m47854d(), iOException, z);
        return z ? 3 : 0;
    }

    /* renamed from: b */
    void m49372b(C6800t<Long> tVar, long j, long j2) {
        this.f20261m.m48861a(tVar.f22439a, tVar.f22440b, j, j2, tVar.m47854d());
        m49375b(tVar.m47855c().longValue() - j);
    }

    /* renamed from: b */
    int m49371b(C6800t<Long> tVar, long j, long j2, IOException iOException) {
        this.f20261m.m48860a(tVar.f22439a, tVar.f22440b, j, j2, tVar.m47854d(), iOException, true);
        m49377a(iOException);
        return 2;
    }

    /* renamed from: c */
    void m49367c(C6800t<?> tVar, long j, long j2) {
        this.f20261m.m48855b(tVar.f22439a, tVar.f22440b, j, j2, tVar.m47854d());
    }

    /* renamed from: a */
    private void m49384a(C6427m mVar) {
        String str = mVar.f20200a;
        if (C6812ad.m47778a((Object) str, (Object) "urn:mpeg:dash:utc:direct:2014") || C6812ad.m47778a((Object) str, (Object) "urn:mpeg:dash:utc:direct:2012")) {
            m49374b(mVar);
        } else if (C6812ad.m47778a((Object) str, (Object) "urn:mpeg:dash:utc:http-iso:2014") || C6812ad.m47778a((Object) str, (Object) "urn:mpeg:dash:utc:http-iso:2012")) {
            m49383a(mVar, new C6443d());
        } else if (C6812ad.m47778a((Object) str, (Object) "urn:mpeg:dash:utc:http-xsdate:2014") || C6812ad.m47778a((Object) str, (Object) "urn:mpeg:dash:utc:http-xsdate:2012")) {
            m49383a(mVar, new C6448i());
        } else {
            m49377a(new IOException("Unsupported UTC timing scheme"));
        }
    }

    /* renamed from: b */
    private void m49374b(C6427m mVar) {
        try {
            m49375b(C6812ad.m47731g(mVar.f20201b) - this.f20249F);
        } catch (ParserException e) {
            m49377a(e);
        }
    }

    /* renamed from: a */
    private void m49383a(C6427m mVar, C6800t.AbstractC6801a<Long> aVar) {
        m49378a(new C6800t(this.f20271w, Uri.parse(mVar.f20201b), 5, aVar), new C6447h(), 1);
    }

    /* renamed from: b */
    private void m49375b(long j) {
        this.f20250G = j;
        m49376a(true);
    }

    /* renamed from: a */
    private void m49377a(IOException iOException) {
        Log.e(f20243f, "Failed to resolve UtcTiming element.", iOException);
        m49376a(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m49376a(boolean z) {
        long j;
        boolean z2;
        long j2;
        long j3;
        for (int i = 0; i < this.f20265q.size(); i++) {
            int keyAt = this.f20265q.keyAt(i);
            if (keyAt >= this.f20254K) {
                this.f20265q.valueAt(i).m49405a(this.f20246C, keyAt - this.f20254K);
            }
        }
        int a = this.f20246C.m49507a() - 1;
        C6446g a2 = C6446g.m49347a(this.f20246C.m49506a(0), this.f20246C.m49502c(0));
        C6446g a3 = C6446g.m49347a(this.f20246C.m49506a(a), this.f20246C.m49502c(a));
        long j4 = a2.f20298b;
        long j5 = a3.f20299c;
        if (!this.f20246C.f20118d || a3.f20297a) {
            j = j4;
            z2 = false;
        } else {
            j5 = Math.min((m49363g() - C6011c.m50781b(this.f20246C.f20115a)) - C6011c.m50781b(this.f20246C.m49506a(a).f20148b), j5);
            if (this.f20246C.f20120f != C6011c.f17743b) {
                long b = j5 - C6011c.m50781b(this.f20246C.f20120f);
                while (b < 0 && a > 0) {
                    a--;
                    b += this.f20246C.m49502c(a);
                }
                if (a == 0) {
                    j3 = Math.max(j4, b);
                } else {
                    j3 = this.f20246C.m49502c(0);
                }
                j4 = j3;
            }
            j = j4;
            z2 = true;
        }
        long j6 = j5 - j;
        for (int i2 = 0; i2 < this.f20246C.m49507a() - 1; i2++) {
            j6 += this.f20246C.m49502c(i2);
        }
        if (this.f20246C.f20118d) {
            long j7 = this.f20260l;
            if (j7 == -1) {
                j7 = this.f20246C.f20121g != C6011c.f17743b ? this.f20246C.f20121g : 30000L;
            }
            long b2 = j6 - C6011c.m50781b(j7);
            if (b2 < f20242e) {
                b2 = Math.min((long) f20242e, j6 / 2);
            }
            j2 = b2;
        } else {
            j2 = 0;
        }
        m49516a(new C6440a(this.f20246C.f20115a, this.f20246C.f20115a + this.f20246C.m49506a(0).f20148b + C6011c.m50783a(j), this.f20254K, j, j6, j2, this.f20246C, this.f20270v), this.f20246C);
        if (!this.f20255g) {
            this.f20274z.removeCallbacks(this.f20267s);
            if (z2) {
                this.f20274z.postDelayed(this.f20267s, C6240h.f19327a);
            }
            if (this.f20247D) {
                m49365e();
            } else if (z && this.f20246C.f20118d && this.f20246C.f20119e != C6011c.f17743b) {
                long j8 = this.f20246C.f20119e;
                if (j8 == 0) {
                    j8 = 5000;
                }
                m49369c(Math.max(0L, (this.f20248E + j8) - SystemClock.elapsedRealtime()));
            }
        }
    }

    /* renamed from: c */
    private void m49369c(long j) {
        this.f20274z.postDelayed(this.f20266r, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m49365e() {
        Uri uri;
        this.f20274z.removeCallbacks(this.f20266r);
        if (this.f20272x.m48073b()) {
            this.f20247D = true;
            return;
        }
        synchronized (this.f20264p) {
            uri = this.f20245B;
        }
        this.f20247D = false;
        m49378a(new C6800t(this.f20271w, uri, 4, this.f20262n), this.f20263o, this.f20259k);
    }

    /* renamed from: f */
    private long m49364f() {
        return Math.min((this.f20251H - 1) * 1000, 5000);
    }

    /* renamed from: a */
    private <T> void m49378a(C6800t<T> tVar, Loader.AbstractC6739a<C6800t<T>> aVar, int i) {
        this.f20261m.m48862a(tVar.f22439a, tVar.f22440b, this.f20272x.m48078a(tVar, aVar, i));
    }

    /* renamed from: g */
    private long m49363g() {
        if (this.f20250G != 0) {
            return C6011c.m50781b(SystemClock.elapsedRealtime() + this.f20250G);
        }
        return C6011c.m50781b(System.currentTimeMillis());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.dash.d$g */
    /* loaded from: classes4.dex */
    public static final class C6446g {

        /* renamed from: a */
        public final boolean f20297a;

        /* renamed from: b */
        public final long f20298b;

        /* renamed from: c */
        public final long f20299c;

        /* renamed from: a */
        public static C6446g m49347a(C6412f fVar, long j) {
            boolean z;
            int i;
            boolean z2;
            C6412f fVar2 = fVar;
            int size = fVar2.f20149c.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                int i4 = fVar2.f20149c.get(i3).f20111c;
                if (i4 == 1 || i4 == 2) {
                    z = true;
                    break;
                }
            }
            z = false;
            long j2 = Long.MAX_VALUE;
            int i5 = 0;
            boolean z3 = false;
            boolean z4 = false;
            long j3 = 0;
            while (i5 < size) {
                C6406a aVar = fVar2.f20149c.get(i5);
                if (!z || aVar.f20111c != 3) {
                    AbstractC6449e e = aVar.f20112d.get(i2).mo49437e();
                    if (e == null) {
                        return new C6446g(true, 0L, j);
                    }
                    boolean b = e.mo49331b() | z4;
                    int c = e.mo49328c(j);
                    if (c == 0) {
                        i = size;
                        z2 = z;
                        z4 = b;
                        z3 = true;
                        j3 = 0;
                        j2 = 0;
                    } else {
                        if (!z3) {
                            z2 = z;
                            long a = e.mo49334a();
                            i = size;
                            long max = Math.max(j3, e.mo49333a(a));
                            if (c != -1) {
                                long j4 = (a + c) - 1;
                                j3 = max;
                                j2 = Math.min(j2, e.mo49333a(j4) + e.mo49329b(j4, j));
                            } else {
                                j3 = max;
                            }
                        } else {
                            i = size;
                            z2 = z;
                        }
                        z4 = b;
                    }
                } else {
                    i = size;
                    z2 = z;
                }
                i5++;
                i2 = 0;
                fVar2 = fVar;
                z = z2;
                size = i;
            }
            return new C6446g(z4, j3, j2);
        }

        private C6446g(boolean z, long j, long j2) {
            this.f20297a = z;
            this.f20298b = j;
            this.f20299c = j2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.dash.d$a */
    /* loaded from: classes4.dex */
    public static final class C6440a extends AbstractC5959af {

        /* renamed from: b */
        private final long f20277b;

        /* renamed from: c */
        private final long f20278c;

        /* renamed from: d */
        private final int f20279d;

        /* renamed from: e */
        private final long f20280e;

        /* renamed from: f */
        private final long f20281f;

        /* renamed from: g */
        private final long f20282g;

        /* renamed from: h */
        private final C6407b f20283h;
        @AbstractC0209ag

        /* renamed from: i */
        private final Object f20284i;

        @Override // com.google.android.exoplayer2.AbstractC5959af
        /* renamed from: b */
        public int mo48984b() {
            return 1;
        }

        public C6440a(long j, long j2, int i, long j3, long j4, long j5, C6407b bVar, @AbstractC0209ag Object obj) {
            this.f20277b = j;
            this.f20278c = j2;
            this.f20279d = i;
            this.f20280e = j3;
            this.f20281f = j4;
            this.f20282g = j5;
            this.f20283h = bVar;
            this.f20284i = obj;
        }

        @Override // com.google.android.exoplayer2.AbstractC5959af
        /* renamed from: c */
        public int mo48981c() {
            return this.f20283h.m49507a();
        }

        @Override // com.google.android.exoplayer2.AbstractC5959af
        /* renamed from: a */
        public AbstractC5959af.C5961a mo48994a(int i, AbstractC5959af.C5961a aVar, boolean z) {
            C6808a.m47829a(i, 0, this.f20283h.m49507a());
            Integer num = null;
            String str = z ? this.f20283h.m49506a(i).f20147a : null;
            if (z) {
                num = Integer.valueOf(this.f20279d + C6808a.m47829a(i, 0, this.f20283h.m49507a()));
            }
            return aVar.m51019a(str, num, 0, this.f20283h.m49502c(i), C6011c.m50781b(this.f20283h.m49506a(i).f20148b - this.f20283h.m49506a(0).f20148b) - this.f20280e);
        }

        @Override // com.google.android.exoplayer2.AbstractC5959af
        /* renamed from: a */
        public AbstractC5959af.C5962b mo48993a(int i, AbstractC5959af.C5962b bVar, boolean z, long j) {
            C6808a.m47829a(i, 0, 1);
            return bVar.m51005a(z ? this.f20284i : null, this.f20277b, this.f20278c, true, this.f20283h.f20118d, m49362a(j), this.f20281f, 0, this.f20283h.m49507a() - 1, this.f20280e);
        }

        @Override // com.google.android.exoplayer2.AbstractC5959af
        /* renamed from: a */
        public int mo48992a(Object obj) {
            int intValue;
            int i;
            if ((obj instanceof Integer) && (intValue = ((Integer) obj).intValue()) >= (i = this.f20279d) && intValue < i + mo48981c()) {
                return intValue - this.f20279d;
            }
            return -1;
        }

        /* renamed from: a */
        private long m49362a(long j) {
            AbstractC6449e e;
            long j2 = this.f20282g;
            if (!this.f20283h.f20118d) {
                return j2;
            }
            if (j > 0) {
                j2 += j;
                if (j2 > this.f20281f) {
                    return C6011c.f17743b;
                }
            }
            long j3 = this.f20280e + j2;
            long c = this.f20283h.m49502c(0);
            int i = 0;
            while (i < this.f20283h.m49507a() - 1 && j3 >= c) {
                j3 -= c;
                i++;
                c = this.f20283h.m49502c(i);
            }
            C6412f a = this.f20283h.m49506a(i);
            int a2 = a.m49447a(2);
            return (a2 == -1 || (e = a.f20149c.get(a2).f20112d.get(0).mo49437e()) == null || e.mo49328c(c) == 0) ? j2 : (j2 + e.mo49333a(e.mo49332a(j3, c))) - j3;
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.dash.d$b */
    /* loaded from: classes4.dex */
    private final class C6441b implements C6456j.AbstractC6458b {
        private C6441b() {
        }

        @Override // com.google.android.exoplayer2.source.dash.C6456j.AbstractC6458b
        /* renamed from: a */
        public void mo49287a() {
            C6437d.this.m49370c();
        }

        @Override // com.google.android.exoplayer2.source.dash.C6456j.AbstractC6458b
        /* renamed from: a */
        public void mo49286a(long j) {
            C6437d.this.m49386a(j);
        }

        @Override // com.google.android.exoplayer2.source.dash.C6456j.AbstractC6458b
        /* renamed from: b */
        public void mo49285b() {
            C6437d.this.m49366d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.dash.d$e */
    /* loaded from: classes4.dex */
    public final class C6444e implements Loader.AbstractC6739a<C6800t<C6407b>> {
        private C6444e() {
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo48069a(C6800t<C6407b> tVar, long j, long j2) {
            C6437d.this.m49380a(tVar, j, j2);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo48067a(C6800t<C6407b> tVar, long j, long j2, boolean z) {
            C6437d.this.m49367c(tVar, j, j2);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public int mo48068a(C6800t<C6407b> tVar, long j, long j2, IOException iOException) {
            return C6437d.this.m49379a(tVar, j, j2, iOException);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.dash.d$h */
    /* loaded from: classes4.dex */
    public final class C6447h implements Loader.AbstractC6739a<C6800t<Long>> {
        private C6447h() {
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo48069a(C6800t<Long> tVar, long j, long j2) {
            C6437d.this.m49372b(tVar, j, j2);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo48067a(C6800t<Long> tVar, long j, long j2, boolean z) {
            C6437d.this.m49367c(tVar, j, j2);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public int mo48068a(C6800t<Long> tVar, long j, long j2, IOException iOException) {
            return C6437d.this.m49371b(tVar, j, j2, iOException);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.dash.d$i */
    /* loaded from: classes4.dex */
    public static final class C6448i implements C6800t.AbstractC6801a<Long> {
        private C6448i() {
        }

        /* renamed from: a */
        public Long mo47853b(Uri uri, InputStream inputStream) throws IOException {
            return Long.valueOf(C6812ad.m47731g(new BufferedReader(new InputStreamReader(inputStream)).readLine()));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.exoplayer2.source.dash.d$d */
    /* loaded from: classes4.dex */
    public static final class C6443d implements C6800t.AbstractC6801a<Long> {

        /* renamed from: a */
        private static final Pattern f20294a = Pattern.compile("(.+?)(Z|((\\+|-|−)(\\d\\d)(:?(\\d\\d))?))");

        C6443d() {
        }

        /* renamed from: a */
        public Long mo47853b(Uri uri, InputStream inputStream) throws IOException {
            String readLine = new BufferedReader(new InputStreamReader(inputStream, Charset.forName("UTF-8"))).readLine();
            try {
                Matcher matcher = f20294a.matcher(readLine);
                if (matcher.matches()) {
                    String group = matcher.group(1);
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US);
                    simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
                    long time = simpleDateFormat.parse(group).getTime();
                    if (!"Z".equals(matcher.group(2))) {
                        long j = Marker.ANY_NON_NULL_MARKER.equals(matcher.group(4)) ? 1L : -1L;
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

    /* renamed from: com.google.android.exoplayer2.source.dash.d$f */
    /* loaded from: classes4.dex */
    final class C6445f implements AbstractC6798s {
        C6445f() {
        }

        @Override // com.google.android.exoplayer2.upstream.AbstractC6798s
        /* renamed from: a */
        public void mo47860a() throws IOException {
            C6437d.this.f20272x.mo47860a();
            m49348b();
        }

        @Override // com.google.android.exoplayer2.upstream.AbstractC6798s
        /* renamed from: a */
        public void mo47859a(int i) throws IOException {
            C6437d.this.f20272x.mo47859a(i);
            m49348b();
        }

        /* renamed from: b */
        private void m49348b() throws IOException {
            if (C6437d.this.f20273y != null) {
                throw C6437d.this.f20273y;
            }
        }
    }
}
