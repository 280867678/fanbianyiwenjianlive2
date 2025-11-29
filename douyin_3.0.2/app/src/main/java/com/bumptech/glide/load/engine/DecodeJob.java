package com.bumptech.glide.load.engine;

import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.p029h.C0414h;
import com.bumptech.glide.GlideContext;
import com.bumptech.glide.Priority;
import com.bumptech.glide.Registry;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceEncoder;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.DataFetcherGenerator;
import com.bumptech.glide.load.engine.DecodePath;
import com.bumptech.glide.load.engine.p140b.DiskCache;
import com.bumptech.glide.load.p135a.DataFetcher;
import com.bumptech.glide.load.p135a.DataRewinder;
import com.bumptech.glide.load.resource.bitmap.Downsampler;
import com.bumptech.glide.util.LogTime;
import com.bumptech.glide.util.p150a.FactoryPools;
import com.bumptech.glide.util.p150a.GlideTrace;
import com.bumptech.glide.util.p150a.StateVerifier;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* renamed from: com.bumptech.glide.load.engine.h */
/* loaded from: classes.dex */
class DecodeJob<R> implements DataFetcherGenerator.AbstractC1886a, FactoryPools.AbstractC1987c, Comparable<DecodeJob<?>>, Runnable {

    /* renamed from: a */
    private static final String f11894a = "DecodeJob";

    /* renamed from: A */
    private Object f11895A;

    /* renamed from: B */
    private DataSource f11896B;

    /* renamed from: C */
    private DataFetcher<?> f11897C;

    /* renamed from: D */
    private volatile DataFetcherGenerator f11898D;

    /* renamed from: E */
    private volatile boolean f11899E;

    /* renamed from: F */
    private volatile boolean f11900F;

    /* renamed from: e */
    private final AbstractC1891d f11904e;

    /* renamed from: f */
    private final C0414h.AbstractC0415a<DecodeJob<?>> f11905f;

    /* renamed from: i */
    private GlideContext f11908i;

    /* renamed from: j */
    private Key f11909j;

    /* renamed from: k */
    private Priority f11910k;

    /* renamed from: l */
    private EngineKey f11911l;

    /* renamed from: m */
    private int f11912m;

    /* renamed from: n */
    private int f11913n;

    /* renamed from: o */
    private DiskCacheStrategy f11914o;

    /* renamed from: p */
    private Options f11915p;

    /* renamed from: q */
    private AbstractC1888a<R> f11916q;

    /* renamed from: r */
    private int f11917r;

    /* renamed from: s */
    private EnumC1894g f11918s;

    /* renamed from: t */
    private EnumC1893f f11919t;

    /* renamed from: u */
    private long f11920u;

    /* renamed from: v */
    private boolean f11921v;

    /* renamed from: w */
    private Object f11922w;

    /* renamed from: x */
    private Thread f11923x;

    /* renamed from: y */
    private Key f11924y;

    /* renamed from: z */
    private Key f11925z;

    /* renamed from: b */
    private final DecodeHelper<R> f11901b = new DecodeHelper<>();

    /* renamed from: c */
    private final List<Throwable> f11902c = new ArrayList();

    /* renamed from: d */
    private final StateVerifier f11903d = StateVerifier.m24226a();

    /* renamed from: g */
    private final C1890c<?> f11906g = new C1890c<>();

    /* renamed from: h */
    private final C1892e f11907h = new C1892e();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DecodeJob.java */
    /* renamed from: com.bumptech.glide.load.engine.h$a */
    /* loaded from: classes.dex */
    public interface AbstractC1888a<R> {
        /* renamed from: a */
        void mo24853a(GlideException glideException);

        /* renamed from: a */
        void mo24852a(DecodeJob<?> hVar);

        /* renamed from: a */
        void mo24851a(Resource<R> uVar, DataSource dataSource);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DecodeJob.java */
    /* renamed from: com.bumptech.glide.load.engine.h$d */
    /* loaded from: classes.dex */
    public interface AbstractC1891d {
        /* renamed from: a */
        DiskCache mo24859a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DecodeJob.java */
    /* renamed from: com.bumptech.glide.load.engine.h$f */
    /* loaded from: classes.dex */
    public enum EnumC1893f {
        INITIALIZE,
        SWITCH_TO_SOURCE_SERVICE,
        DECODE_DATA
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DecodeJob.java */
    /* renamed from: com.bumptech.glide.load.engine.h$g */
    /* loaded from: classes.dex */
    public enum EnumC1894g {
        INITIALIZE,
        RESOURCE_CACHE,
        DATA_CACHE,
        SOURCE,
        ENCODE,
        FINISHED
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public DecodeJob(AbstractC1891d dVar, C0414h.AbstractC0415a<DecodeJob<?>> aVar) {
        this.f11904e = dVar;
        this.f11905f = aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public DecodeJob<R> m24916a(GlideContext eVar, Object obj, EngineKey nVar, Key cVar, int i, int i2, Class<?> cls, Class<R> cls2, Priority priority, DiskCacheStrategy jVar, Map<Class<?>, Transformation<?>> map, boolean z, boolean z2, boolean z3, Options fVar, AbstractC1888a<R> aVar, int i3) {
        this.f11901b.m24940a(eVar, obj, cVar, i, i2, jVar, cls, cls2, priority, fVar, map, z, z2, this.f11904e);
        this.f11908i = eVar;
        this.f11909j = cVar;
        this.f11910k = priority;
        this.f11911l = nVar;
        this.f11912m = i;
        this.f11913n = i2;
        this.f11914o = jVar;
        this.f11921v = z3;
        this.f11915p = fVar;
        this.f11916q = aVar;
        this.f11917r = i3;
        this.f11919t = EnumC1893f.INITIALIZE;
        this.f11922w = obj;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m24917a() {
        EnumC1894g a = m24912a(EnumC1894g.INITIALIZE);
        return a == EnumC1894g.RESOURCE_CACHE || a == EnumC1894g.DATA_CACHE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m24905a(boolean z) {
        if (this.f11907h.m24887a(z)) {
            m24900g();
        }
    }

    /* renamed from: e */
    private void m24902e() {
        if (this.f11907h.m24888a()) {
            m24900g();
        }
    }

    /* renamed from: f */
    private void m24901f() {
        if (this.f11907h.m24886b()) {
            m24900g();
        }
    }

    /* renamed from: g */
    private void m24900g() {
        this.f11907h.m24884c();
        this.f11906g.m24889b();
        this.f11901b.m24941a();
        this.f11899E = false;
        this.f11908i = null;
        this.f11909j = null;
        this.f11915p = null;
        this.f11910k = null;
        this.f11911l = null;
        this.f11916q = null;
        this.f11918s = null;
        this.f11898D = null;
        this.f11923x = null;
        this.f11924y = null;
        this.f11895A = null;
        this.f11896B = null;
        this.f11897C = null;
        this.f11920u = 0L;
        this.f11900F = false;
        this.f11922w = null;
        this.f11902c.clear();
        this.f11905f.mo24235a(this);
    }

    /* renamed from: a */
    public int compareTo(@NonNull DecodeJob<?> hVar) {
        int h = m24899h() - hVar.m24899h();
        return h == 0 ? this.f11917r - hVar.f11917r : h;
    }

    /* renamed from: h */
    private int m24899h() {
        return this.f11910k.ordinal();
    }

    /* renamed from: b */
    public void m24904b() {
        this.f11900F = true;
        DataFetcherGenerator fVar = this.f11898D;
        if (fVar != null) {
            fVar.mo24797b();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        GlideTrace.m24230a("DecodeJob#run(model=%s)", this.f11922w);
        DataFetcher<?> dVar = this.f11897C;
        try {
            try {
                if (this.f11900F) {
                    m24895l();
                    return;
                }
                m24898i();
                if (dVar != null) {
                    dVar.mo9395b();
                }
                GlideTrace.m24232a();
            } catch (CallbackException e) {
                throw e;
            }
        } finally {
            if (dVar != null) {
                dVar.mo9395b();
            }
            GlideTrace.m24232a();
        }
    }

    /* renamed from: i */
    private void m24898i() {
        switch (this.f11919t) {
            case INITIALIZE:
                this.f11918s = m24912a(EnumC1894g.INITIALIZE);
                this.f11898D = m24897j();
                m24896k();
                return;
            case SWITCH_TO_SOURCE_SERVICE:
                m24896k();
                return;
            case DECODE_DATA:
                m24893n();
                return;
            default:
                throw new IllegalStateException("Unrecognized run reason: " + this.f11919t);
        }
    }

    /* renamed from: j */
    private DataFetcherGenerator m24897j() {
        switch (this.f11918s) {
            case RESOURCE_CACHE:
                return new ResourceCacheGenerator(this.f11901b, this);
            case DATA_CACHE:
                return new DataCacheGenerator(this.f11901b, this);
            case SOURCE:
                return new SourceGenerator(this.f11901b, this);
            case FINISHED:
                return null;
            default:
                throw new IllegalStateException("Unrecognized stage: " + this.f11918s);
        }
    }

    /* renamed from: k */
    private void m24896k() {
        this.f11923x = Thread.currentThread();
        this.f11920u = LogTime.m24208a();
        boolean z = false;
        while (!this.f11900F && this.f11898D != null && !(z = this.f11898D.mo24804a())) {
            this.f11918s = m24912a(this.f11918s);
            this.f11898D = m24897j();
            if (this.f11918s == EnumC1894g.SOURCE) {
                mo24795c();
                return;
            }
        }
        if ((this.f11918s == EnumC1894g.FINISHED || this.f11900F) && !z) {
            m24895l();
        }
    }

    /* renamed from: l */
    private void m24895l() {
        m24894m();
        this.f11916q.mo24853a(new GlideException("Failed to load resource", new ArrayList(this.f11902c)));
        m24901f();
    }

    /* renamed from: a */
    private void m24910a(Resource<R> uVar, DataSource dataSource) {
        m24894m();
        this.f11916q.mo24851a(uVar, dataSource);
    }

    /* renamed from: m */
    private void m24894m() {
        Throwable th;
        this.f11903d.mo24224b();
        if (this.f11899E) {
            if (this.f11902c.isEmpty()) {
                th = null;
            } else {
                List<Throwable> list = this.f11902c;
                th = list.get(list.size() - 1);
            }
            throw new IllegalStateException("Already notified", th);
        }
        this.f11899E = true;
    }

    /* renamed from: a */
    private EnumC1894g m24912a(EnumC1894g gVar) {
        switch (gVar) {
            case RESOURCE_CACHE:
                if (this.f11914o.mo24876b()) {
                    return EnumC1894g.DATA_CACHE;
                }
                return m24912a(EnumC1894g.DATA_CACHE);
            case DATA_CACHE:
                return this.f11921v ? EnumC1894g.FINISHED : EnumC1894g.SOURCE;
            case SOURCE:
            case FINISHED:
                return EnumC1894g.FINISHED;
            case INITIALIZE:
                if (this.f11914o.mo24879a()) {
                    return EnumC1894g.RESOURCE_CACHE;
                }
                return m24912a(EnumC1894g.RESOURCE_CACHE);
            default:
                throw new IllegalArgumentException("Unrecognized stage: " + gVar);
        }
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator.AbstractC1886a
    /* renamed from: c */
    public void mo24795c() {
        this.f11919t = EnumC1893f.SWITCH_TO_SOURCE_SERVICE;
        this.f11916q.mo24852a((DecodeJob<?>) this);
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator.AbstractC1886a
    /* renamed from: a */
    public void mo24799a(Key cVar, Object obj, DataFetcher<?> dVar, DataSource dataSource, Key cVar2) {
        this.f11924y = cVar;
        this.f11895A = obj;
        this.f11897C = dVar;
        this.f11896B = dataSource;
        this.f11925z = cVar2;
        if (Thread.currentThread() != this.f11923x) {
            this.f11919t = EnumC1893f.DECODE_DATA;
            this.f11916q.mo24852a((DecodeJob<?>) this);
            return;
        }
        GlideTrace.m24231a("DecodeJob.decodeFromRetrievedData");
        try {
            m24893n();
        } finally {
            GlideTrace.m24232a();
        }
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator.AbstractC1886a
    /* renamed from: a */
    public void mo24800a(Key cVar, Exception exc, DataFetcher<?> dVar, DataSource dataSource) {
        dVar.mo9395b();
        GlideException glideException = new GlideException("Fetching data failed", exc);
        glideException.m25136a(cVar, dataSource, dVar.mo9397a());
        this.f11902c.add(glideException);
        if (Thread.currentThread() != this.f11923x) {
            this.f11919t = EnumC1893f.SWITCH_TO_SOURCE_SERVICE;
            this.f11916q.mo24852a((DecodeJob<?>) this);
            return;
        }
        m24896k();
    }

    /* renamed from: n */
    private void m24893n() {
        if (Log.isLoggable(f11894a, 2)) {
            long j = this.f11920u;
            m24906a("Retrieved data", j, "data: " + this.f11895A + ", cache key: " + this.f11924y + ", fetcher: " + this.f11897C);
        }
        Resource<R> uVar = null;
        try {
            uVar = m24913a(this.f11897C, (DataFetcher<?>) this.f11895A, this.f11896B);
        } catch (GlideException e) {
            e.m25137a(this.f11925z, this.f11896B);
            this.f11902c.add(e);
        }
        if (uVar != null) {
            m24903b(uVar, this.f11896B);
        } else {
            m24896k();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    private void m24903b(Resource<R> uVar, DataSource dataSource) {
        if (uVar instanceof Initializable) {
            ((Initializable) uVar).mo24569a();
        }
        LockedResource tVar = 0;
        if (this.f11906g.m24892a()) {
            uVar = LockedResource.m24811a(uVar);
            tVar = uVar;
        }
        m24910a((Resource) uVar, dataSource);
        this.f11918s = EnumC1894g.ENCODE;
        try {
            if (this.f11906g.m24892a()) {
                this.f11906g.m24890a(this.f11904e, this.f11915p);
            }
            m24902e();
        } finally {
            if (tVar != 0) {
                tVar.m24812a();
            }
        }
    }

    /* renamed from: a */
    private <Data> Resource<R> m24913a(DataFetcher<?> dVar, Data data, DataSource dataSource) throws GlideException {
        if (data == null) {
            return null;
        }
        try {
            long a = LogTime.m24208a();
            Resource<R> a2 = m24909a((DecodeJob<R>) data, dataSource);
            if (Log.isLoggable(f11894a, 2)) {
                m24907a("Decoded result " + a2, a);
            }
            return a2;
        } finally {
            dVar.mo9395b();
        }
    }

    /* renamed from: a */
    private <Data> Resource<R> m24909a(Data data, DataSource dataSource) throws GlideException {
        return m24908a((DecodeJob<R>) data, dataSource, (LoadPath<DecodeJob<R>, ResourceType, R>) ((LoadPath<Data, ?, R>) this.f11901b.m24932b(data.getClass())));
    }

    @NonNull
    /* renamed from: a */
    private Options m24915a(DataSource dataSource) {
        Options fVar = this.f11915p;
        if (Build.VERSION.SDK_INT < 26) {
            return fVar;
        }
        boolean z = dataSource == DataSource.RESOURCE_DISK_CACHE || this.f11901b.m24920m();
        Boolean bool = (Boolean) fVar.m24791a(Downsampler.f12205f);
        if (bool != null && (!bool.booleanValue() || z)) {
            return fVar;
        }
        Options fVar2 = new Options();
        fVar2.m24788a(this.f11915p);
        fVar2.m24790a(Downsampler.f12205f, Boolean.valueOf(z));
        return fVar2;
    }

    /* renamed from: a */
    private <Data, ResourceType> Resource<R> m24908a(Data data, DataSource dataSource, LoadPath<Data, ResourceType, R> sVar) throws GlideException {
        Options a = m24915a(dataSource);
        DataRewinder<Data> b = this.f11908i.m25434d().m25610b((Registry) data);
        try {
            return sVar.m24814a(b, a, this.f11912m, this.f11913n, new C1889b(dataSource));
        } finally {
            b.mo24784b();
        }
    }

    /* renamed from: a */
    private void m24907a(String str, long j) {
        m24906a(str, j, (String) null);
    }

    /* renamed from: a */
    private void m24906a(String str, long j, String str2) {
        String str3;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" in ");
        sb.append(LogTime.m24207a(j));
        sb.append(", load key: ");
        sb.append(this.f11911l);
        if (str2 != null) {
            str3 = ", " + str2;
        } else {
            str3 = "";
        }
        sb.append(str3);
        sb.append(", thread: ");
        sb.append(Thread.currentThread().getName());
        Log.v(f11894a, sb.toString());
    }

    @Override // com.bumptech.glide.util.p150a.FactoryPools.AbstractC1987c
    @NonNull
    /* renamed from: e_ */
    public StateVerifier mo24234e_() {
        return this.f11903d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    /* renamed from: a */
    <Z> Resource<Z> m24914a(DataSource dataSource, @NonNull Resource<Z> uVar) {
        Transformation<Z> iVar;
        Resource<Z> uVar2;
        EncodeStrategy encodeStrategy;
        ResourceEncoder hVar;
        Key cVar;
        Class<?> cls = uVar.mo24617d().getClass();
        if (dataSource != DataSource.RESOURCE_DISK_CACHE) {
            Transformation<Z> c = this.f11901b.m24930c(cls);
            uVar2 = c.transform(this.f11908i, uVar, this.f11912m, this.f11913n);
            iVar = c;
        } else {
            uVar2 = uVar;
            iVar = null;
        }
        if (!uVar.equals(uVar2)) {
            uVar.mo24566f();
        }
        if (this.f11901b.m24938a((Resource<?>) uVar2)) {
            ResourceEncoder b = this.f11901b.m24933b(uVar2);
            encodeStrategy = b.mo24571a(this.f11915p);
            hVar = b;
        } else {
            encodeStrategy = EncodeStrategy.NONE;
            hVar = null;
        }
        if (!this.f11914o.mo24877a(!this.f11901b.m24939a(this.f11924y), dataSource, encodeStrategy)) {
            return uVar2;
        }
        if (hVar != null) {
            switch (encodeStrategy) {
                case SOURCE:
                    cVar = new C1882d(this.f11924y, this.f11909j);
                    break;
                case TRANSFORMED:
                    cVar = new ResourceCacheKey(this.f11901b.m24924i(), this.f11924y, this.f11909j, this.f11912m, this.f11913n, iVar, cls, this.f11915p);
                    break;
                default:
                    throw new IllegalArgumentException("Unknown strategy: " + encodeStrategy);
            }
            LockedResource a = LockedResource.m24811a(uVar2);
            this.f11906g.m24891a(cVar, hVar, a);
            return a;
        }
        throw new Registry.NoResultEncoderAvailableException(uVar2.mo24617d().getClass());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DecodeJob.java */
    /* renamed from: com.bumptech.glide.load.engine.h$b */
    /* loaded from: classes.dex */
    public final class C1889b<Z> implements DecodePath.AbstractC1895a<Z> {

        /* renamed from: b */
        private final DataSource f11930b;

        C1889b(DataSource dataSource) {
            this.f11930b = dataSource;
        }

        @Override // com.bumptech.glide.load.engine.DecodePath.AbstractC1895a
        @NonNull
        /* renamed from: a */
        public Resource<Z> mo24880a(@NonNull Resource<Z> uVar) {
            return DecodeJob.this.m24914a(this.f11930b, uVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DecodeJob.java */
    /* renamed from: com.bumptech.glide.load.engine.h$e */
    /* loaded from: classes.dex */
    public static class C1892e {

        /* renamed from: a */
        private boolean f11934a;

        /* renamed from: b */
        private boolean f11935b;

        /* renamed from: c */
        private boolean f11936c;

        C1892e() {
        }

        /* renamed from: a */
        synchronized boolean m24887a(boolean z) {
            this.f11934a = true;
            return m24885b(z);
        }

        /* renamed from: a */
        synchronized boolean m24888a() {
            this.f11935b = true;
            return m24885b(false);
        }

        /* renamed from: b */
        synchronized boolean m24886b() {
            this.f11936c = true;
            return m24885b(false);
        }

        /* renamed from: c */
        synchronized void m24884c() {
            this.f11935b = false;
            this.f11934a = false;
            this.f11936c = false;
        }

        /* renamed from: b */
        private boolean m24885b(boolean z) {
            return (this.f11936c || z || this.f11935b) && this.f11934a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DecodeJob.java */
    /* renamed from: com.bumptech.glide.load.engine.h$c */
    /* loaded from: classes.dex */
    public static class C1890c<Z> {

        /* renamed from: a */
        private Key f11931a;

        /* renamed from: b */
        private ResourceEncoder<Z> f11932b;

        /* renamed from: c */
        private LockedResource<Z> f11933c;

        C1890c() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        <X> void m24891a(Key cVar, ResourceEncoder<X> hVar, LockedResource<X> tVar) {
            this.f11931a = cVar;
            this.f11932b = hVar;
            this.f11933c = tVar;
        }

        /* renamed from: a */
        void m24890a(AbstractC1891d dVar, Options fVar) {
            GlideTrace.m24231a("DecodeJob.encode");
            try {
                dVar.mo24859a().mo25022a(this.f11931a, new DataCacheWriter(this.f11932b, this.f11933c, fVar));
            } finally {
                this.f11933c.m24812a();
                GlideTrace.m24232a();
            }
        }

        /* renamed from: a */
        boolean m24892a() {
            return this.f11933c != null;
        }

        /* renamed from: b */
        void m24889b() {
            this.f11931a = null;
            this.f11932b = null;
            this.f11933c = null;
        }
    }
}
