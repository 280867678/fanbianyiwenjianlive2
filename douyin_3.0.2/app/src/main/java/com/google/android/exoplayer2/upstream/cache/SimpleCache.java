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
    private static final String f18179a = "SimpleCache";

    /* renamed from: b */
    private static final HashSet<File> f18180b = new HashSet<>();

    /* renamed from: c */
    private static boolean f18181c;

    /* renamed from: d */
    private final File f18182d;

    /* renamed from: e */
    private final CacheEvictor f18183e;

    /* renamed from: f */
    private final CachedContentIndex f18184f;

    /* renamed from: g */
    private final HashMap<String, ArrayList<Cache.AbstractC2480a>> f18185g;

    /* renamed from: h */
    private long f18186h;

    /* renamed from: i */
    private boolean f18187i;

    /* renamed from: b */
    public static synchronized boolean m20507b(File file) {
        boolean contains;
        synchronized (SimpleCache.class) {
            contains = f18180b.contains(file.getAbsoluteFile());
        }
        return contains;
    }

    @Deprecated
    /* renamed from: d */
    public static synchronized void m20496d() {
        synchronized (SimpleCache.class) {
            f18181c = true;
            f18180b.clear();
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
        if (m20500c(file)) {
            this.f18182d = file;
            this.f18183e = cVar;
            this.f18184f = gVar;
            this.f18185g = new HashMap<>();
            final ConditionVariable conditionVariable = new ConditionVariable();
            new Thread("SimpleCache.initialize()") { // from class: com.google.android.exoplayer2.upstream.cache.o.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    synchronized (SimpleCache.this) {
                        conditionVariable.open();
                        SimpleCache.this.m20493e();
                        SimpleCache.this.f18183e.mo20528a();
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
    public synchronized void mo20523a() throws Cache.CacheException {
        if (!this.f18187i) {
            this.f18185g.clear();
            m20491f();
            m20495d(this.f18182d);
            this.f18187i = true;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: a */
    public synchronized NavigableSet<CacheSpan> mo20513a(String str, Cache.AbstractC2480a aVar) {
        Assertions.m20400b(!this.f18187i);
        ArrayList<Cache.AbstractC2480a> arrayList = this.f18185g.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.f18185g.put(str, arrayList);
        }
        arrayList.add(aVar);
        return mo20516a(str);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: b */
    public synchronized void mo20503b(String str, Cache.AbstractC2480a aVar) {
        if (!this.f18187i) {
            ArrayList<Cache.AbstractC2480a> arrayList = this.f18185g.get(str);
            if (arrayList != null) {
                arrayList.remove(aVar);
                if (arrayList.isEmpty()) {
                    this.f18185g.remove(str);
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    @NonNull
    /* renamed from: a */
    public synchronized NavigableSet<CacheSpan> mo20516a(String str) {
        TreeSet treeSet;
        Assertions.m20400b(!this.f18187i);
        CachedContent b = this.f18184f.m20571b(str);
        if (b != null && !b.m20579d()) {
            treeSet = new TreeSet((Collection) b.m20580c());
        }
        treeSet = new TreeSet();
        return treeSet;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: b */
    public synchronized Set<String> mo20511b() {
        Assertions.m20400b(!this.f18187i);
        return new HashSet(this.f18184f.m20566e());
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: c */
    public synchronized long mo20502c() {
        Assertions.m20400b(!this.f18187i);
        return this.f18186h;
    }

    /* renamed from: d */
    public synchronized SimpleCacheSpan mo20515a(String str, long j) throws InterruptedException, Cache.CacheException {
        SimpleCacheSpan e;
        while (true) {
            e = mo20505b(str, j);
            if (e == null) {
                wait();
            }
        }
        return e;
    }

    /* renamed from: e */
    public synchronized SimpleCacheSpan mo20505b(String str, long j) throws Cache.CacheException {
        Assertions.m20400b(!this.f18187i);
        SimpleCacheSpan f = m20490f(str, j);
        if (f.f18130d) {
            SimpleCacheSpan b = this.f18184f.m20571b(str).m20581b(f);
            m20518a(f, b);
            return b;
        }
        CachedContent a = this.f18184f.m20574a(str);
        if (a.m20582b()) {
            return null;
        }
        a.m20583a(true);
        return f;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: a */
    public synchronized File mo20514a(String str, long j, long j2) throws Cache.CacheException {
        CachedContent b;
        Assertions.m20400b(!this.f18187i);
        b = this.f18184f.m20571b(str);
        Assertions.m20406a(b);
        Assertions.m20400b(b.m20582b());
        if (!this.f18182d.exists()) {
            this.f18182d.mkdirs();
            m20491f();
        }
        this.f18183e.mo20525a(this, str, j, j2);
        return SimpleCacheSpan.m20488a(this.f18182d, b.f18139a, j, System.currentTimeMillis());
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: a */
    public synchronized void mo20517a(File file) throws Cache.CacheException {
        boolean z = true;
        Assertions.m20400b(!this.f18187i);
        SimpleCacheSpan a = SimpleCacheSpan.m20487a(file, this.f18184f);
        Assertions.m20400b(a != null);
        CachedContent b = this.f18184f.m20571b(a.f18127a);
        Assertions.m20406a(b);
        Assertions.m20400b(b.m20582b());
        if (file.exists()) {
            if (file.length() == 0) {
                file.delete();
                return;
            }
            long a2 = ContentMetadataInternal.m20555a(b.m20592a());
            if (a2 != -1) {
                if (a.f18128b + a.f18129c > a2) {
                    z = false;
                }
                Assertions.m20400b(z);
            }
            m20519a(a);
            this.f18184f.m20572b();
            notifyAll();
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: a */
    public synchronized void mo20522a(CacheSpan dVar) {
        Assertions.m20400b(!this.f18187i);
        CachedContent b = this.f18184f.m20571b(dVar.f18127a);
        Assertions.m20406a(b);
        Assertions.m20400b(b.m20582b());
        b.m20583a(false);
        this.f18184f.m20567d(b.f18140b);
        notifyAll();
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: b */
    public synchronized void mo20510b(CacheSpan dVar) throws Cache.CacheException {
        Assertions.m20400b(!this.f18187i);
        m20521a(dVar, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001b, code lost:
        if (r4.m20588a(r5, r7) >= r7) goto L_0x001f;
     */
    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized boolean mo20504b(java.lang.String r4, long r5, long r7) {
        /*
            r3 = this;
            monitor-enter(r3)
            boolean r0 = r3.f18187i     // Catch: all -> 0x0021
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L_0x0009
            r0 = 1
            goto L_0x000a
        L_0x0009:
            r0 = 0
        L_0x000a:
            com.google.android.exoplayer2.util.Assertions.m20400b(r0)     // Catch: all -> 0x0021
            com.google.android.exoplayer2.upstream.cache.g r0 = r3.f18184f     // Catch: all -> 0x0021
            com.google.android.exoplayer2.upstream.cache.f r4 = r0.m20571b(r4)     // Catch: all -> 0x0021
            if (r4 == 0) goto L_0x001e
            long r4 = r4.m20588a(r5, r7)     // Catch: all -> 0x0021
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.upstream.cache.SimpleCache.mo20504b(java.lang.String, long, long):boolean");
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: c */
    public synchronized long mo20497c(String str, long j, long j2) {
        CachedContent b;
        Assertions.m20400b(!this.f18187i);
        b = this.f18184f.m20571b(str);
        return b != null ? b.m20588a(j, j2) : -j2;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: c */
    public synchronized void mo20498c(String str, long j) throws Cache.CacheException {
        ContentMetadataMutations kVar = new ContentMetadataMutations();
        ContentMetadataInternal.m20553a(kVar, j);
        mo20512a(str, kVar);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: b */
    public synchronized long mo20506b(String str) {
        return ContentMetadataInternal.m20555a(mo20499c(str));
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: a */
    public synchronized void mo20512a(String str, ContentMetadataMutations kVar) throws Cache.CacheException {
        Assertions.m20400b(!this.f18187i);
        this.f18184f.m20573a(str, kVar);
        this.f18184f.m20572b();
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: c */
    public synchronized ContentMetadata mo20499c(String str) {
        Assertions.m20400b(!this.f18187i);
        return this.f18184f.m20565e(str);
    }

    /* renamed from: f */
    private SimpleCacheSpan m20490f(String str, long j) throws Cache.CacheException {
        SimpleCacheSpan a;
        CachedContent b = this.f18184f.m20571b(str);
        if (b == null) {
            return SimpleCacheSpan.m20483b(str, j);
        }
        while (true) {
            a = b.m20589a(j);
            if (!a.f18130d || a.f18131e.exists()) {
                break;
            }
            m20491f();
        }
        return a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m20493e() {
        if (!this.f18182d.exists()) {
            this.f18182d.mkdirs();
            return;
        }
        this.f18184f.m20578a();
        File[] listFiles = this.f18182d.listFiles();
        if (listFiles != null) {
            for (File file : listFiles) {
                if (!file.getName().equals(CachedContentIndex.f18144a)) {
                    SimpleCacheSpan a = file.length() > 0 ? SimpleCacheSpan.m20487a(file, this.f18184f) : null;
                    if (a != null) {
                        m20519a(a);
                    } else {
                        file.delete();
                    }
                }
            }
            this.f18184f.m20568d();
            try {
                this.f18184f.m20572b();
            } catch (Cache.CacheException e) {
                Log.e(f18179a, "Storing index file failed", e);
            }
        }
    }

    /* renamed from: a */
    private void m20519a(SimpleCacheSpan pVar) {
        this.f18184f.m20574a(pVar.f18127a).m20585a(pVar);
        this.f18186h += pVar.f18129c;
        m20508b(pVar);
    }

    /* renamed from: a */
    private void m20521a(CacheSpan dVar, boolean z) throws Cache.CacheException {
        CachedContent b = this.f18184f.m20571b(dVar.f18127a);
        if (b != null && b.m20587a(dVar)) {
            this.f18186h -= dVar.f18129c;
            if (z) {
                try {
                    this.f18184f.m20567d(b.f18140b);
                    this.f18184f.m20572b();
                } finally {
                    m20501c(dVar);
                }
            }
        }
    }

    /* renamed from: f */
    private void m20491f() throws Cache.CacheException {
        ArrayList arrayList = new ArrayList();
        for (CachedContent fVar : this.f18184f.m20570c()) {
            Iterator<SimpleCacheSpan> it = fVar.m20580c().iterator();
            while (it.hasNext()) {
                SimpleCacheSpan next = it.next();
                if (!next.f18131e.exists()) {
                    arrayList.add(next);
                }
            }
        }
        for (int i = 0; i < arrayList.size(); i++) {
            m20521a((CacheSpan) arrayList.get(i), false);
        }
        this.f18184f.m20568d();
        this.f18184f.m20572b();
    }

    /* renamed from: c */
    private void m20501c(CacheSpan dVar) {
        ArrayList<Cache.AbstractC2480a> arrayList = this.f18185g.get(dVar.f18127a);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).mo20524b(this, dVar);
            }
        }
        this.f18183e.mo20524b(this, dVar);
    }

    /* renamed from: b */
    private void m20508b(SimpleCacheSpan pVar) {
        ArrayList<Cache.AbstractC2480a> arrayList = this.f18185g.get(pVar.f18127a);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).mo20527a(this, pVar);
            }
        }
        this.f18183e.mo20527a(this, pVar);
    }

    /* renamed from: a */
    private void m20518a(SimpleCacheSpan pVar, CacheSpan dVar) {
        ArrayList<Cache.AbstractC2480a> arrayList = this.f18185g.get(pVar.f18127a);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).mo20526a(this, pVar, dVar);
            }
        }
        this.f18183e.mo20526a(this, pVar, dVar);
    }

    /* renamed from: c */
    private static synchronized boolean m20500c(File file) {
        synchronized (SimpleCache.class) {
            if (f18181c) {
                return true;
            }
            return f18180b.add(file.getAbsoluteFile());
        }
    }

    /* renamed from: d */
    private static synchronized void m20495d(File file) {
        synchronized (SimpleCache.class) {
            if (!f18181c) {
                f18180b.remove(file.getAbsoluteFile());
            }
        }
    }
}
