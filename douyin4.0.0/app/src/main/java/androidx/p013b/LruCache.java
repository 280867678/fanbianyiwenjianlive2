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
    private final LinkedHashMap<K, V> f1796a;

    /* renamed from: b */
    private int f1797b;

    /* renamed from: c */
    private int f1798c;

    /* renamed from: d */
    private int f1799d;

    /* renamed from: e */
    private int f1800e;

    /* renamed from: f */
    private int f1801f;

    /* renamed from: g */
    private int f1802g;

    /* renamed from: h */
    private int f1803h;

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo21688a(boolean z, @NonNull K k, @NonNull V v, @Nullable V v2) {
    }

    /* renamed from: b */
    protected int mo21687b(@NonNull K k, @NonNull V v) {
        return 1;
    }

    @Nullable
    /* renamed from: c */
    protected V m42235c(@NonNull K k) {
        return null;
    }

    public LruCache(int i) {
        if (i > 0) {
            this.f1798c = i;
            this.f1796a = new LinkedHashMap<>(0, 0.75f, true);
            return;
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }

    /* renamed from: a */
    public void m42242a(int i) {
        if (i > 0) {
            synchronized (this) {
                this.f1798c = i;
            }
            m42238b(i);
            return;
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }

    @Nullable
    /* renamed from: a */
    public final V m42241a(@NonNull K k) {
        V put;
        if (k != null) {
            synchronized (this) {
                V v = this.f1796a.get(k);
                if (v != null) {
                    this.f1802g++;
                    return v;
                }
                this.f1803h++;
                V c = m42235c(k);
                if (c == null) {
                    return null;
                }
                synchronized (this) {
                    this.f1800e++;
                    put = this.f1796a.put(k, c);
                    if (put != null) {
                        this.f1796a.put(k, put);
                    } else {
                        this.f1797b += m42234c(k, c);
                    }
                }
                if (put != null) {
                    mo21688a(false, k, c, put);
                    return put;
                }
                m42238b(this.f1798c);
                return c;
            }
        }
        throw new NullPointerException("key == null");
    }

    @Nullable
    /* renamed from: a */
    public final V m42240a(@NonNull K k, @NonNull V v) {
        V put;
        if (k == null || v == null) {
            throw new NullPointerException("key == null || value == null");
        }
        synchronized (this) {
            this.f1799d++;
            this.f1797b += m42234c(k, v);
            put = this.f1796a.put(k, v);
            if (put != null) {
                this.f1797b -= m42234c(k, put);
            }
        }
        if (put != null) {
            mo21688a(false, k, put, v);
        }
        m42238b(this.f1798c);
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
    public void m42238b(int r5) {
        /*
            r4 = this;
        L_0x0000:
            monitor-enter(r4)
            int r0 = r4.f1797b     // Catch: all -> 0x0071
            if (r0 < 0) goto L_0x0052
            java.util.LinkedHashMap<K, V> r0 = r4.f1796a     // Catch: all -> 0x0071
            boolean r0 = r0.isEmpty()     // Catch: all -> 0x0071
            if (r0 == 0) goto L_0x0011
            int r0 = r4.f1797b     // Catch: all -> 0x0071
            if (r0 != 0) goto L_0x0052
        L_0x0011:
            int r0 = r4.f1797b     // Catch: all -> 0x0071
            if (r0 <= r5) goto L_0x0050
            java.util.LinkedHashMap<K, V> r0 = r4.f1796a     // Catch: all -> 0x0071
            boolean r0 = r0.isEmpty()     // Catch: all -> 0x0071
            if (r0 == 0) goto L_0x001e
            goto L_0x0050
        L_0x001e:
            java.util.LinkedHashMap<K, V> r0 = r4.f1796a     // Catch: all -> 0x0071
            java.util.Set r0 = r0.entrySet()     // Catch: all -> 0x0071
            java.util.Iterator r0 = r0.iterator()     // Catch: all -> 0x0071
            java.lang.Object r0 = r0.next()     // Catch: all -> 0x0071
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: all -> 0x0071
            java.lang.Object r1 = r0.getKey()     // Catch: all -> 0x0071
            java.lang.Object r0 = r0.getValue()     // Catch: all -> 0x0071
            java.util.LinkedHashMap<K, V> r2 = r4.f1796a     // Catch: all -> 0x0071
            r2.remove(r1)     // Catch: all -> 0x0071
            int r2 = r4.f1797b     // Catch: all -> 0x0071
            int r3 = r4.m42234c(r1, r0)     // Catch: all -> 0x0071
            int r2 = r2 - r3
            r4.f1797b = r2     // Catch: all -> 0x0071
            int r2 = r4.f1801f     // Catch: all -> 0x0071
            r3 = 1
            int r2 = r2 + r3
            r4.f1801f = r2     // Catch: all -> 0x0071
            monitor-exit(r4)     // Catch: all -> 0x0071
            r2 = 0
            r4.mo21688a(r3, r1, r0, r2)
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.p013b.LruCache.m42238b(int):void");
    }

    @Nullable
    /* renamed from: b */
    public final V m42237b(@NonNull K k) {
        V remove;
        if (k != null) {
            synchronized (this) {
                remove = this.f1796a.remove(k);
                if (remove != null) {
                    this.f1797b -= m42234c(k, remove);
                }
            }
            if (remove != null) {
                mo21688a(false, k, remove, null);
            }
            return remove;
        }
        throw new NullPointerException("key == null");
    }

    /* renamed from: c */
    private int m42234c(K k, V v) {
        int b = mo21687b(k, v);
        if (b >= 0) {
            return b;
        }
        throw new IllegalStateException("Negative size: " + k + "=" + v);
    }

    /* renamed from: a */
    public final void m42243a() {
        m42238b(-1);
    }

    /* renamed from: b */
    public final synchronized int m42239b() {
        return this.f1797b;
    }

    /* renamed from: c */
    public final synchronized int m42236c() {
        return this.f1798c;
    }

    /* renamed from: d */
    public final synchronized int m42233d() {
        return this.f1802g;
    }

    /* renamed from: e */
    public final synchronized int m42232e() {
        return this.f1803h;
    }

    /* renamed from: f */
    public final synchronized int m42231f() {
        return this.f1800e;
    }

    /* renamed from: g */
    public final synchronized int m42230g() {
        return this.f1799d;
    }

    /* renamed from: h */
    public final synchronized int m42229h() {
        return this.f1801f;
    }

    /* renamed from: i */
    public final synchronized Map<K, V> m42228i() {
        return new LinkedHashMap(this.f1796a);
    }

    public final synchronized String toString() {
        int i;
        i = this.f1802g + this.f1803h;
        return String.format(Locale.US, "LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.f1798c), Integer.valueOf(this.f1802g), Integer.valueOf(this.f1803h), Integer.valueOf(i != 0 ? (this.f1802g * 100) / i : 0));
    }
}
