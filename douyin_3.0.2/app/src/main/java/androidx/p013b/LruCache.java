package androidx.p013b;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* renamed from: androidx.b.g */
/* loaded from: classes.dex */
public class LruCache<K, V> {

    /* renamed from: a */
    private final LinkedHashMap<K, V> f1804a;

    /* renamed from: b */
    private int f1805b;

    /* renamed from: c */
    private int f1806c;

    /* renamed from: d */
    private int f1807d;

    /* renamed from: e */
    private int f1808e;

    /* renamed from: f */
    private int f1809f;

    /* renamed from: g */
    private int f1810g;

    /* renamed from: h */
    private int f1811h;

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo19103a(boolean z, @NonNull K k, @NonNull V v, @Nullable V v2) {
    }

    /* renamed from: b */
    protected int mo19102b(@NonNull K k, @NonNull V v) {
        return 1;
    }

    @Nullable
    /* renamed from: c */
    protected V m37313c(@NonNull K k) {
        return null;
    }

    public LruCache(int i) {
        if (i > 0) {
            this.f1806c = i;
            this.f1804a = new LinkedHashMap<>(0, 0.75f, true);
            return;
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }

    /* renamed from: a */
    public void m37320a(int i) {
        if (i > 0) {
            synchronized (this) {
                this.f1806c = i;
            }
            m37316b(i);
            return;
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }

    @Nullable
    /* renamed from: a */
    public final V m37319a(@NonNull K k) {
        V put;
        if (k != null) {
            synchronized (this) {
                V v = this.f1804a.get(k);
                if (v != null) {
                    this.f1810g++;
                    return v;
                }
                this.f1811h++;
                V c = m37313c(k);
                if (c == null) {
                    return null;
                }
                synchronized (this) {
                    this.f1808e++;
                    put = this.f1804a.put(k, c);
                    if (put != null) {
                        this.f1804a.put(k, put);
                    } else {
                        this.f1805b += m37312c(k, c);
                    }
                }
                if (put != null) {
                    mo19103a(false, k, c, put);
                    return put;
                }
                m37316b(this.f1806c);
                return c;
            }
        }
        throw new NullPointerException("key == null");
    }

    @Nullable
    /* renamed from: a */
    public final V m37318a(@NonNull K k, @NonNull V v) {
        V put;
        if (k == null || v == null) {
            throw new NullPointerException("key == null || value == null");
        }
        synchronized (this) {
            this.f1807d++;
            this.f1805b += m37312c(k, v);
            put = this.f1804a.put(k, v);
            if (put != null) {
                this.f1805b -= m37312c(k, put);
            }
        }
        if (put != null) {
            mo19103a(false, k, put, v);
        }
        m37316b(this.f1806c);
        return put;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0070, code lost:
        throw new java.lang.IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m37316b(int r5) {
        /*
            r4 = this;
        L_0x0000:
            monitor-enter(r4)
            int r0 = r4.f1805b     // Catch: all -> 0x0071
            if (r0 < 0) goto L_0x0052
            java.util.LinkedHashMap<K, V> r0 = r4.f1804a     // Catch: all -> 0x0071
            boolean r0 = r0.isEmpty()     // Catch: all -> 0x0071
            if (r0 == 0) goto L_0x0011
            int r0 = r4.f1805b     // Catch: all -> 0x0071
            if (r0 != 0) goto L_0x0052
        L_0x0011:
            int r0 = r4.f1805b     // Catch: all -> 0x0071
            if (r0 <= r5) goto L_0x0050
            java.util.LinkedHashMap<K, V> r0 = r4.f1804a     // Catch: all -> 0x0071
            boolean r0 = r0.isEmpty()     // Catch: all -> 0x0071
            if (r0 == 0) goto L_0x001e
            goto L_0x0050
        L_0x001e:
            java.util.LinkedHashMap<K, V> r0 = r4.f1804a     // Catch: all -> 0x0071
            java.util.Set r0 = r0.entrySet()     // Catch: all -> 0x0071
            java.util.Iterator r0 = r0.iterator()     // Catch: all -> 0x0071
            java.lang.Object r0 = r0.next()     // Catch: all -> 0x0071
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: all -> 0x0071
            java.lang.Object r1 = r0.getKey()     // Catch: all -> 0x0071
            java.lang.Object r0 = r0.getValue()     // Catch: all -> 0x0071
            java.util.LinkedHashMap<K, V> r2 = r4.f1804a     // Catch: all -> 0x0071
            r2.remove(r1)     // Catch: all -> 0x0071
            int r2 = r4.f1805b     // Catch: all -> 0x0071
            int r3 = r4.m37312c(r1, r0)     // Catch: all -> 0x0071
            int r2 = r2 - r3
            r4.f1805b = r2     // Catch: all -> 0x0071
            int r2 = r4.f1809f     // Catch: all -> 0x0071
            r3 = 1
            int r2 = r2 + r3
            r4.f1809f = r2     // Catch: all -> 0x0071
            monitor-exit(r4)     // Catch: all -> 0x0071
            r2 = 0
            r4.mo19103a(r3, r1, r0, r2)
            goto L_0x0000
        L_0x0050:
            monitor-exit(r4)     // Catch: all -> 0x0071
            return
        L_0x0052:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException     // Catch: all -> 0x0071
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: all -> 0x0071
            r0.<init>()     // Catch: all -> 0x0071
            java.lang.Class r1 = r4.getClass()     // Catch: all -> 0x0071
            java.lang.String r1 = r1.getName()     // Catch: all -> 0x0071
            r0.append(r1)     // Catch: all -> 0x0071
            java.lang.String r1 = ".sizeOf() is reporting inconsistent results!"
            r0.append(r1)     // Catch: all -> 0x0071
            java.lang.String r0 = r0.toString()     // Catch: all -> 0x0071
            r5.<init>(r0)     // Catch: all -> 0x0071
            throw r5     // Catch: all -> 0x0071
        L_0x0071:
            r5 = move-exception
            monitor-exit(r4)     // Catch: all -> 0x0071
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.p013b.LruCache.m37316b(int):void");
    }

    @Nullable
    /* renamed from: b */
    public final V m37315b(@NonNull K k) {
        V remove;
        if (k != null) {
            synchronized (this) {
                remove = this.f1804a.remove(k);
                if (remove != null) {
                    this.f1805b -= m37312c(k, remove);
                }
            }
            if (remove != null) {
                mo19103a(false, k, remove, null);
            }
            return remove;
        }
        throw new NullPointerException("key == null");
    }

    /* renamed from: c */
    private int m37312c(K k, V v) {
        int b = mo19102b(k, v);
        if (b >= 0) {
            return b;
        }
        throw new IllegalStateException("Negative size: " + k + "=" + v);
    }

    /* renamed from: a */
    public final void m37321a() {
        m37316b(-1);
    }

    /* renamed from: b */
    public final synchronized int m37317b() {
        return this.f1805b;
    }

    /* renamed from: c */
    public final synchronized int m37314c() {
        return this.f1806c;
    }

    /* renamed from: d */
    public final synchronized int m37311d() {
        return this.f1810g;
    }

    /* renamed from: e */
    public final synchronized int m37310e() {
        return this.f1811h;
    }

    /* renamed from: f */
    public final synchronized int m37309f() {
        return this.f1808e;
    }

    /* renamed from: g */
    public final synchronized int m37308g() {
        return this.f1807d;
    }

    /* renamed from: h */
    public final synchronized int m37307h() {
        return this.f1809f;
    }

    /* renamed from: i */
    public final synchronized Map<K, V> m37306i() {
        return new LinkedHashMap(this.f1804a);
    }

    public final synchronized String toString() {
        int i;
        i = this.f1810g + this.f1811h;
        return String.format(Locale.US, "LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.f1806c), Integer.valueOf(this.f1810g), Integer.valueOf(this.f1811h), Integer.valueOf(i != 0 ? (this.f1810g * 100) / i : 0));
    }
}
