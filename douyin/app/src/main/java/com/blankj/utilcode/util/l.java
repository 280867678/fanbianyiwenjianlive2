package com.blankj.utilcode.util;

import androidx.annotation.NonNull;
import b.b.g;
import java.util.HashMap;
import java.util.Map;

/* compiled from: CacheMemoryUtils.java */
/* loaded from: classes.dex */
public final class l implements com.blankj.utilcode.constant.a {
    private static final int g = 256;
    private static final Map<String, l> h = new HashMap();
    private final String e;
    private final g<String, a> f;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CacheMemoryUtils.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        long f3597a;

        /* renamed from: b  reason: collision with root package name */
        Object f3598b;

        a(long j, Object obj) {
            this.f3597a = j;
            this.f3598b = obj;
        }
    }

    private l(String str, g<String, a> gVar) {
        this.e = str;
        this.f = gVar;
    }

    public static l a(int i) {
        return a(String.valueOf(i), i);
    }

    public static l c() {
        return a(256);
    }

    public void b(@NonNull String str, Object obj) {
        if (str != null) {
            a(str, obj, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public String toString() {
        return this.e + "@" + Integer.toHexString(hashCode());
    }

    public static l a(String str, int i) {
        l lVar = h.get(str);
        if (lVar == null) {
            synchronized (l.class) {
                lVar = h.get(str);
                if (lVar == null) {
                    lVar = new l(str, new g(i));
                    h.put(str, lVar);
                }
            }
        }
        return lVar;
    }

    public int b() {
        return this.f.h();
    }

    public Object b(@NonNull String str) {
        if (str != null) {
            a c2 = this.f.c(str);
            if (c2 == null) {
                return null;
            }
            return c2.f3598b;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public void a(@NonNull String str, Object obj, int i) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (obj != null) {
            this.f.a(str, new a(i < 0 ? -1L : System.currentTimeMillis() + (i * 1000), obj));
        }
    }

    public <T> T a(@NonNull String str) {
        if (str != null) {
            return (T) a(str, (String) null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public <T> T a(@NonNull String str, T t) {
        if (str != null) {
            a b2 = this.f.b((g<String, a>) str);
            if (b2 == null) {
                return t;
            }
            long j = b2.f3597a;
            if (j == -1 || j >= System.currentTimeMillis()) {
                return (T) b2.f3598b;
            }
            this.f.c(str);
            return t;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public void a() {
        this.f.b();
    }
}
