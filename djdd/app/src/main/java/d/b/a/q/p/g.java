package d.b.a.q.p;

import a.b.a.g0;
import a.b.v.l.p;
import android.os.Build;
import android.util.Log;
import d.b.a.i;
import d.b.a.j;
import d.b.a.q.k;
import d.b.a.q.m;
import d.b.a.q.n;
import d.b.a.q.p.e;
import d.b.a.q.p.h;
import d.b.a.q.r.c.o;
import d.b.a.w.n.a;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: DecodeJob.java */
/* loaded from: classes.dex */
class g<R> implements e.a, Runnable, Comparable<g<?>>, a.f {
    private static final String F = "DecodeJob";
    private d.b.a.q.a A;
    private d.b.a.q.o.d<?> B;
    private volatile d.b.a.q.p.e C;
    private volatile boolean D;
    private volatile boolean E;

    /* renamed from: d  reason: collision with root package name */
    private final e f6621d;

    /* renamed from: e  reason: collision with root package name */
    private final p.a<g<?>> f6622e;

    /* renamed from: h  reason: collision with root package name */
    private d.b.a.e f6625h;

    /* renamed from: i  reason: collision with root package name */
    private d.b.a.q.h f6626i;

    /* renamed from: j  reason: collision with root package name */
    private i f6627j;

    /* renamed from: k  reason: collision with root package name */
    private m f6628k;
    private int l;
    private int m;
    private i n;
    private k o;
    private b<R> p;
    private int q;
    private h r;
    private EnumC0172g s;
    private long t;
    private boolean u;
    private Object v;
    private Thread w;
    private d.b.a.q.h x;
    private d.b.a.q.h y;
    private Object z;

    /* renamed from: a  reason: collision with root package name */
    private final d.b.a.q.p.f<R> f6618a = new d.b.a.q.p.f<>();

    /* renamed from: b  reason: collision with root package name */
    private final List<Throwable> f6619b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private final d.b.a.w.n.c f6620c = d.b.a.w.n.c.b();

    /* renamed from: f  reason: collision with root package name */
    private final d<?> f6623f = new d<>();

    /* renamed from: g  reason: collision with root package name */
    private final f f6624g = new f();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DecodeJob.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f6629a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f6630b;

        /* renamed from: c  reason: collision with root package name */
        static final /* synthetic */ int[] f6631c = new int[d.b.a.q.c.values().length];

        static {
            try {
                f6631c[d.b.a.q.c.SOURCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6631c[d.b.a.q.c.TRANSFORMED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f6630b = new int[h.values().length];
            try {
                f6630b[h.RESOURCE_CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6630b[h.DATA_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f6630b[h.SOURCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f6630b[h.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f6630b[h.INITIALIZE.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            f6629a = new int[EnumC0172g.values().length];
            try {
                f6629a[EnumC0172g.INITIALIZE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f6629a[EnumC0172g.SWITCH_TO_SOURCE_SERVICE.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f6629a[EnumC0172g.DECODE_DATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DecodeJob.java */
    /* loaded from: classes.dex */
    public interface b<R> {
        void a(g<?> gVar);

        void a(p pVar);

        void a(u<R> uVar, d.b.a.q.a aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DecodeJob.java */
    /* loaded from: classes.dex */
    public final class c<Z> implements h.a<Z> {

        /* renamed from: a  reason: collision with root package name */
        private final d.b.a.q.a f6632a;

        c(d.b.a.q.a aVar) {
            this.f6632a = aVar;
        }

        @Override // d.b.a.q.p.h.a
        @g0
        public u<Z> a(@g0 u<Z> uVar) {
            return g.this.a(this.f6632a, uVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DecodeJob.java */
    /* loaded from: classes.dex */
    public interface e {
        d.b.a.q.p.a0.a a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DecodeJob.java */
    /* renamed from: d.b.a.q.p.g$g  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public enum EnumC0172g {
        INITIALIZE,
        SWITCH_TO_SOURCE_SERVICE,
        DECODE_DATA
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DecodeJob.java */
    /* loaded from: classes.dex */
    public enum h {
        INITIALIZE,
        RESOURCE_CACHE,
        DATA_CACHE,
        SOURCE,
        ENCODE,
        FINISHED
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(e eVar, p.a<g<?>> aVar) {
        this.f6621d = eVar;
        this.f6622e = aVar;
    }

    private void e() {
        if (Log.isLoggable(F, 2)) {
            long j2 = this.t;
            a("Retrieved data", j2, "data: " + this.z + ", cache key: " + this.x + ", fetcher: " + this.B);
        }
        u<R> uVar = null;
        try {
            uVar = a(this.B, (d.b.a.q.o.d<?>) this.z, this.A);
        } catch (p e2) {
            e2.a(this.y, this.A);
            this.f6619b.add(e2);
        }
        if (uVar != null) {
            b(uVar, this.A);
        } else {
            l();
        }
    }

    private d.b.a.q.p.e f() {
        int i2 = a.f6630b[this.r.ordinal()];
        if (i2 == 1) {
            return new v(this.f6618a, this);
        }
        if (i2 == 2) {
            return new d.b.a.q.p.b(this.f6618a, this);
        }
        if (i2 == 3) {
            return new y(this.f6618a, this);
        }
        if (i2 == 4) {
            return null;
        }
        throw new IllegalStateException("Unrecognized stage: " + this.r);
    }

    private int g() {
        return this.f6627j.ordinal();
    }

    private void h() {
        n();
        this.p.a(new p("Failed to load resource", new ArrayList(this.f6619b)));
        j();
    }

    private void i() {
        if (this.f6624g.a()) {
            k();
        }
    }

    private void j() {
        if (this.f6624g.b()) {
            k();
        }
    }

    private void k() {
        this.f6624g.c();
        this.f6623f.a();
        this.f6618a.a();
        this.D = false;
        this.f6625h = null;
        this.f6626i = null;
        this.o = null;
        this.f6627j = null;
        this.f6628k = null;
        this.p = null;
        this.r = null;
        this.C = null;
        this.w = null;
        this.x = null;
        this.z = null;
        this.A = null;
        this.B = null;
        this.t = 0L;
        this.E = false;
        this.v = null;
        this.f6619b.clear();
        this.f6622e.a(this);
    }

    private void l() {
        this.w = Thread.currentThread();
        this.t = d.b.a.w.f.a();
        boolean z = false;
        while (!this.E && this.C != null && !(z = this.C.a())) {
            this.r = a(this.r);
            this.C = f();
            if (this.r == h.SOURCE) {
                b();
                return;
            }
        }
        if ((this.r == h.FINISHED || this.E) && !z) {
            h();
        }
    }

    private void m() {
        int i2 = a.f6629a[this.s.ordinal()];
        if (i2 == 1) {
            this.r = a(h.INITIALIZE);
            this.C = f();
            l();
        } else if (i2 == 2) {
            l();
        } else if (i2 == 3) {
            e();
        } else {
            throw new IllegalStateException("Unrecognized run reason: " + this.s);
        }
    }

    private void n() {
        this.f6620c.a();
        if (!this.D) {
            this.D = true;
            return;
        }
        throw new IllegalStateException("Already notified");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public g<R> a(d.b.a.e eVar, Object obj, m mVar, d.b.a.q.h hVar, int i2, int i3, Class<?> cls, Class<R> cls2, i iVar, i iVar2, Map<Class<?>, n<?>> map, boolean z, boolean z2, boolean z3, k kVar, b<R> bVar, int i4) {
        this.f6618a.a(eVar, obj, hVar, i2, i3, iVar2, cls, cls2, iVar, kVar, map, z, z2, this.f6621d);
        this.f6625h = eVar;
        this.f6626i = hVar;
        this.f6627j = iVar;
        this.f6628k = mVar;
        this.l = i2;
        this.m = i3;
        this.n = iVar2;
        this.u = z3;
        this.o = kVar;
        this.p = bVar;
        this.q = i4;
        this.s = EnumC0172g.INITIALIZE;
        this.v = obj;
        return this;
    }

    @Override // d.b.a.q.p.e.a
    public void b() {
        this.s = EnumC0172g.SWITCH_TO_SOURCE_SERVICE;
        this.p.a((g<?>) this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean c() {
        h a2 = a(h.INITIALIZE);
        return a2 == h.RESOURCE_CACHE || a2 == h.DATA_CACHE;
    }

    @Override // d.b.a.w.n.a.f
    @g0
    public d.b.a.w.n.c d() {
        return this.f6620c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
        if (r1 != null) goto L_0x0020;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            r5 = this;
            java.lang.String r0 = "DecodeJob"
            java.lang.Object r1 = r5.v
            java.lang.String r2 = "DecodeJob#run(model=%s)"
            d.b.a.w.n.b.a(r2, r1)
            d.b.a.q.o.d<?> r1 = r5.B
            boolean r2 = r5.E     // Catch: all -> 0x0027
            if (r2 == 0) goto L_0x001b
            r5.h()     // Catch: all -> 0x0027
            if (r1 == 0) goto L_0x0017
            r1.b()
        L_0x0017:
            d.b.a.w.n.b.a()
            return
        L_0x001b:
            r5.m()     // Catch: all -> 0x0027
            if (r1 == 0) goto L_0x0023
        L_0x0020:
            r1.b()
        L_0x0023:
            d.b.a.w.n.b.a()
            goto L_0x0064
        L_0x0027:
            r2 = move-exception
            r3 = 3
            boolean r3 = android.util.Log.isLoggable(r0, r3)     // Catch: all -> 0x0066
            if (r3 == 0) goto L_0x004f
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: all -> 0x0066
            r3.<init>()     // Catch: all -> 0x0066
            java.lang.String r4 = "DecodeJob threw unexpectedly, isCancelled: "
            r3.append(r4)     // Catch: all -> 0x0066
            boolean r4 = r5.E     // Catch: all -> 0x0066
            r3.append(r4)     // Catch: all -> 0x0066
            java.lang.String r4 = ", stage: "
            r3.append(r4)     // Catch: all -> 0x0066
            d.b.a.q.p.g$h r4 = r5.r     // Catch: all -> 0x0066
            r3.append(r4)     // Catch: all -> 0x0066
            java.lang.String r3 = r3.toString()     // Catch: all -> 0x0066
            android.util.Log.d(r0, r3, r2)     // Catch: all -> 0x0066
        L_0x004f:
            d.b.a.q.p.g$h r0 = r5.r     // Catch: all -> 0x0066
            d.b.a.q.p.g$h r3 = d.b.a.q.p.g.h.ENCODE     // Catch: all -> 0x0066
            if (r0 == r3) goto L_0x005d
            java.util.List<java.lang.Throwable> r0 = r5.f6619b     // Catch: all -> 0x0066
            r0.add(r2)     // Catch: all -> 0x0066
            r5.h()     // Catch: all -> 0x0066
        L_0x005d:
            boolean r0 = r5.E     // Catch: all -> 0x0066
            if (r0 == 0) goto L_0x0065
            if (r1 == 0) goto L_0x0023
            goto L_0x0020
        L_0x0064:
            return
        L_0x0065:
            throw r2     // Catch: all -> 0x0066
        L_0x0066:
            r0 = move-exception
            if (r1 == 0) goto L_0x006c
            r1.b()
        L_0x006c:
            d.b.a.w.n.b.a()
            goto L_0x0071
        L_0x0070:
            throw r0
        L_0x0071:
            goto L_0x0070
        */
        throw new UnsupportedOperationException("Method not decompiled: d.b.a.q.p.g.run():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DecodeJob.java */
    /* loaded from: classes.dex */
    public static class f {

        /* renamed from: a  reason: collision with root package name */
        private boolean f6637a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f6638b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f6639c;

        f() {
        }

        synchronized boolean a(boolean z) {
            this.f6637a = true;
            return b(z);
        }

        synchronized boolean b() {
            this.f6639c = true;
            return b(false);
        }

        synchronized void c() {
            this.f6638b = false;
            this.f6637a = false;
            this.f6639c = false;
        }

        private boolean b(boolean z) {
            return (this.f6639c || z || this.f6638b) && this.f6637a;
        }

        synchronized boolean a() {
            this.f6638b = true;
            return b(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DecodeJob.java */
    /* loaded from: classes.dex */
    public static class d<Z> {

        /* renamed from: a  reason: collision with root package name */
        private d.b.a.q.h f6634a;

        /* renamed from: b  reason: collision with root package name */
        private m<Z> f6635b;

        /* renamed from: c  reason: collision with root package name */
        private t<Z> f6636c;

        d() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        <X> void a(d.b.a.q.h hVar, m<X> mVar, t<X> tVar) {
            this.f6634a = hVar;
            this.f6635b = mVar;
            this.f6636c = tVar;
        }

        boolean b() {
            return this.f6636c != null;
        }

        void a(e eVar, k kVar) {
            d.b.a.w.n.b.a("DecodeJob.encode");
            try {
                eVar.a().a(this.f6634a, new d.b.a.q.p.d(this.f6635b, this.f6636c, kVar));
            } finally {
                this.f6636c.e();
                d.b.a.w.n.b.a();
            }
        }

        void a() {
            this.f6634a = null;
            this.f6635b = null;
            this.f6636c = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void b(u<R> uVar, d.b.a.q.a aVar) {
        if (uVar instanceof q) {
            ((q) uVar).initialize();
        }
        t tVar = 0;
        if (this.f6623f.b()) {
            uVar = t.b(uVar);
            tVar = uVar;
        }
        a((u) uVar, aVar);
        this.r = h.ENCODE;
        try {
            if (this.f6623f.b()) {
                this.f6623f.a(this.f6621d, this.o);
            }
            i();
        } finally {
            if (tVar != 0) {
                tVar.e();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(boolean z) {
        if (this.f6624g.a(z)) {
            k();
        }
    }

    /* renamed from: a */
    public int compareTo(@g0 g<?> gVar) {
        int g2 = g() - gVar.g();
        return g2 == 0 ? this.q - gVar.q : g2;
    }

    public void a() {
        this.E = true;
        d.b.a.q.p.e eVar = this.C;
        if (eVar != null) {
            eVar.cancel();
        }
    }

    private void a(u<R> uVar, d.b.a.q.a aVar) {
        n();
        this.p.a(uVar, aVar);
    }

    private h a(h hVar) {
        int i2 = a.f6630b[hVar.ordinal()];
        if (i2 == 1) {
            return this.n.a() ? h.DATA_CACHE : a(h.DATA_CACHE);
        }
        if (i2 == 2) {
            return this.u ? h.FINISHED : h.SOURCE;
        }
        if (i2 == 3 || i2 == 4) {
            return h.FINISHED;
        }
        if (i2 == 5) {
            return this.n.b() ? h.RESOURCE_CACHE : a(h.RESOURCE_CACHE);
        }
        throw new IllegalArgumentException("Unrecognized stage: " + hVar);
    }

    @Override // d.b.a.q.p.e.a
    public void a(d.b.a.q.h hVar, Object obj, d.b.a.q.o.d<?> dVar, d.b.a.q.a aVar, d.b.a.q.h hVar2) {
        this.x = hVar;
        this.z = obj;
        this.B = dVar;
        this.A = aVar;
        this.y = hVar2;
        if (Thread.currentThread() != this.w) {
            this.s = EnumC0172g.DECODE_DATA;
            this.p.a((g<?>) this);
            return;
        }
        d.b.a.w.n.b.a("DecodeJob.decodeFromRetrievedData");
        try {
            e();
        } finally {
            d.b.a.w.n.b.a();
        }
    }

    @Override // d.b.a.q.p.e.a
    public void a(d.b.a.q.h hVar, Exception exc, d.b.a.q.o.d<?> dVar, d.b.a.q.a aVar) {
        dVar.b();
        p pVar = new p("Fetching data failed", exc);
        pVar.a(hVar, aVar, dVar.a());
        this.f6619b.add(pVar);
        if (Thread.currentThread() != this.w) {
            this.s = EnumC0172g.SWITCH_TO_SOURCE_SERVICE;
            this.p.a((g<?>) this);
            return;
        }
        l();
    }

    private <Data> u<R> a(d.b.a.q.o.d<?> dVar, Data data, d.b.a.q.a aVar) throws p {
        if (data == null) {
            return null;
        }
        try {
            long a2 = d.b.a.w.f.a();
            u<R> a3 = a((g<R>) data, aVar);
            if (Log.isLoggable(F, 2)) {
                a("Decoded result " + a3, a2);
            }
            return a3;
        } finally {
            dVar.b();
        }
    }

    private <Data> u<R> a(Data data, d.b.a.q.a aVar) throws p {
        return a((g<R>) data, aVar, (s<g<R>, ResourceType, R>) ((s<Data, ?, R>) this.f6618a.a((Class) data.getClass())));
    }

    @g0
    private k a(d.b.a.q.a aVar) {
        k kVar = this.o;
        if (Build.VERSION.SDK_INT < 26 || kVar.a(o.ALLOW_HARDWARE_CONFIG) != null) {
            return kVar;
        }
        if (aVar != d.b.a.q.a.RESOURCE_DISK_CACHE && !this.f6618a.o()) {
            return kVar;
        }
        k kVar2 = new k();
        kVar2.a(this.o);
        kVar2.a(o.ALLOW_HARDWARE_CONFIG, true);
        return kVar2;
    }

    private <Data, ResourceType> u<R> a(Data data, d.b.a.q.a aVar, s<Data, ResourceType, R> sVar) throws p {
        k a2 = a(aVar);
        d.b.a.q.o.e<Data> b2 = this.f6625h.f().b((j) data);
        try {
            return sVar.a(b2, a2, this.l, this.m, new c(aVar));
        } finally {
            b2.b();
        }
    }

    private void a(String str, long j2) {
        a(str, j2, (String) null);
    }

    private void a(String str, long j2, String str2) {
        String str3;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" in ");
        sb.append(d.b.a.w.f.a(j2));
        sb.append(", load key: ");
        sb.append(this.f6628k);
        if (str2 != null) {
            str3 = ", " + str2;
        } else {
            str3 = "";
        }
        sb.append(str3);
        sb.append(", thread: ");
        sb.append(Thread.currentThread().getName());
        Log.v(F, sb.toString());
    }

    @g0
    <Z> u<Z> a(d.b.a.q.a aVar, @g0 u<Z> uVar) {
        n<Z> nVar;
        u<Z> uVar2;
        d.b.a.q.c cVar;
        d.b.a.q.h hVar;
        Class<?> cls = uVar.get().getClass();
        m mVar = null;
        if (aVar != d.b.a.q.a.RESOURCE_DISK_CACHE) {
            n<Z> b2 = this.f6618a.b(cls);
            uVar2 = b2.a(this.f6625h, uVar, this.l, this.m);
            nVar = b2;
        } else {
            uVar2 = uVar;
            nVar = null;
        }
        if (!uVar.equals(uVar2)) {
            uVar.a();
        }
        if (this.f6618a.b((u<?>) uVar2)) {
            mVar = this.f6618a.a((u) uVar2);
            cVar = mVar.a(this.o);
        } else {
            cVar = d.b.a.q.c.NONE;
        }
        if (!this.n.a(!this.f6618a.a(this.x), aVar, cVar)) {
            return uVar2;
        }
        if (mVar != null) {
            int i2 = a.f6631c[cVar.ordinal()];
            if (i2 == 1) {
                hVar = new d.b.a.q.p.c(this.x, this.f6626i);
            } else if (i2 == 2) {
                hVar = new w(this.f6618a.b(), this.x, this.f6626i, this.l, this.m, nVar, cls, this.o);
            } else {
                throw new IllegalArgumentException("Unknown strategy: " + cVar);
            }
            t b3 = t.b(uVar2);
            this.f6623f.a(hVar, mVar, b3);
            return b3;
        }
        throw new j.d(uVar2.get().getClass());
    }
}
