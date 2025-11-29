package cn.jiguang.p125o;

import cn.jiguang.p085ar.C0972a;
import java.lang.Thread;

/* renamed from: cn.jiguang.o.e */
/* loaded from: classes.dex */
public abstract class AbstractRunnableC1233e implements Runnable {

    /* renamed from: a */
    private Thread.UncaughtExceptionHandler f6277a = new Thread.UncaughtExceptionHandler() { // from class: cn.jiguang.o.e.1
        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread thread, Throwable th) {
            StringBuilder sb = new StringBuilder();
            sb.append("name: ");
            sb.append(AbstractRunnableC1233e.this.f6278b);
            sb.append("thread id: ");
            sb.append(thread != null ? thread.getName() : "");
            sb.append("-");
            sb.append(thread != null ? Long.valueOf(thread.getId()) : "");
            sb.append("\n e:");
            sb.append(th);
            C0972a.m20673g("JCommonRunnable", sb.toString());
        }
    };

    /* renamed from: b */
    protected String f6278b;

    /* renamed from: a */
    public abstract void mo18816a();

    @Override // java.lang.Runnable
    public void run() {
        Thread.currentThread().setUncaughtExceptionHandler(this.f6277a);
        mo18816a();
        Thread.currentThread().setUncaughtExceptionHandler(null);
    }
}
