package p006b.p020d;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

/* renamed from: b.d.e */
/* loaded from: classes.dex */
public class C0932e<K, V> {

    /* renamed from: a */
    private final LinkedHashMap<K, V> f4909a;

    /* renamed from: b */
    private int f4910b;

    /* renamed from: c */
    private int f4911c;

    /* renamed from: d */
    private int f4912d;

    /* renamed from: e */
    private int f4913e;

    /* renamed from: f */
    private int f4914f;

    /* renamed from: g */
    private int f4915g;

    /* renamed from: h */
    private int f4916h;

    public C0932e(int i) {
        if (i > 0) {
            this.f4911c = i;
            this.f4909a = new LinkedHashMap<>(0, 0.75f, true);
            return;
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }

    /* renamed from: e */
    private int m22559e(K k, V v) {
        int m22558f = m22558f(k, v);
        if (m22558f >= 0) {
            return m22558f;
        }
        throw new IllegalStateException("Negative size: " + k + "=" + v);
    }

    /* renamed from: a */
    protected V m22563a(K k) {
        return null;
    }

    /* renamed from: b */
    protected void m22562b(boolean z, K k, V v, V v2) {
    }

    /* renamed from: c */
    public final V m22561c(K k) {
        V put;
        Objects.requireNonNull(k, "key == null");
        synchronized (this) {
            V v = this.f4909a.get(k);
            if (v != null) {
                this.f4915g++;
                return v;
            }
            this.f4916h++;
            V m22563a = m22563a(k);
            if (m22563a == null) {
                return null;
            }
            synchronized (this) {
                this.f4913e++;
                put = this.f4909a.put(k, m22563a);
                if (put != null) {
                    this.f4909a.put(k, put);
                } else {
                    this.f4910b += m22559e(k, m22563a);
                }
            }
            if (put != null) {
                m22562b(false, k, m22563a, put);
                return put;
            }
            m22557g(this.f4911c);
            return m22563a;
        }
    }

    /* renamed from: d */
    public final V m22560d(K k, V v) {
        V put;
        if (k == null || v == null) {
            throw new NullPointerException("key == null || value == null");
        }
        synchronized (this) {
            this.f4912d++;
            this.f4910b += m22559e(k, v);
            put = this.f4909a.put(k, v);
            if (put != null) {
                this.f4910b -= m22559e(k, put);
            }
        }
        if (put != null) {
            m22562b(false, k, put, v);
        }
        m22557g(this.f4911c);
        return put;
    }

    /* renamed from: f */
    protected int m22558f(K k, V v) {
        return 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0070, code lost:
        throw new java.lang.IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
     */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m22557g(int i) {
        K key;
        V value;
        while (true) {
            synchronized (this) {
                if (this.f4910b >= 0 && (!this.f4909a.isEmpty() || this.f4910b == 0)) {
                    if (this.f4910b <= i || this.f4909a.isEmpty()) {
                        break;
                    }
                    Map.Entry<K, V> next = this.f4909a.entrySet().iterator().next();
                    key = next.getKey();
                    value = next.getValue();
                    this.f4909a.remove(key);
                    this.f4910b -= m22559e(key, value);
                    this.f4914f++;
                } else {
                    break;
                }
            }
            m22562b(true, key, value, null);
        }
    }

    public final synchronized String toString() {
        int i;
        int i2;
        i = this.f4915g;
        i2 = this.f4916h + i;
        return String.format(Locale.US, "LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.f4911c), Integer.valueOf(this.f4915g), Integer.valueOf(this.f4916h), Integer.valueOf(i2 != 0 ? (i * 100) / i2 : 0));
    }
}
