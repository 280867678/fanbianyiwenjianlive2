package cn.jiguang.p110bp;

import cn.jiguang.p097bc.C1037c;
import java.lang.Thread;

/* renamed from: cn.jiguang.bp.b */
/* loaded from: classes.dex */
public abstract class AbstractRunnableC1142b implements Runnable {

    /* renamed from: a */
    private Thread.UncaughtExceptionHandler f5979a;

    /* renamed from: h */
    protected String f5980h;

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractRunnableC1142b() {
        this.f5979a = new Thread.UncaughtExceptionHandler() { // from class: cn.jiguang.bp.b.1
            @Override // java.lang.Thread.UncaughtExceptionHandler
            public void uncaughtException(Thread thread, Throwable th) {
                StringBuilder sb = new StringBuilder();
                sb.append("name: ");
                sb.append(AbstractRunnableC1142b.this.f5980h);
                sb.append(", thread id:");
                sb.append(thread != null ? thread.getName() : "");
                sb.append("-");
                sb.append(thread != null ? Long.valueOf(thread.getId()) : "");
                sb.append("\n e:");
                sb.append(th);
                C1037c.m20335i("JCoreRunnable", sb.toString());
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractRunnableC1142b(String str) {
        this.f5980h = str;
        this.f5979a = new Thread.UncaughtExceptionHandler() { // from class: cn.jiguang.bp.b.2
            @Override // java.lang.Thread.UncaughtExceptionHandler
            public void uncaughtException(Thread thread, Throwable th) {
                StringBuilder sb = new StringBuilder();
                sb.append("name: ");
                sb.append(AbstractRunnableC1142b.this.f5980h);
                sb.append(", thread id: ");
                sb.append(thread != null ? thread.getName() : "");
                sb.append("-");
                sb.append(thread != null ? Long.valueOf(thread.getId()) : "");
                sb.append("\n e:");
                sb.append(th);
                C1037c.m20335i("JCoreRunnable", sb.toString());
            }
        };
    }

    /* renamed from: a */
    public abstract void mo19294a();

    @Override // java.lang.Runnable
    public void run() {
        Thread.currentThread().setUncaughtExceptionHandler(this.f5979a);
        mo19294a();
        Thread.currentThread().setUncaughtExceptionHandler(null);
    }
}
