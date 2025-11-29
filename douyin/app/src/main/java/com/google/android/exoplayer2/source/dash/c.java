package com.google.android.exoplayer2.source.dash;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.a0;
import com.google.android.exoplayer2.source.ads.AdsMediaSource;
import com.google.android.exoplayer2.source.dash.b;
import com.google.android.exoplayer2.source.dash.i;
import com.google.android.exoplayer2.source.dash.k.m;
import com.google.android.exoplayer2.source.s;
import com.google.android.exoplayer2.source.t;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.upstream.h;
import com.google.android.exoplayer2.upstream.r;
import com.google.android.exoplayer2.upstream.s;
import com.google.android.exoplayer2.util.b0;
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

/* compiled from: DashMediaSource.java */
/* loaded from: classes.dex */
public final class c extends com.google.android.exoplayer2.source.c {
    public static final int Y0 = 3;
    public static final long Z0 = -1;
    public static final long a1 = 30000;
    private static final int b1 = 5000;
    private static final long c1 = 5000000;
    private static final String d1 = "DashMediaSource";
    private final s.a<? extends com.google.android.exoplayer2.source.dash.k.b> A0;
    private final g B0;
    private final Object C0;
    private final SparseArray<DashMediaPeriod> D0;
    private final Runnable E0;
    private final Runnable F0;
    private final i.b G0;
    private final r H0;
    @Nullable
    private final Object I0;
    private com.google.android.exoplayer2.upstream.h J0;
    private Loader K0;
    private IOException L0;
    private Handler M0;
    private Uri N0;
    private Uri O0;
    private com.google.android.exoplayer2.source.dash.k.b P0;
    private boolean Q0;
    private long R0;
    private long S0;
    private long T0;
    private int U0;
    private long V0;
    private boolean W0;
    private int X0;
    private final boolean t0;
    private final h.a u0;
    private final b.a v0;
    private final com.google.android.exoplayer2.source.g w0;
    private final int x0;
    private final long y0;
    private final t.a z0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DashMediaSource.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.q();
        }
    }

    /* compiled from: DashMediaSource.java */
    /* loaded from: classes.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.a(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DashMediaSource.java */
    /* renamed from: com.google.android.exoplayer2.source.dash.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0196c extends a0 {

        /* renamed from: b  reason: collision with root package name */
        private final long f5114b;

        /* renamed from: c  reason: collision with root package name */
        private final long f5115c;

        /* renamed from: d  reason: collision with root package name */
        private final int f5116d;
        private final long e;
        private final long f;
        private final long g;
        private final com.google.android.exoplayer2.source.dash.k.b h;
        @Nullable
        private final Object i;

        public C0196c(long j, long j2, int i, long j3, long j4, long j5, com.google.android.exoplayer2.source.dash.k.b bVar, @Nullable Object obj) {
            this.f5114b = j;
            this.f5115c = j2;
            this.f5116d = i;
            this.e = j3;
            this.f = j4;
            this.g = j5;
            this.h = bVar;
            this.i = obj;
        }

        @Override // com.google.android.exoplayer2.a0
        public int a() {
            return this.h.a();
        }

        @Override // com.google.android.exoplayer2.a0
        public int b() {
            return 1;
        }

        @Override // com.google.android.exoplayer2.a0
        public a0.b a(int i, a0.b bVar, boolean z) {
            com.google.android.exoplayer2.util.a.a(i, 0, this.h.a());
            Integer num = null;
            String str = z ? this.h.a(i).f5169a : null;
            if (z) {
                num = Integer.valueOf(this.f5116d + com.google.android.exoplayer2.util.a.a(i, 0, this.h.a()));
            }
            return bVar.a(str, num, 0, this.h.c(i), C.a(this.h.a(i).f5170b - this.h.a(0).f5170b) - this.e);
        }

        @Override // com.google.android.exoplayer2.a0
        public a0.c a(int i, a0.c cVar, boolean z, long j) {
            com.google.android.exoplayer2.util.a.a(i, 0, 1);
            long a2 = a(j);
            Object obj = z ? this.i : null;
            long j2 = this.f5114b;
            long j3 = this.f5115c;
            com.google.android.exoplayer2.source.dash.k.b bVar = this.h;
            return cVar.a(obj, j2, j3, true, bVar.f5153d, a2, this.f, 0, bVar.a() - 1, this.e);
        }

        @Override // com.google.android.exoplayer2.a0
        public int a(Object obj) {
            int intValue;
            int i;
            if ((obj instanceof Integer) && (intValue = ((Integer) obj).intValue()) >= (i = this.f5116d) && intValue < i + a()) {
                return intValue - this.f5116d;
            }
            return -1;
        }

        private long a(long j) {
            com.google.android.exoplayer2.source.dash.d d2;
            long j2 = this.g;
            if (!this.h.f5153d) {
                return j2;
            }
            if (j > 0) {
                j2 += j;
                if (j2 > this.f) {
                    return C.f4435b;
                }
            }
            long j3 = this.e + j2;
            long c2 = this.h.c(0);
            int i = 0;
            while (i < this.h.a() - 1 && j3 >= c2) {
                j3 -= c2;
                i++;
                c2 = this.h.c(i);
            }
            com.google.android.exoplayer2.source.dash.k.f a2 = this.h.a(i);
            int a3 = a2.a(2);
            return (a3 == -1 || (d2 = a2.f5171c.get(a3).f5148c.get(0).d()) == null || d2.c(c2) == 0) ? j2 : (j2 + d2.a(d2.b(j3, c2))) - j3;
        }
    }

    /* compiled from: DashMediaSource.java */
    /* loaded from: classes.dex */
    private final class d implements i.b {
        private d() {
        }

        @Override // com.google.android.exoplayer2.source.dash.i.b
        public void a() {
            c.this.n();
        }

        @Override // com.google.android.exoplayer2.source.dash.i.b
        public void b() {
            c.this.m();
        }

        /* synthetic */ d(c cVar, a aVar) {
            this();
        }

        @Override // com.google.android.exoplayer2.source.dash.i.b
        public void a(long j) {
            c.this.b(j);
        }
    }

    /* compiled from: DashMediaSource.java */
    /* loaded from: classes.dex */
    public static final class e implements AdsMediaSource.f {

        /* renamed from: a  reason: collision with root package name */
        private final b.a f5118a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private final h.a f5119b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        private s.a<? extends com.google.android.exoplayer2.source.dash.k.b> f5120c;
        private boolean g;
        @Nullable
        private Object h;
        private int e = 3;
        private long f = -1;

        /* renamed from: d  reason: collision with root package name */
        private com.google.android.exoplayer2.source.g f5121d = new com.google.android.exoplayer2.source.i();

        public e(b.a aVar, @Nullable h.a aVar2) {
            this.f5118a = (b.a) com.google.android.exoplayer2.util.a.a(aVar);
            this.f5119b = aVar2;
        }

        @Override // com.google.android.exoplayer2.source.ads.AdsMediaSource.f
        public int[] a() {
            return new int[]{0};
        }

        public e a(Object obj) {
            com.google.android.exoplayer2.util.a.b(!this.g);
            this.h = obj;
            return this;
        }

        public e a(int i) {
            com.google.android.exoplayer2.util.a.b(!this.g);
            this.e = i;
            return this;
        }

        public e a(long j) {
            com.google.android.exoplayer2.util.a.b(!this.g);
            this.f = j;
            return this;
        }

        public e a(s.a<? extends com.google.android.exoplayer2.source.dash.k.b> aVar) {
            com.google.android.exoplayer2.util.a.b(!this.g);
            this.f5120c = (s.a) com.google.android.exoplayer2.util.a.a(aVar);
            return this;
        }

        public e a(com.google.android.exoplayer2.source.g gVar) {
            com.google.android.exoplayer2.util.a.b(!this.g);
            this.f5121d = (com.google.android.exoplayer2.source.g) com.google.android.exoplayer2.util.a.a(gVar);
            return this;
        }

        public c a(com.google.android.exoplayer2.source.dash.k.b bVar) {
            com.google.android.exoplayer2.util.a.a(!bVar.f5153d);
            this.g = true;
            return new c(bVar, null, null, null, this.f5118a, this.f5121d, this.e, this.f, this.h, null);
        }

        @Deprecated
        public c a(com.google.android.exoplayer2.source.dash.k.b bVar, @Nullable Handler handler, @Nullable t tVar) {
            c a2 = a(bVar);
            if (!(handler == null || tVar == null)) {
                a2.a(handler, tVar);
            }
            return a2;
        }

        @Override // com.google.android.exoplayer2.source.ads.AdsMediaSource.f
        public c a(Uri uri) {
            this.g = true;
            if (this.f5120c == null) {
                this.f5120c = new com.google.android.exoplayer2.source.dash.k.c();
            }
            return new c(null, (Uri) com.google.android.exoplayer2.util.a.a(uri), this.f5119b, this.f5120c, this.f5118a, this.f5121d, this.e, this.f, this.h, null);
        }

        @Deprecated
        public c a(Uri uri, @Nullable Handler handler, @Nullable t tVar) {
            c a2 = a(uri);
            if (!(handler == null || tVar == null)) {
                a2.a(handler, tVar);
            }
            return a2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DashMediaSource.java */
    /* loaded from: classes.dex */
    public static final class f implements s.a<Long> {

        /* renamed from: a  reason: collision with root package name */
        private static final Pattern f5122a = Pattern.compile("(.+?)(Z|((\\+|-|−)(\\d\\d)(:?(\\d\\d))?))");

        f() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.android.exoplayer2.upstream.s.a
        public Long a(Uri uri, InputStream inputStream) throws IOException {
            String readLine = new BufferedReader(new InputStreamReader(inputStream, Charset.forName("UTF-8"))).readLine();
            try {
                Matcher matcher = f5122a.matcher(readLine);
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

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DashMediaSource.java */
    /* loaded from: classes.dex */
    public final class g implements Loader.a<s<com.google.android.exoplayer2.source.dash.k.b>> {
        private g() {
        }

        /* synthetic */ g(c cVar, a aVar) {
            this();
        }

        public void a(s<com.google.android.exoplayer2.source.dash.k.b> sVar, long j, long j2) {
            c.this.b(sVar, j, j2);
        }

        public void a(s<com.google.android.exoplayer2.source.dash.k.b> sVar, long j, long j2, boolean z) {
            c.this.a(sVar, j, j2);
        }

        public int a(s<com.google.android.exoplayer2.source.dash.k.b> sVar, long j, long j2, IOException iOException) {
            return c.this.a(sVar, j, j2, iOException);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DashMediaSource.java */
    /* loaded from: classes.dex */
    public static final class i {

        /* renamed from: a  reason: collision with root package name */
        public final boolean f5124a;

        /* renamed from: b  reason: collision with root package name */
        public final long f5125b;

        /* renamed from: c  reason: collision with root package name */
        public final long f5126c;

        private i(boolean z, long j, long j2) {
            this.f5124a = z;
            this.f5125b = j;
            this.f5126c = j2;
        }

        public static i a(com.google.android.exoplayer2.source.dash.k.f fVar, long j) {
            boolean z;
            com.google.android.exoplayer2.source.dash.k.f fVar2 = fVar;
            int size = fVar2.f5171c.size();
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                int i3 = fVar2.f5171c.get(i2).f5147b;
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
                com.google.android.exoplayer2.source.dash.k.a aVar = fVar2.f5171c.get(i4);
                if (!z || aVar.f5147b != 3) {
                    com.google.android.exoplayer2.source.dash.d d2 = aVar.f5148c.get(i).d();
                    if (d2 == null) {
                        return new i(true, 0L, j);
                    }
                    boolean a2 = d2.a() | z3;
                    int c2 = d2.c(j);
                    if (c2 == 0) {
                        size = size;
                        z = z;
                        z3 = a2;
                        z2 = true;
                        j3 = 0;
                        j2 = 0;
                    } else {
                        if (!z2) {
                            z = z;
                            long b2 = d2.b();
                            size = size;
                            long max = Math.max(j3, d2.a(b2));
                            if (c2 != -1) {
                                long j4 = (b2 + c2) - 1;
                                j3 = max;
                                j2 = Math.min(j2, d2.a(j4) + d2.a(j4, j));
                            } else {
                                j3 = max;
                            }
                        } else {
                            size = size;
                            z = z;
                        }
                        z3 = a2;
                    }
                } else {
                    size = size;
                    z = z;
                }
                i4++;
                i = 0;
                fVar2 = fVar;
            }
            return new i(z3, j3, j2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DashMediaSource.java */
    /* loaded from: classes.dex */
    public final class j implements Loader.a<s<Long>> {
        private j() {
        }

        /* synthetic */ j(c cVar, a aVar) {
            this();
        }

        public void a(s<Long> sVar, long j, long j2) {
            c.this.c(sVar, j, j2);
        }

        public void a(s<Long> sVar, long j, long j2, boolean z) {
            c.this.a(sVar, j, j2);
        }

        public int a(s<Long> sVar, long j, long j2, IOException iOException) {
            return c.this.b(sVar, j, j2, iOException);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DashMediaSource.java */
    /* loaded from: classes.dex */
    public static final class k implements s.a<Long> {
        private k() {
        }

        /* synthetic */ k(a aVar) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.android.exoplayer2.upstream.s.a
        public Long a(Uri uri, InputStream inputStream) throws IOException {
            return Long.valueOf(b0.i(new BufferedReader(new InputStreamReader(inputStream)).readLine()));
        }
    }

    static {
        com.google.android.exoplayer2.k.a("goog.exo.dash");
    }

    /* synthetic */ c(com.google.android.exoplayer2.source.dash.k.b bVar, Uri uri, h.a aVar, s.a aVar2, b.a aVar3, com.google.android.exoplayer2.source.g gVar, int i2, long j2, Object obj, a aVar4) {
        this(bVar, uri, aVar, aVar2, aVar3, gVar, i2, j2, obj);
    }

    private void d(long j2) {
        this.M0.postDelayed(this.E0, j2);
    }

    private long o() {
        return Math.min((this.U0 - 1) * 1000, 5000);
    }

    private long p() {
        if (this.T0 != 0) {
            return C.a(SystemClock.elapsedRealtime() + this.T0);
        }
        return C.a(System.currentTimeMillis());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q() {
        Uri uri;
        this.M0.removeCallbacks(this.E0);
        if (this.K0.c()) {
            this.Q0 = true;
            return;
        }
        synchronized (this.C0) {
            uri = this.O0;
        }
        this.Q0 = false;
        a(new s(this.J0, uri, 4, this.A0), this.B0, this.x0);
    }

    void m() {
        this.W0 = true;
    }

    void n() {
        this.M0.removeCallbacks(this.F0);
        q();
    }

    /* compiled from: DashMediaSource.java */
    /* loaded from: classes.dex */
    final class h implements r {
        h() {
        }

        private void b() throws IOException {
            if (c.this.L0 != null) {
                throw c.this.L0;
            }
        }

        @Override // com.google.android.exoplayer2.upstream.r
        public void a() throws IOException {
            c.this.K0.a();
            b();
        }

        @Override // com.google.android.exoplayer2.upstream.r
        public void a(int i) throws IOException {
            c.this.K0.a(i);
            b();
        }
    }

    @Deprecated
    public c(com.google.android.exoplayer2.source.dash.k.b bVar, b.a aVar, Handler handler, t tVar) {
        this(bVar, aVar, 3, handler, tVar);
    }

    void b(long j2) {
        long j3 = this.V0;
        if (j3 == C.f4435b || j3 < j2) {
            this.V0 = j2;
        }
    }

    @Override // com.google.android.exoplayer2.source.c
    public void c() {
        this.Q0 = false;
        this.J0 = null;
        Loader loader = this.K0;
        if (loader != null) {
            loader.d();
            this.K0 = null;
        }
        this.R0 = 0L;
        this.S0 = 0L;
        this.P0 = this.t0 ? this.P0 : null;
        this.O0 = this.N0;
        this.L0 = null;
        Handler handler = this.M0;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.M0 = null;
        }
        this.T0 = 0L;
        this.U0 = 0;
        this.V0 = C.f4435b;
        this.W0 = false;
        this.X0 = 0;
        this.D0.clear();
    }

    @Deprecated
    public c(com.google.android.exoplayer2.source.dash.k.b bVar, b.a aVar, int i2, Handler handler, t tVar) {
        this(bVar, null, null, null, aVar, new com.google.android.exoplayer2.source.i(), i2, -1L, null);
        if (handler != null && tVar != null) {
            a(handler, tVar);
        }
    }

    public void a(Uri uri) {
        synchronized (this.C0) {
            this.O0 = uri;
            this.N0 = uri;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void b(com.google.android.exoplayer2.upstream.s<com.google.android.exoplayer2.source.dash.k.b> r18, long r19, long r21) {
        /*
            Method dump skipped, instructions count: 257
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.dash.c.b(com.google.android.exoplayer2.upstream.s, long, long):void");
    }

    @Deprecated
    public c(Uri uri, h.a aVar, b.a aVar2, Handler handler, t tVar) {
        this(uri, aVar, aVar2, 3, -1L, handler, tVar);
    }

    @Deprecated
    public c(Uri uri, h.a aVar, b.a aVar2, int i2, long j2, Handler handler, t tVar) {
        this(uri, aVar, new com.google.android.exoplayer2.source.dash.k.c(), aVar2, i2, j2, handler, tVar);
    }

    @Deprecated
    public c(Uri uri, h.a aVar, s.a<? extends com.google.android.exoplayer2.source.dash.k.b> aVar2, b.a aVar3, int i2, long j2, Handler handler, t tVar) {
        this(null, uri, aVar, aVar2, aVar3, new com.google.android.exoplayer2.source.i(), i2, j2, null);
        if (handler != null && tVar != null) {
            a(handler, tVar);
        }
    }

    @Override // com.google.android.exoplayer2.source.c
    public void a(com.google.android.exoplayer2.g gVar, boolean z) {
        if (this.t0) {
            a(false);
            return;
        }
        this.J0 = this.u0.b();
        this.K0 = new Loader("Loader:DashMediaSource");
        this.M0 = new Handler();
        q();
    }

    private c(com.google.android.exoplayer2.source.dash.k.b bVar, Uri uri, h.a aVar, s.a<? extends com.google.android.exoplayer2.source.dash.k.b> aVar2, b.a aVar3, com.google.android.exoplayer2.source.g gVar, int i2, long j2, @Nullable Object obj) {
        this.N0 = uri;
        this.P0 = bVar;
        this.O0 = uri;
        this.u0 = aVar;
        this.A0 = aVar2;
        this.v0 = aVar3;
        this.x0 = i2;
        this.y0 = j2;
        this.w0 = gVar;
        this.I0 = obj;
        this.t0 = bVar != null;
        this.z0 = a((s.a) null);
        this.C0 = new Object();
        this.D0 = new SparseArray<>();
        this.G0 = new d(this, null);
        this.V0 = C.f4435b;
        if (this.t0) {
            com.google.android.exoplayer2.util.a.b(!bVar.f5153d);
            this.B0 = null;
            this.E0 = null;
            this.F0 = null;
            this.H0 = new r.a();
            return;
        }
        this.B0 = new g(this, null);
        this.H0 = new h();
        this.E0 = new a();
        this.F0 = new b();
    }

    @Override // com.google.android.exoplayer2.source.s
    public void a() throws IOException {
        this.H0.a();
    }

    @Override // com.google.android.exoplayer2.source.s
    public com.google.android.exoplayer2.source.r a(s.a aVar, com.google.android.exoplayer2.upstream.b bVar) {
        int i2 = aVar.f5281a;
        DashMediaPeriod dashMediaPeriod = new DashMediaPeriod(this.X0 + i2, this.P0, i2, this.v0, this.x0, a(aVar, this.P0.a(i2).f5170b), this.T0, this.H0, bVar, this.w0, this.G0);
        this.D0.put(dashMediaPeriod.o0, dashMediaPeriod);
        return dashMediaPeriod;
    }

    @Override // com.google.android.exoplayer2.source.s
    public void a(com.google.android.exoplayer2.source.r rVar) {
        DashMediaPeriod dashMediaPeriod = (DashMediaPeriod) rVar;
        dashMediaPeriod.g();
        this.D0.remove(dashMediaPeriod.o0);
    }

    void c(com.google.android.exoplayer2.upstream.s<Long> sVar, long j2, long j3) {
        this.z0.b(sVar.f5596a, sVar.f5597b, j2, j3, sVar.c());
        c(sVar.d().longValue() - j2);
    }

    int a(com.google.android.exoplayer2.upstream.s<com.google.android.exoplayer2.source.dash.k.b> sVar, long j2, long j3, IOException iOException) {
        boolean z = iOException instanceof ParserException;
        this.z0.a(sVar.f5596a, sVar.f5597b, j2, j3, sVar.c(), iOException, z);
        return z ? 3 : 0;
    }

    private void c(long j2) {
        this.T0 = j2;
        a(true);
    }

    void a(com.google.android.exoplayer2.upstream.s<?> sVar, long j2, long j3) {
        this.z0.a(sVar.f5596a, sVar.f5597b, j2, j3, sVar.c());
    }

    private void a(m mVar) {
        String str = mVar.f5192a;
        if (b0.a((Object) str, (Object) "urn:mpeg:dash:utc:direct:2014") || b0.a((Object) str, (Object) "urn:mpeg:dash:utc:direct:2012")) {
            b(mVar);
        } else if (b0.a((Object) str, (Object) "urn:mpeg:dash:utc:http-iso:2014") || b0.a((Object) str, (Object) "urn:mpeg:dash:utc:http-iso:2012")) {
            a(mVar, new f());
        } else if (b0.a((Object) str, (Object) "urn:mpeg:dash:utc:http-xsdate:2014") || b0.a((Object) str, (Object) "urn:mpeg:dash:utc:http-xsdate:2012")) {
            a(mVar, new k(null));
        } else {
            a(new IOException("Unsupported UTC timing scheme"));
        }
    }

    int b(com.google.android.exoplayer2.upstream.s<Long> sVar, long j2, long j3, IOException iOException) {
        this.z0.a(sVar.f5596a, sVar.f5597b, j2, j3, sVar.c(), iOException, true);
        a(iOException);
        return 2;
    }

    private void b(m mVar) {
        try {
            c(b0.i(mVar.f5193b) - this.S0);
        } catch (ParserException e2) {
            a(e2);
        }
    }

    private void a(m mVar, s.a<Long> aVar) {
        a(new com.google.android.exoplayer2.upstream.s(this.J0, Uri.parse(mVar.f5193b), 5, aVar), new j(this, null), 1);
    }

    private void a(IOException iOException) {
        Log.e(d1, "Failed to resolve UtcTiming element.", iOException);
        a(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z) {
        boolean z2;
        long j2;
        for (int i2 = 0; i2 < this.D0.size(); i2++) {
            int keyAt = this.D0.keyAt(i2);
            if (keyAt >= this.X0) {
                this.D0.valueAt(i2).a(this.P0, keyAt - this.X0);
            }
        }
        int a2 = this.P0.a() - 1;
        i a3 = i.a(this.P0.a(0), this.P0.c(0));
        i a4 = i.a(this.P0.a(a2), this.P0.c(a2));
        long j3 = a3.f5125b;
        long j4 = a4.f5126c;
        if (!this.P0.f5153d || a4.f5124a) {
            j3 = j3;
            z2 = false;
        } else {
            j4 = Math.min((p() - C.a(this.P0.f5150a)) - C.a(this.P0.a(a2).f5170b), j4);
            long j5 = this.P0.f;
            if (j5 != C.f4435b) {
                long a5 = j4 - C.a(j5);
                while (a5 < 0 && a2 > 0) {
                    a2--;
                    a5 += this.P0.c(a2);
                }
                if (a2 == 0) {
                    j3 = Math.max(j3, a5);
                } else {
                    j3 = this.P0.c(0);
                }
            }
            z2 = true;
        }
        long j6 = j4 - j3;
        for (int i3 = 0; i3 < this.P0.a() - 1; i3++) {
            j6 += this.P0.c(i3);
        }
        com.google.android.exoplayer2.source.dash.k.b bVar = this.P0;
        if (bVar.f5153d) {
            long j7 = this.y0;
            if (j7 == -1) {
                j7 = bVar.g;
                if (j7 == C.f4435b) {
                    j7 = 30000;
                }
            }
            j2 = j6 - C.a(j7);
            if (j2 < c1) {
                j2 = Math.min((long) c1, j6 / 2);
            }
        } else {
            j2 = 0;
        }
        com.google.android.exoplayer2.source.dash.k.b bVar2 = this.P0;
        long b2 = bVar2.f5150a + bVar2.a(0).f5170b + C.b(j3);
        com.google.android.exoplayer2.source.dash.k.b bVar3 = this.P0;
        a(new C0196c(bVar3.f5150a, b2, this.X0, j3, j6, j2, bVar3, this.I0), this.P0);
        if (!this.t0) {
            this.M0.removeCallbacks(this.F0);
            if (z2) {
                this.M0.postDelayed(this.F0, DefaultRenderersFactory.e);
            }
            if (this.Q0) {
                q();
            } else if (z) {
                com.google.android.exoplayer2.source.dash.k.b bVar4 = this.P0;
                if (bVar4.f5153d) {
                    long j8 = bVar4.e;
                    if (j8 != C.f4435b) {
                        if (j8 == 0) {
                            j8 = 5000;
                        }
                        d(Math.max(0L, (this.R0 + j8) - SystemClock.elapsedRealtime()));
                    }
                }
            }
        }
    }

    private <T> void a(com.google.android.exoplayer2.upstream.s<T> sVar, Loader.a<com.google.android.exoplayer2.upstream.s<T>> aVar, int i2) {
        this.z0.a(sVar.f5596a, sVar.f5597b, this.K0.a(sVar, aVar, i2));
    }
}
