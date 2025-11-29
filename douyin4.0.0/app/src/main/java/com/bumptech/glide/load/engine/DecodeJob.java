package com.bumptech.glide.load.engine;

import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.p032h.C0534h;
import com.bumptech.glide.GlideContext;
import com.bumptech.glide.Priority;
import com.bumptech.glide.Registry;
import com.bumptech.glide.load.AbstractC2119c;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceEncoder;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.DataFetcherGenerator;
import com.bumptech.glide.load.engine.DecodePath;
import com.bumptech.glide.load.engine.p147b.DiskCache;
import com.bumptech.glide.load.p142a.DataFetcher;
import com.bumptech.glide.load.p142a.DataRewinder;
import com.bumptech.glide.load.resource.bitmap.Downsampler;
import com.bumptech.glide.util.LogTime;
import com.bumptech.glide.util.p157a.FactoryPools;
import com.bumptech.glide.util.p157a.GlideTrace;
import com.bumptech.glide.util.p157a.StateVerifier;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* renamed from: com.bumptech.glide.load.engine.h */
/* loaded from: classes.dex */
class DecodeJob<R> implements DataFetcherGenerator.AbstractC2171a, FactoryPools.AbstractC2272c, Comparable<DecodeJob<?>>, Runnable {

    /* renamed from: a */
    private static final String f13638a = "DecodeJob";

    /* renamed from: A */
    private Object f13639A;

    /* renamed from: B */
    private DataSource f13640B;

    /* renamed from: C */
    private DataFetcher<?> f13641C;

    /* renamed from: D */
    private volatile DataFetcherGenerator f13642D;

    /* renamed from: E */
    private volatile boolean f13643E;

    /* renamed from: F */
    private volatile boolean f13644F;

    /* renamed from: e */
    private final AbstractC2176d f13648e;

    /* renamed from: f */
    private final C0534h.AbstractC0535a<DecodeJob<?>> f13649f;

    /* renamed from: i */
    private GlideContext f13652i;

    /* renamed from: j */
    private AbstractC2119c f13653j;

    /* renamed from: k */
    private Priority f13654k;

    /* renamed from: l */
    private EngineKey f13655l;

    /* renamed from: m */
    private int f13656m;

    /* renamed from: n */
    private int f13657n;

    /* renamed from: o */
    private DiskCacheStrategy f13658o;

    /* renamed from: p */
    private Options f13659p;

    /* renamed from: q */
    private AbstractC2173a<R> f13660q;

    /* renamed from: r */
    private int f13661r;

    /* renamed from: s */
    private EnumC2179g f13662s;

    /* renamed from: t */
    private EnumC2178f f13663t;

    /* renamed from: u */
    private long f13664u;

    /* renamed from: v */
    private boolean f13665v;

    /* renamed from: w */
    private Object f13666w;

    /* renamed from: x */
    private Thread f13667x;

    /* renamed from: y */
    private AbstractC2119c f13668y;

    /* renamed from: z */
    private AbstractC2119c f13669z;

    /* renamed from: b */
    private final DecodeHelper<R> f13645b = new DecodeHelper<>();

    /* renamed from: c */
    private final List<Throwable> f13646c = new ArrayList();

    /* renamed from: d */
    private final StateVerifier f13647d = StateVerifier.m27359a();

    /* renamed from: g */
    private final C2175c<?> f13650g = new C2175c<>();

    /* renamed from: h */
    private final C2177e f13651h = new C2177e();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DecodeJob.java */
    /* renamed from: com.bumptech.glide.load.engine.h$a */
    /* loaded from: classes.dex */
    public interface AbstractC2173a<R> {
        /* renamed from: a */
        void mo27986a(GlideException glideException);

        /* renamed from: a */
        void mo27985a(DecodeJob<?> hVar);

        /* renamed from: a */
        void mo27984a(Resource<R> uVar, DataSource dataSource);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DecodeJob.java */
    /* renamed from: com.bumptech.glide.load.engine.h$d */
    /* loaded from: classes.dex */
    public interface AbstractC2176d {
        /* renamed from: a */
        DiskCache mo27992a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DecodeJob.java */
    /* renamed from: com.bumptech.glide.load.engine.h$f */
    /* loaded from: classes.dex */
    public enum EnumC2178f {
        INITIALIZE,
        SWITCH_TO_SOURCE_SERVICE,
        DECODE_DATA
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DecodeJob.java */
    /* renamed from: com.bumptech.glide.load.engine.h$g */
    /* loaded from: classes.dex */
    public enum EnumC2179g {
        INITIALIZE,
        RESOURCE_CACHE,
        DATA_CACHE,
        SOURCE,
        ENCODE,
        FINISHED
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public DecodeJob(AbstractC2176d dVar, C0534h.AbstractC0535a<DecodeJob<?>> aVar) {
        this.f13648e = dVar;
        this.f13649f = aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public DecodeJob<R> m28049a(GlideContext eVar, Object obj, EngineKey nVar, AbstractC2119c cVar, int i, int i2, Class<?> cls, Class<R> cls2, Priority priority, DiskCacheStrategy jVar, Map<Class<?>, Transformation<?>> map, boolean z, boolean z2, boolean z3, Options fVar, AbstractC2173a<R> aVar, int i3) {
        this.f13645b.m28073a(eVar, obj, cVar, i, i2, jVar, cls, cls2, priority, fVar, map, z, z2, this.f13648e);
        this.f13652i = eVar;
        this.f13653j = cVar;
        this.f13654k = priority;
        this.f13655l = nVar;
        this.f13656m = i;
        this.f13657n = i2;
        this.f13658o = jVar;
        this.f13665v = z3;
        this.f13659p = fVar;
        this.f13660q = aVar;
        this.f13661r = i3;
        this.f13663t = EnumC2178f.INITIALIZE;
        this.f13666w = obj;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m28050a() {
        EnumC2179g a = m28045a(EnumC2179g.INITIALIZE);
        return a == EnumC2179g.RESOURCE_CACHE || a == EnumC2179g.DATA_CACHE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m28038a(boolean z) {
        if (this.f13651h.m28020a(z)) {
            m28033g();
        }
    }

    /* renamed from: e */
    private void m28035e() {
        if (this.f13651h.m28021a()) {
            m28033g();
        }
    }

    /* renamed from: f */
    private void m28034f() {
        if (this.f13651h.m28019b()) {
            m28033g();
        }
    }

    /* renamed from: g */
    private void m28033g() {
        this.f13651h.m28017c();
        this.f13650g.m28022b();
        this.f13645b.m28074a();
        this.f13643E = false;
        this.f13652i = null;
        this.f13653j = null;
        this.f13659p = null;
        this.f13654k = null;
        this.f13655l = null;
        this.f13660q = null;
        this.f13662s = null;
        this.f13642D = null;
        this.f13667x = null;
        this.f13668y = null;
        this.f13639A = null;
        this.f13640B = null;
        this.f13641C = null;
        this.f13664u = 0L;
        this.f13644F = false;
        this.f13666w = null;
        this.f13646c.clear();
        this.f13649f.mo27368a(this);
    }

    /* renamed from: a */
    public int compareTo(@NonNull DecodeJob<?> hVar) {
        int h = m28032h() - hVar.m28032h();
        return h == 0 ? this.f13661r - hVar.f13661r : h;
    }

    /* renamed from: h */
    private int m28032h() {
        return this.f13654k.ordinal();
    }

    /* renamed from: b */
    public void m28037b() {
        this.f13644F = true;
        DataFetcherGenerator fVar = this.f13642D;
        if (fVar != null) {
            fVar.mo27930b();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        GlideTrace.m27363a("DecodeJob#run(model=%s)", this.f13666w);
        DataFetcher<?> dVar = this.f13641C;
        try {
            try {
                if (this.f13644F) {
                    m28028l();
                    return;
                }
                m28031i();
                if (dVar != null) {
                    dVar.mo11775b();
                }
                GlideTrace.m27365a();
            } catch (CallbackException e) {
                throw e;
            }
        } finally {
            if (dVar != null) {
                dVar.mo11775b();
            }
            GlideTrace.m27365a();
        }
    }

    /* renamed from: i */
    private void m28031i() {
        switch (this.f13663t) {
            case INITIALIZE:
                this.f13662s = m28045a(EnumC2179g.INITIALIZE);
                this.f13642D = m28030j();
                m28029k();
                return;
            case SWITCH_TO_SOURCE_SERVICE:
                m28029k();
                return;
            case DECODE_DATA:
                m28026n();
                return;
            default:
                throw new IllegalStateException("Unrecognized run reason: " + this.f13663t);
        }
    }

    /* renamed from: j */
    private DataFetcherGenerator m28030j() {
        switch (this.f13662s) {
            case RESOURCE_CACHE:
                return new ResourceCacheGenerator(this.f13645b, this);
            case DATA_CACHE:
                return new DataCacheGenerator(this.f13645b, this);
            case SOURCE:
                return new SourceGenerator(this.f13645b, this);
            case FINISHED:
                return null;
            default:
                throw new IllegalStateException("Unrecognized stage: " + this.f13662s);
        }
    }

    /* renamed from: k */
    private void m28029k() {
        this.f13667x = Thread.currentThread();
        this.f13664u = LogTime.m27341a();
        boolean z = false;
        while (!this.f13644F && this.f13642D != null && !(z = this.f13642D.mo27937a())) {
            this.f13662s = m28045a(this.f13662s);
            this.f13642D = m28030j();
            if (this.f13662s == EnumC2179g.SOURCE) {
                mo27928c();
                return;
            }
        }
        if ((this.f13662s == EnumC2179g.FINISHED || this.f13644F) && !z) {
            m28028l();
        }
    }

    /* renamed from: l */
    private void m28028l() {
        m28027m();
        this.f13660q.mo27986a(new GlideException("Failed to load resource", new ArrayList(this.f13646c)));
        m28034f();
    }

    /* renamed from: a */
    private void m28043a(Resource<R> uVar, DataSource dataSource) {
        m28027m();
        this.f13660q.mo27984a(uVar, dataSource);
    }

    /* renamed from: m */
    private void m28027m() {
        Throwable th;
        this.f13647d.mo27357b();
        if (this.f13643E) {
            if (this.f13646c.isEmpty()) {
                th = null;
            } else {
                List<Throwable> list = this.f13646c;
                th = list.get(list.size() - 1);
            }
            throw new IllegalStateException("Already notified", th);
        }
        this.f13643E = true;
    }

    /* renamed from: a */
    private EnumC2179g m28045a(EnumC2179g gVar) {
        switch (gVar) {
            case RESOURCE_CACHE:
                if (this.f13658o.mo28009b()) {
                    return EnumC2179g.DATA_CACHE;
                }
                return m28045a(EnumC2179g.DATA_CACHE);
            case DATA_CACHE:
                return this.f13665v ? EnumC2179g.FINISHED : EnumC2179g.SOURCE;
            case SOURCE:
            case FINISHED:
                return EnumC2179g.FINISHED;
            case INITIALIZE:
                if (this.f13658o.mo28012a()) {
                    return EnumC2179g.RESOURCE_CACHE;
                }
                return m28045a(EnumC2179g.RESOURCE_CACHE);
            default:
                throw new IllegalArgumentException("Unrecognized stage: " + gVar);
        }
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator.AbstractC2171a
    /* renamed from: c */
    public void mo27928c() {
        this.f13663t = EnumC2178f.SWITCH_TO_SOURCE_SERVICE;
        this.f13660q.mo27985a((DecodeJob<?>) this);
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator.AbstractC2171a
    /* renamed from: a */
    public void mo27932a(AbstractC2119c cVar, Object obj, DataFetcher<?> dVar, DataSource dataSource, AbstractC2119c cVar2) {
        this.f13668y = cVar;
        this.f13639A = obj;
        this.f13641C = dVar;
        this.f13640B = dataSource;
        this.f13669z = cVar2;
        if (Thread.currentThread() != this.f13667x) {
            this.f13663t = EnumC2178f.DECODE_DATA;
            this.f13660q.mo27985a((DecodeJob<?>) this);
            return;
        }
        GlideTrace.m27364a("DecodeJob.decodeFromRetrievedData");
        try {
            m28026n();
        } finally {
            GlideTrace.m27365a();
        }
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator.AbstractC2171a
    /* renamed from: a */
    public void mo27933a(AbstractC2119c cVar, Exception exc, DataFetcher<?> dVar, DataSource dataSource) {
        dVar.mo11775b();
        GlideException glideException = new GlideException("Fetching data failed", exc);
        glideException.m28269a(cVar, dataSource, dVar.mo11777a());
        this.f13646c.add(glideException);
        if (Thread.currentThread() != this.f13667x) {
            this.f13663t = EnumC2178f.SWITCH_TO_SOURCE_SERVICE;
            this.f13660q.mo27985a((DecodeJob<?>) this);
            return;
        }
        m28029k();
    }

    /* renamed from: n */
    private void m28026n() {
        if (Log.isLoggable(f13638a, 2)) {
            long j = this.f13664u;
            m28039a("Retrieved data", j, "data: " + this.f13639A + ", cache key: " + this.f13668y + ", fetcher: " + this.f13641C);
        }
        Resource<R> uVar = null;
        try {
            uVar = m28046a(this.f13641C, (DataFetcher<?>) this.f13639A, this.f13640B);
        } catch (GlideException e) {
            e.m28270a(this.f13669z, this.f13640B);
            this.f13646c.add(e);
        }
        if (uVar != null) {
            m28036b(uVar, this.f13640B);
        } else {
            m28029k();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    private void m28036b(Resource<R> uVar, DataSource dataSource) {
        if (uVar instanceof Initializable) {
            ((Initializable) uVar).mo27702a();
        }
        LockedResource tVar = 0;
        if (this.f13650g.m28025a()) {
            uVar = LockedResource.m27944a(uVar);
            tVar = uVar;
        }
        m28043a((Resource) uVar, dataSource);
        this.f13662s = EnumC2179g.ENCODE;
        try {
            if (this.f13650g.m28025a()) {
                this.f13650g.m28023a(this.f13648e, this.f13659p);
            }
            m28035e();
        } finally {
            if (tVar != 0) {
                tVar.m27945a();
            }
        }
    }

    /* renamed from: a */
    private <Data> Resource<R> m28046a(DataFetcher<?> dVar, Data data, DataSource dataSource) throws GlideException {
        if (data == null) {
            return null;
        }
        try {
            long a = LogTime.m27341a();
            Resource<R> a2 = m28042a((DecodeJob<R>) data, dataSource);
            if (Log.isLoggable(f13638a, 2)) {
                m28040a("Decoded result " + a2, a);
            }
            return a2;
        } finally {
            dVar.mo11775b();
        }
    }

    /* renamed from: a */
    private <Data> Resource<R> m28042a(Data data, DataSource dataSource) throws GlideException {
        return m28041a((DecodeJob<R>) data, dataSource, (LoadPath<DecodeJob<R>, ResourceType, R>) ((LoadPath<Data, ?, R>) this.f13645b.m28065b(data.getClass())));
    }

    @NonNull
    /* renamed from: a */
    private Options m28048a(DataSource dataSource) {
        Options fVar = this.f13659p;
        if (Build.VERSION.SDK_INT < 26) {
            return fVar;
        }
        boolean z = dataSource == DataSource.RESOURCE_DISK_CACHE || this.f13645b.m28053m();
        Boolean bool = (Boolean) fVar.m27924a(Downsampler.f13949f);
        if (bool != null && (!bool.booleanValue() || z)) {
            return fVar;
        }
        Options fVar2 = new Options();
        fVar2.m27921a(this.f13659p);
        fVar2.m27923a(Downsampler.f13949f, Boolean.valueOf(z));
        return fVar2;
    }

    /* renamed from: a */
    private <Data, ResourceType> Resource<R> m28041a(Data data, DataSource dataSource, LoadPath<Data, ResourceType, R> sVar) throws GlideException {
        Options a = m28048a(dataSource);
        DataRewinder<Data> b = this.f13652i.m28567d().m28743b((Registry) data);
        try {
            return sVar.m27947a(b, a, this.f13656m, this.f13657n, new C2174b(dataSource));
        } finally {
            b.mo27917b();
        }
    }

    /* renamed from: a */
    private void m28040a(String str, long j) {
        m28039a(str, j, (String) null);
    }

    /* renamed from: a */
    private void m28039a(String str, long j, String str2) {
        String str3;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" in ");
        sb.append(LogTime.m27340a(j));
        sb.append(", load key: ");
        sb.append(this.f13655l);
        if (str2 != null) {
            str3 = ", " + str2;
        } else {
            str3 = "";
        }
        sb.append(str3);
        sb.append(", thread: ");
        sb.append(Thread.currentThread().getName());
        Log.v(f13638a, sb.toString());
    }

    @Override // com.bumptech.glide.util.p157a.FactoryPools.AbstractC2272c
    @NonNull
    /* renamed from: d_ */
    public StateVerifier mo27367d_() {
        return this.f13647d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    /* renamed from: a */
    <Z> Resource<Z> m28047a(DataSource dataSource, @NonNull Resource<Z> uVar) {
        Transformation<Z> iVar;
        Resource<Z> uVar2;
        EncodeStrategy encodeStrategy;
        ResourceEncoder hVar;
        AbstractC2119c cVar;
        Class<?> cls = uVar.mo27750d().getClass();
        if (dataSource != DataSource.RESOURCE_DISK_CACHE) {
            Transformation<Z> c = this.f13645b.m28063c(cls);
            uVar2 = c.transform(this.f13652i, uVar, this.f13656m, this.f13657n);
            iVar = c;
        } else {
            uVar2 = uVar;
            iVar = null;
        }
        if (!uVar.equals(uVar2)) {
            uVar.mo27699f();
        }
        if (this.f13645b.m28071a((Resource<?>) uVar2)) {
            ResourceEncoder b = this.f13645b.m28066b(uVar2);
            encodeStrategy = b.mo27704a(this.f13659p);
            hVar = b;
        } else {
            encodeStrategy = EncodeStrategy.NONE;
            hVar = null;
        }
        if (!this.f13658o.mo28010a(!this.f13645b.m28072a(this.f13668y), dataSource, encodeStrategy)) {
            return uVar2;
        }
        if (hVar != null) {
            switch (encodeStrategy) {
                case SOURCE:
                    cVar = new C2167d(this.f13668y, this.f13653j);
                    break;
                case TRANSFORMED:
                    cVar = new ResourceCacheKey(this.f13645b.m28057i(), this.f13668y, this.f13653j, this.f13656m, this.f13657n, iVar, cls, this.f13659p);
                    break;
                default:
                    throw new IllegalArgumentException("Unknown strategy: " + encodeStrategy);
            }
            LockedResource a = LockedResource.m27944a(uVar2);
            this.f13650g.m28024a(cVar, hVar, a);
            return a;
        }
        throw new Registry.NoResultEncoderAvailableException(uVar2.mo27750d().getClass());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DecodeJob.java */
    /* renamed from: com.bumptech.glide.load.engine.h$b */
    /* loaded from: classes.dex */
    public final class C2174b<Z> implements DecodePath.AbstractC2180a<Z> {

        /* renamed from: b */
        private final DataSource f13674b;

        C2174b(DataSource dataSource) {
            this.f13674b = dataSource;
        }

        @Override // com.bumptech.glide.load.engine.DecodePath.AbstractC2180a
        @NonNull
        /* renamed from: a */
        public Resource<Z> mo28013a(@NonNull Resource<Z> uVar) {
            return DecodeJob.this.m28047a(this.f13674b, uVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DecodeJob.java */
    /* renamed from: com.bumptech.glide.load.engine.h$e */
    /* loaded from: classes.dex */
    public static class C2177e {

        /* renamed from: a */
        private boolean f13678a;

        /* renamed from: b */
        private boolean f13679b;

        /* renamed from: c */
        private boolean f13680c;

        C2177e() {
        }

        /* renamed from: a */
        synchronized boolean m28020a(boolean z) {
            this.f13678a = true;
            return m28018b(z);
        }

        /* renamed from: a */
        synchronized boolean m28021a() {
            this.f13679b = true;
            return m28018b(false);
        }

        /* renamed from: b */
        synchronized boolean m28019b() {
            this.f13680c = true;
            return m28018b(false);
        }

        /* renamed from: c */
        synchronized void m28017c() {
            this.f13679b = false;
            this.f13678a = false;
            this.f13680c = false;
        }

        /* renamed from: b */
        private boolean m28018b(boolean z) {
            return (this.f13680c || z || this.f13679b) && this.f13678a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DecodeJob.java */
    /* renamed from: com.bumptech.glide.load.engine.h$c */
    /* loaded from: classes.dex */
    public static class C2175c<Z> {

        /* renamed from: a */
        private AbstractC2119c f13675a;

        /* renamed from: b */
        private ResourceEncoder<Z> f13676b;

        /* renamed from: c */
        private LockedResource<Z> f13677c;

        C2175c() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        <X> void m28024a(AbstractC2119c cVar, ResourceEncoder<X> hVar, LockedResource<X> tVar) {
            this.f13675a = cVar;
            this.f13676b = hVar;
            this.f13677c = tVar;
        }

        /* renamed from: a */
        void m28023a(AbstractC2176d dVar, Options fVar) {
            GlideTrace.m27364a("DecodeJob.encode");
            try {
                dVar.mo27992a().mo28155a(this.f13675a, new DataCacheWriter(this.f13676b, this.f13677c, fVar));
            } finally {
                this.f13677c.m27945a();
                GlideTrace.m27365a();
            }
        }

        /* renamed from: a */
        boolean m28025a() {
            return this.f13677c != null;
        }

        /* renamed from: b */
        void m28022b() {
            this.f13675a = null;
            this.f13676b = null;
            this.f13677c = null;
        }
    }
}
