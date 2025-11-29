package com.google.android.exoplayer2.upstream.cache;

import android.os.ConditionVariable;
import android.util.Log;
import androidx.annotation.NonNull;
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

/* compiled from: SimpleCache.java */
/* loaded from: classes.dex */
public final class o implements Cache {
    private static final String g = "SimpleCache";
    private static final HashSet<File> h = new HashSet<>();
    private static boolean i;

    /* renamed from: a  reason: collision with root package name */
    private final File f5558a;

    /* renamed from: b  reason: collision with root package name */
    private final c f5559b;

    /* renamed from: c  reason: collision with root package name */
    private final g f5560c;

    /* renamed from: d  reason: collision with root package name */
    private final HashMap<String, ArrayList<Cache.a>> f5561d;
    private long e;
    private boolean f;

    /* compiled from: SimpleCache.java */
    /* loaded from: classes.dex */
    class a extends Thread {
        final /* synthetic */ ConditionVariable o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, ConditionVariable conditionVariable) {
            super(str);
            this.o0 = conditionVariable;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            synchronized (o.this) {
                this.o0.open();
                o.this.d();
                o.this.f5559b.a();
            }
        }
    }

    public o(File file, c cVar) {
        this(file, cVar, null, false);
    }

    private p d(String str, long j) throws Cache.CacheException {
        p a2;
        f b2 = this.f5560c.b(str);
        if (b2 == null) {
            return p.b(str, j);
        }
        while (true) {
            a2 = b2.a(j);
            if (!a2.r0 || a2.s0.exists()) {
                break;
            }
            e();
        }
        return a2;
    }

    private void e() throws Cache.CacheException {
        ArrayList arrayList = new ArrayList();
        for (f fVar : this.f5560c.a()) {
            Iterator<p> it = fVar.b().iterator();
            while (it.hasNext()) {
                p next = it.next();
                if (!next.s0.exists()) {
                    arrayList.add(next);
                }
            }
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            a((d) arrayList.get(i2), false);
        }
        this.f5560c.d();
        this.f5560c.e();
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized void release() throws Cache.CacheException {
        if (!this.f) {
            this.f5561d.clear();
            e();
            d(this.f5558a);
            this.f = true;
        }
    }

    public o(File file, c cVar, byte[] bArr) {
        this(file, cVar, bArr, bArr != null);
    }

    @Deprecated
    public static synchronized void c() {
        synchronized (o.class) {
            i = true;
            h.clear();
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized NavigableSet<d> a(String str, Cache.a aVar) {
        com.google.android.exoplayer2.util.a.b(!this.f);
        ArrayList<Cache.a> arrayList = this.f5561d.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.f5561d.put(str, arrayList);
        }
        arrayList.add(aVar);
        return c(str);
    }

    public o(File file, c cVar, byte[] bArr, boolean z) {
        this(file, cVar, new g(file, bArr, z));
    }

    public static synchronized boolean b(File file) {
        boolean contains;
        synchronized (o.class) {
            contains = h.contains(file.getAbsoluteFile());
        }
        return contains;
    }

    o(File file, c cVar, g gVar) {
        if (c(file)) {
            this.f5558a = file;
            this.f5559b = cVar;
            this.f5560c = gVar;
            this.f5561d = new HashMap<>();
            ConditionVariable conditionVariable = new ConditionVariable();
            new a("SimpleCache.initialize()", conditionVariable).start();
            conditionVariable.block();
            return;
        }
        throw new IllegalStateException("Another SimpleCache instance uses the folder: " + file);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized void b(String str, Cache.a aVar) {
        if (!this.f) {
            ArrayList<Cache.a> arrayList = this.f5561d.get(str);
            if (arrayList != null) {
                arrayList.remove(aVar);
                if (arrayList.isEmpty()) {
                    this.f5561d.remove(str);
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    @NonNull
    public synchronized NavigableSet<d> c(String str) {
        TreeSet treeSet;
        com.google.android.exoplayer2.util.a.b(!this.f);
        f b2 = this.f5560c.b(str);
        if (b2 != null && !b2.c()) {
            treeSet = new TreeSet((Collection) b2.b());
        }
        treeSet = new TreeSet();
        return treeSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        if (!this.f5558a.exists()) {
            this.f5558a.mkdirs();
            return;
        }
        this.f5560c.c();
        File[] listFiles = this.f5558a.listFiles();
        if (listFiles != null) {
            for (File file : listFiles) {
                if (!file.getName().equals(g.i)) {
                    p a2 = file.length() > 0 ? p.a(file, this.f5560c) : null;
                    if (a2 != null) {
                        a(a2);
                    } else {
                        file.delete();
                    }
                }
            }
            this.f5560c.d();
            try {
                this.f5560c.e();
            } catch (Cache.CacheException e) {
                Log.e(g, "Storing index file failed", e);
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized Set<String> a() {
        com.google.android.exoplayer2.util.a.b(!this.f);
        return new HashSet(this.f5560c.b());
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized File a(String str, long j, long j2) throws Cache.CacheException {
        f b2;
        com.google.android.exoplayer2.util.a.b(!this.f);
        b2 = this.f5560c.b(str);
        com.google.android.exoplayer2.util.a.a(b2);
        com.google.android.exoplayer2.util.a.b(b2.d());
        if (!this.f5558a.exists()) {
            this.f5558a.mkdirs();
            e();
        }
        this.f5559b.a(this, str, j, j2);
        return p.a(this.f5558a, b2.f5541a, j, System.currentTimeMillis());
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized p c(String str, long j) throws Cache.CacheException {
        com.google.android.exoplayer2.util.a.b(!this.f);
        p d2 = d(str, j);
        if (d2.r0) {
            p b2 = this.f5560c.b(str).b(d2);
            a(d2, b2);
            return b2;
        }
        f d3 = this.f5560c.d(str);
        if (d3.d()) {
            return null;
        }
        d3.a(true);
        return d2;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized long b() {
        com.google.android.exoplayer2.util.a.b(!this.f);
        return this.e;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized p b(String str, long j) throws InterruptedException, Cache.CacheException {
        p c2;
        while (true) {
            c2 = c(str, j);
            if (c2 == null) {
                wait();
            }
        }
        return c2;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized void b(d dVar) {
        com.google.android.exoplayer2.util.a.b(!this.f);
        f b2 = this.f5560c.b(dVar.o0);
        com.google.android.exoplayer2.util.a.a(b2);
        com.google.android.exoplayer2.util.a.b(b2.d());
        b2.a(false);
        this.f5560c.e(b2.f5542b);
        notifyAll();
    }

    private static synchronized void d(File file) {
        synchronized (o.class) {
            if (!i) {
                h.remove(file.getAbsoluteFile());
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized void a(File file) throws Cache.CacheException {
        boolean z = true;
        com.google.android.exoplayer2.util.a.b(!this.f);
        p a2 = p.a(file, this.f5560c);
        com.google.android.exoplayer2.util.a.b(a2 != null);
        f b2 = this.f5560c.b(a2.o0);
        com.google.android.exoplayer2.util.a.a(b2);
        com.google.android.exoplayer2.util.a.b(b2.d());
        if (file.exists()) {
            if (file.length() == 0) {
                file.delete();
                return;
            }
            long a3 = j.a(b2.a());
            if (a3 != -1) {
                if (a2.p0 + a2.q0 > a3) {
                    z = false;
                }
                com.google.android.exoplayer2.util.a.b(z);
            }
            a(a2);
            this.f5560c.e();
            notifyAll();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001b, code lost:
        if (r4.a(r5, r7) >= r7) goto L_0x001f;
     */
    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized boolean c(java.lang.String r4, long r5, long r7) {
        /*
            r3 = this;
            monitor-enter(r3)
            boolean r0 = r3.f     // Catch: all -> 0x0021
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L_0x0009
            r0 = 1
            goto L_0x000a
        L_0x0009:
            r0 = 0
        L_0x000a:
            com.google.android.exoplayer2.util.a.b(r0)     // Catch: all -> 0x0021
            com.google.android.exoplayer2.upstream.cache.g r0 = r3.f5560c     // Catch: all -> 0x0021
            com.google.android.exoplayer2.upstream.cache.f r4 = r0.b(r4)     // Catch: all -> 0x0021
            if (r4 == 0) goto L_0x001e
            long r4 = r4.a(r5, r7)     // Catch: all -> 0x0021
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.upstream.cache.o.c(java.lang.String, long, long):boolean");
    }

    private void c(d dVar) {
        ArrayList<Cache.a> arrayList = this.f5561d.get(dVar.o0);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).a(this, dVar);
            }
        }
        this.f5559b.a(this, dVar);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized long b(String str, long j, long j2) {
        f b2;
        com.google.android.exoplayer2.util.a.b(!this.f);
        b2 = this.f5560c.b(str);
        return b2 != null ? b2.a(j, j2) : -j2;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized long b(String str) {
        return j.a(a(str));
    }

    private void b(p pVar) {
        ArrayList<Cache.a> arrayList = this.f5561d.get(pVar.o0);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).b(this, pVar);
            }
        }
        this.f5559b.b(this, pVar);
    }

    private static synchronized boolean c(File file) {
        synchronized (o.class) {
            if (i) {
                return true;
            }
            return h.add(file.getAbsoluteFile());
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized void a(d dVar) throws Cache.CacheException {
        com.google.android.exoplayer2.util.a.b(!this.f);
        a(dVar, true);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized void a(String str, long j) throws Cache.CacheException {
        k kVar = new k();
        j.a(kVar, j);
        a(str, kVar);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized void a(String str, k kVar) throws Cache.CacheException {
        com.google.android.exoplayer2.util.a.b(!this.f);
        this.f5560c.a(str, kVar);
        this.f5560c.e();
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized i a(String str) {
        com.google.android.exoplayer2.util.a.b(!this.f);
        return this.f5560c.c(str);
    }

    private void a(p pVar) {
        this.f5560c.d(pVar.o0).a(pVar);
        this.e += pVar.q0;
        b(pVar);
    }

    private void a(d dVar, boolean z) throws Cache.CacheException {
        f b2 = this.f5560c.b(dVar.o0);
        if (b2 != null && b2.a(dVar)) {
            this.e -= dVar.q0;
            if (z) {
                try {
                    this.f5560c.e(b2.f5542b);
                    this.f5560c.e();
                } finally {
                    c(dVar);
                }
            }
        }
    }

    private void a(p pVar, d dVar) {
        ArrayList<Cache.a> arrayList = this.f5561d.get(pVar.o0);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).a(this, pVar, dVar);
            }
        }
        this.f5559b.a(this, pVar, dVar);
    }
}
