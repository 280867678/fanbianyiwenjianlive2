package p067e.p170j.p171a.p172a.p217v0.p218b0;

import android.os.ConditionVariable;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.google.android.exoplayer2.upstream.cache.Cache;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.Set;
import java.util.TreeSet;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.C4646o;

/* renamed from: e.j.a.a.v0.b0.p */
/* loaded from: classes.dex */
public final class SimpleCache implements Cache {

    /* renamed from: g */
    public static final HashSet<File> f16267g = new HashSet<>();

    /* renamed from: h */
    public static boolean f16268h;

    /* renamed from: a */
    public final File f16269a;

    /* renamed from: b */
    public final CacheEvictor f16270b;

    /* renamed from: c */
    public final CachedContentIndex f16271c;

    /* renamed from: d */
    public final HashMap<String, ArrayList<Cache.AbstractC1516a>> f16272d;

    /* renamed from: e */
    public long f16273e;

    /* renamed from: f */
    public boolean f16274f;

    /* compiled from: SimpleCache.java */
    /* renamed from: e.j.a.a.v0.b0.p$a */
    /* loaded from: classes.dex */
    public class C4622a extends Thread {

        /* renamed from: b */
        public final /* synthetic */ ConditionVariable f16275b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4622a(String str, ConditionVariable conditionVariable) {
            super(str);
            this.f16275b = conditionVariable;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            synchronized (SimpleCache.this) {
                this.f16275b.open();
                SimpleCache.this.m6487c();
                SimpleCache.this.f16270b.mo6512a();
            }
        }
    }

    public SimpleCache(File file, CacheEvictor eVar) {
        this(file, eVar, null, false);
    }

    /* renamed from: d */
    public final SimpleCacheSpan m6479d(String str, long j) throws Cache.CacheException {
        SimpleCacheSpan a;
        CachedContent c = this.f16271c.m6542c(str);
        if (c == null) {
            return SimpleCacheSpan.m6472b(str, j);
        }
        while (true) {
            a = c.m6562a(j);
            if (!a.f16241e || a.f16242f.exists()) {
                break;
            }
            m6482d();
        }
        return a;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized void release() {
        if (!this.f16274f) {
            this.f16272d.clear();
            m6482d();
            try {
                this.f16271c.m6537f();
                m6480d(this.f16269a);
            } catch (Cache.CacheException e) {
                C4646o.m6187a("SimpleCache", "Storing index file failed", e);
                m6480d(this.f16269a);
            }
            this.f16274f = true;
        }
    }

    public SimpleCache(File file, CacheEvictor eVar, byte[] bArr, boolean z) {
        this(file, eVar, new CachedContentIndex(file, bArr, z));
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: a */
    public synchronized Set<String> mo6505a() {
        Assertions.m6341b(!this.f16274f);
        return new HashSet(this.f16271c.m6545b());
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    @NonNull
    /* renamed from: c */
    public synchronized NavigableSet<CacheSpan> mo6484c(String str) {
        TreeSet treeSet;
        Assertions.m6341b(!this.f16274f);
        CachedContent c = this.f16271c.m6542c(str);
        if (c != null && !c.m6553c()) {
            treeSet = new TreeSet((Collection) c.m6555b());
        }
        treeSet = new TreeSet();
        return treeSet;
    }

    public SimpleCache(File file, CacheEvictor eVar, CachedContentIndex jVar) {
        if (m6485c(file)) {
            this.f16269a = file;
            this.f16270b = eVar;
            this.f16271c = jVar;
            this.f16272d = new HashMap<>();
            ConditionVariable conditionVariable = new ConditionVariable();
            new C4622a("SimpleCache.initialize()", conditionVariable).start();
            conditionVariable.block();
            return;
        }
        throw new IllegalStateException("Another SimpleCache instance uses the folder: " + file);
    }

    /* renamed from: b */
    public static synchronized boolean m6491b(File file) {
        boolean contains;
        synchronized (SimpleCache.class) {
            contains = f16267g.contains(file.getAbsoluteFile());
        }
        return contains;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: a */
    public synchronized File mo6497a(String str, long j, long j2) throws Cache.CacheException {
        CachedContent c;
        Assertions.m6341b(!this.f16274f);
        c = this.f16271c.m6542c(str);
        Assertions.m6345a(c);
        Assertions.m6341b(c.m6552d());
        if (!this.f16269a.exists()) {
            this.f16269a.mkdirs();
            m6482d();
        }
        this.f16270b.mo6508a(this, str, j, j2);
        return SimpleCacheSpan.m6477a(this.f16269a, c.f16245a, j, System.currentTimeMillis());
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: b */
    public synchronized long mo6495b() {
        Assertions.m6341b(!this.f16274f);
        return this.f16273e;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: b */
    public synchronized SimpleCacheSpan mo6489b(String str, long j) throws InterruptedException, Cache.CacheException {
        SimpleCacheSpan c;
        while (true) {
            c = mo6483c(str, j);
            if (c == null) {
                wait();
            }
        }
        return c;
    }

    /* renamed from: d */
    public final void m6481d(CacheSpan gVar) {
        CachedContent c = this.f16271c.m6542c(gVar.f16238b);
        if (c != null && c.m6560a(gVar)) {
            this.f16273e -= gVar.f16240d;
            this.f16271c.m6536f(c.f16246b);
            m6486c(gVar);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    @Nullable
    /* renamed from: c */
    public synchronized SimpleCacheSpan mo6483c(String str, long j) throws Cache.CacheException {
        Assertions.m6341b(!this.f16274f);
        SimpleCacheSpan d = m6479d(str, j);
        if (d.f16241e) {
            try {
                SimpleCacheSpan b = this.f16271c.m6542c(str).m6554b(d);
                m6501a(d, b);
                return b;
            } catch (Cache.CacheException unused) {
                return d;
            }
        } else {
            CachedContent e = this.f16271c.m6538e(str);
            if (e.m6552d()) {
                return null;
            }
            e.m6556a(true);
            return d;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: b */
    public synchronized void mo6494b(CacheSpan gVar) {
        Assertions.m6341b(!this.f16274f);
        CachedContent c = this.f16271c.m6542c(gVar.f16238b);
        Assertions.m6345a(c);
        Assertions.m6341b(c.m6552d());
        c.m6556a(false);
        this.f16271c.m6536f(c.f16246b);
        notifyAll();
    }

    /* renamed from: d */
    public final void m6482d() {
        ArrayList arrayList = new ArrayList();
        for (CachedContent iVar : this.f16271c.m6551a()) {
            Iterator<SimpleCacheSpan> it = iVar.m6555b().iterator();
            while (it.hasNext()) {
                SimpleCacheSpan next = it.next();
                if (!next.f16242f.exists()) {
                    arrayList.add(next);
                }
            }
        }
        for (int i = 0; i < arrayList.size(); i++) {
            m6481d((CacheSpan) arrayList.get(i));
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: a */
    public synchronized void mo6500a(File file) throws Cache.CacheException {
        boolean z = true;
        Assertions.m6341b(!this.f16274f);
        SimpleCacheSpan a = SimpleCacheSpan.m6476a(file, this.f16271c);
        Assertions.m6341b(a != null);
        CachedContent c = this.f16271c.m6542c(a.f16238b);
        Assertions.m6345a(c);
        Assertions.m6341b(c.m6552d());
        if (file.exists()) {
            if (file.length() == 0) {
                file.delete();
                return;
            }
            long a2 = ContentMetadataInternal.m6533a(c.m6565a());
            if (a2 != -1) {
                if (a.f16239c + a.f16240d > a2) {
                    z = false;
                }
                Assertions.m6341b(z);
            }
            m6502a(a);
            this.f16271c.m6537f();
            notifyAll();
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: b */
    public synchronized long mo6488b(String str, long j, long j2) {
        CachedContent c;
        Assertions.m6341b(!this.f16274f);
        c = this.f16271c.m6542c(str);
        return c != null ? c.m6561a(j, j2) : -j2;
    }

    /* renamed from: d */
    public static synchronized void m6480d(File file) {
        synchronized (SimpleCache.class) {
            if (!f16268h) {
                f16267g.remove(file.getAbsoluteFile());
            }
        }
    }

    /* renamed from: c */
    public final void m6487c() {
        if (!this.f16269a.exists()) {
            this.f16269a.mkdirs();
            return;
        }
        this.f16271c.m6543c();
        File[] listFiles = this.f16269a.listFiles();
        if (listFiles != null) {
            for (File file : listFiles) {
                if (!file.getName().equals("cached_content_index.exi")) {
                    SimpleCacheSpan a = file.length() > 0 ? SimpleCacheSpan.m6476a(file, this.f16271c) : null;
                    if (a != null) {
                        m6502a(a);
                    } else {
                        file.delete();
                    }
                }
            }
            this.f16271c.m6539e();
            try {
                this.f16271c.m6537f();
            } catch (Cache.CacheException e) {
                C4646o.m6187a("SimpleCache", "Storing index file failed", e);
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: b */
    public synchronized long mo6490b(String str) {
        return ContentMetadataInternal.m6533a(mo6499a(str));
    }

    /* renamed from: b */
    public final void m6492b(SimpleCacheSpan qVar) {
        ArrayList<Cache.AbstractC1516a> arrayList = this.f16272d.get(qVar.f16238b);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).mo6506b(this, qVar);
            }
        }
        this.f16270b.mo6506b(this, qVar);
    }

    /* renamed from: c */
    public final void m6486c(CacheSpan gVar) {
        ArrayList<Cache.AbstractC1516a> arrayList = this.f16272d.get(gVar.f16238b);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).mo6510a(this, gVar);
            }
        }
        this.f16270b.mo6510a(this, gVar);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: a */
    public synchronized void mo6504a(CacheSpan gVar) {
        Assertions.m6341b(!this.f16274f);
        m6481d(gVar);
    }

    /* renamed from: c */
    public static synchronized boolean m6485c(File file) {
        synchronized (SimpleCache.class) {
            if (f16268h) {
                return true;
            }
            return f16267g.add(file.getAbsoluteFile());
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: a */
    public synchronized void mo6498a(String str, long j) throws Cache.CacheException {
        ContentMetadataMutations mVar = new ContentMetadataMutations();
        ContentMetadataInternal.m6531a(mVar, j);
        mo6496a(str, mVar);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: a */
    public synchronized void mo6496a(String str, ContentMetadataMutations mVar) throws Cache.CacheException {
        Assertions.m6341b(!this.f16274f);
        this.f16271c.m6546a(str, mVar);
        this.f16271c.m6537f();
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: a */
    public synchronized ContentMetadata mo6499a(String str) {
        Assertions.m6341b(!this.f16274f);
        return this.f16271c.m6540d(str);
    }

    /* renamed from: a */
    public final void m6502a(SimpleCacheSpan qVar) {
        this.f16271c.m6538e(qVar.f16238b).m6558a(qVar);
        this.f16273e += qVar.f16240d;
        m6492b(qVar);
    }

    /* renamed from: a */
    public final void m6501a(SimpleCacheSpan qVar, CacheSpan gVar) {
        ArrayList<Cache.AbstractC1516a> arrayList = this.f16272d.get(qVar.f16238b);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).mo6509a(this, qVar, gVar);
            }
        }
        this.f16270b.mo6509a(this, qVar, gVar);
    }
}
