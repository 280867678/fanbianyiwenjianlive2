package p392d.p393a.p400r.p410g;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: d.a.r.g.f */
/* loaded from: classes2.dex */
public final class ThreadFactoryC7034f extends AtomicLong implements ThreadFactory {

    /* renamed from: a */
    final String f28970a;

    /* renamed from: b */
    final int f28971b;

    /* renamed from: c */
    final boolean f28972c;

    /* renamed from: d.a.r.g.f$a */
    /* loaded from: classes2.dex */
    static final class C7035a extends Thread {
        C7035a(Runnable runnable, String str) {
            super(runnable, str);
        }
    }

    public ThreadFactoryC7034f(String str) {
        this(str, 5, false);
    }

    public ThreadFactoryC7034f(String str, int i) {
        this(str, i, false);
    }

    public ThreadFactoryC7034f(String str, int i, boolean z) {
        this.f28970a = str;
        this.f28971b = i;
        this.f28972c = z;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        String str = this.f28970a + '-' + incrementAndGet();
        Thread c7035a = this.f28972c ? new C7035a(runnable, str) : new Thread(runnable, str);
        c7035a.setPriority(this.f28971b);
        c7035a.setDaemon(true);
        return c7035a;
    }

    @Override // java.util.concurrent.atomic.AtomicLong
    public String toString() {
        return "RxThreadFactory[" + this.f28970a + "]";
    }
}
