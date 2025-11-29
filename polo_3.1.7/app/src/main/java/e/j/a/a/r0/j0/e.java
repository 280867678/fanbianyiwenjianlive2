package e.j.a.a.r0.j0;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import android.support.annotation.Nullable;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.util.SparseArray;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.gson.internal.bind.util.ISO8601Utils;
import e.j.a.a.g0;
import e.j.a.a.r0.a0;
import e.j.a.a.r0.j0.c;
import e.j.a.a.r0.j0.j;
import e.j.a.a.r0.j0.k.m;
import e.j.a.a.r0.n;
import e.j.a.a.r0.r;
import e.j.a.a.r0.y;
import e.j.a.a.r0.z;
import e.j.a.a.v0.j;
import e.j.a.a.v0.s;
import e.j.a.a.v0.v;
import e.j.a.a.v0.w;
import e.j.a.a.v0.x;
import e.j.a.a.w0.i0;
import e.j.a.a.w0.o;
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
public final class e extends n {
    public IOException A;
    public Handler B;
    public Uri C;
    public Uri D;
    public e.j.a.a.r0.j0.k.b E;
    public boolean F;
    public long G;
    public long H;
    public long I;
    public int J;
    public long K;
    public int L;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f9985g;

    /* renamed from: h  reason: collision with root package name */
    public final j.a f9986h;

    /* renamed from: i  reason: collision with root package name */
    public final c.a f9987i;
    public final r j;
    public final v k;
    public final long l;
    public final boolean m;
    public final a0.a n;
    public final x.a<? extends e.j.a.a.r0.j0.k.b> o;
    public final f p;
    public final Object q;
    public final SparseArray<e.j.a.a.r0.j0.d> r;
    public final Runnable s;
    public final Runnable t;
    public final j.b u;
    public final w v;
    @Nullable
    public final Object w;
    public e.j.a.a.v0.j x;
    public Loader y;
    @Nullable
    public e.j.a.a.v0.a0 z;

    /* compiled from: DashMediaSource.java */
    /* loaded from: classes.dex */
    public static final class b extends g0 {

        /* renamed from: b  reason: collision with root package name */
        public final long f9988b;

        /* renamed from: c  reason: collision with root package name */
        public final long f9989c;

        /* renamed from: d  reason: collision with root package name */
        public final int f9990d;

        /* renamed from: e  reason: collision with root package name */
        public final long f9991e;

        /* renamed from: f  reason: collision with root package name */
        public final long f9992f;

        /* renamed from: g  reason: collision with root package name */
        public final long f9993g;

        /* renamed from: h  reason: collision with root package name */
        public final e.j.a.a.r0.j0.k.b f9994h;
        @Nullable

        /* renamed from: i  reason: collision with root package name */
        public final Object f9995i;

        public b(long j, long j2, int i2, long j3, long j4, long j5, e.j.a.a.r0.j0.k.b bVar, @Nullable Object obj) {
            this.f9988b = j;
            this.f9989c = j2;
            this.f9990d = i2;
            this.f9991e = j3;
            this.f9992f = j4;
            this.f9993g = j5;
            this.f9994h = bVar;
            this.f9995i = obj;
        }

        @Override // e.j.a.a.g0
        public int a() {
            return this.f9994h.a();
        }

        @Override // e.j.a.a.g0
        public int b() {
            return 1;
        }

        @Override // e.j.a.a.g0
        public g0.b a(int i2, g0.b bVar, boolean z) {
            e.j.a.a.w0.e.a(i2, 0, a());
            Integer num = null;
            String str = z ? this.f9994h.a(i2).f10086a : null;
            if (z) {
                num = Integer.valueOf(this.f9990d + i2);
            }
            bVar.a(str, num, 0, this.f9994h.c(i2), e.j.a.a.d.a(this.f9994h.a(i2).f10087b - this.f9994h.a(0).f10087b) - this.f9991e);
            return bVar;
        }

        @Override // e.j.a.a.g0
        public g0.c a(int i2, g0.c cVar, boolean z, long j) {
            e.j.a.a.w0.e.a(i2, 0, 1);
            long a2 = a(j);
            Object obj = z ? this.f9995i : null;
            e.j.a.a.r0.j0.k.b bVar = this.f9994h;
            cVar.a(obj, this.f9988b, this.f9989c, true, bVar.f10060d && bVar.f10061e != -9223372036854775807L && bVar.f10058b == -9223372036854775807L, a2, this.f9992f, 0, a() - 1, this.f9991e);
            return cVar;
        }

        @Override // e.j.a.a.g0
        public int a(Object obj) {
            int intValue;
            if ((obj instanceof Integer) && (intValue = ((Integer) obj).intValue() - this.f9990d) >= 0 && intValue < a()) {
                return intValue;
            }
            return -1;
        }

        public final long a(long j) {
            e.j.a.a.r0.j0.f d2;
            long j2 = this.f9993g;
            if (!this.f9994h.f10060d) {
                return j2;
            }
            if (j > 0) {
                j2 += j;
                if (j2 > this.f9992f) {
                    return -9223372036854775807L;
                }
            }
            long j3 = this.f9991e + j2;
            long c2 = this.f9994h.c(0);
            int i2 = 0;
            while (i2 < this.f9994h.a() - 1 && j3 >= c2) {
                j3 -= c2;
                i2++;
                c2 = this.f9994h.c(i2);
            }
            e.j.a.a.r0.j0.k.f a2 = this.f9994h.a(i2);
            int a3 = a2.a(2);
            return (a3 == -1 || (d2 = a2.f10088c.get(a3).f10054c.get(0).d()) == null || d2.c(c2) == 0) ? j2 : (j2 + d2.a(d2.b(j3, c2))) - j3;
        }

        @Override // e.j.a.a.g0
        public Object a(int i2) {
            e.j.a.a.w0.e.a(i2, 0, a());
            return Integer.valueOf(this.f9990d + i2);
        }
    }

    /* compiled from: DashMediaSource.java */
    /* loaded from: classes.dex */
    public final class c implements j.b {
        public c() {
        }

        @Override // e.j.a.a.r0.j0.j.b
        public void a() {
            e.this.f();
        }

        @Override // e.j.a.a.r0.j0.j.b
        public void a(long j) {
            e.this.a(j);
        }
    }

    /* compiled from: DashMediaSource.java */
    /* loaded from: classes.dex */
    public static final class d implements e.j.a.a.r0.h0.b {

        /* renamed from: a  reason: collision with root package name */
        public final c.a f9997a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        public final j.a f9998b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        public x.a<? extends e.j.a.a.r0.j0.k.b> f9999c;

        /* renamed from: g  reason: collision with root package name */
        public boolean f10003g;
        @Nullable

        /* renamed from: h  reason: collision with root package name */
        public Object f10004h;

        /* renamed from: e  reason: collision with root package name */
        public v f10001e = new s();

        /* renamed from: f  reason: collision with root package name */
        public long f10002f = 30000;

        /* renamed from: d  reason: collision with root package name */
        public r f10000d = new e.j.a.a.r0.s();

        public d(c.a aVar, @Nullable j.a aVar2) {
            e.j.a.a.w0.e.a(aVar);
            this.f9997a = aVar;
            this.f9998b = aVar2;
        }

        public e a(Uri uri) {
            if (this.f9999c == null) {
                this.f9999c = new e.j.a.a.r0.j0.k.c();
            }
            e.j.a.a.w0.e.a(uri);
            return new e(null, uri, this.f9998b, this.f9999c, this.f9997a, this.f10000d, this.f10001e, this.f10002f, this.f10003g, this.f10004h);
        }
    }

    /* compiled from: DashMediaSource.java */
    /* renamed from: e.j.a.a.r0.j0.e$e  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0100e implements x.a<Long> {

        /* renamed from: b  reason: collision with root package name */
        public static final Pattern f10005b = Pattern.compile("(.+?)(Z|((\\+|-|−)(\\d\\d)(:?(\\d\\d))?))");

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // e.j.a.a.v0.x.a
        public Long a(Uri uri, InputStream inputStream) throws IOException {
            String readLine = new BufferedReader(new InputStreamReader(inputStream, Charset.forName("UTF-8"))).readLine();
            try {
                Matcher matcher = f10005b.matcher(readLine);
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
            } catch (ParseException e2) {
                throw new ParserException(e2);
            }
        }
    }

    /* compiled from: DashMediaSource.java */
    /* loaded from: classes.dex */
    public final class g implements w {
        public g() {
        }

        @Override // e.j.a.a.v0.w
        public void a() throws IOException {
            e.this.y.a();
            b();
        }

        public final void b() throws IOException {
            if (e.this.A != null) {
                throw e.this.A;
            }
        }
    }

    /* compiled from: DashMediaSource.java */
    /* loaded from: classes.dex */
    public static final class h {

        /* renamed from: a  reason: collision with root package name */
        public final boolean f10008a;

        /* renamed from: b  reason: collision with root package name */
        public final long f10009b;

        /* renamed from: c  reason: collision with root package name */
        public final long f10010c;

        public h(boolean z, long j, long j2) {
            this.f10008a = z;
            this.f10009b = j;
            this.f10010c = j2;
        }

        public static h a(e.j.a.a.r0.j0.k.f fVar, long j) {
            boolean z;
            e.j.a.a.r0.j0.k.f fVar2 = fVar;
            int size = fVar2.f10088c.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                int i4 = fVar2.f10088c.get(i3).f10053b;
                if (i4 == 1 || i4 == 2) {
                    z = true;
                    break;
                }
            }
            z = false;
            long j2 = RecyclerView.FOREVER_NS;
            int i5 = 0;
            boolean z2 = false;
            boolean z3 = false;
            long j3 = 0;
            while (i5 < size) {
                e.j.a.a.r0.j0.k.a aVar = fVar2.f10088c.get(i5);
                if (!z || aVar.f10053b != 3) {
                    e.j.a.a.r0.j0.f d2 = aVar.f10054c.get(i2).d();
                    if (d2 == null) {
                        return new h(true, 0L, j);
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
                i5++;
                i2 = 0;
                fVar2 = fVar;
            }
            return new h(z3, j3, j2);
        }
    }

    /* compiled from: DashMediaSource.java */
    /* loaded from: classes.dex */
    public static final class j implements x.a<Long> {
        public j() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // e.j.a.a.v0.x.a
        public Long a(Uri uri, InputStream inputStream) throws IOException {
            return Long.valueOf(i0.g(new BufferedReader(new InputStreamReader(inputStream)).readLine()));
        }
    }

    static {
        e.j.a.a.n.a("goog.exo.dash");
    }

    public void c(x<Long> xVar, long j2, long j3) {
        this.n.b(xVar.f10805a, xVar.f(), xVar.d(), xVar.f10806b, j2, j3, xVar.c());
        b(xVar.e().longValue() - j2);
    }

    public final long d() {
        if (this.I != 0) {
            return e.j.a.a.d.a(SystemClock.elapsedRealtime() + this.I);
        }
        return e.j.a.a.d.a(System.currentTimeMillis());
    }

    public /* synthetic */ void e() {
        a(false);
    }

    public void f() {
        this.B.removeCallbacks(this.t);
        g();
    }

    public final void g() {
        Uri uri;
        this.B.removeCallbacks(this.s);
        if (this.y.c()) {
            this.F = true;
            return;
        }
        synchronized (this.q) {
            uri = this.D;
        }
        this.F = false;
        a(new x(this.x, uri, 4, this.o), this.p, this.k.a(4));
    }

    public e(e.j.a.a.r0.j0.k.b bVar, Uri uri, j.a aVar, x.a<? extends e.j.a.a.r0.j0.k.b> aVar2, c.a aVar3, r rVar, v vVar, long j2, boolean z, @Nullable Object obj) {
        this.C = uri;
        this.E = bVar;
        this.D = uri;
        this.f9986h = aVar;
        this.o = aVar2;
        this.f9987i = aVar3;
        this.k = vVar;
        this.l = j2;
        this.m = z;
        this.j = rVar;
        this.w = obj;
        this.f9985g = bVar != null;
        this.n = a((z.a) null);
        this.q = new Object();
        this.r = new SparseArray<>();
        this.u = new c();
        this.K = -9223372036854775807L;
        if (this.f9985g) {
            e.j.a.a.w0.e.b(!bVar.f10060d);
            this.p = null;
            this.s = null;
            this.t = null;
            this.v = new w.a();
            return;
        }
        this.p = new f();
        this.v = new g();
        this.s = new Runnable() { // from class: e.j.a.a.r0.j0.b
            @Override // java.lang.Runnable
            public final void run() {
                e.this.g();
            }
        };
        this.t = new Runnable() { // from class: e.j.a.a.r0.j0.a
            @Override // java.lang.Runnable
            public final void run() {
                e.this.e();
            }
        };
    }

    @Override // e.j.a.a.r0.n
    public void a(e.j.a.a.j jVar, boolean z, @Nullable e.j.a.a.v0.a0 a0Var) {
        this.z = a0Var;
        if (this.f9985g) {
            a(false);
            return;
        }
        this.x = this.f9986h.a();
        this.y = new Loader("Loader:DashMediaSource");
        this.B = new Handler();
        g();
    }

    @Override // e.j.a.a.r0.n
    public void b() {
        this.F = false;
        this.x = null;
        Loader loader = this.y;
        if (loader != null) {
            loader.d();
            this.y = null;
        }
        this.G = 0L;
        this.H = 0L;
        this.E = this.f9985g ? this.E : null;
        this.D = this.C;
        this.A = null;
        Handler handler = this.B;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.B = null;
        }
        this.I = 0L;
        this.J = 0;
        this.K = -9223372036854775807L;
        this.L = 0;
        this.r.clear();
    }

    /* compiled from: DashMediaSource.java */
    /* loaded from: classes.dex */
    public final class f implements Loader.b<x<e.j.a.a.r0.j0.k.b>> {
        public f() {
        }

        public void a(x<e.j.a.a.r0.j0.k.b> xVar, long j, long j2) {
            e.this.b(xVar, j, j2);
        }

        public void a(x<e.j.a.a.r0.j0.k.b> xVar, long j, long j2, boolean z) {
            e.this.a(xVar, j, j2);
        }

        public Loader.c a(x<e.j.a.a.r0.j0.k.b> xVar, long j, long j2, IOException iOException, int i2) {
            return e.this.a(xVar, j, j2, iOException);
        }
    }

    /* compiled from: DashMediaSource.java */
    /* loaded from: classes.dex */
    public final class i implements Loader.b<x<Long>> {
        public i() {
        }

        public void a(x<Long> xVar, long j, long j2) {
            e.this.c(xVar, j, j2);
        }

        public void a(x<Long> xVar, long j, long j2, boolean z) {
            e.this.a(xVar, j, j2);
        }

        public Loader.c a(x<Long> xVar, long j, long j2, IOException iOException, int i2) {
            return e.this.b(xVar, j, j2, iOException);
        }
    }

    public final void c(long j2) {
        this.B.postDelayed(this.s, j2);
    }

    public final long c() {
        return Math.min((this.J - 1) * 1000, 5000);
    }

    @Override // e.j.a.a.r0.z
    public void a() throws IOException {
        this.v.a();
    }

    @Override // e.j.a.a.r0.z
    public y a(z.a aVar, e.j.a.a.v0.d dVar) {
        int intValue = ((Integer) aVar.f10362a).intValue() - this.L;
        e.j.a.a.r0.j0.d dVar2 = new e.j.a.a.r0.j0.d(this.L + intValue, this.E, intValue, this.f9987i, this.z, this.k, a(aVar, this.E.a(intValue).f10087b), this.I, this.v, dVar, this.j, this.u);
        this.r.put(dVar2.f9970b, dVar2);
        return dVar2;
    }

    @Override // e.j.a.a.r0.z
    public void a(y yVar) {
        e.j.a.a.r0.j0.d dVar = (e.j.a.a.r0.j0.d) yVar;
        dVar.a();
        this.r.remove(dVar.f9970b);
    }

    public void a(long j2) {
        long j3 = this.K;
        if (j3 == -9223372036854775807L || j3 < j2) {
            this.K = j2;
        }
    }

    public Loader.c a(x<e.j.a.a.r0.j0.k.b> xVar, long j2, long j3, IOException iOException) {
        boolean z = iOException instanceof ParserException;
        this.n.a(xVar.f10805a, xVar.f(), xVar.d(), xVar.f10806b, j2, j3, xVar.c(), iOException, z);
        return z ? Loader.f2661f : Loader.f2659d;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(e.j.a.a.v0.x<e.j.a.a.r0.j0.k.b> r18, long r19, long r21) {
        /*
            Method dump skipped, instructions count: 258
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: e.j.a.a.r0.j0.e.b(e.j.a.a.v0.x, long, long):void");
    }

    public void a(x<?> xVar, long j2, long j3) {
        this.n.a(xVar.f10805a, xVar.f(), xVar.d(), xVar.f10806b, j2, j3, xVar.c());
    }

    public final void a(m mVar) {
        String str = mVar.f10126a;
        if (i0.a((Object) str, (Object) "urn:mpeg:dash:utc:direct:2014") || i0.a((Object) str, (Object) "urn:mpeg:dash:utc:direct:2012")) {
            b(mVar);
        } else if (i0.a((Object) str, (Object) "urn:mpeg:dash:utc:http-iso:2014") || i0.a((Object) str, (Object) "urn:mpeg:dash:utc:http-iso:2012")) {
            a(mVar, new C0100e());
        } else if (i0.a((Object) str, (Object) "urn:mpeg:dash:utc:http-xsdate:2014") || i0.a((Object) str, (Object) "urn:mpeg:dash:utc:http-xsdate:2012")) {
            a(mVar, new j());
        } else {
            a(new IOException("Unsupported UTC timing scheme"));
        }
    }

    public final void a(m mVar, x.a<Long> aVar) {
        a(new x(this.x, Uri.parse(mVar.f10127b), 5, aVar), new i(), 1);
    }

    public final void a(IOException iOException) {
        o.a("DashMediaSource", "Failed to resolve UtcTiming element.", iOException);
        a(true);
    }

    public final void a(boolean z) {
        boolean z2;
        long j2;
        for (int i2 = 0; i2 < this.r.size(); i2++) {
            int keyAt = this.r.keyAt(i2);
            if (keyAt >= this.L) {
                this.r.valueAt(i2).a(this.E, keyAt - this.L);
            }
        }
        int a2 = this.E.a() - 1;
        h a3 = h.a(this.E.a(0), this.E.c(0));
        h a4 = h.a(this.E.a(a2), this.E.c(a2));
        long j3 = a3.f10009b;
        long j4 = a4.f10010c;
        if (!this.E.f10060d || a4.f10008a) {
            j3 = j3;
            z2 = false;
        } else {
            j4 = Math.min((d() - e.j.a.a.d.a(this.E.f10057a)) - e.j.a.a.d.a(this.E.a(a2).f10087b), j4);
            long j5 = this.E.f10062f;
            if (j5 != -9223372036854775807L) {
                long a5 = j4 - e.j.a.a.d.a(j5);
                while (a5 < 0 && a2 > 0) {
                    a2--;
                    a5 += this.E.c(a2);
                }
                if (a2 == 0) {
                    j3 = Math.max(j3, a5);
                } else {
                    j3 = this.E.c(0);
                }
            }
            z2 = true;
        }
        long j6 = j4 - j3;
        for (int i3 = 0; i3 < this.E.a() - 1; i3++) {
            j6 += this.E.c(i3);
        }
        e.j.a.a.r0.j0.k.b bVar = this.E;
        if (bVar.f10060d) {
            long j7 = this.l;
            if (!this.m) {
                long j8 = bVar.f10063g;
                if (j8 != -9223372036854775807L) {
                    j7 = j8;
                }
            }
            j2 = j6 - e.j.a.a.d.a(j7);
            if (j2 < 5000000) {
                j2 = Math.min(5000000L, j6 / 2);
            }
        } else {
            j2 = 0;
        }
        e.j.a.a.r0.j0.k.b bVar2 = this.E;
        long b2 = bVar2.f10057a + bVar2.a(0).f10087b + e.j.a.a.d.b(j3);
        e.j.a.a.r0.j0.k.b bVar3 = this.E;
        a(new b(bVar3.f10057a, b2, this.L, j3, j6, j2, bVar3, this.w), this.E);
        if (!this.f9985g) {
            this.B.removeCallbacks(this.t);
            if (z2) {
                this.B.postDelayed(this.t, 5000L);
            }
            if (this.F) {
                g();
            } else if (z) {
                e.j.a.a.r0.j0.k.b bVar4 = this.E;
                if (bVar4.f10060d) {
                    long j9 = bVar4.f10061e;
                    if (j9 != -9223372036854775807L) {
                        if (j9 == 0) {
                            j9 = 5000;
                        }
                        c(Math.max(0L, (this.G + j9) - SystemClock.elapsedRealtime()));
                    }
                }
            }
        }
    }

    public Loader.c b(x<Long> xVar, long j2, long j3, IOException iOException) {
        this.n.a(xVar.f10805a, xVar.f(), xVar.d(), xVar.f10806b, j2, j3, xVar.c(), iOException, true);
        a(iOException);
        return Loader.f2660e;
    }

    public final void b(m mVar) {
        try {
            b(i0.g(mVar.f10127b) - this.H);
        } catch (ParserException e2) {
            a(e2);
        }
    }

    public final void b(long j2) {
        this.I = j2;
        a(true);
    }

    public final <T> void a(x<T> xVar, Loader.b<x<T>> bVar, int i2) {
        this.n.a(xVar.f10805a, xVar.f10806b, this.y.a(xVar, bVar, i2));
    }
}
