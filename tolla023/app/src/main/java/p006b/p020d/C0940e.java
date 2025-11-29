package p006b.p020d;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

/* renamed from: b.d.e */
/* loaded from: classes.dex */
public class C0940e<K, V> {

    /* renamed from: a */
    private final LinkedHashMap<K, V> f4894a;

    /* renamed from: b */
    private int f4895b;

    /* renamed from: c */
    private int f4896c;

    /* renamed from: d */
    private int f4897d;

    /* renamed from: e */
    private int f4898e;

    /* renamed from: f */
    private int f4899f;

    /* renamed from: g */
    private int f4900g;

    /* renamed from: h */
    private int f4901h;

    public C0940e(int i) {
        if (i > 0) {
            this.f4896c = i;
            this.f4894a = new LinkedHashMap<>(0, 0.75f, true);
            return;
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }

    /* renamed from: e */
    private int m23604e(K k, V v) {
        int m23603f = m23603f(k, v);
        if (m23603f >= 0) {
            return m23603f;
        }
        throw new IllegalStateException("Negative size: " + k + "=" + v);
    }

    /* renamed from: a */
    protected V m23608a(K k) {
        return null;
    }

    /* renamed from: b */
    protected void m23607b(boolean z, K k, V v, V v2) {
    }

    /* renamed from: c */
    public final V m23606c(K k) {
        V put;
        Objects.requireNonNull(k, "key == null");
        synchronized (this) {
            V v = this.f4894a.get(k);
            if (v != null) {
                this.f4900g++;
                return v;
            }
            this.f4901h++;
            V m23608a = m23608a(k);
            if (m23608a == null) {
                return null;
            }
            synchronized (this) {
                this.f4898e++;
                put = this.f4894a.put(k, m23608a);
                if (put != null) {
                    this.f4894a.put(k, put);
                } else {
                    this.f4895b += m23604e(k, m23608a);
                }
            }
            if (put != null) {
                m23607b(false, k, m23608a, put);
                return put;
            }
            m23602g(this.f4896c);
            return m23608a;
        }
    }

    /* renamed from: d */
    public final V m23605d(K k, V v) {
        V put;
        if (k == null || v == null) {
            throw new NullPointerException("key == null || value == null");
        }
        synchronized (this) {
            this.f4897d++;
            this.f4895b += m23604e(k, v);
            put = this.f4894a.put(k, v);
            if (put != null) {
                this.f4895b -= m23604e(k, put);
            }
        }
        if (put != null) {
            m23607b(false, k, put, v);
        }
        m23602g(this.f4896c);
        return put;
    }

    /* renamed from: f */
    protected int m23603f(K k, V v) {
        return 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0070, code lost:
        throw new java.lang.IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
     */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m23602g(int i) {
        K key;
        V value;
        while (true) {
            synchronized (this) {
                if (this.f4895b >= 0 && (!this.f4894a.isEmpty() || this.f4895b == 0)) {
                    if (this.f4895b <= i || this.f4894a.isEmpty()) {
                        break;
                    }
                    Map.Entry<K, V> next = this.f4894a.entrySet().iterator().next();
                    key = next.getKey();
                    value = next.getValue();
                    this.f4894a.remove(key);
                    this.f4895b -= m23604e(key, value);
                    this.f4899f++;
                } else {
                    break;
                }
            }
            m23607b(true, key, value, null);
        }
    }

    public final synchronized String toString() {
        int i;
        int i2;
        i = this.f4900g;
        i2 = this.f4901h + i;
        return String.format(Locale.US, "LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.f4896c), Integer.valueOf(this.f4900g), Integer.valueOf(this.f4901h), Integer.valueOf(i2 != 0 ? (i * 100) / i2 : 0));
    }
}
