package tencent.p743x6;

import android.database.SQLException;
import android.os.ConditionVariable;
import android.util.Log;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.Random;
import java.util.Set;
import java.util.TreeSet;
import tencent.p092c9.ImmutableSet;
import tencent.p681v6.C5817h0;
import tencent.p743x6.AbstractC6734c;
import tencent.p743x6.CachedContent;
import tencent.p772y4.DatabaseIOException;
import tencent.p772y4.DatabaseProvider;

/* compiled from: SimpleCache.java */
/* renamed from: tencent.x6.r */
/* loaded from: classes.dex */
public final class C6745r implements AbstractC6734c {

    /* renamed from: l */
    public static final HashSet<File> f25305l = new HashSet<>();

    /* renamed from: a */
    public final File f25306a;

    /* renamed from: b */
    public final CacheEvictor f25307b;

    /* renamed from: c */
    public final CachedContentIndex f25308c;

    /* renamed from: d */
    public final CacheFileMetadataIndex f25309d;

    /* renamed from: e */
    public final HashMap<String, ArrayList<AbstractC6734c.AbstractC6736b>> f25310e;

    /* renamed from: f */
    public final Random f25311f;

    /* renamed from: g */
    public final boolean f25312g;

    /* renamed from: h */
    public long f25313h;

    /* renamed from: i */
    public long f25314i;

    /* renamed from: j */
    public boolean f25315j;

    /* renamed from: k */
    public AbstractC6734c.C6735a f25316k;

    public C6745r(File file, CacheEvictor fVar, DatabaseProvider bVar) {
        boolean add;
        CachedContentIndex lVar = new CachedContentIndex(bVar, file, null, false, false);
        CacheFileMetadataIndex hVar = bVar != null ? new CacheFileMetadataIndex(bVar) : null;
        synchronized (C6745r.class) {
            add = f25305l.add(file.getAbsoluteFile());
        }
        if (add) {
            this.f25306a = file;
            this.f25307b = fVar;
            this.f25308c = lVar;
            this.f25309d = hVar;
            this.f25310e = new HashMap<>();
            this.f25311f = new Random();
            this.f25312g = true;
            this.f25313h = -1L;
            ConditionVariable conditionVariable = new ConditionVariable();
            new SimpleCache(this, "ExoPlayer:SimpleCacheInit", conditionVariable).start();
            conditionVariable.block();
            return;
        }
        String valueOf = String.valueOf(file);
        StringBuilder sb = new StringBuilder(valueOf.length() + 46);
        sb.append("Another SimpleCache instance uses the folder: ");
        sb.append(valueOf);
        throw new IllegalStateException(sb.toString());
    }

    /* renamed from: m */
    public static void m1287m(C6745r rVar) {
        long j;
        if (!rVar.f25306a.exists()) {
            try {
                m1284p(rVar.f25306a);
            } catch (AbstractC6734c.C6735a e) {
                rVar.f25316k = e;
                return;
            }
        }
        File[] listFiles = rVar.f25306a.listFiles();
        if (listFiles == null) {
            String valueOf = String.valueOf(rVar.f25306a);
            StringBuilder sb = new StringBuilder(valueOf.length() + 38);
            sb.append("Failed to list cache directory files: ");
            sb.append(valueOf);
            String sb2 = sb.toString();
            Log.e("SimpleCache", sb2);
            rVar.f25316k = new AbstractC6734c.C6735a(sb2);
            return;
        }
        int length = listFiles.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                j = -1;
                break;
            }
            File file = listFiles[i];
            String name = file.getName();
            if (name.endsWith(".uid")) {
                try {
                    j = Long.parseLong(name.substring(0, name.indexOf(46)), 16);
                    break;
                } catch (NumberFormatException unused) {
                    String valueOf2 = String.valueOf(file);
                    StringBuilder sb3 = new StringBuilder(valueOf2.length() + 20);
                    sb3.append("Malformed UID file: ");
                    sb3.append(valueOf2);
                    Log.e("SimpleCache", sb3.toString());
                    file.delete();
                }
            }
            i++;
        }
        rVar.f25313h = j;
        if (j == -1) {
            try {
                rVar.f25313h = m1283q(rVar.f25306a);
            } catch (IOException e2) {
                String valueOf3 = String.valueOf(rVar.f25306a);
                StringBuilder sb4 = new StringBuilder(valueOf3.length() + 28);
                sb4.append("Failed to create cache UID: ");
                sb4.append(valueOf3);
                String sb5 = sb4.toString();
                tencent.p774y6.Log.m585b("SimpleCache", sb5, e2);
                rVar.f25316k = new AbstractC6734c.C6735a(sb5, e2);
                return;
            }
        }
        try {
            rVar.f25308c.m1325e(rVar.f25313h);
            CacheFileMetadataIndex hVar = rVar.f25309d;
            if (hVar != null) {
                hVar.m1336b(rVar.f25313h);
                Map<String, CacheFileMetadata> a = rVar.f25309d.m1337a();
                rVar.m1282r(rVar.f25306a, true, listFiles, a);
                rVar.f25309d.m1335c(((HashMap) a).keySet());
            } else {
                rVar.m1282r(rVar.f25306a, true, listFiles, null);
            }
            CachedContentIndex lVar = rVar.f25308c;
            Iterator m = ImmutableSet.m9393q(lVar.f25279a.keySet()).iterator();
            while (m.hasNext()) {
                lVar.m1324f((String) m.next());
            }
            try {
                rVar.f25308c.m1323g();
            } catch (IOException e3) {
                tencent.p774y6.Log.m585b("SimpleCache", "Storing index file failed", e3);
            }
        } catch (IOException e4) {
            String valueOf4 = String.valueOf(rVar.f25306a);
            StringBuilder sb6 = new StringBuilder(valueOf4.length() + 36);
            sb6.append("Failed to initialize cache indices: ");
            sb6.append(valueOf4);
            String sb7 = sb6.toString();
            tencent.p774y6.Log.m585b("SimpleCache", sb7, e4);
            rVar.f25316k = new AbstractC6734c.C6735a(sb7, e4);
        }
    }

    /* renamed from: p */
    public static void m1284p(File file) {
        if (!file.mkdirs() && !file.isDirectory()) {
            String valueOf = String.valueOf(file);
            StringBuilder sb = new StringBuilder(valueOf.length() + 34);
            sb.append("Failed to create cache directory: ");
            sb.append(valueOf);
            String sb2 = sb.toString();
            Log.e("SimpleCache", sb2);
            throw new AbstractC6734c.C6735a(sb2);
        }
    }

    /* renamed from: q */
    public static long m1283q(File file) {
        long nextLong = new SecureRandom().nextLong();
        long abs = nextLong == Long.MIN_VALUE ? 0L : Math.abs(nextLong);
        String valueOf = String.valueOf(Long.toString(abs, 16));
        File file2 = new File(file, ".uid".length() != 0 ? valueOf.concat(".uid") : new String(valueOf));
        if (file2.createNewFile()) {
            return abs;
        }
        String valueOf2 = String.valueOf(file2);
        StringBuilder sb = new StringBuilder(valueOf2.length() + 27);
        sb.append("Failed to create UID file: ");
        sb.append(valueOf2);
        throw new IOException(sb.toString());
    }

    /* renamed from: v */
    public static synchronized void m1278v(File file) {
        synchronized (C6745r.class) {
            f25305l.remove(file.getAbsoluteFile());
        }
    }

    @Override // tencent.p743x6.AbstractC6734c
    /* renamed from: a */
    public synchronized File mo1299a(String str, long j, long j2) {
        CachedContent kVar;
        File file;
        C5817h0.m2426r(!this.f25315j);
        m1285o();
        kVar = this.f25308c.f25279a.get(str);
        Objects.requireNonNull(kVar);
        C5817h0.m2426r(kVar.m1330c(j, j2));
        if (!this.f25306a.exists()) {
            m1284p(this.f25306a);
            m1280t();
        }
        LeastRecentlyUsedCacheEvictor pVar = (LeastRecentlyUsedCacheEvictor) this.f25307b;
        Objects.requireNonNull(pVar);
        if (j2 != -1) {
            pVar.m1300d(this, j2);
        }
        file = new File(this.f25306a, Integer.toString(this.f25311f.nextInt(10)));
        if (!file.exists()) {
            m1284p(file);
        }
        return SimpleCacheSpan.m1276f(file, kVar.f25272a, j, System.currentTimeMillis());
    }

    @Override // tencent.p743x6.AbstractC6734c
    /* renamed from: b */
    public synchronized void mo1298b(File file, long j) {
        boolean z = true;
        C5817h0.m2426r(!this.f25315j);
        if (file.exists()) {
            if (j == 0) {
                file.delete();
                return;
            }
            SimpleCacheSpan b = SimpleCacheSpan.m1277b(file, j, -9223372036854775807L, this.f25308c);
            Objects.requireNonNull(b);
            CachedContent c = this.f25308c.m1327c(b.f25266a);
            Objects.requireNonNull(c);
            C5817h0.m2426r(c.m1330c(b.f25267b, b.f25268c));
            long a = ContentMetadata.m1308a(c.f25276e);
            if (a != -1) {
                if (b.f25267b + b.f25268c > a) {
                    z = false;
                }
                C5817h0.m2426r(z);
            }
            if (this.f25309d != null) {
                try {
                    this.f25309d.m1334d(file.getName(), b.f25268c, b.f25271f);
                } catch (IOException e) {
                    throw new AbstractC6734c.C6735a(e);
                }
            }
            m1286n(b);
            try {
                this.f25308c.m1323g();
                notifyAll();
            } catch (IOException e2) {
                throw new AbstractC6734c.C6735a(e2);
            }
        }
    }

    @Override // tencent.p743x6.AbstractC6734c
    /* renamed from: c */
    public synchronized ContentMetadata mo1297c(String str) {
        DefaultContentMetadata oVar;
        C5817h0.m2426r(!this.f25315j);
        CachedContent kVar = this.f25308c.f25279a.get(str);
        if (kVar != null) {
            oVar = kVar.f25276e;
        } else {
            oVar = DefaultContentMetadata.f25299c;
        }
        return oVar;
    }

    @Override // tencent.p743x6.AbstractC6734c
    /* renamed from: d */
    public synchronized void mo1296d(String str, ContentMetadataMutations nVar) {
        C5817h0.m2426r(!this.f25315j);
        m1285o();
        CachedContentIndex lVar = this.f25308c;
        CachedContent d = lVar.m1326d(str);
        DefaultContentMetadata oVar = d.f25276e;
        DefaultContentMetadata b = oVar.m1306b(nVar);
        d.f25276e = b;
        if (!b.equals(oVar)) {
            lVar.f25283e.mo1311f(d);
        }
        try {
            this.f25308c.m1323g();
        } catch (IOException e) {
            throw new AbstractC6734c.C6735a(e);
        }
    }

    @Override // tencent.p743x6.AbstractC6734c
    /* renamed from: e */
    public synchronized void mo1295e(CacheSpan jVar) {
        C5817h0.m2426r(!this.f25315j);
        m1281s(jVar);
    }

    @Override // tencent.p743x6.AbstractC6734c
    /* renamed from: f */
    public synchronized long mo1294f() {
        C5817h0.m2426r(!this.f25315j);
        return this.f25314i;
    }

    @Override // tencent.p743x6.AbstractC6734c
    /* renamed from: g */
    public synchronized CacheSpan mo1293g(String str, long j, long j2) {
        SimpleCacheSpan sVar;
        boolean z;
        boolean z2;
        C5817h0.m2426r(!this.f25315j);
        m1285o();
        CachedContent kVar = this.f25308c.f25279a.get(str);
        if (kVar != null) {
            while (true) {
                sVar = kVar.m1331b(j, j2);
                if (!sVar.f25269d || sVar.f25270e.length() == sVar.f25268c) {
                    break;
                }
                m1280t();
            }
        } else {
            sVar = new SimpleCacheSpan(str, j, j2, -9223372036854775807L, null);
        }
        if (sVar.f25269d) {
            return m1279u(str, sVar);
        }
        CachedContent d = this.f25308c.m1326d(str);
        long j3 = sVar.f25268c;
        int i = 0;
        while (true) {
            if (i >= d.f25275d.size()) {
                d.f25275d.add(new CachedContent.C6741a(j, j3));
                z = true;
                break;
            }
            CachedContent.C6741a aVar = d.f25275d.get(i);
            long j4 = aVar.f25277a;
            if (j4 <= j) {
                long j5 = aVar.f25278b;
                if (j5 != -1) {
                    if (j4 + j5 > j) {
                    }
                    z2 = false;
                }
                z2 = true;
            } else {
                if (j3 != -1) {
                    if (j + j3 > j4) {
                    }
                    z2 = false;
                }
                z2 = true;
            }
            if (z2) {
                z = false;
                break;
            }
            i++;
        }
        if (z) {
            return sVar;
        }
        return null;
    }

    @Override // tencent.p743x6.AbstractC6734c
    /* renamed from: h */
    public synchronized void mo1292h(CacheSpan jVar) {
        C5817h0.m2426r(!this.f25315j);
        CachedContent c = this.f25308c.m1327c(jVar.f25266a);
        Objects.requireNonNull(c);
        long j = jVar.f25267b;
        for (int i = 0; i < c.f25275d.size(); i++) {
            if (c.f25275d.get(i).f25277a == j) {
                c.f25275d.remove(i);
                this.f25308c.m1324f(c.f25273b);
                notifyAll();
            }
        }
        throw new IllegalStateException();
    }

    @Override // tencent.p743x6.AbstractC6734c
    /* renamed from: i */
    public synchronized NavigableSet<CacheSpan> mo1291i(String str) {
        TreeSet treeSet;
        C5817h0.m2426r(!this.f25315j);
        CachedContent kVar = this.f25308c.f25279a.get(str);
        if (kVar != null && !kVar.f25274c.isEmpty()) {
            treeSet = new TreeSet((Collection) kVar.f25274c);
        }
        treeSet = new TreeSet();
        return treeSet;
    }

    @Override // tencent.p743x6.AbstractC6734c
    /* renamed from: j */
    public synchronized long mo1290j(String str, long j, long j2) {
        CachedContent kVar;
        C5817h0.m2426r(!this.f25315j);
        if (j2 == -1) {
            j2 = RecyclerView.FOREVER_NS;
        }
        kVar = this.f25308c.f25279a.get(str);
        return kVar != null ? kVar.m1332a(j, j2) : -j2;
    }

    @Override // tencent.p743x6.AbstractC6734c
    /* renamed from: k */
    public synchronized CacheSpan mo1289k(String str, long j, long j2) {
        CacheSpan g;
        C5817h0.m2426r(!this.f25315j);
        m1285o();
        while (true) {
            g = mo1293g(str, j, j2);
            if (g == null) {
                wait();
            }
        }
        return g;
    }

    @Override // tencent.p743x6.AbstractC6734c
    /* renamed from: l */
    public synchronized Set<String> mo1288l() {
        C5817h0.m2426r(!this.f25315j);
        return new HashSet(this.f25308c.f25279a.keySet());
    }

    /* renamed from: n */
    public final void m1286n(SimpleCacheSpan sVar) {
        this.f25308c.m1326d(sVar.f25266a).f25274c.add(sVar);
        this.f25314i += sVar.f25268c;
        ArrayList<AbstractC6734c.AbstractC6736b> arrayList = this.f25310e.get(sVar.f25266a);
        if (arrayList != null) {
            int size = arrayList.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                }
                arrayList.get(size).mo1301c(this, sVar);
            }
        }
        ((LeastRecentlyUsedCacheEvictor) this.f25307b).mo1301c(this, sVar);
    }

    /* renamed from: o */
    public synchronized void m1285o() {
        AbstractC6734c.C6735a aVar = this.f25316k;
        if (aVar != null) {
            throw aVar;
        }
    }

    /* renamed from: r */
    public final void m1282r(File file, boolean z, File[] fileArr, Map<String, CacheFileMetadata> map) {
        if (fileArr != null && fileArr.length != 0) {
            for (File file2 : fileArr) {
                String name = file2.getName();
                if (z && name.indexOf(46) == -1) {
                    m1282r(file2, false, file2.listFiles(), map);
                } else if (!z || (!name.startsWith("cached_content_index.exi") && !name.endsWith(".uid"))) {
                    long j = -1;
                    long j2 = -9223372036854775807L;
                    CacheFileMetadata remove = map != null ? map.remove(name) : null;
                    if (remove != null) {
                        j = remove.f25260a;
                        j2 = remove.f25261b;
                    }
                    SimpleCacheSpan b = SimpleCacheSpan.m1277b(file2, j, j2, this.f25308c);
                    if (b != null) {
                        m1286n(b);
                    } else {
                        file2.delete();
                    }
                }
            }
        } else if (!z) {
            file.delete();
        }
    }

    @Override // tencent.p743x6.AbstractC6734c
    public synchronized void release() {
        if (!this.f25315j) {
            this.f25310e.clear();
            m1280t();
            try {
                this.f25308c.m1323g();
                m1278v(this.f25306a);
            } catch (IOException e) {
                tencent.p774y6.Log.m585b("SimpleCache", "Storing index file failed", e);
                m1278v(this.f25306a);
            }
            this.f25315j = true;
        }
    }

    /* renamed from: s */
    public final void m1281s(CacheSpan jVar) {
        boolean z;
        CachedContent c = this.f25308c.m1327c(jVar.f25266a);
        if (c != null) {
            if (c.f25274c.remove(jVar)) {
                File file = jVar.f25270e;
                if (file != null) {
                    file.delete();
                }
                z = true;
            } else {
                z = false;
            }
            if (z) {
                this.f25314i -= jVar.f25268c;
                if (this.f25309d != null) {
                    String name = jVar.f25270e.getName();
                    try {
                        CacheFileMetadataIndex hVar = this.f25309d;
                        Objects.requireNonNull(hVar.f25264b);
                        try {
                            hVar.f25263a.getWritableDatabase().delete(hVar.f25264b, "name = ?", new String[]{name});
                        } catch (SQLException e) {
                            throw new DatabaseIOException(e);
                        }
                    } catch (IOException unused) {
                        String valueOf = String.valueOf(name);
                        Log.w("SimpleCache", valueOf.length() != 0 ? "Failed to remove file index entry for: ".concat(valueOf) : new String("Failed to remove file index entry for: "));
                    }
                }
                this.f25308c.m1324f(c.f25273b);
                ArrayList<AbstractC6734c.AbstractC6736b> arrayList = this.f25310e.get(jVar.f25266a);
                if (arrayList != null) {
                    int size = arrayList.size();
                    while (true) {
                        size--;
                        if (size < 0) {
                            break;
                        }
                        arrayList.get(size).mo1303a(this, jVar);
                    }
                }
                LeastRecentlyUsedCacheEvictor pVar = (LeastRecentlyUsedCacheEvictor) this.f25307b;
                pVar.f25302a.remove(jVar);
                pVar.f25303b -= jVar.f25268c;
            }
        }
    }

    /* renamed from: t */
    public final void m1280t() {
        ArrayList arrayList = new ArrayList();
        for (CachedContent kVar : Collections.unmodifiableCollection(this.f25308c.f25279a.values())) {
            Iterator<SimpleCacheSpan> it = kVar.f25274c.iterator();
            while (it.hasNext()) {
                SimpleCacheSpan next = it.next();
                if (next.f25270e.length() != next.f25268c) {
                    arrayList.add(next);
                }
            }
        }
        for (int i = 0; i < arrayList.size(); i++) {
            m1281s((CacheSpan) arrayList.get(i));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00b3  */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final tencent.p743x6.SimpleCacheSpan m1279u(java.lang.String r17, tencent.p743x6.SimpleCacheSpan r18) {
        /*
            r16 = this;
            r0 = r16
            r1 = r18
            boolean r2 = r0.f25312g
            if (r2 != 0) goto L9
            return r1
        L9:
            java.io.File r2 = r1.f25270e
            java.util.Objects.requireNonNull(r2)
            java.lang.String r4 = r2.getName()
            long r5 = r1.f25268c
            long r13 = java.lang.System.currentTimeMillis()
            r2 = 0
            tencent.x6.h r3 = r0.f25309d
            if (r3 == 0) goto L2a
            r7 = r13
            r3.m1334d(r4, r5, r7)     // Catch: java.io.IOException -> L22
            goto L2b
        L22:
            java.lang.String r3 = "SimpleCache"
            java.lang.String r4 = "Failed to update index with new touch timestamp."
            android.util.Log.w(r3, r4)
            goto L2b
        L2a:
            r2 = 1
        L2b:
            tencent.x6.l r3 = r0.f25308c
            java.util.HashMap<java.lang.String, tencent.x6.k> r3 = r3.f25279a
            r4 = r17
            java.lang.Object r3 = r3.get(r4)
            tencent.x6.k r3 = (tencent.p743x6.CachedContent) r3
            java.util.TreeSet<tencent.x6.s> r4 = r3.f25274c
            boolean r4 = r4.remove(r1)
            tencent.p681v6.C5817h0.m2426r(r4)
            java.io.File r4 = r1.f25270e
            java.util.Objects.requireNonNull(r4)
            if (r2 == 0) goto L90
            java.io.File r7 = r4.getParentFile()
            java.util.Objects.requireNonNull(r7)
            long r9 = r1.f25267b
            int r8 = r3.f25272a
            r11 = r13
            java.io.File r2 = tencent.p743x6.SimpleCacheSpan.m1276f(r7, r8, r9, r11)
            boolean r5 = r4.renameTo(r2)
            if (r5 == 0) goto L5f
            r15 = r2
            goto L91
        L5f:
            java.lang.String r5 = java.lang.String.valueOf(r4)
            java.lang.String r2 = java.lang.String.valueOf(r2)
            int r6 = r5.length()
            int r6 = r6 + 21
            int r7 = r2.length()
            int r7 = r7 + r6
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>(r7)
            java.lang.String r7 = "Failed to rename "
            r6.append(r7)
            r6.append(r5)
            java.lang.String r5 = " to "
            r6.append(r5)
            r6.append(r2)
            java.lang.String r2 = r6.toString()
            java.lang.String r5 = "CachedContent"
            android.util.Log.w(r5, r2)
        L90:
            r15 = r4
        L91:
            boolean r2 = r1.f25269d
            tencent.p681v6.C5817h0.m2426r(r2)
            tencent.x6.s r2 = new tencent.x6.s
            java.lang.String r8 = r1.f25266a
            long r9 = r1.f25267b
            long r11 = r1.f25268c
            r7 = r2
            r7.<init>(r8, r9, r11, r13, r15)
            java.util.TreeSet<tencent.x6.s> r3 = r3.f25274c
            r3.add(r2)
            java.util.HashMap<java.lang.String, java.util.ArrayList<tencent.x6.c$b>> r3 = r0.f25310e
            java.lang.String r4 = r1.f25266a
            java.lang.Object r3 = r3.get(r4)
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            if (r3 == 0) goto Lc5
            int r4 = r3.size()
        Lb7:
            int r4 = r4 + (-1)
            if (r4 < 0) goto Lc5
            java.lang.Object r5 = r3.get(r4)
            tencent.x6.c$b r5 = (tencent.p743x6.AbstractC6734c.AbstractC6736b) r5
            r5.mo1302b(r0, r1, r2)
            goto Lb7
        Lc5:
            tencent.x6.f r3 = r0.f25307b
            tencent.x6.p r3 = (tencent.p743x6.LeastRecentlyUsedCacheEvictor) r3
            java.util.TreeSet<tencent.x6.j> r4 = r3.f25302a
            r4.remove(r1)
            long r4 = r3.f25303b
            long r6 = r1.f25268c
            long r4 = r4 - r6
            r3.f25303b = r4
            r3.mo1301c(r0, r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p743x6.C6745r.m1279u(java.lang.String, tencent.x6.s):tencent.x6.s");
    }
}
