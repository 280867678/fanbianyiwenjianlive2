package d.l.a.a.a;

import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a  reason: collision with root package name */
    private static int f9982a = 2;

    /* renamed from: b  reason: collision with root package name */
    private static a f9983b = new b();

    /* renamed from: c  reason: collision with root package name */
    private static final HashMap<Integer, Long> f9984c = new HashMap<>();

    /* renamed from: d  reason: collision with root package name */
    private static final HashMap<Integer, String> f9985d = new HashMap<>();

    /* renamed from: e  reason: collision with root package name */
    private static final Integer f9986e = -1;

    /* renamed from: f  reason: collision with root package name */
    private static AtomicInteger f9987f = new AtomicInteger(1);

    public static int a() {
        return f9982a;
    }

    public static Integer a(String str) {
        if (f9982a > 1) {
            return f9986e;
        }
        Integer valueOf = Integer.valueOf(f9987f.incrementAndGet());
        f9984c.put(valueOf, Long.valueOf(System.currentTimeMillis()));
        f9985d.put(valueOf, str);
        a aVar = f9983b;
        aVar.b(str + " starts");
        return valueOf;
    }

    public static void a(int i2) {
        if (i2 < 0 || i2 > 5) {
            a(2, "set log level as " + i2);
        }
        f9982a = i2;
    }

    public static void a(int i2, String str) {
        if (i2 >= f9982a) {
            f9983b.b(str);
        }
    }

    public static void a(int i2, String str, Throwable th) {
        if (i2 >= f9982a) {
            f9983b.a(str, th);
        }
    }

    public static void a(int i2, Throwable th) {
        if (i2 >= f9982a) {
            f9983b.a("", th);
        }
    }

    public static void a(a aVar) {
        f9983b = aVar;
    }

    public static void a(Integer num) {
        if (f9982a <= 1 && f9984c.containsKey(num)) {
            long currentTimeMillis = System.currentTimeMillis() - f9984c.remove(num).longValue();
            a aVar = f9983b;
            aVar.b(f9985d.remove(num) + " ends in " + currentTimeMillis + " ms");
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    public static void m5604a(String str) {
        a(2, "[Thread:" + Thread.currentThread().getId() + "] " + str);
    }

    public static void a(String str, Throwable th) {
        a(4, str, th);
    }

    public static void a(Throwable th) {
        a(4, th);
    }

    public static void b(String str) {
        a(0, str);
    }

    public static void c(String str) {
        a(1, "[Thread:" + Thread.currentThread().getId() + "] " + str);
    }

    public static void d(String str) {
        a(4, str);
    }
}
