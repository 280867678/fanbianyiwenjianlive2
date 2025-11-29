package tencent.p305j2;

import android.os.SystemClock;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import tencent.p085c2.GlideContext;
import tencent.p085c2.Priority;
import tencent.p118d3.LogTime;
import tencent.p150e3.FactoryPools;
import tencent.p150e3.StateVerifier;
import tencent.p212g2.DataSource;
import tencent.p212g2.Key;
import tencent.p212g2.Option;
import tencent.p212g2.Options;
import tencent.p212g2.ResourceEncoder;
import tencent.p243h2.DataFetcher;
import tencent.p243h2.DataRewinder;
import tencent.p243h2.DataRewinderRegistry;
import tencent.p305j2.DataFetcherGenerator;
import tencent.p305j2.DecodePath;
import tencent.p305j2.Engine;
import tencent.p305j2.EngineJob;
import tencent.p305j2.EngineResource;
import tencent.p427n0.Pools;
import tencent.p522q2.Downsampler;
import tencent.p583s1.outline;

/* renamed from: tencent.j2.i */
/* loaded from: classes.dex */
public class DecodeJob<R> implements DataFetcherGenerator.AbstractC2538a, Runnable, Comparable<DecodeJob<?>>, FactoryPools.AbstractC1691d {

    /* renamed from: A */
    public DataSource f11200A;

    /* renamed from: B */
    public DataFetcher<?> f11201B;

    /* renamed from: C */
    public volatile DataFetcherGenerator f11202C;

    /* renamed from: D */
    public volatile boolean f11203D;

    /* renamed from: O */
    public volatile boolean f11204O;

    /* renamed from: P */
    public boolean f11205P;

    /* renamed from: d */
    public final AbstractC2542d f11209d;

    /* renamed from: e */
    public final Pools<DecodeJob<?>> f11210e;

    /* renamed from: h */
    public GlideContext f11213h;

    /* renamed from: i */
    public Key f11214i;

    /* renamed from: j */
    public Priority f11215j;

    /* renamed from: k */
    public EngineKey f11216k;

    /* renamed from: l */
    public int f11217l;

    /* renamed from: m */
    public int f11218m;

    /* renamed from: n */
    public DiskCacheStrategy f11219n;

    /* renamed from: o */
    public Options f11220o;

    /* renamed from: p */
    public AbstractC2539a<R> f11221p;

    /* renamed from: q */
    public int f11222q;

    /* renamed from: r */
    public EnumC2545g f11223r;

    /* renamed from: s */
    public EnumC2544f f11224s;

    /* renamed from: t */
    public long f11225t;

    /* renamed from: u */
    public boolean f11226u;

    /* renamed from: v */
    public Object f11227v;

    /* renamed from: w */
    public Thread f11228w;

    /* renamed from: x */
    public Key f11229x;

    /* renamed from: y */
    public Key f11230y;

    /* renamed from: z */
    public Object f11231z;

    /* renamed from: a */
    public final DecodeHelper<R> f11206a = new DecodeHelper<>();

    /* renamed from: b */
    public final List<Throwable> f11207b = new ArrayList();

    /* renamed from: c */
    public final StateVerifier f11208c = new StateVerifier.C1696b();

    /* renamed from: f */
    public final C2541c<?> f11211f = new C2541c<>();

    /* renamed from: g */
    public final C2543e f11212g = new C2543e();

    /* compiled from: DecodeJob.java */
    /* renamed from: tencent.j2.i$a */
    /* loaded from: classes.dex */
    public interface AbstractC2539a<R> {
    }

    /* compiled from: DecodeJob.java */
    /* renamed from: tencent.j2.i$b */
    /* loaded from: classes.dex */
    public final class C2540b<Z> implements DecodePath.AbstractC2546a<Z> {

        /* renamed from: a */
        public final DataSource f11232a;

        public C2540b(DataSource aVar) {
            this.f11232a = aVar;
        }
    }

    /* compiled from: DecodeJob.java */
    /* renamed from: tencent.j2.i$c */
    /* loaded from: classes.dex */
    public static class C2541c<Z> {

        /* renamed from: a */
        public Key f11233a;

        /* renamed from: b */
        public ResourceEncoder<Z> f11234b;

        /* renamed from: c */
        public LockedResource<Z> f11235c;
    }

    /* compiled from: DecodeJob.java */
    /* renamed from: tencent.j2.i$d */
    /* loaded from: classes.dex */
    public interface AbstractC2542d {
    }

    /* compiled from: DecodeJob.java */
    /* renamed from: tencent.j2.i$e */
    /* loaded from: classes.dex */
    public static class C2543e {

        /* renamed from: a */
        public boolean f11236a;

        /* renamed from: b */
        public boolean f11237b;

        /* renamed from: c */
        public boolean f11238c;

        /* renamed from: a */
        public final boolean m7928a(boolean z) {
            return (this.f11238c || z || this.f11237b) && this.f11236a;
        }
    }

    /* compiled from: DecodeJob.java */
    /* renamed from: tencent.j2.i$f */
    /* loaded from: classes.dex */
    public enum EnumC2544f {
        INITIALIZE,
        SWITCH_TO_SOURCE_SERVICE,
        DECODE_DATA
    }

    /* compiled from: DecodeJob.java */
    /* renamed from: tencent.j2.i$g */
    /* loaded from: classes.dex */
    public enum EnumC2545g {
        INITIALIZE,
        RESOURCE_CACHE,
        DATA_CACHE,
        SOURCE,
        ENCODE,
        FINISHED
    }

    public DecodeJob(AbstractC2542d dVar, Pools<DecodeJob<?>> cVar) {
        this.f11209d = dVar;
        this.f11210e = cVar;
    }

    @Override // tencent.p305j2.DataFetcherGenerator.AbstractC2538a
    /* renamed from: a */
    public void mo7942a() {
        this.f11224s = EnumC2544f.SWITCH_TO_SOURCE_SERVICE;
        ((EngineJob) this.f11221p).m7907i(this);
    }

    @Override // tencent.p305j2.DataFetcherGenerator.AbstractC2538a
    /* renamed from: b */
    public void mo7941b(Key mVar, Exception exc, DataFetcher<?> dVar, DataSource aVar) {
        dVar.mo101b();
        GlideException rVar = new GlideException("Fetching data failed", exc);
        rVar.m7896h(mVar, aVar, dVar.mo102a());
        this.f11207b.add(rVar);
        if (Thread.currentThread() != this.f11228w) {
            this.f11224s = EnumC2544f.SWITCH_TO_SOURCE_SERVICE;
            ((EngineJob) this.f11221p).m7907i(this);
            return;
        }
        m7931p();
    }

    @Override // java.lang.Comparable
    public int compareTo(DecodeJob<?> iVar) {
        DecodeJob<?> iVar2 = iVar;
        int ordinal = this.f11215j.ordinal() - iVar2.f11215j.ordinal();
        return ordinal == 0 ? this.f11222q - iVar2.f11222q : ordinal;
    }

    @Override // tencent.p305j2.DataFetcherGenerator.AbstractC2538a
    /* renamed from: f */
    public void mo7940f(Key mVar, Object obj, DataFetcher<?> dVar, DataSource aVar, Key mVar2) {
        this.f11229x = mVar;
        this.f11231z = obj;
        this.f11201B = dVar;
        this.f11200A = aVar;
        this.f11230y = mVar2;
        boolean z = false;
        if (mVar != this.f11206a.m7949a().get(0)) {
            z = true;
        }
        this.f11205P = z;
        if (Thread.currentThread() != this.f11228w) {
            this.f11224s = EnumC2544f.DECODE_DATA;
            ((EngineJob) this.f11221p).m7907i(this);
            return;
        }
        m7937j();
    }

    @Override // tencent.p150e3.FactoryPools.AbstractC1691d
    /* renamed from: g */
    public StateVerifier mo7248g() {
        return this.f11208c;
    }

    /* renamed from: h */
    public final <Data> Resource<R> m7939h(DataFetcher<?> dVar, Data data, DataSource aVar) {
        if (data == null) {
            return null;
        }
        try {
            int i = LogTime.f7202b;
            long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            Resource<R> i2 = m7938i(data, aVar);
            if (Log.isLoggable("DecodeJob", 2)) {
                m7934m("Decoded result " + i2, elapsedRealtimeNanos, null);
            }
            return i2;
        } finally {
            dVar.mo101b();
        }
    }

    /* renamed from: i */
    public final <Data> Resource<R> m7938i(Data data, DataSource aVar) {
        DataRewinder<Data> b;
        LoadPath<Data, ?, R> d = this.f11206a.m7946d(data.getClass());
        Options oVar = this.f11220o;
        boolean z = aVar == DataSource.RESOURCE_DISK_CACHE || this.f11206a.f11199r;
        Option<Boolean> nVar = Downsampler.f17606i;
        Boolean bool = (Boolean) oVar.m8492c(nVar);
        if (bool == null || (bool.booleanValue() && !z)) {
            oVar = new Options();
            oVar.m8491d(this.f11220o);
            oVar.f9607b.put(nVar, Boolean.valueOf(z));
        }
        Options oVar2 = oVar;
        DataRewinderRegistry fVar = this.f11213h.f6443b.f6463e;
        synchronized (fVar) {
            DataRewinder.AbstractC2223a<?> aVar2 = fVar.f10058a.get(data.getClass());
            if (aVar2 == null) {
                Iterator<DataRewinder.AbstractC2223a<?>> it = fVar.f10058a.values().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    DataRewinder.AbstractC2223a<?> next = it.next();
                    if (next.mo4442a().isAssignableFrom(data.getClass())) {
                        aVar2 = next;
                        break;
                    }
                }
            }
            if (aVar2 == null) {
                aVar2 = DataRewinderRegistry.f10057b;
            }
            b = aVar2.mo4441b(data);
        }
        try {
            return d.m7893a(b, oVar2, this.f11217l, this.f11218m, new C2540b(aVar));
        } finally {
            b.mo4443b();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: j */
    public final void m7937j() {
        Resource wVar;
        boolean a;
        if (Log.isLoggable("DecodeJob", 2)) {
            long j = this.f11225t;
            StringBuilder T = outline.m3646T("data: ");
            T.append(this.f11231z);
            T.append(", cache key: ");
            T.append(this.f11229x);
            T.append(", fetcher: ");
            T.append(this.f11201B);
            m7934m("Retrieved data", j, T.toString());
        }
        LockedResource vVar = null;
        try {
            wVar = (Resource<R>) m7939h(this.f11201B, this.f11231z, this.f11200A);
        } catch (GlideException e) {
            e.m7897g(this.f11230y, this.f11200A);
            this.f11207b.add(e);
            wVar = (Resource<R>) null;
        }
        if (wVar != null) {
            DataSource aVar = this.f11200A;
            boolean z = this.f11205P;
            if (wVar instanceof Initializable) {
                ((Initializable) wVar).mo3145a();
            }
            if (this.f11211f.f11235c != null) {
                vVar = LockedResource.m7892a(wVar);
                wVar = vVar;
            }
            m7929r();
            EngineJob<?> mVar = (EngineJob) this.f11221p;
            synchronized (mVar) {
                mVar.f11299q = wVar;
                mVar.f11300r = aVar;
                mVar.f11307y = z;
            }
            synchronized (mVar) {
                mVar.f11284b.mo8950a();
                if (mVar.f11306x) {
                    mVar.f11299q.mo3143c();
                    mVar.m7909f();
                } else if (mVar.f11283a.isEmpty()) {
                    throw new IllegalStateException("Received a resource without any callbacks to notify");
                } else if (!mVar.f11301s) {
                    EngineJob.C2559c cVar = mVar.f11287e;
                    Resource<?> wVar2 = mVar.f11299q;
                    boolean z2 = mVar.f11295m;
                    Key mVar2 = mVar.f11294l;
                    EngineResource.AbstractC2562a aVar2 = mVar.f11285c;
                    Objects.requireNonNull(cVar);
                    mVar.f11304v = new EngineResource<>(wVar2, z2, true, mVar2, aVar2);
                    mVar.f11301s = true;
                    EngineJob.C2561e eVar = mVar.f11283a;
                    Objects.requireNonNull(eVar);
                    ArrayList arrayList = new ArrayList(eVar.f11312a);
                    mVar.m7911d(arrayList.size() + 1);
                    ((Engine) mVar.f11288f).m7918e(mVar, mVar.f11294l, mVar.f11304v);
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        EngineJob.C2560d dVar = (EngineJob.C2560d) it.next();
                        dVar.f11311b.execute(new EngineJob.RunnableC2558b(dVar.f11310a));
                    }
                    mVar.m7912c();
                } else {
                    throw new IllegalStateException("Already have resource");
                }
            }
            this.f11223r = EnumC2545g.ENCODE;
            try {
                C2541c<?> cVar2 = this.f11211f;
                if (cVar2.f11235c != null) {
                    ((Engine.C2555c) this.f11209d).m7915a().mo7255a(cVar2.f11233a, new DataCacheWriter(cVar2.f11234b, cVar2.f11235c, this.f11220o));
                    cVar2.f11235c.m7891d();
                }
                C2543e eVar2 = this.f11212g;
                synchronized (eVar2) {
                    eVar2.f11237b = true;
                    a = eVar2.m7928a(false);
                }
                if (a) {
                    m7932o();
                }
            } finally {
                if (vVar != null) {
                    vVar.m7891d();
                }
            }
        } else {
            m7931p();
        }
    }

    /* renamed from: k */
    public final DataFetcherGenerator m7936k() {
        int ordinal = this.f11223r.ordinal();
        if (ordinal == 1) {
            return new ResourceCacheGenerator(this.f11206a, this);
        }
        if (ordinal == 2) {
            return new DataCacheGenerator(this.f11206a, this);
        }
        if (ordinal == 3) {
            return new C2537b0(this.f11206a, this);
        }
        if (ordinal == 5) {
            return null;
        }
        StringBuilder T = outline.m3646T("Unrecognized stage: ");
        T.append(this.f11223r);
        throw new IllegalStateException(T.toString());
    }

    /* renamed from: l */
    public final EnumC2545g m7935l(EnumC2545g gVar) {
        EnumC2545g gVar2 = EnumC2545g.RESOURCE_CACHE;
        EnumC2545g gVar3 = EnumC2545g.DATA_CACHE;
        EnumC2545g gVar4 = EnumC2545g.FINISHED;
        int ordinal = gVar.ordinal();
        if (ordinal == 0) {
            return this.f11219n.mo7924b() ? gVar2 : m7935l(gVar2);
        }
        if (ordinal == 1) {
            return this.f11219n.mo7925a() ? gVar3 : m7935l(gVar3);
        }
        if (ordinal == 2) {
            return this.f11226u ? gVar4 : EnumC2545g.SOURCE;
        }
        if (ordinal == 3 || ordinal == 5) {
            return gVar4;
        }
        throw new IllegalArgumentException("Unrecognized stage: " + gVar);
    }

    /* renamed from: m */
    public final void m7934m(String str, long j, String str2) {
        StringBuilder V = outline.m3644V(str, " in ");
        V.append(LogTime.m9262a(j));
        V.append(", load key: ");
        V.append(this.f11216k);
        V.append(str2 != null ? outline.m3662D(", ", str2) : "");
        V.append(", thread: ");
        V.append(Thread.currentThread().getName());
        Log.v("DecodeJob", V.toString());
    }

    /* renamed from: n */
    public final void m7933n() {
        boolean a;
        m7929r();
        GlideException rVar = new GlideException("Failed to load resource", new ArrayList(this.f11207b));
        EngineJob<?> mVar = (EngineJob) this.f11221p;
        synchronized (mVar) {
            mVar.f11302t = rVar;
        }
        synchronized (mVar) {
            mVar.f11284b.mo8950a();
            if (mVar.f11306x) {
                mVar.m7909f();
            } else if (mVar.f11283a.isEmpty()) {
                throw new IllegalStateException("Received an exception without any callbacks to notify");
            } else if (!mVar.f11303u) {
                mVar.f11303u = true;
                Key mVar2 = mVar.f11294l;
                EngineJob.C2561e eVar = mVar.f11283a;
                Objects.requireNonNull(eVar);
                ArrayList arrayList = new ArrayList(eVar.f11312a);
                mVar.m7911d(arrayList.size() + 1);
                ((Engine) mVar.f11288f).m7918e(mVar, mVar2, null);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    EngineJob.C2560d dVar = (EngineJob.C2560d) it.next();
                    dVar.f11311b.execute(new EngineJob.RunnableC2557a(dVar.f11310a));
                }
                mVar.m7912c();
            } else {
                throw new IllegalStateException("Already failed once");
            }
        }
        C2543e eVar2 = this.f11212g;
        synchronized (eVar2) {
            eVar2.f11238c = true;
            a = eVar2.m7928a(false);
        }
        if (a) {
            m7932o();
        }
    }

    /* renamed from: o */
    public final void m7932o() {
        C2543e eVar = this.f11212g;
        synchronized (eVar) {
            eVar.f11237b = false;
            eVar.f11236a = false;
            eVar.f11238c = false;
        }
        C2541c<?> cVar = this.f11211f;
        cVar.f11233a = null;
        cVar.f11234b = null;
        cVar.f11235c = null;
        DecodeHelper<R> hVar = this.f11206a;
        hVar.f11184c = null;
        hVar.f11185d = null;
        hVar.f11195n = null;
        hVar.f11188g = null;
        hVar.f11192k = null;
        hVar.f11190i = null;
        hVar.f11196o = null;
        hVar.f11191j = null;
        hVar.f11197p = null;
        hVar.f11182a.clear();
        hVar.f11193l = false;
        hVar.f11183b.clear();
        hVar.f11194m = false;
        this.f11203D = false;
        this.f11213h = null;
        this.f11214i = null;
        this.f11220o = null;
        this.f11215j = null;
        this.f11216k = null;
        this.f11221p = null;
        this.f11223r = null;
        this.f11202C = null;
        this.f11228w = null;
        this.f11229x = null;
        this.f11231z = null;
        this.f11200A = null;
        this.f11201B = null;
        this.f11225t = 0L;
        this.f11204O = false;
        this.f11227v = null;
        this.f11207b.clear();
        this.f11210e.mo6911a(this);
    }

    /* renamed from: p */
    public final void m7931p() {
        this.f11228w = Thread.currentThread();
        int i = LogTime.f7202b;
        this.f11225t = SystemClock.elapsedRealtimeNanos();
        boolean z = false;
        while (!this.f11204O && this.f11202C != null && !(z = this.f11202C.mo7890e())) {
            this.f11223r = m7935l(this.f11223r);
            this.f11202C = m7936k();
            if (this.f11223r == EnumC2545g.SOURCE) {
                this.f11224s = EnumC2544f.SWITCH_TO_SOURCE_SERVICE;
                ((EngineJob) this.f11221p).m7907i(this);
                return;
            }
        }
        if ((this.f11223r == EnumC2545g.FINISHED || this.f11204O) && !z) {
            m7933n();
        }
    }

    /* renamed from: q */
    public final void m7930q() {
        int ordinal = this.f11224s.ordinal();
        if (ordinal == 0) {
            this.f11223r = m7935l(EnumC2545g.INITIALIZE);
            this.f11202C = m7936k();
            m7931p();
        } else if (ordinal == 1) {
            m7931p();
        } else if (ordinal == 2) {
            m7937j();
        } else {
            StringBuilder T = outline.m3646T("Unrecognized run reason: ");
            T.append(this.f11224s);
            throw new IllegalStateException(T.toString());
        }
    }

    /* renamed from: r */
    public final void m7929r() {
        Throwable th;
        this.f11208c.mo8950a();
        if (this.f11203D) {
            if (this.f11207b.isEmpty()) {
                th = null;
            } else {
                List<Throwable> list = this.f11207b;
                th = list.get(list.size() - 1);
            }
            throw new IllegalStateException("Already notified", th);
        }
        this.f11203D = true;
    }

    @Override // java.lang.Runnable
    public void run() {
        DataFetcher<?> dVar = this.f11201B;
        try {
            try {
                if (this.f11204O) {
                    m7933n();
                    if (dVar == null) {
                        return;
                    }
                    return;
                }
                m7930q();
                if (dVar != null) {
                    dVar.mo101b();
                }
            } finally {
                if (dVar != null) {
                    dVar.mo101b();
                }
            }
        } catch (CallbackException e) {
            throw e;
        } catch (Throwable th) {
            if (Log.isLoggable("DecodeJob", 3)) {
                Log.d("DecodeJob", "DecodeJob threw unexpectedly, isCancelled: " + this.f11204O + ", stage: " + this.f11223r, th);
            }
            if (this.f11223r != EnumC2545g.ENCODE) {
                this.f11207b.add(th);
                m7933n();
            }
            if (!this.f11204O) {
                throw th;
            }
            throw th;
        }
    }
}
