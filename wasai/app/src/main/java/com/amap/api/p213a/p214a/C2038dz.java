package com.amap.api.p213a.p214a;

import com.huawei.hms.framework.common.ContainerUtils;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* compiled from: LruCache.java */
/* renamed from: com.amap.api.a.a.dz */
/* loaded from: classes.dex */
public class C2038dz<K, V> {

    /* renamed from: a */
    private final LinkedHashMap<K, V> f9384a;

    /* renamed from: b */
    private int f9385b;

    /* renamed from: c */
    private int f9386c;

    /* renamed from: d */
    private int f9387d;

    /* renamed from: e */
    private int f9388e;

    /* renamed from: f */
    private int f9389f;

    /* renamed from: g */
    private int f9390g;

    /* renamed from: h */
    private int f9391h;

    /* renamed from: a */
    protected void mo15315a(boolean z, K k, V v, V v2) {
    }

    /* renamed from: b */
    protected int mo15313b(K k, V v) {
        return 1;
    }

    /* renamed from: b */
    protected V m15521b(K k) {
        return null;
    }

    public C2038dz(int i) {
        if (i > 0) {
            this.f9386c = i;
            this.f9384a = new LinkedHashMap<>(0, 0.75f, true);
            return;
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }

    /* renamed from: a */
    public final V m15523a(K k) {
        V put;
        if (k != null) {
            synchronized (this) {
                V v = this.f9384a.get(k);
                if (v != null) {
                    this.f9390g++;
                    return v;
                }
                this.f9391h++;
                V b = m15521b(k);
                if (b == null) {
                    return null;
                }
                synchronized (this) {
                    this.f9388e++;
                    put = this.f9384a.put(k, b);
                    if (put != null) {
                        this.f9384a.put(k, put);
                    } else {
                        this.f9385b += m15520c(k, b);
                    }
                }
                if (put != null) {
                    mo15315a(false, k, b, put);
                    return put;
                }
                m15524a(this.f9386c);
                return b;
            }
        }
        throw new NullPointerException("key == null");
    }

    /* renamed from: a */
    public final V m15522a(K k, V v) {
        V put;
        if (k == null || v == null) {
            throw new NullPointerException("key == null || value == null");
        }
        synchronized (this) {
            this.f9387d++;
            this.f9385b += m15520c(k, v);
            put = this.f9384a.put(k, v);
            if (put != null) {
                this.f9385b -= m15520c(k, put);
            }
        }
        if (put != null) {
            mo15315a(false, k, put, v);
        }
        m15524a(this.f9386c);
        return put;
    }

    /* renamed from: a */
    private void m15524a(int i) {
        K key;
        V value;
        while (true) {
            synchronized (this) {
                if (this.f9385b >= 0 && this.f9384a.isEmpty()) {
                    int i2 = this.f9385b;
                }
                if (this.f9385b > i) {
                    Iterator<Map.Entry<K, V>> it2 = this.f9384a.entrySet().iterator();
                    Map.Entry<K, V> entry = null;
                    while (it2.hasNext()) {
                        entry = it2.next();
                    }
                    if (entry != null) {
                        key = entry.getKey();
                        value = entry.getValue();
                        this.f9384a.remove(key);
                        this.f9385b -= m15520c(key, value);
                        this.f9389f++;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            mo15315a(true, key, value, null);
        }
    }

    /* renamed from: c */
    private int m15520c(K k, V v) {
        int b = mo15313b(k, v);
        if (b >= 0) {
            return b;
        }
        throw new IllegalStateException("Negative size: " + k + ContainerUtils.KEY_VALUE_DELIMITER + v);
    }

    /* renamed from: a */
    public final void m15525a() {
        m15524a(-1);
    }

    public final synchronized String toString() {
        int i;
        i = this.f9390g + this.f9391h;
        return String.format(Locale.US, "LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.f9386c), Integer.valueOf(this.f9390g), Integer.valueOf(this.f9391h), Integer.valueOf(i != 0 ? (this.f9390g * 100) / i : 0));
    }
}
