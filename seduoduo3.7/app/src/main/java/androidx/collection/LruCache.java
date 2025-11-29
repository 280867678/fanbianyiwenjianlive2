package androidx.collection;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.LinkedHashMap;
import java.util.Locale;

/* loaded from: classes.dex */
public class LruCache<K, V> {

    /* renamed from: a */
    public final LinkedHashMap<K, V> f1545a;

    /* renamed from: b */
    public int f1546b;

    /* renamed from: c */
    public int f1547c;

    /* renamed from: d */
    public int f1548d;

    /* renamed from: e */
    public int f1549e;

    /* renamed from: f */
    public int f1550f;

    /* renamed from: g */
    public int f1551g;

    /* renamed from: h */
    public int f1552h;

    public LruCache(int i) {
        if (i > 0) {
            this.f1547c = i;
            this.f1545a = new LinkedHashMap<>(0, 0.75f, true);
            return;
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }

    @Nullable
    /* renamed from: a */
    public V m41455a(@NonNull K k) {
        return null;
    }

    @Nullable
    /* renamed from: a */
    public final V m41454a(@NonNull K k, @NonNull V v) {
        V put;
        if (k == null || v == null) {
            throw new NullPointerException("key == null || value == null");
        }
        synchronized (this) {
            this.f1548d++;
            this.f1546b += m41451b(k, v);
            put = this.f1545a.put(k, v);
            if (put != null) {
                this.f1546b -= m41451b(k, put);
            }
        }
        if (put != null) {
            m41453a(false, k, put, v);
        }
        m41456a(this.f1547c);
        return put;
    }

    /* renamed from: a */
    public void m41453a(boolean z, @NonNull K k, @NonNull V v, @Nullable V v2) {
    }

    @Nullable
    /* renamed from: b */
    public final V m41452b(@NonNull K k) {
        V put;
        if (k != null) {
            synchronized (this) {
                V v = this.f1545a.get(k);
                if (v != null) {
                    this.f1551g++;
                    return v;
                }
                this.f1552h++;
                V a = m41455a((LruCache<K, V>) k);
                if (a == null) {
                    return null;
                }
                synchronized (this) {
                    this.f1549e++;
                    put = this.f1545a.put(k, a);
                    if (put != null) {
                        this.f1545a.put(k, put);
                    } else {
                        this.f1546b += m41451b(k, a);
                    }
                }
                if (put != null) {
                    m41453a(false, k, a, put);
                    return put;
                }
                m41456a(this.f1547c);
                return a;
            }
        }
        throw new NullPointerException("key == null");
    }

    /* renamed from: c */
    public int m41450c(@NonNull K k, @NonNull V v) {
        return 1;
    }

    public final synchronized String toString() {
        int i;
        i = this.f1551g + this.f1552h;
        return String.format(Locale.US, "LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.f1547c), Integer.valueOf(this.f1551g), Integer.valueOf(this.f1552h), Integer.valueOf(i != 0 ? (this.f1551g * 100) / i : 0));
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0070, code lost:
        throw new java.lang.IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m41456a(int r5) {
        /*
            r4 = this;
        L0:
            monitor-enter(r4)
            int r0 = r4.f1546b     // Catch: java.lang.Throwable -> L71
            if (r0 < 0) goto L52
            java.util.LinkedHashMap<K, V> r0 = r4.f1545a     // Catch: java.lang.Throwable -> L71
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L71
            if (r0 == 0) goto L11
            int r0 = r4.f1546b     // Catch: java.lang.Throwable -> L71
            if (r0 != 0) goto L52
        L11:
            int r0 = r4.f1546b     // Catch: java.lang.Throwable -> L71
            if (r0 <= r5) goto L50
            java.util.LinkedHashMap<K, V> r0 = r4.f1545a     // Catch: java.lang.Throwable -> L71
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L71
            if (r0 == 0) goto L1e
            goto L50
        L1e:
            java.util.LinkedHashMap<K, V> r0 = r4.f1545a     // Catch: java.lang.Throwable -> L71
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> L71
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L71
            java.lang.Object r0 = r0.next()     // Catch: java.lang.Throwable -> L71
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Throwable -> L71
            java.lang.Object r1 = r0.getKey()     // Catch: java.lang.Throwable -> L71
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L71
            java.util.LinkedHashMap<K, V> r2 = r4.f1545a     // Catch: java.lang.Throwable -> L71
            r2.remove(r1)     // Catch: java.lang.Throwable -> L71
            int r2 = r4.f1546b     // Catch: java.lang.Throwable -> L71
            int r3 = r4.m41451b(r1, r0)     // Catch: java.lang.Throwable -> L71
            int r2 = r2 - r3
            r4.f1546b = r2     // Catch: java.lang.Throwable -> L71
            int r2 = r4.f1550f     // Catch: java.lang.Throwable -> L71
            r3 = 1
            int r2 = r2 + r3
            r4.f1550f = r2     // Catch: java.lang.Throwable -> L71
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L71
            r2 = 0
            r4.m41453a(r3, r1, r0, r2)
            goto L0
        L50:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L71
            return
        L52:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L71
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L71
            r0.<init>()     // Catch: java.lang.Throwable -> L71
            java.lang.Class r1 = r4.getClass()     // Catch: java.lang.Throwable -> L71
            java.lang.String r1 = r1.getName()     // Catch: java.lang.Throwable -> L71
            r0.append(r1)     // Catch: java.lang.Throwable -> L71
            java.lang.String r1 = ".sizeOf() is reporting inconsistent results!"
            r0.append(r1)     // Catch: java.lang.Throwable -> L71
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L71
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L71
            throw r5     // Catch: java.lang.Throwable -> L71
        L71:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L71
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.LruCache.m41456a(int):void");
    }

    /* renamed from: b */
    public final int m41451b(K k, V v) {
        int c = m41450c(k, v);
        if (c >= 0) {
            return c;
        }
        throw new IllegalStateException("Negative size: " + k + "=" + v);
    }
}
