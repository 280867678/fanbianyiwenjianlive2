package cn.jpush.android.thirdpush.huawei;

import cn.jpush.android.helper.Logger;
import java.lang.Thread;

/* renamed from: cn.jpush.android.thirdpush.huawei.b */
/* loaded from: classes.dex */
public abstract class JRunnable implements Runnable {

    /* renamed from: a */
    private Thread.UncaughtExceptionHandler f7108a;

    /* renamed from: c */
    protected String f7109c;

    /* renamed from: a */
    public abstract void mo17824a();

    /* JADX INFO: Access modifiers changed from: protected */
    public JRunnable() {
        this.f7108a = new Thread.UncaughtExceptionHandler() { // from class: cn.jpush.android.thirdpush.huawei.b.1
            @Override // java.lang.Thread.UncaughtExceptionHandler
            public void uncaughtException(Thread thread, Throwable th) {
                StringBuilder sb = new StringBuilder();
                sb.append("name: ");
                sb.append(JRunnable.this.f7109c);
                sb.append(", thread id:");
                sb.append(thread != null ? thread.getName() : "");
                sb.append("-");
                sb.append(thread != null ? Long.valueOf(thread.getId()) : "");
                sb.append("\n e:");
                sb.append(th);
                Logger.m18396e("JHWRunnable", sb.toString());
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public JRunnable(String str) {
        this.f7109c = str;
        this.f7108a = new Thread.UncaughtExceptionHandler() { // from class: cn.jpush.android.thirdpush.huawei.b.2
            @Override // java.lang.Thread.UncaughtExceptionHandler
            public void uncaughtException(Thread thread, Throwable th) {
                StringBuilder sb = new StringBuilder();
                sb.append("name: ");
                sb.append(JRunnable.this.f7109c);
                sb.append(", thread id: ");
                sb.append(thread != null ? thread.getName() : "");
                sb.append("-");
                sb.append(thread != null ? Long.valueOf(thread.getId()) : "");
                sb.append("\n e:");
                sb.append(th);
                Logger.m18396e("JHWRunnable", sb.toString());
            }
        };
    }

    @Override // java.lang.Runnable
    public void run() {
        Thread.currentThread().setUncaughtExceptionHandler(this.f7108a);
        mo17824a();
        Thread.currentThread().setUncaughtExceptionHandler(null);
    }
}
