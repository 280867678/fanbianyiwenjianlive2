package p006b.p020d;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

/* renamed from: b.d.e */
/* loaded from: classes.dex */
public class C0914e<K, V> {

    /* renamed from: a */
    private final LinkedHashMap<K, V> f4903a;

    /* renamed from: b */
    private int f4904b;

    /* renamed from: c */
    private int f4905c;

    /* renamed from: d */
    private int f4906d;

    /* renamed from: e */
    private int f4907e;

    /* renamed from: f */
    private int f4908f;

    /* renamed from: g */
    private int f4909g;

    /* renamed from: h */
    private int f4910h;

    public C0914e(int i) {
        if (i > 0) {
            this.f4905c = i;
            this.f4903a = new LinkedHashMap<>(0, 0.75f, true);
            return;
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }

    /* renamed from: e */
    private int m5108e(K k, V v) {
        int mo5307f = mo5307f(k, v);
        if (mo5307f >= 0) {
            return mo5307f;
        }
        throw new IllegalStateException("Negative size: " + k + "=" + v);
    }

    /* renamed from: a */
    protected V mo5303a(K k) {
        return null;
    }

    /* renamed from: b */
    protected void mo5304b(boolean z, K k, V v, V v2) {
    }

    /* renamed from: c */
    public final V mo5305c(K k) {
        V put;
        Objects.requireNonNull(k, "key == null");
        synchronized (this) {
            V v = this.f4903a.get(k);
            if (v != null) {
                this.f4909g++;
                return v;
            }
            this.f4910h++;
            V mo5303a = mo5303a(k);
            if (mo5303a == null) {
                return null;
            }
            synchronized (this) {
                this.f4907e++;
                put = this.f4903a.put(k, mo5303a);
                if (put != null) {
                    this.f4903a.put(k, put);
                } else {
                    this.f4904b += m5108e(k, mo5303a);
                }
            }
            if (put != null) {
                mo5304b(false, k, mo5303a, put);
                return put;
            }
            mo5308g(this.f4905c);
            return mo5303a;
        }
    }

    /* renamed from: d */
    public final V mo5306d(K k, V v) {
        V put;
        if (k == null || v == null) {
            throw new NullPointerException("key == null || value == null");
        }
        synchronized (this) {
            this.f4906d++;
            this.f4904b += m5108e(k, v);
            put = this.f4903a.put(k, v);
            if (put != null) {
                this.f4904b -= m5108e(k, put);
            }
        }
        if (put != null) {
            mo5304b(false, k, put, v);
        }
        mo5308g(this.f4905c);
        return put;
    }

    /* renamed from: f */
    protected int mo5307f(K k, V v) {
        return 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0070, code lost:
        throw new java.lang.IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
     */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo5308g(int i) {
        K key;
        V value;
        while (true) {
            synchronized (this) {
                if (this.f4904b >= 0 && (!this.f4903a.isEmpty() || this.f4904b == 0)) {
                    if (this.f4904b <= i || this.f4903a.isEmpty()) {
                        break;
                    }
                    Map.Entry<K, V> next = this.f4903a.entrySet().iterator().next();
                    key = next.getKey();
                    value = next.getValue();
                    this.f4903a.remove(key);
                    this.f4904b -= m5108e(key, value);
                    this.f4908f++;
                } else {
                    break;
                }
            }
            mo5304b(true, key, value, null);
        }
    }

    public final synchronized String toString() {
        int i;
        int i2;
        i = this.f4909g;
        i2 = this.f4910h + i;
        return String.format(Locale.US, "LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.f4905c), Integer.valueOf(this.f4909g), Integer.valueOf(this.f4910h), Integer.valueOf(i2 != 0 ? (i * 100) / i2 : 0));
    }
}
