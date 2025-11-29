package p063c.p106i.p107a.p108a.p113d;

import android.os.HandlerThread;
import android.os.Looper;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: c.i.a.a.d.a */
/* loaded from: classes.dex */
public class C1590a {

    /* renamed from: a */
    private static int f7106a = 4;

    /* renamed from: b */
    private ArrayList<HandlerThread> f7107b;

    /* renamed from: c */
    private AtomicInteger f7108c;

    /* renamed from: c.i.a.a.d.a$b */
    /* loaded from: classes.dex */
    static class C1592b {

        /* renamed from: a */
        static final C1590a f7109a = new C1590a();
    }

    private C1590a() {
        this.f7107b = new ArrayList<>();
        this.f7108c = new AtomicInteger(0);
    }

    /* renamed from: b */
    public static C1590a m21394b() {
        return C1592b.f7109a;
    }

    /* renamed from: a */
    public int m21395a() {
        return this.f7108c.getAndIncrement();
    }

    /* renamed from: c */
    public Looper m21393c(int i) {
        Looper looper;
        int i2 = i % f7106a;
        if (i2 < this.f7107b.size()) {
            return (this.f7107b.get(i2) == null || (looper = this.f7107b.get(i2).getLooper()) == null) ? Looper.getMainLooper() : looper;
        }
        HandlerThread handlerThread = new HandlerThread("FrameDecoderExecutor-" + i2);
        handlerThread.start();
        this.f7107b.add(handlerThread);
        Looper looper2 = handlerThread.getLooper();
        return looper2 != null ? looper2 : Looper.getMainLooper();
    }
}
