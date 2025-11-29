package com.google.android.exoplayer2.upstream.cache;

import android.os.ConditionVariable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.database.DatabaseProvider;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import java.io.File;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableSet;
import java.util.Random;
import java.util.Set;
import java.util.TreeSet;
import p013c.p017b.p018a.p019a.p054o.p055a.ContentMetadata;

/* loaded from: classes.dex */
public final class SimpleCache implements Cache {

    /* renamed from: a */
    public static final HashSet<File> f19404a = new HashSet<>();

    /* renamed from: b */
    public final File f19405b;

    /* renamed from: c */
    public final CacheEvictor f19406c;

    /* renamed from: d */
    public final CachedContentIndex f19407d;
    @Nullable

    /* renamed from: e */
    public final CacheFileMetadataIndex f19408e;

    /* renamed from: f */
    public final HashMap<String, ArrayList<Cache.Listener>> f19409f;

    /* renamed from: g */
    public final Random f19410g;

    /* renamed from: h */
    public final boolean f19411h;

    /* renamed from: i */
    public long f19412i;

    /* renamed from: j */
    public long f19413j;

    /* renamed from: k */
    public boolean f19414k;

    /* renamed from: l */
    public Cache.CacheException f19415l;

    public SimpleCache(File file, CacheEvictor cacheEvictor, DatabaseProvider databaseProvider) {
        this(file, cacheEvictor, databaseProvider, null, false, false);
    }

    /* renamed from: c */
    public static synchronized boolean m25744c(File file) {
        boolean contains;
        synchronized (SimpleCache.class) {
            contains = f19404a.contains(file.getAbsoluteFile());
        }
        return contains;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: d */
    public synchronized long mo25737d(String str, long j, long j2) {
        CachedContent c;
        Assertions.m25710b(!this.f19414k);
        if (j2 == -1) {
            j2 = Long.MAX_VALUE;
        }
        c = this.f19407d.m25822c(str);
        return c != null ? c.m25848a(j, j2) : -j2;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: e */
    public synchronized CacheSpan mo25734e(String str, long j, long j2) throws InterruptedException, Cache.CacheException {
        CacheSpan c;
        Assertions.m25710b(!this.f19414k);
        m25746c();
        while (true) {
            c = mo25742c(str, j, j2);
            if (c == null) {
                wait();
            }
        }
        return c;
    }

    /* renamed from: f */
    public final SimpleCacheSpan m25733f(String str, long j, long j2) {
        SimpleCacheSpan b;
        CachedContent c = this.f19407d.m25822c(str);
        if (c == null) {
            return SimpleCacheSpan.m25726a(str, j, j2);
        }
        while (true) {
            b = c.m25842b(j, j2);
            if (!b.f19353d || b.f19354e.length() == b.f19352c) {
                break;
            }
            m25736e();
        }
        return b;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized void release() {
        if (!this.f19414k) {
            this.f19409f.clear();
            m25736e();
            try {
                this.f19407d.m25817f();
                m25735e(this.f19405b);
            } catch (IOException e) {
                Log.m25599a("SimpleCache", "Storing index file failed", e);
                m25735e(this.f19405b);
            }
            this.f19414k = true;
        }
    }

    public SimpleCache(File file, CacheEvictor cacheEvictor, @Nullable DatabaseProvider databaseProvider, @Nullable byte[] bArr, boolean z, boolean z2) {
        this(file, cacheEvictor, new CachedContentIndex(databaseProvider, file, bArr, z, z2), (databaseProvider == null || z2) ? null : new CacheFileMetadataIndex(databaseProvider));
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: a */
    public synchronized Set<String> mo25766a() {
        Assertions.m25710b(!this.f19414k);
        return new HashSet(this.f19407d.m25821d());
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: b */
    public synchronized long mo25753b() {
        Assertions.m25710b(!this.f19414k);
        return this.f19413j;
    }

    /* renamed from: c */
    public synchronized void m25746c() throws Cache.CacheException {
        if (this.f19415l != null) {
            throw this.f19415l;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: a */
    public synchronized File mo25757a(String str, long j, long j2) throws Cache.CacheException {
        CachedContent c;
        File file;
        Assertions.m25710b(!this.f19414k);
        m25746c();
        c = this.f19407d.m25822c(str);
        Assertions.m25717a(c);
        Assertions.m25710b(c.m25840c(j, j2));
        if (!this.f19405b.exists()) {
            m25761a(this.f19405b);
            m25736e();
        }
        this.f19406c.mo25769a(this, str, j, j2);
        file = new File(this.f19405b, Integer.toString(this.f19410g.nextInt(10)));
        if (!file.exists()) {
            m25761a(file);
        }
        return SimpleCacheSpan.m25732a(file, c.f19366a, j, System.currentTimeMillis());
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: b */
    public synchronized void mo25748b(String str) {
        Assertions.m25710b(!this.f19414k);
        for (CacheSpan cacheSpan : mo25743c(str)) {
            m25740d(cacheSpan);
        }
    }

    /* renamed from: d */
    public final void m25741d() {
        if (!this.f19405b.exists()) {
            try {
                m25761a(this.f19405b);
            } catch (Cache.CacheException e) {
                this.f19415l = e;
                return;
            }
        }
        File[] listFiles = this.f19405b.listFiles();
        if (listFiles == null) {
            String valueOf = String.valueOf(this.f19405b);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 38);
            sb.append("Failed to list cache directory files: ");
            sb.append(valueOf);
            String sb2 = sb.toString();
            Log.m25596b("SimpleCache", sb2);
            this.f19415l = new Cache.CacheException(sb2);
            return;
        }
        this.f19412i = m25754a(listFiles);
        if (this.f19412i == -1) {
            try {
                this.f19412i = m25749b(this.f19405b);
            } catch (IOException e2) {
                String valueOf2 = String.valueOf(this.f19405b);
                StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf2).length() + 28);
                sb3.append("Failed to create cache UID: ");
                sb3.append(valueOf2);
                String sb4 = sb3.toString();
                Log.m25599a("SimpleCache", sb4, e2);
                this.f19415l = new Cache.CacheException(sb4, e2);
                return;
            }
        }
        try {
            this.f19407d.m25833a(this.f19412i);
            if (this.f19408e != null) {
                this.f19408e.m25869a(this.f19412i);
                Map<String, CacheFileMetadata> a = this.f19408e.m25870a();
                m25759a(this.f19405b, true, listFiles, a);
                this.f19408e.m25865a(a.keySet());
            } else {
                m25759a(this.f19405b, true, listFiles, null);
            }
            this.f19407d.m25819e();
            try {
                this.f19407d.m25817f();
            } catch (IOException e3) {
                Log.m25599a("SimpleCache", "Storing index file failed", e3);
            }
        } catch (IOException e4) {
            String valueOf3 = String.valueOf(this.f19405b);
            StringBuilder sb5 = new StringBuilder(String.valueOf(valueOf3).length() + 36);
            sb5.append("Failed to initialize cache indices: ");
            sb5.append(valueOf3);
            String sb6 = sb5.toString();
            Log.m25599a("SimpleCache", sb6, e4);
            this.f19415l = new Cache.CacheException(sb6, e4);
        }
    }

    public SimpleCache(File file, CacheEvictor cacheEvictor, CachedContentIndex cachedContentIndex, @Nullable CacheFileMetadataIndex cacheFileMetadataIndex) {
        if (m25739d(file)) {
            this.f19405b = file;
            this.f19406c = cacheEvictor;
            this.f19407d = cachedContentIndex;
            this.f19408e = cacheFileMetadataIndex;
            this.f19409f = new HashMap<>();
            this.f19410g = new Random();
            this.f19411h = cacheEvictor.mo25772a();
            this.f19412i = -1L;
            final ConditionVariable conditionVariable = new ConditionVariable();
            new Thread("ExoPlayer:SimpleCacheInit") { // from class: com.google.android.exoplayer2.upstream.cache.SimpleCache.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    synchronized (SimpleCache.this) {
                        conditionVariable.open();
                        SimpleCache.this.m25741d();
                        SimpleCache.this.f19406c.mo25768b();
                    }
                }
            }.start();
            conditionVariable.block();
            return;
        }
        String valueOf = String.valueOf(file);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 46);
        sb.append("Another SimpleCache instance uses the folder: ");
        sb.append(valueOf);
        throw new IllegalStateException(sb.toString());
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: c */
    public synchronized NavigableSet<CacheSpan> mo25743c(String str) {
        TreeSet treeSet;
        Assertions.m25710b(!this.f19414k);
        CachedContent c = this.f19407d.m25822c(str);
        if (c != null && !c.m25841c()) {
            treeSet = new TreeSet((Collection) c.m25843b());
        }
        treeSet = new TreeSet();
        return treeSet;
    }

    /* renamed from: e */
    public final void m25736e() {
        ArrayList arrayList = new ArrayList();
        for (CachedContent cachedContent : this.f19407d.m25827b()) {
            Iterator<SimpleCacheSpan> it = cachedContent.m25843b().iterator();
            while (it.hasNext()) {
                SimpleCacheSpan next = it.next();
                if (next.f19354e.length() != next.f19352c) {
                    arrayList.add(next);
                }
            }
        }
        for (int i = 0; i < arrayList.size(); i++) {
            m25740d((CacheSpan) arrayList.get(i));
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: b */
    public synchronized void mo25752b(CacheSpan cacheSpan) {
        Assertions.m25710b(!this.f19414k);
        m25740d(cacheSpan);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: b */
    public synchronized long mo25747b(String str, long j, long j2) {
        long j3;
        long j4 = j2 == -1 ? Long.MAX_VALUE : j2 + j;
        if (j4 < 0) {
            j4 = Long.MAX_VALUE;
        }
        j3 = 0;
        while (j < j4) {
            long d = mo25737d(str, j, j4 - j);
            if (d > 0) {
                j3 += d;
            } else {
                d = -d;
            }
            j += d;
        }
        return j3;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    @Nullable
    /* renamed from: c */
    public synchronized CacheSpan mo25742c(String str, long j, long j2) throws Cache.CacheException {
        Assertions.m25710b(!this.f19414k);
        m25746c();
        SimpleCacheSpan f = m25733f(str, j, j2);
        if (f.f19353d) {
            return m25755a(str, f);
        } else if (this.f19407d.m25818e(str).m25838d(j, f.f19352c)) {
            return f;
        } else {
            return null;
        }
    }

    /* renamed from: e */
    public static synchronized void m25735e(File file) {
        synchronized (SimpleCache.class) {
            f19404a.remove(file.getAbsoluteFile());
        }
    }

    /* renamed from: b */
    public final void m25750b(SimpleCacheSpan simpleCacheSpan) {
        ArrayList<Cache.Listener> arrayList = this.f19409f.get(simpleCacheSpan.f19350a);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).mo25771a(this, simpleCacheSpan);
            }
        }
        this.f19406c.mo25771a(this, simpleCacheSpan);
    }

    /* renamed from: b */
    public static long m25749b(File file) throws IOException {
        long nextLong = new SecureRandom().nextLong();
        long abs = nextLong == Long.MIN_VALUE ? 0L : Math.abs(nextLong);
        String valueOf = String.valueOf(Long.toString(abs, 16));
        File file2 = new File(file, ".uid".length() != 0 ? valueOf.concat(".uid") : new String(valueOf));
        if (file2.createNewFile()) {
            return abs;
        }
        String valueOf2 = String.valueOf(file2);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf2).length() + 27);
        sb.append("Failed to create UID file: ");
        sb.append(valueOf2);
        throw new IOException(sb.toString());
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: a */
    public synchronized void mo25760a(File file, long j) throws Cache.CacheException {
        boolean z = true;
        Assertions.m25710b(!this.f19414k);
        if (file.exists()) {
            if (j == 0) {
                file.delete();
                return;
            }
            SimpleCacheSpan a = SimpleCacheSpan.m25729a(file, j, this.f19407d);
            Assertions.m25717a(a);
            SimpleCacheSpan simpleCacheSpan = a;
            CachedContent c = this.f19407d.m25822c(simpleCacheSpan.f19350a);
            Assertions.m25717a(c);
            CachedContent cachedContent = c;
            Assertions.m25710b(cachedContent.m25840c(simpleCacheSpan.f19351b, simpleCacheSpan.f19352c));
            long a2 = ContentMetadata.m35932a(cachedContent.m25850a());
            if (a2 != -1) {
                if (simpleCacheSpan.f19351b + simpleCacheSpan.f19352c > a2) {
                    z = false;
                }
                Assertions.m25710b(z);
            }
            if (this.f19408e != null) {
                try {
                    this.f19408e.m25866a(file.getName(), simpleCacheSpan.f19352c, simpleCacheSpan.f19355f);
                } catch (IOException e) {
                    throw new Cache.CacheException(e);
                }
            }
            m25763a(simpleCacheSpan);
            try {
                this.f19407d.m25817f();
                notifyAll();
            } catch (IOException e2) {
                throw new Cache.CacheException(e2);
            }
        }
    }

    /* renamed from: c */
    public final void m25745c(CacheSpan cacheSpan) {
        ArrayList<Cache.Listener> arrayList = this.f19409f.get(cacheSpan.f19350a);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).mo25767b(this, cacheSpan);
            }
        }
        this.f19406c.mo25767b(this, cacheSpan);
    }

    /* renamed from: d */
    public final void m25740d(CacheSpan cacheSpan) {
        CachedContent c = this.f19407d.m25822c(cacheSpan.f19350a);
        if (c != null && c.m25847a(cacheSpan)) {
            this.f19413j -= cacheSpan.f19352c;
            if (this.f19408e != null) {
                String name = cacheSpan.f19354e.getName();
                try {
                    this.f19408e.m25863b(name);
                } catch (IOException unused) {
                    String valueOf = String.valueOf(name);
                    Log.m25592d("SimpleCache", valueOf.length() != 0 ? "Failed to remove file index entry for: ".concat(valueOf) : new String("Failed to remove file index entry for: "));
                }
            }
            this.f19407d.m25815g(c.f19367b);
            m25745c(cacheSpan);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: a */
    public synchronized void mo25765a(CacheSpan cacheSpan) {
        Assertions.m25710b(!this.f19414k);
        CachedContent c = this.f19407d.m25822c(cacheSpan.f19350a);
        Assertions.m25717a(c);
        CachedContent cachedContent = c;
        cachedContent.m25849a(cacheSpan.f19351b);
        this.f19407d.m25815g(cachedContent.f19367b);
        notifyAll();
    }

    /* renamed from: d */
    public static long m25738d(String str) {
        return Long.parseLong(str.substring(0, str.indexOf(46)), 16);
    }

    /* renamed from: d */
    public static synchronized boolean m25739d(File file) {
        boolean add;
        synchronized (SimpleCache.class) {
            add = f19404a.add(file.getAbsoluteFile());
        }
        return add;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: a */
    public synchronized void mo25756a(String str, ContentMetadataMutations contentMetadataMutations) throws Cache.CacheException {
        Assertions.m25710b(!this.f19414k);
        m25746c();
        this.f19407d.m25828a(str, contentMetadataMutations);
        try {
            this.f19407d.m25817f();
        } catch (IOException e) {
            throw new Cache.CacheException(e);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: a */
    public synchronized ContentMetadata mo25758a(String str) {
        Assertions.m25710b(!this.f19414k);
        return this.f19407d.m25820d(str);
    }

    /* renamed from: a */
    public final void m25759a(File file, boolean z, @Nullable File[] fileArr, @Nullable Map<String, CacheFileMetadata> map) {
        if (fileArr != null && fileArr.length != 0) {
            for (File file2 : fileArr) {
                String name = file2.getName();
                if (z && name.indexOf(46) == -1) {
                    m25759a(file2, false, file2.listFiles(), map);
                } else if (!z || (!CachedContentIndex.m25816f(name) && !name.endsWith(".uid"))) {
                    long j = -1;
                    long j2 = -9223372036854775807L;
                    CacheFileMetadata remove = map != null ? map.remove(name) : null;
                    if (remove != null) {
                        j = remove.f19344a;
                        j2 = remove.f19345b;
                    }
                    SimpleCacheSpan a = SimpleCacheSpan.m25730a(file2, j, j2, this.f19407d);
                    if (a != null) {
                        m25763a(a);
                    } else {
                        file2.delete();
                    }
                }
            }
        } else if (!z) {
            file.delete();
        }
    }

    /* renamed from: a */
    public final SimpleCacheSpan m25755a(String str, SimpleCacheSpan simpleCacheSpan) {
        if (!this.f19411h) {
            return simpleCacheSpan;
        }
        File file = simpleCacheSpan.f19354e;
        Assertions.m25717a(file);
        String name = file.getName();
        long j = simpleCacheSpan.f19352c;
        long currentTimeMillis = System.currentTimeMillis();
        boolean z = false;
        CacheFileMetadataIndex cacheFileMetadataIndex = this.f19408e;
        if (cacheFileMetadataIndex != null) {
            try {
                cacheFileMetadataIndex.m25866a(name, j, currentTimeMillis);
            } catch (IOException unused) {
                Log.m25592d("SimpleCache", "Failed to update index with new touch timestamp.");
            }
        } else {
            z = true;
        }
        SimpleCacheSpan a = this.f19407d.m25822c(str).m25844a(simpleCacheSpan, currentTimeMillis, z);
        m25762a(simpleCacheSpan, a);
        return a;
    }

    /* renamed from: a */
    public final void m25763a(SimpleCacheSpan simpleCacheSpan) {
        this.f19407d.m25818e(simpleCacheSpan.f19350a).m25845a(simpleCacheSpan);
        this.f19413j += simpleCacheSpan.f19352c;
        m25750b(simpleCacheSpan);
    }

    /* renamed from: a */
    public final void m25762a(SimpleCacheSpan simpleCacheSpan, CacheSpan cacheSpan) {
        ArrayList<Cache.Listener> arrayList = this.f19409f.get(simpleCacheSpan.f19350a);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).mo25770a(this, simpleCacheSpan, cacheSpan);
            }
        }
        this.f19406c.mo25770a(this, simpleCacheSpan, cacheSpan);
    }

    /* renamed from: a */
    public static long m25754a(File[] fileArr) {
        int length = fileArr.length;
        for (int i = 0; i < length; i++) {
            File file = fileArr[i];
            String name = file.getName();
            if (name.endsWith(".uid")) {
                try {
                    return m25738d(name);
                } catch (NumberFormatException unused) {
                    String valueOf = String.valueOf(file);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 20);
                    sb.append("Malformed UID file: ");
                    sb.append(valueOf);
                    Log.m25596b("SimpleCache", sb.toString());
                    file.delete();
                }
            }
        }
        return -1L;
    }

    /* renamed from: a */
    public static void m25761a(File file) throws Cache.CacheException {
        if (!file.mkdirs() && !file.isDirectory()) {
            String valueOf = String.valueOf(file);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 34);
            sb.append("Failed to create cache directory: ");
            sb.append(valueOf);
            String sb2 = sb.toString();
            Log.m25596b("SimpleCache", sb2);
            throw new Cache.CacheException(sb2);
        }
    }
}
