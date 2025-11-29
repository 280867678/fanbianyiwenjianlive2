package com.google.android.exoplayer2.upstream.cache;

import android.os.ConditionVariable;
import android.support.annotation.AbstractC0208af;
import android.util.Log;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.util.C6808a;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.Set;
import java.util.TreeSet;

/* renamed from: com.google.android.exoplayer2.upstream.cache.p */
/* loaded from: classes4.dex */
public final class C6774p implements Cache {

    /* renamed from: a */
    private static final String f22319a = "SimpleCache";

    /* renamed from: b */
    private static final HashSet<File> f22320b = new HashSet<>();

    /* renamed from: c */
    private static boolean f22321c;

    /* renamed from: d */
    private final File f22322d;

    /* renamed from: e */
    private final AbstractC6760d f22323e;

    /* renamed from: f */
    private final C6765h f22324f;

    /* renamed from: g */
    private final HashMap<String, ArrayList<Cache.AbstractC6753a>> f22325g;

    /* renamed from: h */
    private long f22326h;

    /* renamed from: i */
    private boolean f22327i;

    /* renamed from: b */
    public static synchronized boolean m47938b(File file) {
        boolean contains;
        synchronized (C6774p.class) {
            contains = f22320b.contains(file.getAbsoluteFile());
        }
        return contains;
    }

    @Deprecated
    /* renamed from: d */
    public static synchronized void m47927d() {
        synchronized (C6774p.class) {
            f22321c = true;
            f22320b.clear();
        }
    }

    public C6774p(File file, AbstractC6760d dVar) {
        this(file, dVar, null, false);
    }

    public C6774p(File file, AbstractC6760d dVar, byte[] bArr) {
        this(file, dVar, bArr, bArr != null);
    }

    public C6774p(File file, AbstractC6760d dVar, byte[] bArr, boolean z) {
        this(file, dVar, new C6765h(file, bArr, z));
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [com.google.android.exoplayer2.upstream.cache.p$1] */
    C6774p(File file, AbstractC6760d dVar, C6765h hVar) {
        if (m47931c(file)) {
            this.f22322d = file;
            this.f22323e = dVar;
            this.f22324f = hVar;
            this.f22325g = new HashMap<>();
            final ConditionVariable conditionVariable = new ConditionVariable();
            new Thread("SimpleCache.initialize()") { // from class: com.google.android.exoplayer2.upstream.cache.p.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    synchronized (C6774p.this) {
                        conditionVariable.open();
                        C6774p.this.m47924e();
                        C6774p.this.f22323e.mo47959a();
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
    public synchronized void mo47954a() throws Cache.CacheException {
        if (!this.f22327i) {
            this.f22325g.clear();
            m47922f();
            m47926d(this.f22322d);
            this.f22327i = true;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: a */
    public synchronized NavigableSet<C6761e> mo47944a(String str, Cache.AbstractC6753a aVar) {
        C6808a.m47822b(!this.f22327i);
        ArrayList<Cache.AbstractC6753a> arrayList = this.f22325g.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.f22325g.put(str, arrayList);
        }
        arrayList.add(aVar);
        return mo47947a(str);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: b */
    public synchronized void mo47934b(String str, Cache.AbstractC6753a aVar) {
        if (!this.f22327i) {
            ArrayList<Cache.AbstractC6753a> arrayList = this.f22325g.get(str);
            if (arrayList != null) {
                arrayList.remove(aVar);
                if (arrayList.isEmpty()) {
                    this.f22325g.remove(str);
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    @AbstractC0208af
    /* renamed from: a */
    public synchronized NavigableSet<C6761e> mo47947a(String str) {
        TreeSet treeSet;
        C6808a.m47822b(!this.f22327i);
        C6764g b = this.f22324f.m48002b(str);
        if (b != null && !b.m48010d()) {
            treeSet = new TreeSet((Collection) b.m48011c());
        }
        treeSet = new TreeSet();
        return treeSet;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: b */
    public synchronized Set<String> mo47942b() {
        C6808a.m47822b(!this.f22327i);
        return new HashSet(this.f22324f.m47997e());
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: c */
    public synchronized long mo47933c() {
        C6808a.m47822b(!this.f22327i);
        return this.f22326h;
    }

    /* renamed from: d */
    public synchronized C6776q mo47946a(String str, long j) throws InterruptedException, Cache.CacheException {
        C6776q e;
        while (true) {
            e = mo47936b(str, j);
            if (e == null) {
                wait();
            }
        }
        return e;
    }

    /* renamed from: e */
    public synchronized C6776q mo47936b(String str, long j) throws Cache.CacheException {
        C6808a.m47822b(!this.f22327i);
        C6776q f = m47921f(str, j);
        if (f.f22270d) {
            C6776q b = this.f22324f.m48002b(str).m48012b(f);
            m47949a(f, b);
            return b;
        }
        C6764g a = this.f22324f.m48005a(str);
        if (a.m48013b()) {
            return null;
        }
        a.m48014a(true);
        return f;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: a */
    public synchronized File mo47945a(String str, long j, long j2) throws Cache.CacheException {
        C6764g b;
        C6808a.m47822b(!this.f22327i);
        b = this.f22324f.m48002b(str);
        C6808a.m47828a(b);
        C6808a.m47822b(b.m48013b());
        if (!this.f22322d.exists()) {
            this.f22322d.mkdirs();
            m47922f();
        }
        this.f22323e.mo47956a(this, str, j, j2);
        return C6776q.m47919a(this.f22322d, b.f22279a, j, System.currentTimeMillis());
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: a */
    public synchronized void mo47948a(File file) throws Cache.CacheException {
        boolean z = true;
        C6808a.m47822b(!this.f22327i);
        C6776q a = C6776q.m47918a(file, this.f22324f);
        C6808a.m47822b(a != null);
        C6764g b = this.f22324f.m48002b(a.f22267a);
        C6808a.m47828a(b);
        C6808a.m47822b(b.m48013b());
        if (file.exists()) {
            if (file.length() == 0) {
                file.delete();
                return;
            }
            long a2 = C6769k.m47986a(b.m48023a());
            if (a2 != -1) {
                if (a.f22268b + a.f22269c > a2) {
                    z = false;
                }
                C6808a.m47822b(z);
            }
            m47950a(a);
            this.f22324f.m48003b();
            notifyAll();
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: a */
    public synchronized void mo47953a(C6761e eVar) {
        C6808a.m47822b(!this.f22327i);
        C6764g b = this.f22324f.m48002b(eVar.f22267a);
        C6808a.m47828a(b);
        C6808a.m47822b(b.m48013b());
        b.m48014a(false);
        this.f22324f.m47998d(b.f22280b);
        notifyAll();
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: b */
    public synchronized void mo47941b(C6761e eVar) throws Cache.CacheException {
        C6808a.m47822b(!this.f22327i);
        m47952a(eVar, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001b, code lost:
        if (r4.m48019a(r5, r7) >= r7) goto L13;
     */
    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized boolean mo47935b(java.lang.String r4, long r5, long r7) {
        /*
            r3 = this;
            monitor-enter(r3)
            boolean r0 = r3.f22327i     // Catch: java.lang.Throwable -> L21
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L9
            r0 = 1
            goto La
        L9:
            r0 = 0
        La:
            com.google.android.exoplayer2.util.C6808a.m47822b(r0)     // Catch: java.lang.Throwable -> L21
            com.google.android.exoplayer2.upstream.cache.h r0 = r3.f22324f     // Catch: java.lang.Throwable -> L21
            com.google.android.exoplayer2.upstream.cache.g r4 = r0.m48002b(r4)     // Catch: java.lang.Throwable -> L21
            if (r4 == 0) goto L1e
            long r4 = r4.m48019a(r5, r7)     // Catch: java.lang.Throwable -> L21
            int r6 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r6 < 0) goto L1e
            goto L1f
        L1e:
            r1 = 0
        L1f:
            monitor-exit(r3)
            return r1
        L21:
            r4 = move-exception
            monitor-exit(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.upstream.cache.C6774p.mo47935b(java.lang.String, long, long):boolean");
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: c */
    public synchronized long mo47928c(String str, long j, long j2) {
        C6764g b;
        C6808a.m47822b(!this.f22327i);
        b = this.f22324f.m48002b(str);
        return b != null ? b.m48019a(j, j2) : -j2;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: c */
    public synchronized void mo47929c(String str, long j) throws Cache.CacheException {
        C6770l lVar = new C6770l();
        C6769k.m47984a(lVar, j);
        mo47943a(str, lVar);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: b */
    public synchronized long mo47937b(String str) {
        return C6769k.m47986a(mo47930c(str));
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: a */
    public synchronized void mo47943a(String str, C6770l lVar) throws Cache.CacheException {
        C6808a.m47822b(!this.f22327i);
        this.f22324f.m48004a(str, lVar);
        this.f22324f.m48003b();
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: c */
    public synchronized AbstractC6768j mo47930c(String str) {
        C6808a.m47822b(!this.f22327i);
        return this.f22324f.m47996e(str);
    }

    /* renamed from: f */
    private C6776q m47921f(String str, long j) throws Cache.CacheException {
        C6776q a;
        C6764g b = this.f22324f.m48002b(str);
        if (b == null) {
            return C6776q.m47914b(str, j);
        }
        while (true) {
            a = b.m48020a(j);
            if (!a.f22270d || a.f22271e.exists()) {
                break;
            }
            m47922f();
        }
        return a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m47924e() {
        if (!this.f22322d.exists()) {
            this.f22322d.mkdirs();
            return;
        }
        this.f22324f.m48009a();
        File[] listFiles = this.f22322d.listFiles();
        if (listFiles != null) {
            for (File file : listFiles) {
                if (!file.getName().equals(C6765h.f22284a)) {
                    C6776q a = file.length() > 0 ? C6776q.m47918a(file, this.f22324f) : null;
                    if (a != null) {
                        m47950a(a);
                    } else {
                        file.delete();
                    }
                }
            }
            this.f22324f.m47999d();
            try {
                this.f22324f.m48003b();
            } catch (Cache.CacheException e) {
                Log.e(f22319a, "Storing index file failed", e);
            }
        }
    }

    /* renamed from: a */
    private void m47950a(C6776q qVar) {
        this.f22324f.m48005a(qVar.f22267a).m48016a(qVar);
        this.f22326h += qVar.f22269c;
        m47939b(qVar);
    }

    /* renamed from: a */
    private void m47952a(C6761e eVar, boolean z) throws Cache.CacheException {
        C6764g b = this.f22324f.m48002b(eVar.f22267a);
        if (b != null && b.m48018a(eVar)) {
            this.f22326h -= eVar.f22269c;
            if (z) {
                try {
                    this.f22324f.m47998d(b.f22280b);
                    this.f22324f.m48003b();
                } finally {
                    m47932c(eVar);
                }
            }
        }
    }

    /* renamed from: f */
    private void m47922f() throws Cache.CacheException {
        ArrayList arrayList = new ArrayList();
        for (C6764g gVar : this.f22324f.m48001c()) {
            Iterator<C6776q> it2 = gVar.m48011c().iterator();
            while (it2.hasNext()) {
                C6776q next = it2.next();
                if (!next.f22271e.exists()) {
                    arrayList.add(next);
                }
            }
        }
        for (int i = 0; i < arrayList.size(); i++) {
            m47952a((C6761e) arrayList.get(i), false);
        }
        this.f22324f.m47999d();
        this.f22324f.m48003b();
    }

    /* renamed from: c */
    private void m47932c(C6761e eVar) {
        ArrayList<Cache.AbstractC6753a> arrayList = this.f22325g.get(eVar.f22267a);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).mo47955b(this, eVar);
            }
        }
        this.f22323e.mo47955b(this, eVar);
    }

    /* renamed from: b */
    private void m47939b(C6776q qVar) {
        ArrayList<Cache.AbstractC6753a> arrayList = this.f22325g.get(qVar.f22267a);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).mo47958a(this, qVar);
            }
        }
        this.f22323e.mo47958a(this, qVar);
    }

    /* renamed from: a */
    private void m47949a(C6776q qVar, C6761e eVar) {
        ArrayList<Cache.AbstractC6753a> arrayList = this.f22325g.get(qVar.f22267a);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).mo47957a(this, qVar, eVar);
            }
        }
        this.f22323e.mo47957a(this, qVar, eVar);
    }

    /* renamed from: c */
    private static synchronized boolean m47931c(File file) {
        synchronized (C6774p.class) {
            if (f22321c) {
                return true;
            }
            return f22320b.add(file.getAbsoluteFile());
        }
    }

    /* renamed from: d */
    private static synchronized void m47926d(File file) {
        synchronized (C6774p.class) {
            if (!f22321c) {
                f22320b.remove(file.getAbsoluteFile());
            }
        }
    }
}
