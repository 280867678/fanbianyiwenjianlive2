package p397d.p398a.p405r.p415g;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: d.a.r.g.f */
/* loaded from: classes2.dex */
public final class ThreadFactoryC7376f extends AtomicLong implements ThreadFactory {

    /* renamed from: a */
    final String f29728a;

    /* renamed from: b */
    final int f29729b;

    /* renamed from: c */
    final boolean f29730c;

    /* renamed from: d.a.r.g.f$a */
    /* loaded from: classes2.dex */
    static final class C7377a extends Thread {
        C7377a(Runnable runnable, String str) {
            super(runnable, str);
        }
    }

    public ThreadFactoryC7376f(String str) {
        this(str, 5, false);
    }

    public ThreadFactoryC7376f(String str, int i) {
        this(str, i, false);
    }

    public ThreadFactoryC7376f(String str, int i, boolean z) {
        this.f29728a = str;
        this.f29729b = i;
        this.f29730c = z;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        String str = this.f29728a + '-' + incrementAndGet();
        Thread c7377a = this.f29730c ? new C7377a(runnable, str) : new Thread(runnable, str);
        c7377a.setPriority(this.f29729b);
        c7377a.setDaemon(true);
        return c7377a;
    }

    @Override // java.util.concurrent.atomic.AtomicLong
    public String toString() {
        return "RxThreadFactory[" + this.f29728a + "]";
    }
}
