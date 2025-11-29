package com.blankj.utilcode.util;

import androidx.annotation.NonNull;
import androidx.p013b.LruCache;
import com.blankj.utilcode.constant.CacheConstants;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.blankj.utilcode.util.l */
/* loaded from: classes.dex */
public final class CacheMemoryUtils implements CacheConstants {

    /* renamed from: e */
    private static final int f11120e = 256;

    /* renamed from: f */
    private static final Map<String, CacheMemoryUtils> f11121f = new HashMap();

    /* renamed from: g */
    private final String f11122g;

    /* renamed from: h */
    private final LruCache<String, C1717a> f11123h;

    /* renamed from: a */
    public static CacheMemoryUtils m26095a() {
        return m26094a(256);
    }

    /* renamed from: a */
    public static CacheMemoryUtils m26094a(int i) {
        return m26092a(String.valueOf(i), i);
    }

    /* renamed from: a */
    public static CacheMemoryUtils m26092a(String str, int i) {
        CacheMemoryUtils lVar = f11121f.get(str);
        if (lVar == null) {
            synchronized (CacheMemoryUtils.class) {
                lVar = f11121f.get(str);
                if (lVar == null) {
                    lVar = new CacheMemoryUtils(str, new LruCache(i));
                    f11121f.put(str, lVar);
                }
            }
        }
        return lVar;
    }

    private CacheMemoryUtils(String str, LruCache<String, C1717a> gVar) {
        this.f11122g = str;
        this.f11123h = gVar;
    }

    public String toString() {
        return this.f11122g + "@" + Integer.toHexString(hashCode());
    }

    /* renamed from: a */
    public void m26091a(@NonNull String str, Object obj) {
        if (str != null) {
            m26090a(str, obj, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m26090a(@NonNull String str, Object obj, int i) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (obj != null) {
            this.f11123h.m37318a(str, new C1717a(i < 0 ? -1L : System.currentTimeMillis() + (i * 1000), obj));
        }
    }

    /* renamed from: a */
    public <T> T m26093a(@NonNull String str) {
        if (str != null) {
            return (T) m26087b(str, null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public <T> T m26087b(@NonNull String str, T t) {
        if (str != null) {
            C1717a a = this.f11123h.m37319a((LruCache<String, C1717a>) str);
            if (a == null) {
                return t;
            }
            if (a.f11124a == -1 || a.f11124a >= System.currentTimeMillis()) {
                return (T) a.f11125b;
            }
            this.f11123h.m37315b((LruCache<String, C1717a>) str);
            return t;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public int m26089b() {
        return this.f11123h.m37317b();
    }

    /* renamed from: b */
    public Object m26088b(@NonNull String str) {
        if (str != null) {
            C1717a b = this.f11123h.m37315b((LruCache<String, C1717a>) str);
            if (b == null) {
                return null;
            }
            return b.f11125b;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: c */
    public void m26086c() {
        this.f11123h.m37321a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CacheMemoryUtils.java */
    /* renamed from: com.blankj.utilcode.util.l$a */
    /* loaded from: classes.dex */
    public static final class C1717a {

        /* renamed from: a */
        long f11124a;

        /* renamed from: b */
        Object f11125b;

        C1717a(long j, Object obj) {
            this.f11124a = j;
            this.f11125b = obj;
        }
    }
}
