package cn.jiguang.d.h;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
final class u implements ThreadFactory {
    private final AtomicInteger a = new AtomicInteger(1);
    private final String b;
    private final int c;

    public u(String str, int i) {
        this.b = str;
        this.c = i;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        String str;
        int i;
        if (this.c == 0) {
            str = this.b + "_" + this.a.getAndIncrement();
        } else {
            str = this.b;
        }
        Thread thread = new Thread(runnable, str);
        if (thread.isDaemon()) {
            thread.setDaemon(false);
        }
        int i2 = this.c;
        if (i2 != 0) {
            if (i2 != thread.getPriority()) {
                i = this.c;
                thread.setPriority(i);
            }
        } else if (runnable instanceof w) {
            i = ((w) runnable).a;
            thread.setPriority(i);
        }
        return thread;
    }
}
