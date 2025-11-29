package tencent.p643u;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Objects;

/* compiled from: LruCache.java */
/* renamed from: tencent.u.f */
/* loaded from: classes.dex */
public class C5538f<K, V> {

    /* renamed from: a */
    public final LinkedHashMap<K, V> f20909a;

    /* renamed from: b */
    public int f20910b;

    /* renamed from: c */
    public int f20911c;

    /* renamed from: d */
    public int f20912d;

    /* renamed from: e */
    public int f20913e;

    /* renamed from: f */
    public int f20914f;

    /* renamed from: g */
    public int f20915g;

    /* renamed from: h */
    public int f20916h;

    public C5538f(int i) {
        if (i > 0) {
            this.f20911c = i;
            this.f20909a = new LinkedHashMap<>(0, 0.75f, true);
            return;
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }

    /* renamed from: a */
    public V mo3254a(K k) {
        return null;
    }

    /* renamed from: b */
    public final V m3253b(K k) {
        V put;
        Objects.requireNonNull(k, "key == null");
        synchronized (this) {
            V v = this.f20909a.get(k);
            if (v != null) {
                this.f20915g++;
                return v;
            }
            this.f20916h++;
            V a = mo3254a(k);
            if (a == null) {
                return null;
            }
            synchronized (this) {
                this.f20913e++;
                put = this.f20909a.put(k, a);
                if (put != null) {
                    this.f20909a.put(k, put);
                } else {
                    this.f20910b++;
                }
            }
            if (put != null) {
                return put;
            }
            m3251d(this.f20911c);
            return a;
        }
    }

    /* renamed from: c */
    public final V m3252c(K k, V v) {
        V put;
        if (k == null || v == null) {
            throw new NullPointerException("key == null || value == null");
        }
        synchronized (this) {
            this.f20912d++;
            this.f20910b++;
            put = this.f20909a.put(k, v);
            if (put != null) {
                this.f20910b--;
            }
        }
        m3251d(this.f20911c);
        return put;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0068, code lost:
        throw new java.lang.IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m3251d(int r3) {
        /*
            r2 = this;
        L0:
            monitor-enter(r2)
            int r0 = r2.f20910b     // Catch: java.lang.Throwable -> L69
            if (r0 < 0) goto L4a
            java.util.LinkedHashMap<K, V> r0 = r2.f20909a     // Catch: java.lang.Throwable -> L69
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L69
            if (r0 == 0) goto L11
            int r0 = r2.f20910b     // Catch: java.lang.Throwable -> L69
            if (r0 != 0) goto L4a
        L11:
            int r0 = r2.f20910b     // Catch: java.lang.Throwable -> L69
            if (r0 <= r3) goto L48
            java.util.LinkedHashMap<K, V> r0 = r2.f20909a     // Catch: java.lang.Throwable -> L69
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L69
            if (r0 == 0) goto L1e
            goto L48
        L1e:
            java.util.LinkedHashMap<K, V> r0 = r2.f20909a     // Catch: java.lang.Throwable -> L69
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> L69
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L69
            java.lang.Object r0 = r0.next()     // Catch: java.lang.Throwable -> L69
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Throwable -> L69
            java.lang.Object r1 = r0.getKey()     // Catch: java.lang.Throwable -> L69
            r0.getValue()     // Catch: java.lang.Throwable -> L69
            java.util.LinkedHashMap<K, V> r0 = r2.f20909a     // Catch: java.lang.Throwable -> L69
            r0.remove(r1)     // Catch: java.lang.Throwable -> L69
            int r0 = r2.f20910b     // Catch: java.lang.Throwable -> L69
            int r0 = r0 + (-1)
            r2.f20910b = r0     // Catch: java.lang.Throwable -> L69
            int r0 = r2.f20914f     // Catch: java.lang.Throwable -> L69
            int r0 = r0 + 1
            r2.f20914f = r0     // Catch: java.lang.Throwable -> L69
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L69
            goto L0
        L48:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L69
            return
        L4a:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L69
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L69
            r0.<init>()     // Catch: java.lang.Throwable -> L69
            java.lang.Class r1 = r2.getClass()     // Catch: java.lang.Throwable -> L69
            java.lang.String r1 = r1.getName()     // Catch: java.lang.Throwable -> L69
            r0.append(r1)     // Catch: java.lang.Throwable -> L69
            java.lang.String r1 = ".sizeOf() is reporting inconsistent results!"
            r0.append(r1)     // Catch: java.lang.Throwable -> L69
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L69
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L69
            throw r3     // Catch: java.lang.Throwable -> L69
        L69:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L69
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p643u.C5538f.m3251d(int):void");
    }

    public final synchronized String toString() {
        int i;
        int i2;
        i = this.f20915g;
        i2 = this.f20916h + i;
        return String.format(Locale.US, "LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.f20911c), Integer.valueOf(this.f20915g), Integer.valueOf(this.f20916h), Integer.valueOf(i2 != 0 ? (i * 100) / i2 : 0));
    }
}
