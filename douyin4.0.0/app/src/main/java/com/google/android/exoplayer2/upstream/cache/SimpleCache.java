package com.google.android.exoplayer2.upstream.cache;

import android.os.ConditionVariable;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.util.Assertions;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.Set;
import java.util.TreeSet;

/* renamed from: com.google.android.exoplayer2.upstream.cache.o */
/* loaded from: classes.dex */
public final class SimpleCache implements Cache {

    /* renamed from: a */
    private static final String f20205a = "SimpleCache";

    /* renamed from: b */
    private static final HashSet<File> f20206b = new HashSet<>();

    /* renamed from: c */
    private static boolean f20207c;

    /* renamed from: d */
    private final File f20208d;

    /* renamed from: e */
    private final CacheEvictor f20209e;

    /* renamed from: f */
    private final CachedContentIndex f20210f;

    /* renamed from: g */
    private final HashMap<String, ArrayList<Cache.AbstractC2842a>> f20211g;

    /* renamed from: h */
    private long f20212h;

    /* renamed from: i */
    private boolean f20213i;

    /* renamed from: b */
    public static synchronized boolean m23092b(File file) {
        boolean contains;
        synchronized (SimpleCache.class) {
            contains = f20206b.contains(file.getAbsoluteFile());
        }
        return contains;
    }

    @Deprecated
    /* renamed from: d */
    public static synchronized void m23081d() {
        synchronized (SimpleCache.class) {
            f20207c = true;
            f20206b.clear();
        }
    }

    public SimpleCache(File file, CacheEvictor cVar) {
        this(file, cVar, null, false);
    }

    public SimpleCache(File file, CacheEvictor cVar, byte[] bArr) {
        this(file, cVar, bArr, bArr != null);
    }

    public SimpleCache(File file, CacheEvictor cVar, byte[] bArr, boolean z) {
        this(file, cVar, new CachedContentIndex(file, bArr, z));
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [com.google.android.exoplayer2.upstream.cache.o$1] */
    SimpleCache(File file, CacheEvictor cVar, CachedContentIndex gVar) {
        if (m23085c(file)) {
            this.f20208d = file;
            this.f20209e = cVar;
            this.f20210f = gVar;
            this.f20211g = new HashMap<>();
            final ConditionVariable conditionVariable = new ConditionVariable();
            new Thread("SimpleCache.initialize()") { // from class: com.google.android.exoplayer2.upstream.cache.o.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    synchronized (SimpleCache.this) {
                        conditionVariable.open();
                        SimpleCache.this.m23078e();
                        SimpleCache.this.f20209e.mo23113a();
                    }
                }
            }.start();
            conditionVariable.block();
            return;
        }
        throw new IllegalStateException("Another SimpleCache instance uses the folder: " + file);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: a */
    public synchronized void mo23108a() throws Cache.CacheException {
        if (!this.f20213i) {
            this.f20211g.clear();
            m23076f();
            m23080d(this.f20208d);
            this.f20213i = true;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: a */
    public synchronized NavigableSet<CacheSpan> mo23098a(String str, Cache.AbstractC2842a aVar) {
        Assertions.m22985b(!this.f20213i);
        ArrayList<Cache.AbstractC2842a> arrayList = this.f20211g.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.f20211g.put(str, arrayList);
        }
        arrayList.add(aVar);
        return mo23101a(str);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: b */
    public synchronized void mo23088b(String str, Cache.AbstractC2842a aVar) {
        if (!this.f20213i) {
            ArrayList<Cache.AbstractC2842a> arrayList = this.f20211g.get(str);
            if (arrayList != null) {
                arrayList.remove(aVar);
                if (arrayList.isEmpty()) {
                    this.f20211g.remove(str);
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    @NonNull
    /* renamed from: a */
    public synchronized NavigableSet<CacheSpan> mo23101a(String str) {
        TreeSet treeSet;
        Assertions.m22985b(!this.f20213i);
        CachedContent b = this.f20210f.m23156b(str);
        if (b != null && !b.m23164d()) {
            treeSet = new TreeSet((Collection) b.m23165c());
        }
        treeSet = new TreeSet();
        return treeSet;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: b */
    public synchronized Set<String> mo23096b() {
        Assertions.m22985b(!this.f20213i);
        return new HashSet(this.f20210f.m23151e());
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: c */
    public synchronized long mo23087c() {
        Assertions.m22985b(!this.f20213i);
        return this.f20212h;
    }

    /* renamed from: d */
    public synchronized SimpleCacheSpan mo23100a(String str, long j) throws InterruptedException, Cache.CacheException {
        SimpleCacheSpan e;
        while (true) {
            e = mo23090b(str, j);
            if (e == null) {
                wait();
            }
        }
        return e;
    }

    /* renamed from: e */
    public synchronized SimpleCacheSpan mo23090b(String str, long j) throws Cache.CacheException {
        Assertions.m22985b(!this.f20213i);
        SimpleCacheSpan f = m23075f(str, j);
        if (f.f20156d) {
            SimpleCacheSpan b = this.f20210f.m23156b(str).m23166b(f);
            m23103a(f, b);
            return b;
        }
        CachedContent a = this.f20210f.m23159a(str);
        if (a.m23167b()) {
            return null;
        }
        a.m23168a(true);
        return f;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: a */
    public synchronized File mo23099a(String str, long j, long j2) throws Cache.CacheException {
        CachedContent b;
        Assertions.m22985b(!this.f20213i);
        b = this.f20210f.m23156b(str);
        Assertions.m22991a(b);
        Assertions.m22985b(b.m23167b());
        if (!this.f20208d.exists()) {
            this.f20208d.mkdirs();
            m23076f();
        }
        this.f20209e.mo23110a(this, str, j, j2);
        return SimpleCacheSpan.m23073a(this.f20208d, b.f20165a, j, System.currentTimeMillis());
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: a */
    public synchronized void mo23102a(File file) throws Cache.CacheException {
        boolean z = true;
        Assertions.m22985b(!this.f20213i);
        SimpleCacheSpan a = SimpleCacheSpan.m23072a(file, this.f20210f);
        Assertions.m22985b(a != null);
        CachedContent b = this.f20210f.m23156b(a.f20153a);
        Assertions.m22991a(b);
        Assertions.m22985b(b.m23167b());
        if (file.exists()) {
            if (file.length() == 0) {
                file.delete();
                return;
            }
            long a2 = ContentMetadataInternal.m23140a(b.m23177a());
            if (a2 != -1) {
                if (a.f20154b + a.f20155c > a2) {
                    z = false;
                }
                Assertions.m22985b(z);
            }
            m23104a(a);
            this.f20210f.m23157b();
            notifyAll();
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: a */
    public synchronized void mo23107a(CacheSpan dVar) {
        Assertions.m22985b(!this.f20213i);
        CachedContent b = this.f20210f.m23156b(dVar.f20153a);
        Assertions.m22991a(b);
        Assertions.m22985b(b.m23167b());
        b.m23168a(false);
        this.f20210f.m23152d(b.f20166b);
        notifyAll();
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: b */
    public synchronized void mo23095b(CacheSpan dVar) throws Cache.CacheException {
        Assertions.m22985b(!this.f20213i);
        m23106a(dVar, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001b, code lost:
        if (r4.m23173a(r5, r7) >= r7) goto L_0x001f;
     */
    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized boolean mo23089b(java.lang.String r4, long r5, long r7) {
        /*
            r3 = this;
            monitor-enter(r3)
            boolean r0 = r3.f20213i     // Catch: all -> 0x0021
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L_0x0009
            r0 = 1
            goto L_0x000a
        L_0x0009:
            r0 = 0
        L_0x000a:
            com.google.android.exoplayer2.util.Assertions.m22985b(r0)     // Catch: all -> 0x0021
            com.google.android.exoplayer2.upstream.cache.g r0 = r3.f20210f     // Catch: all -> 0x0021
            com.google.android.exoplayer2.upstream.cache.f r4 = r0.m23156b(r4)     // Catch: all -> 0x0021
            if (r4 == 0) goto L_0x001e
            long r4 = r4.m23173a(r5, r7)     // Catch: all -> 0x0021
            int r6 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r6 < 0) goto L_0x001e
            goto L_0x001f
        L_0x001e:
            r1 = 0
        L_0x001f:
            monitor-exit(r3)
            return r1
        L_0x0021:
            r4 = move-exception
            monitor-exit(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.upstream.cache.SimpleCache.mo23089b(java.lang.String, long, long):boolean");
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: c */
    public synchronized long mo23082c(String str, long j, long j2) {
        CachedContent b;
        Assertions.m22985b(!this.f20213i);
        b = this.f20210f.m23156b(str);
        return b != null ? b.m23173a(j, j2) : -j2;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: c */
    public synchronized void mo23083c(String str, long j) throws Cache.CacheException {
        ContentMetadataMutations kVar = new ContentMetadataMutations();
        ContentMetadataInternal.m23138a(kVar, j);
        mo23097a(str, kVar);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: b */
    public synchronized long mo23091b(String str) {
        return ContentMetadataInternal.m23140a(mo23084c(str));
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: a */
    public synchronized void mo23097a(String str, ContentMetadataMutations kVar) throws Cache.CacheException {
        Assertions.m22985b(!this.f20213i);
        this.f20210f.m23158a(str, kVar);
        this.f20210f.m23157b();
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: c */
    public synchronized ContentMetadata mo23084c(String str) {
        Assertions.m22985b(!this.f20213i);
        return this.f20210f.m23150e(str);
    }

    /* renamed from: f */
    private SimpleCacheSpan m23075f(String str, long j) throws Cache.CacheException {
        SimpleCacheSpan a;
        CachedContent b = this.f20210f.m23156b(str);
        if (b == null) {
            return SimpleCacheSpan.m23068b(str, j);
        }
        while (true) {
            a = b.m23174a(j);
            if (!a.f20156d || a.f20157e.exists()) {
                break;
            }
            m23076f();
        }
        return a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m23078e() {
        if (!this.f20208d.exists()) {
            this.f20208d.mkdirs();
            return;
        }
        this.f20210f.m23163a();
        File[] listFiles = this.f20208d.listFiles();
        if (listFiles != null) {
            for (File file : listFiles) {
                if (!file.getName().equals(CachedContentIndex.f20170a)) {
                    SimpleCacheSpan a = file.length() > 0 ? SimpleCacheSpan.m23072a(file, this.f20210f) : null;
                    if (a != null) {
                        m23104a(a);
                    } else {
                        file.delete();
                    }
                }
            }
            this.f20210f.m23153d();
            try {
                this.f20210f.m23157b();
            } catch (Cache.CacheException e) {
                Log.e(f20205a, "Storing index file failed", e);
            }
        }
    }

    /* renamed from: a */
    private void m23104a(SimpleCacheSpan pVar) {
        this.f20210f.m23159a(pVar.f20153a).m23170a(pVar);
        this.f20212h += pVar.f20155c;
        m23093b(pVar);
    }

    /* renamed from: a */
    private void m23106a(CacheSpan dVar, boolean z) throws Cache.CacheException {
        CachedContent b = this.f20210f.m23156b(dVar.f20153a);
        if (b != null && b.m23172a(dVar)) {
            this.f20212h -= dVar.f20155c;
            if (z) {
                try {
                    this.f20210f.m23152d(b.f20166b);
                    this.f20210f.m23157b();
                } finally {
                    m23086c(dVar);
                }
            }
        }
    }

    /* renamed from: f */
    private void m23076f() throws Cache.CacheException {
        ArrayList arrayList = new ArrayList();
        for (CachedContent fVar : this.f20210f.m23155c()) {
            Iterator<SimpleCacheSpan> it = fVar.m23165c().iterator();
            while (it.hasNext()) {
                SimpleCacheSpan next = it.next();
                if (!next.f20157e.exists()) {
                    arrayList.add(next);
                }
            }
        }
        for (int i = 0; i < arrayList.size(); i++) {
            m23106a((CacheSpan) arrayList.get(i), false);
        }
        this.f20210f.m23153d();
        this.f20210f.m23157b();
    }

    /* renamed from: c */
    private void m23086c(CacheSpan dVar) {
        ArrayList<Cache.AbstractC2842a> arrayList = this.f20211g.get(dVar.f20153a);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).mo23109b(this, dVar);
            }
        }
        this.f20209e.mo23109b(this, dVar);
    }

    /* renamed from: b */
    private void m23093b(SimpleCacheSpan pVar) {
        ArrayList<Cache.AbstractC2842a> arrayList = this.f20211g.get(pVar.f20153a);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).mo23112a(this, pVar);
            }
        }
        this.f20209e.mo23112a(this, pVar);
    }

    /* renamed from: a */
    private void m23103a(SimpleCacheSpan pVar, CacheSpan dVar) {
        ArrayList<Cache.AbstractC2842a> arrayList = this.f20211g.get(pVar.f20153a);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).mo23111a(this, pVar, dVar);
            }
        }
        this.f20209e.mo23111a(this, pVar, dVar);
    }

    /* renamed from: c */
    private static synchronized boolean m23085c(File file) {
        synchronized (SimpleCache.class) {
            if (f20207c) {
                return true;
            }
            return f20206b.add(file.getAbsoluteFile());
        }
    }

    /* renamed from: d */
    private static synchronized void m23080d(File file) {
        synchronized (SimpleCache.class) {
            if (!f20207c) {
                f20206b.remove(file.getAbsoluteFile());
            }
        }
    }
}
