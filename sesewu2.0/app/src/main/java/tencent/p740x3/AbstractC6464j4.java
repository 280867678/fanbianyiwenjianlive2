package tencent.p740x3;

import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;

/* renamed from: tencent.x3.j4 */
/* loaded from: classes.dex */
public abstract class AbstractC6464j4 {

    /* renamed from: d */
    public static Runnable f24345d = new RunnableC6465a();

    /* renamed from: a */
    public final AbstractC6464j4 f24346a;

    /* renamed from: b */
    public final boolean f24347b;

    /* renamed from: c */
    public final boolean f24348c;

    /* renamed from: tencent.x3.j4$a */
    /* loaded from: classes.dex */
    public static class RunnableC6465a implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
        }
    }

    /* renamed from: tencent.x3.j4$b */
    /* loaded from: classes.dex */
    public class C6466b extends FutureTask<Void> {

        /* renamed from: a */
        public final AbstractC6464j4 f24349a;

        /* renamed from: b */
        public int f24350b;

        public C6466b(AbstractC6464j4 j4Var, AbstractC6464j4 j4Var2, Runnable runnable) {
            super(runnable, null);
            this.f24349a = j4Var2;
            if (runnable == AbstractC6464j4.f24345d) {
                this.f24350b = 0;
            } else {
                this.f24350b = 1;
            }
        }

        @Override // java.util.concurrent.FutureTask, java.util.concurrent.Future
        public synchronized boolean cancel(boolean z) {
            super.cancel(z);
            return true;
        }

        @Override // java.util.concurrent.FutureTask, java.util.concurrent.RunnableFuture, java.lang.Runnable
        public synchronized void run() {
            if (this.f24350b == 1) {
                this.f24350b = 2;
                if (!this.f24349a.mo1540h(this)) {
                    this.f24349a.m1581g(this);
                }
                this.f24350b = 1;
                return;
            }
            super.run();
        }
    }

    public AbstractC6464j4(String str, AbstractC6464j4 j4Var, boolean z) {
        boolean z2 = j4Var == null ? false : j4Var.f24348c;
        this.f24346a = j4Var;
        this.f24347b = z;
        this.f24348c = z2;
    }

    /* renamed from: c */
    public abstract void mo1582c(Runnable runnable);

    /* renamed from: d */
    public void mo1543d(Runnable runnable) {
    }

    /* renamed from: e */
    public abstract Future<Void> mo1542e(Runnable runnable);

    /* renamed from: f */
    public abstract void mo1541f(Runnable runnable);

    /* renamed from: g */
    public final boolean m1581g(Runnable runnable) {
        for (AbstractC6464j4 j4Var = this.f24346a; j4Var != null; j4Var = j4Var.f24346a) {
            if (j4Var.mo1540h(runnable)) {
                return true;
            }
        }
        runnable.run();
        return true;
    }

    /* renamed from: h */
    public abstract boolean mo1540h(Runnable runnable);
}
