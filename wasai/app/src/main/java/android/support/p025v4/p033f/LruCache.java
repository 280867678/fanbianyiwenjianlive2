package android.support.p025v4.p033f;

import com.huawei.hms.framework.common.ContainerUtils;
import java.util.LinkedHashMap;
import java.util.Locale;

/* renamed from: android.support.v4.f.g */
/* loaded from: classes.dex */
public class LruCache<K, V> {

    /* renamed from: a */
    private final LinkedHashMap<K, V> f2055a;

    /* renamed from: b */
    private int f2056b;

    /* renamed from: c */
    private int f2057c;

    /* renamed from: d */
    private int f2058d;

    /* renamed from: e */
    private int f2059e;

    /* renamed from: f */
    private int f2060f;

    /* renamed from: g */
    private int f2061g;

    /* renamed from: h */
    private int f2062h;

    /* renamed from: a */
    protected void m24293a(boolean z, K k, V v, V v2) {
    }

    /* renamed from: b */
    protected int m24291b(K k, V v) {
        return 1;
    }

    /* renamed from: b */
    protected V m24292b(K k) {
        return null;
    }

    public LruCache(int i) {
        if (i > 0) {
            this.f2057c = i;
            this.f2055a = new LinkedHashMap<>(0, 0.75f, true);
            return;
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }

    /* renamed from: a */
    public final V m24295a(K k) {
        V put;
        if (k != null) {
            synchronized (this) {
                V v = this.f2055a.get(k);
                if (v != null) {
                    this.f2061g++;
                    return v;
                }
                this.f2062h++;
                V b = m24292b(k);
                if (b == null) {
                    return null;
                }
                synchronized (this) {
                    this.f2059e++;
                    put = this.f2055a.put(k, b);
                    if (put != null) {
                        this.f2055a.put(k, put);
                    } else {
                        this.f2056b += m24290c(k, b);
                    }
                }
                if (put != null) {
                    m24293a(false, k, b, put);
                    return put;
                }
                m24296a(this.f2057c);
                return b;
            }
        }
        throw new NullPointerException("key == null");
    }

    /* renamed from: a */
    public final V m24294a(K k, V v) {
        V put;
        if (k == null || v == null) {
            throw new NullPointerException("key == null || value == null");
        }
        synchronized (this) {
            this.f2058d++;
            this.f2056b += m24290c(k, v);
            put = this.f2055a.put(k, v);
            if (put != null) {
                this.f2056b -= m24290c(k, put);
            }
        }
        if (put != null) {
            m24293a(false, k, put, v);
        }
        m24296a(this.f2057c);
        return put;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0070, code lost:
        throw new java.lang.IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m24296a(int r5) {
        /*
            r4 = this;
        L_0x0000:
            monitor-enter(r4)
            int r0 = r4.f2056b     // Catch: all -> 0x0071
            if (r0 < 0) goto L_0x0052
            java.util.LinkedHashMap<K, V> r0 = r4.f2055a     // Catch: all -> 0x0071
            boolean r0 = r0.isEmpty()     // Catch: all -> 0x0071
            if (r0 == 0) goto L_0x0011
            int r0 = r4.f2056b     // Catch: all -> 0x0071
            if (r0 != 0) goto L_0x0052
        L_0x0011:
            int r0 = r4.f2056b     // Catch: all -> 0x0071
            if (r0 <= r5) goto L_0x0050
            java.util.LinkedHashMap<K, V> r0 = r4.f2055a     // Catch: all -> 0x0071
            boolean r0 = r0.isEmpty()     // Catch: all -> 0x0071
            if (r0 == 0) goto L_0x001e
            goto L_0x0050
        L_0x001e:
            java.util.LinkedHashMap<K, V> r0 = r4.f2055a     // Catch: all -> 0x0071
            java.util.Set r0 = r0.entrySet()     // Catch: all -> 0x0071
            java.util.Iterator r0 = r0.iterator()     // Catch: all -> 0x0071
            java.lang.Object r0 = r0.next()     // Catch: all -> 0x0071
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: all -> 0x0071
            java.lang.Object r1 = r0.getKey()     // Catch: all -> 0x0071
            java.lang.Object r0 = r0.getValue()     // Catch: all -> 0x0071
            java.util.LinkedHashMap<K, V> r2 = r4.f2055a     // Catch: all -> 0x0071
            r2.remove(r1)     // Catch: all -> 0x0071
            int r2 = r4.f2056b     // Catch: all -> 0x0071
            int r3 = r4.m24290c(r1, r0)     // Catch: all -> 0x0071
            int r2 = r2 - r3
            r4.f2056b = r2     // Catch: all -> 0x0071
            int r2 = r4.f2060f     // Catch: all -> 0x0071
            r3 = 1
            int r2 = r2 + r3
            r4.f2060f = r2     // Catch: all -> 0x0071
            monitor-exit(r4)     // Catch: all -> 0x0071
            r2 = 0
            r4.m24293a(r3, r1, r0, r2)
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
        throw new UnsupportedOperationException("Method not decompiled: android.support.p025v4.p033f.LruCache.m24296a(int):void");
    }

    /* renamed from: c */
    private int m24290c(K k, V v) {
        int b = m24291b(k, v);
        if (b >= 0) {
            return b;
        }
        throw new IllegalStateException("Negative size: " + k + ContainerUtils.KEY_VALUE_DELIMITER + v);
    }

    public final synchronized String toString() {
        int i;
        i = this.f2061g + this.f2062h;
        return String.format(Locale.US, "LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.f2057c), Integer.valueOf(this.f2061g), Integer.valueOf(this.f2062h), Integer.valueOf(i != 0 ? (this.f2061g * 100) / i : 0));
    }
}
