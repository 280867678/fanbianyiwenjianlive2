package p063c.p104h.p105a.p106a.p111d;

import android.os.HandlerThread;
import android.os.Looper;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: c.h.a.a.d.a */
/* loaded from: classes.dex */
public class C1548a {

    /* renamed from: a */
    private static int f7072a = 4;

    /* renamed from: b */
    private ArrayList<HandlerThread> f7073b;

    /* renamed from: c */
    private AtomicInteger f7074c;

    /* renamed from: c.h.a.a.d.a$b */
    /* loaded from: classes.dex */
    static class C1550b {

        /* renamed from: a */
        static final C1548a f7075a = new C1548a();
    }

    private C1548a() {
        this.f7073b = new ArrayList<>();
        this.f7074c = new AtomicInteger(0);
    }

    /* renamed from: b */
    public static C1548a m7700b() {
        return C1550b.f7075a;
    }

    /* renamed from: a */
    public int mo6922a() {
        return this.f7074c.getAndIncrement();
    }

    /* renamed from: c */
    public Looper mo6923c(int i) {
        Looper looper;
        int i2 = i % f7072a;
        if (i2 < this.f7073b.size()) {
            return (this.f7073b.get(i2) == null || (looper = this.f7073b.get(i2).getLooper()) == null) ? Looper.getMainLooper() : looper;
        }
        HandlerThread handlerThread = new HandlerThread("FrameDecoderExecutor-" + i2);
        handlerThread.start();
        this.f7073b.add(handlerThread);
        Looper looper2 = handlerThread.getLooper();
        return looper2 != null ? looper2 : Looper.getMainLooper();
    }
}
