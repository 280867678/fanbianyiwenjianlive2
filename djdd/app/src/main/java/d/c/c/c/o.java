package d.c.c.c;

import android.annotation.SuppressLint;
import android.content.Context;
import d.c.c.c.i.b;
import d.c.c.c.i.c;
import d.c.c.c.i.k;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: NpthBus.java */
/* loaded from: classes.dex */
public final class o {

    /* renamed from: a  reason: collision with root package name */
    private static Context f7650a = null;

    /* renamed from: b  reason: collision with root package name */
    private static long f7651b = 0;

    /* renamed from: c  reason: collision with root package name */
    private static String f7652c = "default";

    /* renamed from: d  reason: collision with root package name */
    private static boolean f7653d;
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: e  reason: collision with root package name */
    private static b f7654e;

    /* renamed from: h  reason: collision with root package name */
    private static volatile ConcurrentHashMap<Integer, String> f7657h;

    /* renamed from: j  reason: collision with root package name */
    private static volatile int f7659j;

    /* renamed from: k  reason: collision with root package name */
    private static volatile String f7660k;

    /* renamed from: f  reason: collision with root package name */
    private static c f7655f = new c();

    /* renamed from: g  reason: collision with root package name */
    private static d f7656g = new d();

    /* renamed from: i  reason: collision with root package name */
    private static k f7658i = null;

    public static b a() {
        return f7654e;
    }

    public static d b() {
        return f7656g;
    }

    public static k c() {
        if (f7658i == null) {
            synchronized (o.class) {
                f7658i = new k(f7650a);
            }
        }
        return f7658i;
    }

    public static Context d() {
        return f7650a;
    }

    public static c e() {
        return f7655f;
    }

    public static long f() {
        return f7651b;
    }

    public static String g() {
        return f7652c;
    }

    public static boolean h() {
        return f7653d;
    }

    public static ConcurrentHashMap<Integer, String> i() {
        return f7657h;
    }

    public static int j() {
        return f7659j;
    }

    public static String k() {
        return f7660k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(Context context, h hVar) {
        f7651b = System.currentTimeMillis();
        f7650a = context;
        f7654e = new b(f7650a, hVar);
    }
}
