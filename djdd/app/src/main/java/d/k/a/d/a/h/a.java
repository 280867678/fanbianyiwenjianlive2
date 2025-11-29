package d.k.a.d.a.h;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: DefaultThreadFactory.java */
/* loaded from: classes.dex */
public class a implements ThreadFactory {

    /* renamed from: a  reason: collision with root package name */
    private final String f9884a;

    /* renamed from: b  reason: collision with root package name */
    private final AtomicInteger f9885b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f9886c;

    public a(String str) {
        this(str, false);
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        int incrementAndGet = this.f9885b.incrementAndGet();
        Thread thread = new Thread(runnable, this.f9884a + "-" + incrementAndGet);
        if (!this.f9886c) {
            if (thread.isDaemon()) {
                thread.setDaemon(false);
            }
            if (thread.getPriority() != 5) {
                thread.setPriority(5);
            }
        }
        return thread;
    }

    public a(String str, boolean z) {
        this.f9885b = new AtomicInteger();
        this.f9884a = str;
        this.f9886c = z;
    }
}
