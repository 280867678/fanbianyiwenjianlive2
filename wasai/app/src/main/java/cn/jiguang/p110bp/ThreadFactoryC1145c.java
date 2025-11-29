package cn.jiguang.p110bp;

import android.text.TextUtils;
import cn.jiguang.p097bc.C1037c;
import com.hwangjr.rxbus.Bus;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: cn.jiguang.bp.c */
/* loaded from: classes.dex */
public class ThreadFactoryC1145c implements ThreadFactory {

    /* renamed from: a */
    private final ThreadGroup f5983a;

    /* renamed from: b */
    private final AtomicInteger f5984b = new AtomicInteger(1);

    /* renamed from: c */
    private final String f5985c;

    public ThreadFactoryC1145c(String str) {
        SecurityManager securityManager = System.getSecurityManager();
        this.f5983a = securityManager != null ? securityManager.getThreadGroup() : Thread.currentThread().getThreadGroup();
        String lowerCase = TextUtils.isEmpty(str) ? Bus.DEFAULT_IDENTIFIER : str.toLowerCase();
        this.f5985c = "jg_" + lowerCase + "_pool_thread";
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Throwable th;
        Throwable th2;
        Thread thread = null;
        try {
            thread = new Thread(this.f5983a, runnable, this.f5985c + this.f5984b.getAndIncrement(), 0L);
        } catch (Throwable th3) {
            th = th3;
        }
        try {
            if (thread.isDaemon()) {
                thread.setDaemon(false);
            }
            if (thread.getPriority() != 5) {
                thread.setPriority(5);
            }
        } catch (Throwable th4) {
            th = th4;
            thread = thread;
            C1037c.m20335i("JThreadFactory", "JThreadFactory new Thread error, " + th.getMessage());
            try {
                thread = new Thread(this.f5983a, runnable, this.f5985c + this.f5984b.getAndIncrement(), 0L);
                try {
                    if (thread.isDaemon()) {
                        thread.setDaemon(false);
                    }
                    if (thread.getPriority() != 5) {
                        thread.setPriority(5);
                    }
                } catch (Throwable th5) {
                    th2 = th5;
                    C1037c.m20335i("JThreadFactory", "JThreadFactory new Thread again error, " + th2.getMessage());
                    return thread;
                }
            } catch (Throwable th6) {
                th2 = th6;
            }
            return thread;
        }
        return thread;
    }
}
