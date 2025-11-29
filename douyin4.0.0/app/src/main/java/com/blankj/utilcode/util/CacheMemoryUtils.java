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
    private static final int f12854e = 256;

    /* renamed from: f */
    private static final Map<String, CacheMemoryUtils> f12855f = new HashMap();

    /* renamed from: g */
    private final String f12856g;

    /* renamed from: h */
    private final LruCache<String, C1993a> f12857h;

    /* renamed from: a */
    public static CacheMemoryUtils m29215a() {
        return m29214a(256);
    }

    /* renamed from: a */
    public static CacheMemoryUtils m29214a(int i) {
        return m29212a(String.valueOf(i), i);
    }

    /* renamed from: a */
    public static CacheMemoryUtils m29212a(String str, int i) {
        CacheMemoryUtils lVar = f12855f.get(str);
        if (lVar == null) {
            synchronized (CacheMemoryUtils.class) {
                lVar = f12855f.get(str);
                if (lVar == null) {
                    lVar = new CacheMemoryUtils(str, new LruCache(i));
                    f12855f.put(str, lVar);
                }
            }
        }
        return lVar;
    }

    private CacheMemoryUtils(String str, LruCache<String, C1993a> gVar) {
        this.f12856g = str;
        this.f12857h = gVar;
    }

    public String toString() {
        return this.f12856g + "@" + Integer.toHexString(hashCode());
    }

    /* renamed from: a */
    public void m29211a(@NonNull String str, Object obj) {
        if (str != null) {
            m29210a(str, obj, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m29210a(@NonNull String str, Object obj, int i) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (obj != null) {
            this.f12857h.m42240a(str, new C1993a(i < 0 ? -1L : System.currentTimeMillis() + (i * 1000), obj));
        }
    }

    /* renamed from: a */
    public <T> T m29213a(@NonNull String str) {
        if (str != null) {
            return (T) m29207b(str, null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public <T> T m29207b(@NonNull String str, T t) {
        if (str != null) {
            C1993a a = this.f12857h.m42241a((LruCache<String, C1993a>) str);
            if (a == null) {
                return t;
            }
            if (a.f12858a == -1 || a.f12858a >= System.currentTimeMillis()) {
                return (T) a.f12859b;
            }
            this.f12857h.m42237b((LruCache<String, C1993a>) str);
            return t;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public int m29209b() {
        return this.f12857h.m42239b();
    }

    /* renamed from: b */
    public Object m29208b(@NonNull String str) {
        if (str != null) {
            C1993a b = this.f12857h.m42237b((LruCache<String, C1993a>) str);
            if (b == null) {
                return null;
            }
            return b.f12859b;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: c */
    public void m29206c() {
        this.f12857h.m42243a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CacheMemoryUtils.java */
    /* renamed from: com.blankj.utilcode.util.l$a */
    /* loaded from: classes.dex */
    public static final class C1993a {

        /* renamed from: a */
        long f12858a;

        /* renamed from: b */
        Object f12859b;

        C1993a(long j, Object obj) {
            this.f12858a = j;
            this.f12859b = obj;
        }
    }
}
