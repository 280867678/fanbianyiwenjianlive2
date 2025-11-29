package com.kwad.components.core.k;

import java.io.InputStream;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* loaded from: classes6.dex */
public class b {

    /* renamed from: a */
    static volatile boolean f2594a = true;

    /* renamed from: b */
    static volatile boolean f2595b = false;
    static volatile Set<c> c = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
    private static volatile b d = null;
    private static volatile int e = 204800;

    public static b a() {
        if (d == null) {
            synchronized (b.class) {
                if (d == null) {
                    d = new b();
                }
            }
        }
        return d;
    }

    public static InputStream a(InputStream inputStream) {
        return b(inputStream);
    }

    public static synchronized void a(c cVar) {
        synchronized (b.class) {
            if (c.contains(cVar)) {
                c.remove(cVar);
            }
        }
    }

    public static void a(boolean z, int i) {
        if (i > 0) {
            e = i * 1024;
        }
        f2594a = z;
    }

    private static synchronized InputStream b(InputStream inputStream) {
        c cVar;
        synchronized (b.class) {
            cVar = new c(inputStream, e / (c.size() + 1));
            c.add(cVar);
        }
        return cVar;
    }

    public static boolean b() {
        return f2594a;
    }

    public static int c() {
        return e / 1024;
    }

    public final synchronized int d() {
        int i;
        i = 0;
        try {
            for (c cVar : c) {
                i += (int) cVar.a();
            }
        } catch (Exception unused) {
        }
        return i;
    }
}
