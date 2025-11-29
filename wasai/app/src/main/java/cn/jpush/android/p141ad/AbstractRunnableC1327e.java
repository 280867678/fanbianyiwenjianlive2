package cn.jpush.android.p141ad;

import cn.jpush.android.helper.Logger;
import java.lang.Thread;

/* renamed from: cn.jpush.android.ad.e */
/* loaded from: classes.dex */
public abstract class AbstractRunnableC1327e implements Runnable {

    /* renamed from: a */
    private Thread.UncaughtExceptionHandler f6525a;

    /* renamed from: f */
    protected String f6526f;

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractRunnableC1327e() {
        this.f6525a = new Thread.UncaughtExceptionHandler() { // from class: cn.jpush.android.ad.e.1
            @Override // java.lang.Thread.UncaughtExceptionHandler
            public void uncaughtException(Thread thread, Throwable th) {
                StringBuilder sb = new StringBuilder();
                sb.append("name: ");
                sb.append(AbstractRunnableC1327e.this.f6526f);
                sb.append(", thread id:");
                sb.append(thread != null ? thread.getName() : "");
                sb.append("-");
                sb.append(thread != null ? Long.valueOf(thread.getId()) : "");
                sb.append("\n e:");
                sb.append(th);
                Logger.m18396e("JPushRunnable", sb.toString());
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractRunnableC1327e(String str) {
        this.f6526f = str;
        this.f6525a = new Thread.UncaughtExceptionHandler() { // from class: cn.jpush.android.ad.e.2
            @Override // java.lang.Thread.UncaughtExceptionHandler
            public void uncaughtException(Thread thread, Throwable th) {
                StringBuilder sb = new StringBuilder();
                sb.append("name: ");
                sb.append(AbstractRunnableC1327e.this.f6526f);
                sb.append(", thread id: ");
                sb.append(thread != null ? thread.getName() : "");
                sb.append("-");
                sb.append(thread != null ? Long.valueOf(thread.getId()) : "");
                sb.append("\n e:");
                sb.append(th);
                Logger.m18396e("JPushRunnable", sb.toString());
            }
        };
    }

    /* renamed from: a */
    public abstract void mo17533a();

    @Override // java.lang.Runnable
    public void run() {
        Thread.currentThread().setUncaughtExceptionHandler(this.f6525a);
        mo17533a();
        Thread.currentThread().setUncaughtExceptionHandler(null);
    }
}
