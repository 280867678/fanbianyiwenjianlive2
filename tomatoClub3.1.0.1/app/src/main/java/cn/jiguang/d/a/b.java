package cn.jiguang.d.a;

/* loaded from: classes.dex */
public final class b {
    private static volatile Long a;
    private static volatile Long b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static synchronized void a(long j, long j2) {
        synchronized (b.class) {
            a = Long.valueOf(j);
            b = Long.valueOf(j2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean a() {
        return (a == null || b == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long b() {
        return a.longValue() - b.longValue();
    }
}
