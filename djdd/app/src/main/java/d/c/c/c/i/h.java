package d.c.c.c.i;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: LooperTrace.java */
/* loaded from: classes.dex */
public class h {

    /* renamed from: a  reason: collision with root package name */
    private static final AtomicReference<Long> f7620a = new AtomicReference<>(0L);

    public static void a(long j2) {
        int i2 = 0;
        while (true) {
            i2++;
            if (i2 < 5) {
                long longValue = f7620a.get().longValue();
                if (f7620a.compareAndSet(Long.valueOf(longValue), Long.valueOf(longValue | j2))) {
                    return;
                }
            } else {
                return;
            }
        }
    }
}
