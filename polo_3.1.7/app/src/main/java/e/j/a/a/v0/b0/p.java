package e.j.a.a.v0.b0;

import android.os.ConditionVariable;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.google.android.exoplayer2.upstream.cache.Cache;
import e.j.a.a.w0.e;
import e.j.a.a.w0.o;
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
public final class p implements Cache {

    /* renamed from: g  reason: collision with root package name */
    public static final HashSet<File> f10723g = new HashSet<>();

    /* renamed from: h  reason: collision with root package name */
    public static boolean f10724h;

    /* renamed from: a  reason: collision with root package name */
    public final File f10725a;

    /* renamed from: b  reason: collision with root package name */
    public final e f10726b;

    /* renamed from: c  reason: collision with root package name */
    public final j f10727c;

    /* renamed from: d  reason: collision with root package name */
    public final HashMap<String, ArrayList<Cache.a>> f10728d;

    /* renamed from: e  reason: collision with root package name */
    public long f10729e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f10730f;

    /* compiled from: SimpleCache.java */
    /* loaded from: classes.dex */
    public class a extends Thread {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ ConditionVariable f10731b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, ConditionVariable conditionVariable) {
            super(str);
            this.f10731b = conditionVariable;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            synchronized (p.this) {
                this.f10731b.open();
                p.this.c();
                p.this.f10726b.a();
            }
        }
    }

    public p(File file, e eVar) {
        this(file, eVar, null, false);
    }

    public final q d(String str, long j) throws Cache.CacheException {
        q a2;
        i c2 = this.f10727c.c(str);
        if (c2 == null) {
            return q.b(str, j);
        }
        while (true) {
            a2 = c2.a(j);
            if (!a2.f10697e || a2.f10698f.exists()) {
                break;
            }
            d();
        }
        return a2;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized void release() {
        if (!this.f10730f) {
            this.f10728d.clear();
            d();
            try {
                this.f10727c.f();
                d(this.f10725a);
            } catch (Cache.CacheException e2) {
                o.a("SimpleCache", "Storing index file failed", e2);
                d(this.f10725a);
            }
            this.f10730f = true;
        }
    }

    public p(File file, e eVar, byte[] bArr, boolean z) {
        this(file, eVar, new j(file, bArr, z));
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized Set<String> a() {
        e.b(!this.f10730f);
        return new HashSet(this.f10727c.b());
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    @NonNull
    public synchronized NavigableSet<g> c(String str) {
        TreeSet treeSet;
        e.b(!this.f10730f);
        i c2 = this.f10727c.c(str);
        if (c2 != null && !c2.c()) {
            treeSet = new TreeSet((Collection) c2.b());
        }
        treeSet = new TreeSet();
        return treeSet;
    }

    public p(File file, e eVar, j jVar) {
        if (c(file)) {
            this.f10725a = file;
            this.f10726b = eVar;
            this.f10727c = jVar;
            this.f10728d = new HashMap<>();
            ConditionVariable conditionVariable = new ConditionVariable();
            new a("SimpleCache.initialize()", conditionVariable).start();
            conditionVariable.block();
            return;
        }
        throw new IllegalStateException("Another SimpleCache instance uses the folder: " + file);
    }

    public static synchronized boolean b(File file) {
        boolean contains;
        synchronized (p.class) {
            contains = f10723g.contains(file.getAbsoluteFile());
        }
        return contains;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized File a(String str, long j, long j2) throws Cache.CacheException {
        i c2;
        e.b(!this.f10730f);
        c2 = this.f10727c.c(str);
        e.a(c2);
        e.b(c2.d());
        if (!this.f10725a.exists()) {
            this.f10725a.mkdirs();
            d();
        }
        this.f10726b.a(this, str, j, j2);
        return q.a(this.f10725a, c2.f10701a, j, System.currentTimeMillis());
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized long b() {
        e.b(!this.f10730f);
        return this.f10729e;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized q b(String str, long j) throws InterruptedException, Cache.CacheException {
        q c2;
        while (true) {
            c2 = c(str, j);
            if (c2 == null) {
                wait();
            }
        }
        return c2;
    }

    public final void d(g gVar) {
        i c2 = this.f10727c.c(gVar.f10694b);
        if (c2 != null && c2.a(gVar)) {
            this.f10729e -= gVar.f10696d;
            this.f10727c.f(c2.f10702b);
            c(gVar);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    @Nullable
    public synchronized q c(String str, long j) throws Cache.CacheException {
        e.b(!this.f10730f);
        q d2 = d(str, j);
        if (d2.f10697e) {
            try {
                q b2 = this.f10727c.c(str).b(d2);
                a(d2, b2);
                return b2;
            } catch (Cache.CacheException unused) {
                return d2;
            }
        } else {
            i e2 = this.f10727c.e(str);
            if (e2.d()) {
                return null;
            }
            e2.a(true);
            return d2;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized void b(g gVar) {
        e.b(!this.f10730f);
        i c2 = this.f10727c.c(gVar.f10694b);
        e.a(c2);
        e.b(c2.d());
        c2.a(false);
        this.f10727c.f(c2.f10702b);
        notifyAll();
    }

    public final void d() {
        ArrayList arrayList = new ArrayList();
        for (i iVar : this.f10727c.a()) {
            Iterator<q> it = iVar.b().iterator();
            while (it.hasNext()) {
                q next = it.next();
                if (!next.f10698f.exists()) {
                    arrayList.add(next);
                }
            }
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            d((g) arrayList.get(i2));
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized void a(File file) throws Cache.CacheException {
        boolean z = true;
        e.b(!this.f10730f);
        q a2 = q.a(file, this.f10727c);
        e.b(a2 != null);
        i c2 = this.f10727c.c(a2.f10694b);
        e.a(c2);
        e.b(c2.d());
        if (file.exists()) {
            if (file.length() == 0) {
                file.delete();
                return;
            }
            long a3 = l.a(c2.a());
            if (a3 != -1) {
                if (a2.f10695c + a2.f10696d > a3) {
                    z = false;
                }
                e.b(z);
            }
            a(a2);
            this.f10727c.f();
            notifyAll();
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized long b(String str, long j, long j2) {
        i c2;
        e.b(!this.f10730f);
        c2 = this.f10727c.c(str);
        return c2 != null ? c2.a(j, j2) : -j2;
    }

    public static synchronized void d(File file) {
        synchronized (p.class) {
            if (!f10724h) {
                f10723g.remove(file.getAbsoluteFile());
            }
        }
    }

    public final void c() {
        if (!this.f10725a.exists()) {
            this.f10725a.mkdirs();
            return;
        }
        this.f10727c.c();
        File[] listFiles = this.f10725a.listFiles();
        if (listFiles != null) {
            for (File file : listFiles) {
                if (!file.getName().equals("cached_content_index.exi")) {
                    q a2 = file.length() > 0 ? q.a(file, this.f10727c) : null;
                    if (a2 != null) {
                        a(a2);
                    } else {
                        file.delete();
                    }
                }
            }
            this.f10727c.e();
            try {
                this.f10727c.f();
            } catch (Cache.CacheException e2) {
                o.a("SimpleCache", "Storing index file failed", e2);
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized long b(String str) {
        return l.a(a(str));
    }

    public final void b(q qVar) {
        ArrayList<Cache.a> arrayList = this.f10728d.get(qVar.f10694b);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).b(this, qVar);
            }
        }
        this.f10726b.b(this, qVar);
    }

    public final void c(g gVar) {
        ArrayList<Cache.a> arrayList = this.f10728d.get(gVar.f10694b);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).a(this, gVar);
            }
        }
        this.f10726b.a(this, gVar);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized void a(g gVar) {
        e.b(!this.f10730f);
        d(gVar);
    }

    public static synchronized boolean c(File file) {
        synchronized (p.class) {
            if (f10724h) {
                return true;
            }
            return f10723g.add(file.getAbsoluteFile());
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized void a(String str, long j) throws Cache.CacheException {
        m mVar = new m();
        l.a(mVar, j);
        a(str, mVar);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized void a(String str, m mVar) throws Cache.CacheException {
        e.b(!this.f10730f);
        this.f10727c.a(str, mVar);
        this.f10727c.f();
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized k a(String str) {
        e.b(!this.f10730f);
        return this.f10727c.d(str);
    }

    public final void a(q qVar) {
        this.f10727c.e(qVar.f10694b).a(qVar);
        this.f10729e += qVar.f10696d;
        b(qVar);
    }

    public final void a(q qVar, g gVar) {
        ArrayList<Cache.a> arrayList = this.f10728d.get(qVar.f10694b);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).a(this, qVar, gVar);
            }
        }
        this.f10726b.a(this, qVar, gVar);
    }
}
