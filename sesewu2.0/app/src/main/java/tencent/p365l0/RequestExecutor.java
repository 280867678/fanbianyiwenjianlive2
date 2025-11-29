package tencent.p365l0;

import android.os.Process;
import java.util.concurrent.ThreadFactory;

/* renamed from: tencent.l0.n */
/* loaded from: classes.dex */
public class RequestExecutor implements ThreadFactory {

    /* renamed from: a */
    public String f13022a;

    /* renamed from: b */
    public int f13023b;

    /* compiled from: RequestExecutor.java */
    /* renamed from: tencent.l0.n$a */
    /* loaded from: classes.dex */
    public static class C3013a extends Thread {

        /* renamed from: a */
        public final int f13024a;

        public C3013a(Runnable runnable, String str, int i) {
            super(runnable, str);
            this.f13024a = i;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Process.setThreadPriority(this.f13024a);
            super.run();
        }
    }

    public RequestExecutor(String str, int i) {
        this.f13022a = str;
        this.f13023b = i;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        return new C3013a(runnable, this.f13022a, this.f13023b);
    }
}
