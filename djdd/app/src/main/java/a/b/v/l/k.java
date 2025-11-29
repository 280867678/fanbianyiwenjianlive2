package a.b.v.l;

import a.b.a.g0;
import a.b.a.h0;
import com.ali.auth.third.login.LoginConstants;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* compiled from: LruCache.java */
/* loaded from: classes.dex */
public class k<K, V> {

    /* renamed from: a  reason: collision with root package name */
    private final LinkedHashMap<K, V> f611a;

    /* renamed from: b  reason: collision with root package name */
    private int f612b;

    /* renamed from: c  reason: collision with root package name */
    private int f613c;

    /* renamed from: d  reason: collision with root package name */
    private int f614d;

    /* renamed from: e  reason: collision with root package name */
    private int f615e;

    /* renamed from: f  reason: collision with root package name */
    private int f616f;

    /* renamed from: g  reason: collision with root package name */
    private int f617g;

    /* renamed from: h  reason: collision with root package name */
    private int f618h;

    public k(int i2) {
        if (i2 > 0) {
            this.f613c = i2;
            this.f611a = new LinkedHashMap<>(0, 0.75f, true);
            return;
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }

    @h0
    protected V a(@g0 K k2) {
        return null;
    }

    public void a(int i2) {
        if (i2 > 0) {
            synchronized (this) {
                this.f613c = i2;
            }
            b(i2);
            return;
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }

    protected void a(boolean z, @g0 K k2, @g0 V v, @h0 V v2) {
    }

    protected int b(@g0 K k2, @g0 V v) {
        return 1;
    }

    @h0
    public final V b(@g0 K k2) {
        V put;
        if (k2 != null) {
            synchronized (this) {
                V v = this.f611a.get(k2);
                if (v != null) {
                    this.f617g++;
                    return v;
                }
                this.f618h++;
                V a2 = a((k<K, V>) k2);
                if (a2 == null) {
                    return null;
                }
                synchronized (this) {
                    this.f615e++;
                    put = this.f611a.put(k2, a2);
                    if (put != null) {
                        this.f611a.put(k2, put);
                    } else {
                        this.f612b += c(k2, a2);
                    }
                }
                if (put != null) {
                    a(false, k2, a2, put);
                    return put;
                }
                b(this.f613c);
                return a2;
            }
        }
        throw new NullPointerException("key == null");
    }

    @h0
    public final V c(@g0 K k2) {
        V remove;
        if (k2 != null) {
            synchronized (this) {
                remove = this.f611a.remove(k2);
                if (remove != null) {
                    this.f612b -= c(k2, remove);
                }
            }
            if (remove != null) {
                a(false, k2, remove, null);
            }
            return remove;
        }
        throw new NullPointerException("key == null");
    }

    public final synchronized int d() {
        return this.f617g;
    }

    public final synchronized int e() {
        return this.f613c;
    }

    public final synchronized int f() {
        return this.f618h;
    }

    public final synchronized int g() {
        return this.f614d;
    }

    public final synchronized int h() {
        return this.f612b;
    }

    public final synchronized Map<K, V> i() {
        return new LinkedHashMap(this.f611a);
    }

    public final synchronized String toString() {
        int i2;
        i2 = this.f617g + this.f618h;
        return String.format(Locale.US, "LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.f613c), Integer.valueOf(this.f617g), Integer.valueOf(this.f618h), Integer.valueOf(i2 != 0 ? (this.f617g * 100) / i2 : 0));
    }

    @h0
    public final V a(@g0 K k2, @g0 V v) {
        V put;
        if (k2 == null || v == null) {
            throw new NullPointerException("key == null || value == null");
        }
        synchronized (this) {
            this.f614d++;
            this.f612b += c(k2, v);
            put = this.f611a.put(k2, v);
            if (put != null) {
                this.f612b -= c(k2, put);
            }
        }
        if (put != null) {
            a(false, k2, put, v);
        }
        b(this.f613c);
        return put;
    }

    private int c(K k2, V v) {
        int b2 = b(k2, v);
        if (b2 >= 0) {
            return b2;
        }
        throw new IllegalStateException("Negative size: " + k2 + LoginConstants.EQUAL + v);
    }

    public final synchronized int c() {
        return this.f616f;
    }

    public final synchronized int a() {
        return this.f615e;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0070, code lost:
        throw new java.lang.IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(int r5) {
        /*
            r4 = this;
        L_0x0000:
            monitor-enter(r4)
            int r0 = r4.f612b     // Catch: all -> 0x0071
            if (r0 < 0) goto L_0x0052
            java.util.LinkedHashMap<K, V> r0 = r4.f611a     // Catch: all -> 0x0071
            boolean r0 = r0.isEmpty()     // Catch: all -> 0x0071
            if (r0 == 0) goto L_0x0011
            int r0 = r4.f612b     // Catch: all -> 0x0071
            if (r0 != 0) goto L_0x0052
        L_0x0011:
            int r0 = r4.f612b     // Catch: all -> 0x0071
            if (r0 <= r5) goto L_0x0050
            java.util.LinkedHashMap<K, V> r0 = r4.f611a     // Catch: all -> 0x0071
            boolean r0 = r0.isEmpty()     // Catch: all -> 0x0071
            if (r0 == 0) goto L_0x001e
            goto L_0x0050
        L_0x001e:
            java.util.LinkedHashMap<K, V> r0 = r4.f611a     // Catch: all -> 0x0071
            java.util.Set r0 = r0.entrySet()     // Catch: all -> 0x0071
            java.util.Iterator r0 = r0.iterator()     // Catch: all -> 0x0071
            java.lang.Object r0 = r0.next()     // Catch: all -> 0x0071
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: all -> 0x0071
            java.lang.Object r1 = r0.getKey()     // Catch: all -> 0x0071
            java.lang.Object r0 = r0.getValue()     // Catch: all -> 0x0071
            java.util.LinkedHashMap<K, V> r2 = r4.f611a     // Catch: all -> 0x0071
            r2.remove(r1)     // Catch: all -> 0x0071
            int r2 = r4.f612b     // Catch: all -> 0x0071
            int r3 = r4.c(r1, r0)     // Catch: all -> 0x0071
            int r2 = r2 - r3
            r4.f612b = r2     // Catch: all -> 0x0071
            int r2 = r4.f616f     // Catch: all -> 0x0071
            r3 = 1
            int r2 = r2 + r3
            r4.f616f = r2     // Catch: all -> 0x0071
            monitor-exit(r4)     // Catch: all -> 0x0071
            r2 = 0
            r4.a(r3, r1, r0, r2)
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
            goto L_0x0075
        L_0x0074:
            throw r5
        L_0x0075:
            goto L_0x0074
        */
        throw new UnsupportedOperationException("Method not decompiled: a.b.v.l.k.b(int):void");
    }

    public final void b() {
        b(-1);
    }
}
