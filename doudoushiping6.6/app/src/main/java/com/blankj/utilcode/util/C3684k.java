package com.blankj.utilcode.util;

import android.support.annotation.AbstractC0208af;
import android.support.p019v4.util.LruCache;
import com.blankj.utilcode.p116a.AbstractC3544a;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.blankj.utilcode.util.k */
/* loaded from: classes2.dex */
public final class C3684k implements AbstractC3544a {

    /* renamed from: e */
    private static final int f11064e = 256;

    /* renamed from: f */
    private static final Map<String, C3684k> f11065f = new HashMap();

    /* renamed from: g */
    private final String f11066g;

    /* renamed from: h */
    private final LruCache<String, C3685a> f11067h;

    /* renamed from: a */
    public static C3684k m58363a() {
        return m58362a(256);
    }

    /* renamed from: a */
    public static C3684k m58362a(int i) {
        return m58360a(String.valueOf(i), i);
    }

    /* renamed from: a */
    public static C3684k m58360a(String str, int i) {
        C3684k kVar = f11065f.get(str);
        if (kVar == null) {
            synchronized (C3684k.class) {
                kVar = f11065f.get(str);
                if (kVar == null) {
                    kVar = new C3684k(str, new LruCache(i));
                    f11065f.put(str, kVar);
                }
            }
        }
        return kVar;
    }

    private C3684k(String str, LruCache<String, C3685a> lruCache) {
        this.f11066g = str;
        this.f11067h = lruCache;
    }

    public String toString() {
        return this.f11066g + "@" + Integer.toHexString(hashCode());
    }

    /* renamed from: a */
    public void m58359a(@AbstractC0208af String str, Object obj) {
        if (str != null) {
            m58358a(str, obj, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m58358a(@AbstractC0208af String str, Object obj, int i) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (obj != null) {
            this.f11067h.put(str, new C3685a(i < 0 ? -1L : System.currentTimeMillis() + (i * 1000), obj));
        }
    }

    /* renamed from: a */
    public <T> T m58361a(@AbstractC0208af String str) {
        if (str != null) {
            return (T) m58355b(str, null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public <T> T m58355b(@AbstractC0208af String str, T t) {
        if (str != null) {
            C3685a aVar = this.f11067h.get(str);
            if (aVar == null) {
                return t;
            }
            if (aVar.f11068a == -1 || aVar.f11068a >= System.currentTimeMillis()) {
                return (T) aVar.f11069b;
            }
            this.f11067h.remove(str);
            return t;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public int m58357b() {
        return this.f11067h.size();
    }

    /* renamed from: b */
    public Object m58356b(@AbstractC0208af String str) {
        if (str != null) {
            C3685a remove = this.f11067h.remove(str);
            if (remove == null) {
                return null;
            }
            return remove.f11069b;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: c */
    public void m58354c() {
        this.f11067h.evictAll();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.blankj.utilcode.util.k$a */
    /* loaded from: classes2.dex */
    public static final class C3685a {

        /* renamed from: a */
        long f11068a;

        /* renamed from: b */
        Object f11069b;

        C3685a(long j, Object obj) {
            this.f11068a = j;
            this.f11069b = obj;
        }
    }
}
