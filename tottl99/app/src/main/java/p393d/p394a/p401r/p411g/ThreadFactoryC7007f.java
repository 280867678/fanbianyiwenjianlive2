package p393d.p394a.p401r.p411g;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: d.a.r.g.f */
/* loaded from: classes2.dex */
public final class ThreadFactoryC7007f extends AtomicLong implements ThreadFactory {

    /* renamed from: a */
    final String f26121a;

    /* renamed from: b */
    final int f26122b;

    /* renamed from: c */
    final boolean f26123c;

    /* renamed from: d.a.r.g.f$a */
    /* loaded from: classes2.dex */
    static final class C7008a extends Thread {
        C7008a(Runnable runnable, String str) {
            super(runnable, str);
        }
    }

    public ThreadFactoryC7007f(String str) {
        this(str, 5, false);
    }

    public ThreadFactoryC7007f(String str, int i) {
        this(str, i, false);
    }

    public ThreadFactoryC7007f(String str, int i, boolean z) {
        this.f26121a = str;
        this.f26122b = i;
        this.f26123c = z;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        String str = this.f26121a + '-' + incrementAndGet();
        Thread c7008a = this.f26123c ? new C7008a(runnable, str) : new Thread(runnable, str);
        c7008a.setPriority(this.f26122b);
        c7008a.setDaemon(true);
        return c7008a;
    }

    @Override // java.util.concurrent.atomic.AtomicLong
    public String toString() {
        return "RxThreadFactory[" + this.f26121a + "]";
    }
}
