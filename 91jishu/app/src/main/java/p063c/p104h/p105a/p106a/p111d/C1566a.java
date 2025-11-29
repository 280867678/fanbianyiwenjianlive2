package p063c.p104h.p105a.p106a.p111d;

import android.os.HandlerThread;
import android.os.Looper;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: c.h.a.a.d.a */
/* loaded from: classes.dex */
public class C1566a {

    /* renamed from: a */
    private static int f7078a = 4;

    /* renamed from: b */
    private ArrayList<HandlerThread> f7079b;

    /* renamed from: c */
    private AtomicInteger f7080c;

    /* renamed from: c.h.a.a.d.a$b */
    /* loaded from: classes.dex */
    static class C1568b {

        /* renamed from: a */
        static final C1566a f7081a = new C1566a();
    }

    private C1566a() {
        this.f7079b = new ArrayList<>();
        this.f7080c = new AtomicInteger(0);
    }

    /* renamed from: b */
    public static C1566a m20387b() {
        return C1568b.f7081a;
    }

    /* renamed from: a */
    public int m20388a() {
        return this.f7080c.getAndIncrement();
    }

    /* renamed from: c */
    public Looper m20386c(int i) {
        Looper looper;
        int i2 = i % f7078a;
        if (i2 < this.f7079b.size()) {
            return (this.f7079b.get(i2) == null || (looper = this.f7079b.get(i2).getLooper()) == null) ? Looper.getMainLooper() : looper;
        }
        HandlerThread handlerThread = new HandlerThread("FrameDecoderExecutor-" + i2);
        handlerThread.start();
        this.f7079b.add(handlerThread);
        Looper looper2 = handlerThread.getLooper();
        return looper2 != null ? looper2 : Looper.getMainLooper();
    }
}
