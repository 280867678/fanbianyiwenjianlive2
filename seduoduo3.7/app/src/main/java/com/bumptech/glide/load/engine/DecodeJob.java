package com.bumptech.glide.load.engine;

import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.util.Pools;
import com.bumptech.glide.GlideContext;
import com.bumptech.glide.Priority;
import com.bumptech.glide.Registry;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceEncoder;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.data.DataRewinder;
import com.bumptech.glide.load.engine.DataFetcherGenerator;
import com.bumptech.glide.load.engine.DecodePath;
import com.bumptech.glide.load.engine.cache.DiskCache;
import com.bumptech.glide.load.resource.bitmap.Downsampler;
import com.bumptech.glide.util.LogTime;
import com.bumptech.glide.util.pool.FactoryPools;
import com.bumptech.glide.util.pool.GlideTrace;
import com.bumptech.glide.util.pool.StateVerifier;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class DecodeJob<R> implements DataFetcherGenerator.FetcherReadyCallback, Runnable, Comparable<DecodeJob<?>>, FactoryPools.Poolable {

    /* renamed from: A */
    public DataSource f11501A;

    /* renamed from: B */
    public DataFetcher<?> f11502B;

    /* renamed from: C */
    public volatile DataFetcherGenerator f11503C;

    /* renamed from: D */
    public volatile boolean f11504D;

    /* renamed from: E */
    public volatile boolean f11505E;

    /* renamed from: F */
    public boolean f11506F;

    /* renamed from: d */
    public final DiskCacheProvider f11510d;

    /* renamed from: e */
    public final Pools.Pool<DecodeJob<?>> f11511e;

    /* renamed from: h */
    public GlideContext f11514h;

    /* renamed from: i */
    public Key f11515i;

    /* renamed from: j */
    public Priority f11516j;

    /* renamed from: k */
    public EngineKey f11517k;

    /* renamed from: l */
    public int f11518l;

    /* renamed from: m */
    public int f11519m;

    /* renamed from: n */
    public DiskCacheStrategy f11520n;

    /* renamed from: o */
    public Options f11521o;

    /* renamed from: p */
    public Callback<R> f11522p;

    /* renamed from: q */
    public int f11523q;

    /* renamed from: r */
    public Stage f11524r;

    /* renamed from: s */
    public RunReason f11525s;

    /* renamed from: t */
    public long f11526t;

    /* renamed from: u */
    public boolean f11527u;

    /* renamed from: v */
    public Object f11528v;

    /* renamed from: w */
    public Thread f11529w;

    /* renamed from: x */
    public Key f11530x;

    /* renamed from: y */
    public Key f11531y;

    /* renamed from: z */
    public Object f11532z;

    /* renamed from: a */
    public final DecodeHelper<R> f11507a = new DecodeHelper<>();

    /* renamed from: b */
    public final List<Throwable> f11508b = new ArrayList();

    /* renamed from: c */
    public final StateVerifier f11509c = StateVerifier.m32031a();

    /* renamed from: f */
    public final DeferredEncodeManager<?> f11512f = new DeferredEncodeManager<>();

    /* renamed from: g */
    public final ReleaseManager f11513g = new ReleaseManager();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.engine.DecodeJob$1 */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C28371 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f11533a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f11534b;

        /* renamed from: c */
        public static final /* synthetic */ int[] f11535c = new int[EncodeStrategy.values().length];

        static {
            try {
                f11535c[EncodeStrategy.SOURCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11535c[EncodeStrategy.TRANSFORMED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f11534b = new int[Stage.values().length];
            try {
                f11534b[Stage.RESOURCE_CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11534b[Stage.DATA_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f11534b[Stage.SOURCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f11534b[Stage.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f11534b[Stage.INITIALIZE.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            f11533a = new int[RunReason.values().length];
            try {
                f11533a[RunReason.INITIALIZE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f11533a[RunReason.SWITCH_TO_SOURCE_SERVICE.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f11533a[RunReason.DECODE_DATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface Callback<R> {
        /* renamed from: a */
        void mo32881a(DecodeJob<?> decodeJob);

        /* renamed from: a */
        void mo32880a(GlideException glideException);

        /* renamed from: a */
        void mo32879a(Resource<R> resource, DataSource dataSource, boolean z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class DecodeCallback<Z> implements DecodePath.DecodeCallback<Z> {

        /* renamed from: a */
        public final DataSource f11536a;

        public DecodeCallback(DataSource dataSource) {
            this.f11536a = dataSource;
        }

        @Override // com.bumptech.glide.load.engine.DecodePath.DecodeCallback
        @NonNull
        /* renamed from: a */
        public Resource<Z> mo32901a(@NonNull Resource<Z> resource) {
            return DecodeJob.this.m32935a(this.f11536a, resource);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface DiskCacheProvider {
        /* renamed from: a */
        DiskCache mo32886a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public enum RunReason {
        INITIALIZE,
        SWITCH_TO_SOURCE_SERVICE,
        DECODE_DATA
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public enum Stage {
        INITIALIZE,
        RESOURCE_CACHE,
        DATA_CACHE,
        SOURCE,
        ENCODE,
        FINISHED
    }

    public DecodeJob(DiskCacheProvider diskCacheProvider, Pools.Pool<DecodeJob<?>> pool) {
        this.f11510d = diskCacheProvider;
        this.f11511e = pool;
    }

    /* renamed from: a */
    public DecodeJob<R> m32937a(GlideContext glideContext, Object obj, EngineKey engineKey, Key key, int i, int i2, Class<?> cls, Class<R> cls2, Priority priority, DiskCacheStrategy diskCacheStrategy, Map<Class<?>, Transformation<?>> map, boolean z, boolean z2, boolean z3, Options options, Callback<R> callback, int i3) {
        this.f11507a.m32961a(glideContext, obj, key, i, i2, diskCacheStrategy, cls, cls2, priority, options, map, z, z2, this.f11510d);
        this.f11514h = glideContext;
        this.f11515i = key;
        this.f11516j = priority;
        this.f11517k = engineKey;
        this.f11518l = i;
        this.f11519m = i2;
        this.f11520n = diskCacheStrategy;
        this.f11527u = z3;
        this.f11521o = options;
        this.f11522p = callback;
        this.f11523q = i3;
        this.f11525s = RunReason.INITIALIZE;
        this.f11528v = obj;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public final void m32925b(Resource<R> resource, DataSource dataSource, boolean z) {
        if (resource instanceof Initializable) {
            ((Initializable) resource).mo32402c();
        }
        LockedResource lockedResource = 0;
        if (this.f11512f.m32910b()) {
            resource = LockedResource.m32833b(resource);
            lockedResource = resource;
        }
        m32931a(resource, dataSource, z);
        this.f11524r = Stage.ENCODE;
        try {
            if (this.f11512f.m32910b()) {
                this.f11512f.m32911a(this.f11510d, this.f11521o);
            }
            m32920i();
        } finally {
            if (lockedResource != 0) {
                lockedResource.m32831e();
            }
        }
    }

    @Override // com.bumptech.glide.util.pool.FactoryPools.Poolable
    @NonNull
    /* renamed from: c */
    public StateVerifier mo32037c() {
        return this.f11509c;
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator.FetcherReadyCallback
    /* renamed from: d */
    public void mo32818d() {
        this.f11525s = RunReason.SWITCH_TO_SOURCE_SERVICE;
        this.f11522p.mo32881a((DecodeJob<?>) this);
    }

    /* renamed from: e */
    public final void m32924e() {
        if (Log.isLoggable("DecodeJob", 2)) {
            long j = this.f11526t;
            m32927a("Retrieved data", j, "data: " + this.f11532z + ", cache key: " + this.f11530x + ", fetcher: " + this.f11502B);
        }
        Resource<R> resource = null;
        try {
            resource = m32934a(this.f11502B, (DataFetcher<?>) this.f11532z, this.f11501A);
        } catch (GlideException e) {
            e.m32852a(this.f11531y, this.f11501A);
            this.f11508b.add(e);
        }
        if (resource != null) {
            m32925b(resource, this.f11501A, this.f11506F);
        } else {
            m32917p();
        }
    }

    /* renamed from: f */
    public final DataFetcherGenerator m32923f() {
        int i = C28371.f11534b[this.f11524r.ordinal()];
        if (i == 1) {
            return new ResourceCacheGenerator(this.f11507a, this);
        }
        if (i == 2) {
            return new DataCacheGenerator(this.f11507a, this);
        }
        if (i == 3) {
            return new SourceGenerator(this.f11507a, this);
        }
        if (i == 4) {
            return null;
        }
        throw new IllegalStateException("Unrecognized stage: " + this.f11524r);
    }

    /* renamed from: g */
    public final int m32922g() {
        return this.f11516j.ordinal();
    }

    /* renamed from: h */
    public final void m32921h() {
        m32915r();
        this.f11522p.mo32880a(new GlideException("Failed to load resource", new ArrayList(this.f11508b)));
        m32919j();
    }

    /* renamed from: i */
    public final void m32920i() {
        if (this.f11513g.m32909a()) {
            m32918k();
        }
    }

    /* renamed from: j */
    public final void m32919j() {
        if (this.f11513g.m32907b()) {
            m32918k();
        }
    }

    /* renamed from: k */
    public final void m32918k() {
        this.f11513g.m32905c();
        this.f11512f.m32913a();
        this.f11507a.m32962a();
        this.f11504D = false;
        this.f11514h = null;
        this.f11515i = null;
        this.f11521o = null;
        this.f11516j = null;
        this.f11517k = null;
        this.f11522p = null;
        this.f11524r = null;
        this.f11503C = null;
        this.f11529w = null;
        this.f11530x = null;
        this.f11532z = null;
        this.f11501A = null;
        this.f11502B = null;
        this.f11526t = 0L;
        this.f11505E = false;
        this.f11528v = null;
        this.f11508b.clear();
        this.f11511e.mo32038a(this);
    }

    /* renamed from: p */
    public final void m32917p() {
        this.f11529w = Thread.currentThread();
        this.f11526t = LogTime.m32096a();
        boolean z = false;
        while (!this.f11505E && this.f11503C != null && !(z = this.f11503C.mo32827a())) {
            this.f11524r = m32933a(this.f11524r);
            this.f11503C = m32923f();
            if (this.f11524r == Stage.SOURCE) {
                mo32818d();
                return;
            }
        }
        if ((this.f11524r == Stage.FINISHED || this.f11505E) && !z) {
            m32921h();
        }
    }

    /* renamed from: q */
    public final void m32916q() {
        int i = C28371.f11533a[this.f11525s.ordinal()];
        if (i == 1) {
            this.f11524r = m32933a(Stage.INITIALIZE);
            this.f11503C = m32923f();
            m32917p();
        } else if (i == 2) {
            m32917p();
        } else if (i == 3) {
            m32924e();
        } else {
            throw new IllegalStateException("Unrecognized run reason: " + this.f11525s);
        }
    }

    /* renamed from: r */
    public final void m32915r() {
        Throwable th;
        this.f11509c.mo32029b();
        if (this.f11504D) {
            if (this.f11508b.isEmpty()) {
                th = null;
            } else {
                List<Throwable> list = this.f11508b;
                th = list.get(list.size() - 1);
            }
            throw new IllegalStateException("Already notified", th);
        }
        this.f11504D = true;
    }

    @Override // java.lang.Runnable
    public void run() {
        GlideTrace.m32033a("DecodeJob#run(model=%s)", this.f11528v);
        DataFetcher<?> dataFetcher = this.f11502B;
        try {
            try {
                if (this.f11505E) {
                    m32921h();
                    return;
                }
                m32916q();
                if (dataFetcher != null) {
                    dataFetcher.mo14517b();
                }
                GlideTrace.m32035a();
            } catch (CallbackException e) {
                throw e;
            } catch (Throwable th) {
                if (Log.isLoggable("DecodeJob", 3)) {
                    Log.d("DecodeJob", "DecodeJob threw unexpectedly, isCancelled: " + this.f11505E + ", stage: " + this.f11524r, th);
                }
                if (this.f11524r != Stage.ENCODE) {
                    this.f11508b.add(th);
                    m32921h();
                }
                if (!this.f11505E) {
                    throw th;
                }
                throw th;
            }
        } finally {
            if (dataFetcher != null) {
                dataFetcher.mo14517b();
            }
            GlideTrace.m32035a();
        }
    }

    /* renamed from: s */
    public boolean m32914s() {
        Stage a = m32933a(Stage.INITIALIZE);
        return a == Stage.RESOURCE_CACHE || a == Stage.DATA_CACHE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class ReleaseManager {

        /* renamed from: a */
        public boolean f11540a;

        /* renamed from: b */
        public boolean f11541b;

        /* renamed from: c */
        public boolean f11542c;

        /* renamed from: a */
        public synchronized boolean m32909a() {
            this.f11541b = true;
            return m32908a(false);
        }

        /* renamed from: b */
        public synchronized boolean m32906b(boolean z) {
            this.f11540a = true;
            return m32908a(z);
        }

        /* renamed from: c */
        public synchronized void m32905c() {
            this.f11541b = false;
            this.f11540a = false;
            this.f11542c = false;
        }

        /* renamed from: a */
        public final boolean m32908a(boolean z) {
            return (this.f11542c || z || this.f11541b) && this.f11540a;
        }

        /* renamed from: b */
        public synchronized boolean m32907b() {
            this.f11542c = true;
            return m32908a(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class DeferredEncodeManager<Z> {

        /* renamed from: a */
        public Key f11537a;

        /* renamed from: b */
        public ResourceEncoder<Z> f11538b;

        /* renamed from: c */
        public LockedResource<Z> f11539c;

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public <X> void m32912a(Key key, ResourceEncoder<X> resourceEncoder, LockedResource<X> lockedResource) {
            this.f11537a = key;
            this.f11538b = resourceEncoder;
            this.f11539c = lockedResource;
        }

        /* renamed from: b */
        public boolean m32910b() {
            return this.f11539c != null;
        }

        /* renamed from: a */
        public void m32911a(DiskCacheProvider diskCacheProvider, Options options) {
            GlideTrace.m32034a("DecodeJob.encode");
            try {
                diskCacheProvider.mo32886a().mo32738a(this.f11537a, new DataCacheWriter(this.f11538b, this.f11539c, options));
            } finally {
                this.f11539c.m32831e();
                GlideTrace.m32035a();
            }
        }

        /* renamed from: a */
        public void m32913a() {
            this.f11537a = null;
            this.f11538b = null;
            this.f11539c = null;
        }
    }

    /* renamed from: a */
    public void m32926a(boolean z) {
        if (this.f11513g.m32906b(z)) {
            m32918k();
        }
    }

    /* renamed from: a */
    public int compareTo(@NonNull DecodeJob<?> decodeJob) {
        int g = m32922g() - decodeJob.m32922g();
        return g == 0 ? this.f11523q - decodeJob.f11523q : g;
    }

    /* renamed from: a */
    public void m32938a() {
        this.f11505E = true;
        DataFetcherGenerator dataFetcherGenerator = this.f11503C;
        if (dataFetcherGenerator != null) {
            dataFetcherGenerator.cancel();
        }
    }

    /* renamed from: a */
    public final void m32931a(Resource<R> resource, DataSource dataSource, boolean z) {
        m32915r();
        this.f11522p.mo32879a(resource, dataSource, z);
    }

    /* renamed from: a */
    public final Stage m32933a(Stage stage) {
        int i = C28371.f11534b[stage.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return this.f11527u ? Stage.FINISHED : Stage.SOURCE;
            }
            if (i == 3 || i == 4) {
                return Stage.FINISHED;
            }
            if (i != 5) {
                throw new IllegalArgumentException("Unrecognized stage: " + stage);
            } else if (this.f11520n.mo32897b()) {
                return Stage.RESOURCE_CACHE;
            } else {
                return m32933a(Stage.RESOURCE_CACHE);
            }
        } else if (this.f11520n.mo32900a()) {
            return Stage.DATA_CACHE;
        } else {
            return m32933a(Stage.DATA_CACHE);
        }
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator.FetcherReadyCallback
    /* renamed from: a */
    public void mo32825a(Key key, Object obj, DataFetcher<?> dataFetcher, DataSource dataSource, Key key2) {
        this.f11530x = key;
        this.f11532z = obj;
        this.f11502B = dataFetcher;
        this.f11501A = dataSource;
        this.f11531y = key2;
        boolean z = false;
        if (key != this.f11507a.m32952c().get(0)) {
            z = true;
        }
        this.f11506F = z;
        if (Thread.currentThread() != this.f11529w) {
            this.f11525s = RunReason.DECODE_DATA;
            this.f11522p.mo32881a((DecodeJob<?>) this);
            return;
        }
        GlideTrace.m32034a("DecodeJob.decodeFromRetrievedData");
        try {
            m32924e();
        } finally {
            GlideTrace.m32035a();
        }
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator.FetcherReadyCallback
    /* renamed from: a */
    public void mo32826a(Key key, Exception exc, DataFetcher<?> dataFetcher, DataSource dataSource) {
        dataFetcher.mo14517b();
        GlideException glideException = new GlideException("Fetching data failed", exc);
        glideException.m32851a(key, dataSource, dataFetcher.mo14519a());
        this.f11508b.add(glideException);
        if (Thread.currentThread() != this.f11529w) {
            this.f11525s = RunReason.SWITCH_TO_SOURCE_SERVICE;
            this.f11522p.mo32881a((DecodeJob<?>) this);
            return;
        }
        m32917p();
    }

    /* renamed from: a */
    public final <Data> Resource<R> m32934a(DataFetcher<?> dataFetcher, Data data, DataSource dataSource) throws GlideException {
        if (data == null) {
            return null;
        }
        try {
            long a = LogTime.m32096a();
            Resource<R> a2 = m32930a((DecodeJob<R>) data, dataSource);
            if (Log.isLoggable("DecodeJob", 2)) {
                m32928a("Decoded result " + a2, a);
            }
            return a2;
        } finally {
            dataFetcher.mo14517b();
        }
    }

    /* renamed from: a */
    public final <Data> Resource<R> m32930a(Data data, DataSource dataSource) throws GlideException {
        return m32929a((DecodeJob<R>) data, dataSource, (LoadPath<DecodeJob<R>, ResourceType, R>) ((LoadPath<Data, ?, R>) this.f11507a.m32957a((Class) data.getClass())));
    }

    @NonNull
    /* renamed from: a */
    public final Options m32936a(DataSource dataSource) {
        Options options = this.f11521o;
        if (Build.VERSION.SDK_INT < 26) {
            return options;
        }
        boolean z = dataSource == DataSource.RESOURCE_DISK_CACHE || this.f11507a.m32939o();
        Boolean bool = (Boolean) options.m33019a(Downsampler.f11975e);
        if (bool != null && (!bool.booleanValue() || z)) {
            return options;
        }
        Options options2 = new Options();
        options2.m33016a(this.f11521o);
        options2.m33018a(Downsampler.f11975e, Boolean.valueOf(z));
        return options2;
    }

    /* renamed from: a */
    public final <Data, ResourceType> Resource<R> m32929a(Data data, DataSource dataSource, LoadPath<Data, ResourceType, R> loadPath) throws GlideException {
        Options a = m32936a(dataSource);
        DataRewinder<Data> b = this.f11514h.m33186g().m33158b((Registry) data);
        try {
            return loadPath.m32836a(b, a, this.f11518l, this.f11519m, new DecodeCallback(dataSource));
        } finally {
            b.mo32454b();
        }
    }

    /* renamed from: a */
    public final void m32928a(String str, long j) {
        m32927a(str, j, (String) null);
    }

    /* renamed from: a */
    public final void m32927a(String str, long j, String str2) {
        String str3;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" in ");
        sb.append(LogTime.m32095a(j));
        sb.append(", load key: ");
        sb.append(this.f11517k);
        if (str2 != null) {
            str3 = ", " + str2;
        } else {
            str3 = "";
        }
        sb.append(str3);
        sb.append(", thread: ");
        sb.append(Thread.currentThread().getName());
        Log.v("DecodeJob", sb.toString());
    }

    @NonNull
    /* renamed from: a */
    public <Z> Resource<Z> m32935a(DataSource dataSource, @NonNull Resource<Z> resource) {
        Transformation<Z> transformation;
        Resource<Z> resource2;
        EncodeStrategy encodeStrategy;
        Key key;
        Class<?> cls = resource.get().getClass();
        ResourceEncoder<Z> resourceEncoder = null;
        if (dataSource != DataSource.RESOURCE_DISK_CACHE) {
            Transformation<Z> b = this.f11507a.m32953b(cls);
            resource2 = b.mo32401a(this.f11514h, resource, this.f11518l, this.f11519m);
            transformation = b;
        } else {
            resource2 = resource;
            transformation = null;
        }
        if (!resource.equals(resource2)) {
            resource.mo32404a();
        }
        if (this.f11507a.m32954b((Resource<?>) resource2)) {
            resourceEncoder = this.f11507a.m32959a((Resource) resource2);
            encodeStrategy = resourceEncoder.mo32407a(this.f11521o);
        } else {
            encodeStrategy = EncodeStrategy.NONE;
        }
        ResourceEncoder resourceEncoder2 = resourceEncoder;
        if (!this.f11520n.mo32898a(!this.f11507a.m32960a(this.f11530x), dataSource, encodeStrategy)) {
            return resource2;
        }
        if (resourceEncoder2 != null) {
            int i = C28371.f11535c[encodeStrategy.ordinal()];
            if (i == 1) {
                key = new DataCacheKey(this.f11530x, this.f11515i);
            } else if (i == 2) {
                key = new ResourceCacheKey(this.f11507a.m32955b(), this.f11530x, this.f11515i, this.f11518l, this.f11519m, transformation, cls, this.f11521o);
            } else {
                throw new IllegalArgumentException("Unknown strategy: " + encodeStrategy);
            }
            LockedResource b2 = LockedResource.m32833b(resource2);
            this.f11512f.m32912a(key, resourceEncoder2, b2);
            return b2;
        }
        throw new Registry.NoResultEncoderAvailableException(resource2.get().getClass());
    }
}
