package e.a;

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: SDKGlobalConfiguration.java */
/* loaded from: classes.dex */
public class i {

    /* renamed from: a  reason: collision with root package name */
    public static final AtomicInteger f7544a = new AtomicInteger(0);

    public static void a(int i2) {
        f7544a.set(i2);
    }

    public static int a() {
        return f7544a.get();
    }
}
