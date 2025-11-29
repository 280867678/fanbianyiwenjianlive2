package com.bumptech.glide.load.engine;

import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.i.h;
import com.bumptech.glide.Priority;
import com.bumptech.glide.Registry;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.engine.f;
import com.bumptech.glide.load.engine.i;
import com.bumptech.glide.load.resource.bitmap.o;
import com.bumptech.glide.util.n.a;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: DecodeJob.java */
/* loaded from: classes.dex */
class h<R> implements f.a, Runnable, Comparable<h<?>>, a.f {
    private static final String T0 = "DecodeJob";
    private int A0;
    private j B0;
    private com.bumptech.glide.load.f C0;
    private b<R> D0;
    private int E0;
    private EnumC0147h F0;
    private g G0;
    private long H0;
    private boolean I0;
    private Object J0;
    private Thread K0;
    private com.bumptech.glide.load.c L0;
    private com.bumptech.glide.load.c M0;
    private Object N0;
    private DataSource O0;
    private com.bumptech.glide.load.j.d<?> P0;
    private volatile com.bumptech.glide.load.engine.f Q0;
    private volatile boolean R0;
    private volatile boolean S0;
    private final e r0;
    private final h.a<h<?>> s0;
    private com.bumptech.glide.e v0;
    private com.bumptech.glide.load.c w0;
    private Priority x0;
    private n y0;
    private int z0;
    private final com.bumptech.glide.load.engine.g<R> o0 = new com.bumptech.glide.load.engine.g<>();
    private final List<Throwable> p0 = new ArrayList();
    private final com.bumptech.glide.util.n.c q0 = com.bumptech.glide.util.n.c.b();
    private final d<?> t0 = new d<>();
    private final f u0 = new f();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DecodeJob.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f3813a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f3814b;

        /* renamed from: c  reason: collision with root package name */
        static final /* synthetic */ int[] f3815c = new int[EncodeStrategy.values().length];

        static {
            try {
                f3815c[EncodeStrategy.SOURCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3815c[EncodeStrategy.TRANSFORMED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f3814b = new int[EnumC0147h.values().length];
            try {
                f3814b[EnumC0147h.RESOURCE_CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3814b[EnumC0147h.DATA_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f3814b[EnumC0147h.SOURCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f3814b[EnumC0147h.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f3814b[EnumC0147h.INITIALIZE.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            f3813a = new int[g.values().length];
            try {
                f3813a[g.INITIALIZE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f3813a[g.SWITCH_TO_SOURCE_SERVICE.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f3813a[g.DECODE_DATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DecodeJob.java */
    /* loaded from: classes.dex */
    public interface b<R> {
        void a(GlideException glideException);

        void a(h<?> hVar);

        void a(u<R> uVar, DataSource dataSource);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DecodeJob.java */
    /* loaded from: classes.dex */
    public final class c<Z> implements i.a<Z> {

        /* renamed from: a  reason: collision with root package name */
        private final DataSource f3816a;

        c(DataSource dataSource) {
            this.f3816a = dataSource;
        }

        @Override // com.bumptech.glide.load.engine.i.a
        @NonNull
        public u<Z> a(@NonNull u<Z> uVar) {
            return h.this.a(this.f3816a, uVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DecodeJob.java */
    /* loaded from: classes.dex */
    public interface e {
        com.bumptech.glide.load.engine.a0.a a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DecodeJob.java */
    /* loaded from: classes.dex */
    public enum g {
        INITIALIZE,
        SWITCH_TO_SOURCE_SERVICE,
        DECODE_DATA
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DecodeJob.java */
    /* renamed from: com.bumptech.glide.load.engine.h$h  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public enum EnumC0147h {
        INITIALIZE,
        RESOURCE_CACHE,
        DATA_CACHE,
        SOURCE,
        ENCODE,
        FINISHED
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(e eVar, h.a<h<?>> aVar) {
        this.r0 = eVar;
        this.s0 = aVar;
    }

    private void h() {
        if (Log.isLoggable(T0, 2)) {
            long j = this.H0;
            a("Retrieved data", j, "data: " + this.N0 + ", cache key: " + this.L0 + ", fetcher: " + this.P0);
        }
        u<R> uVar = null;
        try {
            uVar = a(this.P0, (com.bumptech.glide.load.j.d<?>) this.N0, this.O0);
        } catch (GlideException e2) {
            e2.a(this.M0, this.O0);
            this.p0.add(e2);
        }
        if (uVar != null) {
            b(uVar, this.O0);
        } else {
            o();
        }
    }

    private com.bumptech.glide.load.engine.f i() {
        int i = a.f3814b[this.F0.ordinal()];
        if (i == 1) {
            return new v(this.o0, this);
        }
        if (i == 2) {
            return new com.bumptech.glide.load.engine.c(this.o0, this);
        }
        if (i == 3) {
            return new y(this.o0, this);
        }
        if (i == 4) {
            return null;
        }
        throw new IllegalStateException("Unrecognized stage: " + this.F0);
    }

    private int j() {
        return this.x0.ordinal();
    }

    private void k() {
        q();
        this.D0.a(new GlideException("Failed to load resource", new ArrayList(this.p0)));
        m();
    }

    private void l() {
        if (this.u0.a()) {
            n();
        }
    }

    private void m() {
        if (this.u0.b()) {
            n();
        }
    }

    private void n() {
        this.u0.c();
        this.t0.a();
        this.o0.a();
        this.R0 = false;
        this.v0 = null;
        this.w0 = null;
        this.C0 = null;
        this.x0 = null;
        this.y0 = null;
        this.D0 = null;
        this.F0 = null;
        this.Q0 = null;
        this.K0 = null;
        this.L0 = null;
        this.N0 = null;
        this.O0 = null;
        this.P0 = null;
        this.H0 = 0L;
        this.S0 = false;
        this.J0 = null;
        this.p0.clear();
        this.s0.a(this);
    }

    private void o() {
        this.K0 = Thread.currentThread();
        this.H0 = com.bumptech.glide.util.g.a();
        boolean z = false;
        while (!this.S0 && this.Q0 != null && !(z = this.Q0.a())) {
            this.F0 = a(this.F0);
            this.Q0 = i();
            if (this.F0 == EnumC0147h.SOURCE) {
                b();
                return;
            }
        }
        if ((this.F0 == EnumC0147h.FINISHED || this.S0) && !z) {
            k();
        }
    }

    private void p() {
        int i = a.f3813a[this.G0.ordinal()];
        if (i == 1) {
            this.F0 = a(EnumC0147h.INITIALIZE);
            this.Q0 = i();
            o();
        } else if (i == 2) {
            o();
        } else if (i == 3) {
            h();
        } else {
            throw new IllegalStateException("Unrecognized run reason: " + this.G0);
        }
    }

    private void q() {
        Throwable th;
        this.q0.a();
        if (this.R0) {
            if (this.p0.isEmpty()) {
                th = null;
            } else {
                List<Throwable> list = this.p0;
                th = list.get(list.size() - 1);
            }
            throw new IllegalStateException("Already notified", th);
        }
        this.R0 = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public h<R> a(com.bumptech.glide.e eVar, Object obj, n nVar, com.bumptech.glide.load.c cVar, int i, int i2, Class<?> cls, Class<R> cls2, Priority priority, j jVar, Map<Class<?>, com.bumptech.glide.load.i<?>> map, boolean z, boolean z2, boolean z3, com.bumptech.glide.load.f fVar, b<R> bVar, int i3) {
        this.o0.a(eVar, obj, cVar, i, i2, jVar, cls, cls2, priority, fVar, map, z, z2, this.r0);
        this.v0 = eVar;
        this.w0 = cVar;
        this.x0 = priority;
        this.y0 = nVar;
        this.z0 = i;
        this.A0 = i2;
        this.B0 = jVar;
        this.I0 = z3;
        this.C0 = fVar;
        this.D0 = bVar;
        this.E0 = i3;
        this.G0 = g.INITIALIZE;
        this.J0 = obj;
        return this;
    }

    @Override // com.bumptech.glide.load.engine.f.a
    public void b() {
        this.G0 = g.SWITCH_TO_SOURCE_SERVICE;
        this.D0.a((h<?>) this);
    }

    @Override // com.bumptech.glide.util.n.a.f
    @NonNull
    public com.bumptech.glide.util.n.c f() {
        return this.q0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean g() {
        EnumC0147h a2 = a(EnumC0147h.INITIALIZE);
        return a2 == EnumC0147h.RESOURCE_CACHE || a2 == EnumC0147h.DATA_CACHE;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.bumptech.glide.util.n.b.a("DecodeJob#run(model=%s)", this.J0);
        com.bumptech.glide.load.j.d<?> dVar = this.P0;
        try {
            try {
                if (this.S0) {
                    k();
                    if (dVar != null) {
                        dVar.b();
                    }
                    com.bumptech.glide.util.n.b.a();
                    return;
                }
                p();
                if (dVar != null) {
                    dVar.b();
                }
                com.bumptech.glide.util.n.b.a();
            } catch (com.bumptech.glide.load.engine.b e2) {
                throw e2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DecodeJob.java */
    /* loaded from: classes.dex */
    public static class f {

        /* renamed from: a  reason: collision with root package name */
        private boolean f3821a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f3822b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f3823c;

        f() {
        }

        synchronized boolean a(boolean z) {
            this.f3821a = true;
            return b(z);
        }

        synchronized boolean b() {
            this.f3823c = true;
            return b(false);
        }

        synchronized void c() {
            this.f3822b = false;
            this.f3821a = false;
            this.f3823c = false;
        }

        private boolean b(boolean z) {
            return (this.f3823c || z || this.f3822b) && this.f3821a;
        }

        synchronized boolean a() {
            this.f3822b = true;
            return b(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DecodeJob.java */
    /* loaded from: classes.dex */
    public static class d<Z> {

        /* renamed from: a  reason: collision with root package name */
        private com.bumptech.glide.load.c f3818a;

        /* renamed from: b  reason: collision with root package name */
        private com.bumptech.glide.load.h<Z> f3819b;

        /* renamed from: c  reason: collision with root package name */
        private t<Z> f3820c;

        d() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        <X> void a(com.bumptech.glide.load.c cVar, com.bumptech.glide.load.h<X> hVar, t<X> tVar) {
            this.f3818a = cVar;
            this.f3819b = hVar;
            this.f3820c = tVar;
        }

        boolean b() {
            return this.f3820c != null;
        }

        void a(e eVar, com.bumptech.glide.load.f fVar) {
            com.bumptech.glide.util.n.b.a("DecodeJob.encode");
            try {
                eVar.a().a(this.f3818a, new com.bumptech.glide.load.engine.e(this.f3819b, this.f3820c, fVar));
            } finally {
                this.f3820c.c();
                com.bumptech.glide.util.n.b.a();
            }
        }

        void a() {
            this.f3818a = null;
            this.f3819b = null;
            this.f3820c = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void b(u<R> uVar, DataSource dataSource) {
        if (uVar instanceof q) {
            ((q) uVar).c();
        }
        t tVar = 0;
        if (this.t0.b()) {
            uVar = t.b(uVar);
            tVar = uVar;
        }
        a((u) uVar, dataSource);
        this.F0 = EnumC0147h.ENCODE;
        try {
            if (this.t0.b()) {
                this.t0.a(this.r0, this.C0);
            }
            l();
        } finally {
            if (tVar != 0) {
                tVar.c();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(boolean z) {
        if (this.u0.a(z)) {
            n();
        }
    }

    /* renamed from: a */
    public int compareTo(@NonNull h<?> hVar) {
        int j = j() - hVar.j();
        return j == 0 ? this.E0 - hVar.E0 : j;
    }

    public void a() {
        this.S0 = true;
        com.bumptech.glide.load.engine.f fVar = this.Q0;
        if (fVar != null) {
            fVar.cancel();
        }
    }

    private void a(u<R> uVar, DataSource dataSource) {
        q();
        this.D0.a(uVar, dataSource);
    }

    private EnumC0147h a(EnumC0147h hVar) {
        int i = a.f3814b[hVar.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return this.I0 ? EnumC0147h.FINISHED : EnumC0147h.SOURCE;
            }
            if (i == 3 || i == 4) {
                return EnumC0147h.FINISHED;
            }
            if (i != 5) {
                throw new IllegalArgumentException("Unrecognized stage: " + hVar);
            } else if (this.B0.b()) {
                return EnumC0147h.RESOURCE_CACHE;
            } else {
                return a(EnumC0147h.RESOURCE_CACHE);
            }
        } else if (this.B0.a()) {
            return EnumC0147h.DATA_CACHE;
        } else {
            return a(EnumC0147h.DATA_CACHE);
        }
    }

    @Override // com.bumptech.glide.load.engine.f.a
    public void a(com.bumptech.glide.load.c cVar, Object obj, com.bumptech.glide.load.j.d<?> dVar, DataSource dataSource, com.bumptech.glide.load.c cVar2) {
        this.L0 = cVar;
        this.N0 = obj;
        this.P0 = dVar;
        this.O0 = dataSource;
        this.M0 = cVar2;
        if (Thread.currentThread() != this.K0) {
            this.G0 = g.DECODE_DATA;
            this.D0.a((h<?>) this);
            return;
        }
        com.bumptech.glide.util.n.b.a("DecodeJob.decodeFromRetrievedData");
        try {
            h();
        } finally {
            com.bumptech.glide.util.n.b.a();
        }
    }

    @Override // com.bumptech.glide.load.engine.f.a
    public void a(com.bumptech.glide.load.c cVar, Exception exc, com.bumptech.glide.load.j.d<?> dVar, DataSource dataSource) {
        dVar.b();
        GlideException glideException = new GlideException("Fetching data failed", exc);
        glideException.a(cVar, dataSource, dVar.a());
        this.p0.add(glideException);
        if (Thread.currentThread() != this.K0) {
            this.G0 = g.SWITCH_TO_SOURCE_SERVICE;
            this.D0.a((h<?>) this);
            return;
        }
        o();
    }

    private <Data> u<R> a(com.bumptech.glide.load.j.d<?> dVar, Data data, DataSource dataSource) throws GlideException {
        if (data == null) {
            return null;
        }
        try {
            long a2 = com.bumptech.glide.util.g.a();
            u<R> a3 = a((h<R>) data, dataSource);
            if (Log.isLoggable(T0, 2)) {
                a("Decoded result " + a3, a2);
            }
            return a3;
        } finally {
            dVar.b();
        }
    }

    private <Data> u<R> a(Data data, DataSource dataSource) throws GlideException {
        return a((h<R>) data, dataSource, (s<h<R>, ResourceType, R>) ((s<Data, ?, R>) this.o0.a((Class) data.getClass())));
    }

    @NonNull
    private com.bumptech.glide.load.f a(DataSource dataSource) {
        com.bumptech.glide.load.f fVar = this.C0;
        if (Build.VERSION.SDK_INT < 26) {
            return fVar;
        }
        boolean z = dataSource == DataSource.RESOURCE_DISK_CACHE || this.o0.o();
        Boolean bool = (Boolean) fVar.a(o.k);
        if (bool != null && (!bool.booleanValue() || z)) {
            return fVar;
        }
        com.bumptech.glide.load.f fVar2 = new com.bumptech.glide.load.f();
        fVar2.a(this.C0);
        fVar2.a(o.k, Boolean.valueOf(z));
        return fVar2;
    }

    private <Data, ResourceType> u<R> a(Data data, DataSource dataSource, s<Data, ResourceType, R> sVar) throws GlideException {
        com.bumptech.glide.load.f a2 = a(dataSource);
        com.bumptech.glide.load.j.e<Data> b2 = this.v0.f().b((Registry) data);
        try {
            return sVar.a(b2, a2, this.z0, this.A0, new c(dataSource));
        } finally {
            b2.b();
        }
    }

    private void a(String str, long j) {
        a(str, j, (String) null);
    }

    private void a(String str, long j, String str2) {
        String str3;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" in ");
        sb.append(com.bumptech.glide.util.g.a(j));
        sb.append(", load key: ");
        sb.append(this.y0);
        if (str2 != null) {
            str3 = ", " + str2;
        } else {
            str3 = "";
        }
        sb.append(str3);
        sb.append(", thread: ");
        sb.append(Thread.currentThread().getName());
        Log.v(T0, sb.toString());
    }

    @NonNull
    <Z> u<Z> a(DataSource dataSource, @NonNull u<Z> uVar) {
        com.bumptech.glide.load.i<Z> iVar;
        u<Z> uVar2;
        EncodeStrategy encodeStrategy;
        com.bumptech.glide.load.c cVar;
        Class<?> cls = uVar.get().getClass();
        com.bumptech.glide.load.h hVar = null;
        if (dataSource != DataSource.RESOURCE_DISK_CACHE) {
            com.bumptech.glide.load.i<Z> b2 = this.o0.b(cls);
            uVar2 = b2.transform(this.v0, uVar, this.z0, this.A0);
            iVar = b2;
        } else {
            uVar2 = uVar;
            iVar = null;
        }
        if (!uVar.equals(uVar2)) {
            uVar.recycle();
        }
        if (this.o0.b((u<?>) uVar2)) {
            hVar = this.o0.a((u) uVar2);
            encodeStrategy = hVar.a(this.C0);
        } else {
            encodeStrategy = EncodeStrategy.NONE;
        }
        if (!this.B0.a(!this.o0.a(this.L0), dataSource, encodeStrategy)) {
            return uVar2;
        }
        if (hVar != null) {
            int i = a.f3815c[encodeStrategy.ordinal()];
            if (i == 1) {
                cVar = new com.bumptech.glide.load.engine.d(this.L0, this.w0);
            } else if (i == 2) {
                cVar = new w(this.o0.b(), this.L0, this.w0, this.z0, this.A0, iVar, cls, this.C0);
            } else {
                throw new IllegalArgumentException("Unknown strategy: " + encodeStrategy);
            }
            t b3 = t.b(uVar2);
            this.t0.a(cVar, hVar, b3);
            return b3;
        }
        throw new Registry.NoResultEncoderAvailableException(uVar2.get().getClass());
    }
}
