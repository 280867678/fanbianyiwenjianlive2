package com.bumptech.glide.load.p245b;

import android.os.Build;
import android.support.p025v4.p033f.C0357k;
import android.util.Log;
import com.bumptech.glide.GlideContext;
import com.bumptech.glide.Priority;
import com.bumptech.glide.Registry;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceEncoder;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.p243a.DataFetcher;
import com.bumptech.glide.load.p243a.DataRewinder;
import com.bumptech.glide.load.p245b.DataFetcherGenerator;
import com.bumptech.glide.load.p245b.DecodePath;
import com.bumptech.glide.load.p245b.p247b.DiskCache;
import com.bumptech.glide.load.p252d.p253a.Downsampler;
import com.bumptech.glide.p241g.LogTime;
import com.bumptech.glide.p241g.p242a.FactoryPools;
import com.bumptech.glide.p241g.p242a.GlideTrace;
import com.bumptech.glide.p241g.p242a.StateVerifier;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.bumptech.glide.load.b.h */
/* loaded from: classes.dex */
public class DecodeJob<R> implements FactoryPools.AbstractC2718c, DataFetcherGenerator.AbstractC2780a, Comparable<DecodeJob<?>>, Runnable {

    /* renamed from: A */
    private DataSource f13902A;

    /* renamed from: B */
    private DataFetcher<?> f13903B;

    /* renamed from: C */
    private volatile DataFetcherGenerator f13904C;

    /* renamed from: D */
    private volatile boolean f13905D;

    /* renamed from: E */
    private volatile boolean f13906E;

    /* renamed from: d */
    private final AbstractC2785d f13910d;

    /* renamed from: e */
    private final C0357k.AbstractC0358a<DecodeJob<?>> f13911e;

    /* renamed from: h */
    private GlideContext f13914h;

    /* renamed from: i */
    private Key f13915i;

    /* renamed from: j */
    private Priority f13916j;

    /* renamed from: k */
    private EngineKey f13917k;

    /* renamed from: l */
    private int f13918l;

    /* renamed from: m */
    private int f13919m;

    /* renamed from: n */
    private DiskCacheStrategy f13920n;

    /* renamed from: o */
    private Options f13921o;

    /* renamed from: p */
    private AbstractC2782a<R> f13922p;

    /* renamed from: q */
    private int f13923q;

    /* renamed from: r */
    private EnumC2788g f13924r;

    /* renamed from: s */
    private EnumC2787f f13925s;

    /* renamed from: t */
    private long f13926t;

    /* renamed from: u */
    private boolean f13927u;

    /* renamed from: v */
    private Object f13928v;

    /* renamed from: w */
    private Thread f13929w;

    /* renamed from: x */
    private Key f13930x;

    /* renamed from: y */
    private Key f13931y;

    /* renamed from: z */
    private Object f13932z;

    /* renamed from: a */
    private final DecodeHelper<R> f13907a = new DecodeHelper<>();

    /* renamed from: b */
    private final List<Throwable> f13908b = new ArrayList();

    /* renamed from: c */
    private final StateVerifier f13909c = StateVerifier.m11240a();

    /* renamed from: f */
    private final C2784c<?> f13912f = new C2784c<>();

    /* renamed from: g */
    private final C2786e f13913g = new C2786e();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DecodeJob.java */
    /* renamed from: com.bumptech.glide.load.b.h$a */
    /* loaded from: classes.dex */
    public interface AbstractC2782a<R> {
        /* renamed from: a */
        void mo10861a(DecodeJob<?> hVar);

        /* renamed from: a */
        void mo10860a(GlideException qVar);

        /* renamed from: a */
        void mo10859a(Resource<R> vVar, DataSource aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DecodeJob.java */
    /* renamed from: com.bumptech.glide.load.b.h$d */
    /* loaded from: classes.dex */
    public interface AbstractC2785d {
        /* renamed from: a */
        DiskCache mo10867a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DecodeJob.java */
    /* renamed from: com.bumptech.glide.load.b.h$f */
    /* loaded from: classes.dex */
    public enum EnumC2787f {
        INITIALIZE,
        SWITCH_TO_SOURCE_SERVICE,
        DECODE_DATA
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DecodeJob.java */
    /* renamed from: com.bumptech.glide.load.b.h$g */
    /* loaded from: classes.dex */
    public enum EnumC2788g {
        INITIALIZE,
        RESOURCE_CACHE,
        DATA_CACHE,
        SOURCE,
        ENCODE,
        FINISHED
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public DecodeJob(AbstractC2785d dVar, C0357k.AbstractC0358a<DecodeJob<?>> aVar) {
        this.f13910d = dVar;
        this.f13911e = aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public DecodeJob<R> m10919a(GlideContext eVar, Object obj, EngineKey nVar, Key gVar, int i, int i2, Class<?> cls, Class<R> cls2, Priority gVar2, DiskCacheStrategy jVar, Map<Class<?>, Transformation<?>> map, boolean z, boolean z2, boolean z3, Options jVar2, AbstractC2782a<R> aVar, int i3) {
        this.f13907a.m10943a(eVar, obj, gVar, i, i2, jVar, cls, cls2, gVar2, jVar2, map, z, z2, this.f13910d);
        this.f13914h = eVar;
        this.f13915i = gVar;
        this.f13916j = gVar2;
        this.f13917k = nVar;
        this.f13918l = i;
        this.f13919m = i2;
        this.f13920n = jVar;
        this.f13927u = z3;
        this.f13921o = jVar2;
        this.f13922p = aVar;
        this.f13923q = i3;
        this.f13925s = EnumC2787f.INITIALIZE;
        this.f13928v = obj;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m10920a() {
        EnumC2788g a = m10915a(EnumC2788g.INITIALIZE);
        return a == EnumC2788g.RESOURCE_CACHE || a == EnumC2788g.DATA_CACHE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m10908a(boolean z) {
        if (this.f13913g.m10890a(z)) {
            m10903g();
        }
    }

    /* renamed from: e */
    private void m10905e() {
        if (this.f13913g.m10891a()) {
            m10903g();
        }
    }

    /* renamed from: f */
    private void m10904f() {
        if (this.f13913g.m10889b()) {
            m10903g();
        }
    }

    /* renamed from: g */
    private void m10903g() {
        this.f13913g.m10887c();
        this.f13912f.m10892b();
        this.f13907a.m10944a();
        this.f13905D = false;
        this.f13914h = null;
        this.f13915i = null;
        this.f13921o = null;
        this.f13916j = null;
        this.f13917k = null;
        this.f13922p = null;
        this.f13924r = null;
        this.f13904C = null;
        this.f13929w = null;
        this.f13930x = null;
        this.f13932z = null;
        this.f13902A = null;
        this.f13903B = null;
        this.f13926t = 0L;
        this.f13906E = false;
        this.f13928v = null;
        this.f13908b.clear();
        this.f13911e.mo11246a(this);
    }

    /* renamed from: a */
    public int compareTo(DecodeJob<?> hVar) {
        int h = m10902h() - hVar.m10902h();
        return h == 0 ? this.f13923q - hVar.f13923q : h;
    }

    /* renamed from: h */
    private int m10902h() {
        return this.f13916j.ordinal();
    }

    /* renamed from: b */
    public void m10907b() {
        this.f13906E = true;
        DataFetcherGenerator fVar = this.f13904C;
        if (fVar != null) {
            fVar.mo10798b();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        GlideTrace.m11242a("DecodeJob#run(model=%s)", this.f13928v);
        DataFetcher<?> dVar = this.f13903B;
        try {
            try {
                if (this.f13906E) {
                    m10898l();
                    return;
                }
                m10901i();
                if (dVar != null) {
                    dVar.mo10702b();
                }
                GlideTrace.m11244a();
            } catch (CallbackException e) {
                throw e;
            }
        } finally {
            if (dVar != null) {
                dVar.mo10702b();
            }
            GlideTrace.m11244a();
        }
    }

    /* renamed from: i */
    private void m10901i() {
        switch (this.f13925s) {
            case INITIALIZE:
                this.f13924r = m10915a(EnumC2788g.INITIALIZE);
                this.f13904C = m10900j();
                m10899k();
                return;
            case SWITCH_TO_SOURCE_SERVICE:
                m10899k();
                return;
            case DECODE_DATA:
                m10896n();
                return;
            default:
                throw new IllegalStateException("Unrecognized run reason: " + this.f13925s);
        }
    }

    /* renamed from: j */
    private DataFetcherGenerator m10900j() {
        switch (this.f13924r) {
            case RESOURCE_CACHE:
                return new ResourceCacheGenerator(this.f13907a, this);
            case DATA_CACHE:
                return new DataCacheGenerator(this.f13907a, this);
            case SOURCE:
                return new SourceGenerator(this.f13907a, this);
            case FINISHED:
                return null;
            default:
                throw new IllegalStateException("Unrecognized stage: " + this.f13924r);
        }
    }

    /* renamed from: k */
    private void m10899k() {
        this.f13929w = Thread.currentThread();
        this.f13926t = LogTime.m11226a();
        boolean z = false;
        while (!this.f13906E && this.f13904C != null && !(z = this.f13904C.mo10801a())) {
            this.f13924r = m10915a(this.f13924r);
            this.f13904C = m10900j();
            if (this.f13924r == EnumC2788g.SOURCE) {
                mo10796c();
                return;
            }
        }
        if ((this.f13924r == EnumC2788g.FINISHED || this.f13906E) && !z) {
            m10898l();
        }
    }

    /* renamed from: l */
    private void m10898l() {
        m10897m();
        this.f13922p.mo10860a(new GlideException("Failed to load resource", new ArrayList(this.f13908b)));
        m10904f();
    }

    /* renamed from: a */
    private void m10913a(Resource<R> vVar, DataSource aVar) {
        m10897m();
        this.f13922p.mo10859a(vVar, aVar);
    }

    /* renamed from: m */
    private void m10897m() {
        Throwable th;
        this.f13909c.mo11238b();
        if (this.f13905D) {
            if (this.f13908b.isEmpty()) {
                th = null;
            } else {
                List<Throwable> list = this.f13908b;
                th = list.get(list.size() - 1);
            }
            throw new IllegalStateException("Already notified", th);
        }
        this.f13905D = true;
    }

    /* renamed from: a */
    private EnumC2788g m10915a(EnumC2788g gVar) {
        switch (gVar) {
            case RESOURCE_CACHE:
                return this.f13920n.mo10879b() ? EnumC2788g.DATA_CACHE : m10915a(EnumC2788g.DATA_CACHE);
            case DATA_CACHE:
                return this.f13927u ? EnumC2788g.FINISHED : EnumC2788g.SOURCE;
            case SOURCE:
            case FINISHED:
                return EnumC2788g.FINISHED;
            case INITIALIZE:
                return this.f13920n.mo10882a() ? EnumC2788g.RESOURCE_CACHE : m10915a(EnumC2788g.RESOURCE_CACHE);
            default:
                throw new IllegalArgumentException("Unrecognized stage: " + gVar);
        }
    }

    @Override // com.bumptech.glide.load.p245b.DataFetcherGenerator.AbstractC2780a
    /* renamed from: c */
    public void mo10796c() {
        this.f13925s = EnumC2787f.SWITCH_TO_SOURCE_SERVICE;
        this.f13922p.mo10861a((DecodeJob<?>) this);
    }

    @Override // com.bumptech.glide.load.p245b.DataFetcherGenerator.AbstractC2780a
    /* renamed from: a */
    public void mo10799a(Key gVar, Object obj, DataFetcher<?> dVar, DataSource aVar, Key gVar2) {
        this.f13930x = gVar;
        this.f13932z = obj;
        this.f13903B = dVar;
        this.f13902A = aVar;
        this.f13931y = gVar2;
        if (Thread.currentThread() != this.f13929w) {
            this.f13925s = EnumC2787f.DECODE_DATA;
            this.f13922p.mo10861a((DecodeJob<?>) this);
            return;
        }
        GlideTrace.m11243a("DecodeJob.decodeFromRetrievedData");
        try {
            m10896n();
        } finally {
            GlideTrace.m11244a();
        }
    }

    @Override // com.bumptech.glide.load.p245b.DataFetcherGenerator.AbstractC2780a
    /* renamed from: a */
    public void mo10800a(Key gVar, Exception exc, DataFetcher<?> dVar, DataSource aVar) {
        dVar.mo10702b();
        GlideException qVar = new GlideException("Fetching data failed", exc);
        qVar.m10827a(gVar, aVar, dVar.mo10704a());
        this.f13908b.add(qVar);
        if (Thread.currentThread() != this.f13929w) {
            this.f13925s = EnumC2787f.SWITCH_TO_SOURCE_SERVICE;
            this.f13922p.mo10861a((DecodeJob<?>) this);
            return;
        }
        m10899k();
    }

    /* renamed from: n */
    private void m10896n() {
        if (Log.isLoggable("DecodeJob", 2)) {
            long j = this.f13926t;
            m10909a("Retrieved data", j, "data: " + this.f13932z + ", cache key: " + this.f13930x + ", fetcher: " + this.f13903B);
        }
        Resource<R> vVar = null;
        try {
            vVar = m10918a(this.f13903B, (DataFetcher<?>) this.f13932z, this.f13902A);
        } catch (GlideException e) {
            e.m10828a(this.f13931y, this.f13902A);
            this.f13908b.add(e);
        }
        if (vVar != null) {
            m10906b(vVar, this.f13902A);
        } else {
            m10899k();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    private void m10906b(Resource<R> vVar, DataSource aVar) {
        if (vVar instanceof Initializable) {
            ((Initializable) vVar).mo10530a();
        }
        LockedResource uVar = 0;
        if (this.f13912f.m10895a()) {
            vVar = LockedResource.m10810a(vVar);
            uVar = vVar;
        }
        m10913a((Resource) vVar, aVar);
        this.f13924r = EnumC2788g.ENCODE;
        try {
            if (this.f13912f.m10895a()) {
                this.f13912f.m10894a(this.f13910d, this.f13921o);
            }
            m10905e();
        } finally {
            if (uVar != 0) {
                uVar.m10811a();
            }
        }
    }

    /* renamed from: a */
    private <Data> Resource<R> m10918a(DataFetcher<?> dVar, Data data, DataSource aVar) throws GlideException {
        if (data == null) {
            return null;
        }
        try {
            long a = LogTime.m11226a();
            Resource<R> a2 = m10912a((DecodeJob<R>) data, aVar);
            if (Log.isLoggable("DecodeJob", 2)) {
                m10910a("Decoded result " + a2, a);
            }
            return a2;
        } finally {
            dVar.mo10702b();
        }
    }

    /* renamed from: a */
    private <Data> Resource<R> m10912a(Data data, DataSource aVar) throws GlideException {
        return m10911a((DecodeJob<R>) data, aVar, (LoadPath<DecodeJob<R>, ResourceType, R>) ((LoadPath<Data, ?, R>) this.f13907a.m10935b(data.getClass())));
    }

    /* renamed from: a */
    private Options m10917a(DataSource aVar) {
        Options jVar = this.f13921o;
        if (Build.VERSION.SDK_INT < 26) {
            return jVar;
        }
        boolean z = aVar == DataSource.RESOURCE_DISK_CACHE || this.f13907a.m10923m();
        Boolean bool = (Boolean) jVar.m10479a(Downsampler.f14225d);
        if (bool != null && (!bool.booleanValue() || z)) {
            return jVar;
        }
        Options jVar2 = new Options();
        jVar2.m10476a(this.f13921o);
        jVar2.m10478a(Downsampler.f14225d, Boolean.valueOf(z));
        return jVar2;
    }

    /* renamed from: a */
    private <Data, ResourceType> Resource<R> m10911a(Data data, DataSource aVar, LoadPath<Data, ResourceType, R> tVar) throws GlideException {
        Options a = m10917a(aVar);
        DataRewinder<Data> b = this.f13914h.m11425d().m11173b((Registry) data);
        try {
            return tVar.m10813a(b, a, this.f13918l, this.f13919m, new C2783b(aVar));
        } finally {
            b.mo10587b();
        }
    }

    /* renamed from: a */
    private void m10910a(String str, long j) {
        m10909a(str, j, (String) null);
    }

    /* renamed from: a */
    private void m10909a(String str, long j, String str2) {
        String str3;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" in ");
        sb.append(LogTime.m11225a(j));
        sb.append(", load key: ");
        sb.append(this.f13917k);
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

    @Override // com.bumptech.glide.p241g.p242a.FactoryPools.AbstractC2718c
    /* renamed from: e_ */
    public StateVerifier mo10807e_() {
        return this.f13909c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    <Z> Resource<Z> m10916a(DataSource aVar, Resource<Z> vVar) {
        Transformation<Z> mVar;
        Resource<Z> vVar2;
        EncodeStrategy cVar;
        ResourceEncoder lVar;
        Key gVar;
        Class<?> cls = vVar.mo10575d().getClass();
        if (aVar != DataSource.RESOURCE_DISK_CACHE) {
            Transformation<Z> c = this.f13907a.m10933c(cls);
            vVar2 = c.transform(this.f13914h, vVar, this.f13918l, this.f13919m);
            mVar = c;
        } else {
            vVar2 = vVar;
            mVar = null;
        }
        if (!vVar.equals(vVar2)) {
            vVar.mo10527f();
        }
        if (this.f13907a.m10942a((Resource<?>) vVar2)) {
            ResourceEncoder b = this.f13907a.m10936b(vVar2);
            cVar = b.mo10473a(this.f13921o);
            lVar = b;
        } else {
            cVar = EncodeStrategy.NONE;
            lVar = null;
        }
        if (!this.f13920n.mo10880a(!this.f13907a.m10941a(this.f13930x), aVar, cVar)) {
            return vVar2;
        }
        if (lVar != null) {
            switch (cVar) {
                case SOURCE:
                    gVar = new DataCacheKey(this.f13930x, this.f13915i);
                    break;
                case TRANSFORMED:
                    gVar = new ResourceCacheKey(this.f13907a.m10927i(), this.f13930x, this.f13915i, this.f13918l, this.f13919m, mVar, cls, this.f13921o);
                    break;
                default:
                    throw new IllegalArgumentException("Unknown strategy: " + cVar);
            }
            LockedResource a = LockedResource.m10810a(vVar2);
            this.f13912f.m10893a(gVar, lVar, a);
            return a;
        }
        throw new Registry.C2731d(vVar2.mo10575d().getClass());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DecodeJob.java */
    /* renamed from: com.bumptech.glide.load.b.h$b */
    /* loaded from: classes.dex */
    public final class C2783b<Z> implements DecodePath.AbstractC2789a<Z> {

        /* renamed from: b */
        private final DataSource f13937b;

        C2783b(DataSource aVar) {
            this.f13937b = aVar;
        }

        @Override // com.bumptech.glide.load.p245b.DecodePath.AbstractC2789a
        /* renamed from: a */
        public Resource<Z> mo10883a(Resource<Z> vVar) {
            return DecodeJob.this.m10916a(this.f13937b, vVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DecodeJob.java */
    /* renamed from: com.bumptech.glide.load.b.h$e */
    /* loaded from: classes.dex */
    public static class C2786e {

        /* renamed from: a */
        private boolean f13941a;

        /* renamed from: b */
        private boolean f13942b;

        /* renamed from: c */
        private boolean f13943c;

        C2786e() {
        }

        /* renamed from: a */
        synchronized boolean m10890a(boolean z) {
            this.f13941a = true;
            return m10888b(z);
        }

        /* renamed from: a */
        synchronized boolean m10891a() {
            this.f13942b = true;
            return m10888b(false);
        }

        /* renamed from: b */
        synchronized boolean m10889b() {
            this.f13943c = true;
            return m10888b(false);
        }

        /* renamed from: c */
        synchronized void m10887c() {
            this.f13942b = false;
            this.f13941a = false;
            this.f13943c = false;
        }

        /* renamed from: b */
        private boolean m10888b(boolean z) {
            return (this.f13943c || z || this.f13942b) && this.f13941a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DecodeJob.java */
    /* renamed from: com.bumptech.glide.load.b.h$c */
    /* loaded from: classes.dex */
    public static class C2784c<Z> {

        /* renamed from: a */
        private Key f13938a;

        /* renamed from: b */
        private ResourceEncoder<Z> f13939b;

        /* renamed from: c */
        private LockedResource<Z> f13940c;

        C2784c() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        <X> void m10893a(Key gVar, ResourceEncoder<X> lVar, LockedResource<X> uVar) {
            this.f13938a = gVar;
            this.f13939b = lVar;
            this.f13940c = uVar;
        }

        /* renamed from: a */
        void m10894a(AbstractC2785d dVar, Options jVar) {
            GlideTrace.m11243a("DecodeJob.encode");
            try {
                dVar.mo10867a().mo10980a(this.f13938a, new DataCacheWriter(this.f13939b, this.f13940c, jVar));
            } finally {
                this.f13940c.m10811a();
                GlideTrace.m11244a();
            }
        }

        /* renamed from: a */
        boolean m10895a() {
            return this.f13940c != null;
        }

        /* renamed from: b */
        void m10892b() {
            this.f13938a = null;
            this.f13939b = null;
            this.f13940c = null;
        }
    }
}
