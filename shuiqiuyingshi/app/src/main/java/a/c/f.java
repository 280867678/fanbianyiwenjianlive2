package a.c;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* compiled from: LruCache.java */
/* loaded from: classes.dex */
public class f<K, V> {

    /* renamed from: a  reason: collision with root package name */
    public final LinkedHashMap<K, V> f780a;

    /* renamed from: b  reason: collision with root package name */
    public int f781b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;

    public f(int i) {
        if (i > 0) {
            this.c = i;
            this.f780a = new LinkedHashMap<>(0, 0.75f, true);
            return;
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }

    public final V a(K k) {
        if (k != null) {
            synchronized (this) {
                V v = this.f780a.get(k);
                if (v != null) {
                    this.f++;
                    return v;
                }
                this.g++;
                return null;
            }
        }
        throw new NullPointerException("key == null");
    }

    public final synchronized String toString() {
        int i;
        i = this.f + this.g;
        return String.format(Locale.US, "LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.c), Integer.valueOf(this.f), Integer.valueOf(this.g), Integer.valueOf(i != 0 ? (this.f * 100) / i : 0));
    }

    public final V a(K k, V v) {
        V put;
        if (k != null && v != null) {
            synchronized (this) {
                this.d++;
                this.f781b++;
                put = this.f780a.put(k, v);
                if (put != null) {
                    this.f781b--;
                }
            }
            a(this.c);
            return put;
        }
        throw new NullPointerException("key == null || value == null");
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0068, code lost:
        throw new java.lang.IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(int i) {
        while (true) {
            synchronized (this) {
                if (this.f781b >= 0 && (!this.f780a.isEmpty() || this.f781b == 0)) {
                    if (this.f781b <= i || this.f780a.isEmpty()) {
                        break;
                    }
                    Map.Entry<K, V> next = this.f780a.entrySet().iterator().next();
                    K key = next.getKey();
                    next.getValue();
                    this.f780a.remove(key);
                    this.f781b--;
                    this.e++;
                } else {
                    break;
                }
            }
        }
    }
}
