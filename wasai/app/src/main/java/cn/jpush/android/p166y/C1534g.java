package cn.jpush.android.p166y;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* renamed from: cn.jpush.android.y.g */
/* loaded from: classes.dex */
public class C1534g {

    /* renamed from: a */
    private static Queue<Integer> f7337a = new ConcurrentLinkedQueue();

    /* renamed from: a */
    public static int m17503a() {
        if (f7337a.size() > 0) {
            return f7337a.poll().intValue();
        }
        return 0;
    }

    /* renamed from: a */
    public static boolean m17502a(int i) {
        return f7337a.offer(Integer.valueOf(i));
    }

    /* renamed from: b */
    public static int m17501b() {
        return f7337a.size();
    }

    /* renamed from: b */
    public static boolean m17500b(int i) {
        return f7337a.contains(Integer.valueOf(i));
    }
}
