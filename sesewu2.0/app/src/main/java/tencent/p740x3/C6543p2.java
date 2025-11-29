package tencent.p740x3;

import java.util.concurrent.Future;
import tencent.p740x3.AbstractC6464j4;

/* renamed from: tencent.x3.p2 */
/* loaded from: classes.dex */
public class C6543p2 extends C6410f5 {

    /* renamed from: h */
    public static final ThreadLocal<C6543p2> f24534h = new ThreadLocal<>();

    /* renamed from: g */
    public Thread f24535g;

    public C6543p2(String str, AbstractC6464j4 j4Var) {
        super(str, j4Var, false);
    }

    @Override // tencent.p740x3.AbstractC6464j4
    /* renamed from: d */
    public void mo1543d(Runnable runnable) {
        if (Thread.currentThread() == this.f24535g) {
            ((AbstractC6464j4.C6466b) runnable).run();
        }
    }

    @Override // tencent.p740x3.C6410f5, tencent.p740x3.AbstractC6464j4
    /* renamed from: e */
    public Future<Void> mo1542e(Runnable runnable) {
        return super.mo1542e(runnable);
    }

    @Override // tencent.p740x3.C6410f5, tencent.p740x3.AbstractC6464j4
    /* renamed from: f */
    public void mo1541f(Runnable runnable) {
        synchronized (this) {
            if (this.f24535g == Thread.currentThread()) {
                if (runnable instanceof AbstractC6464j4.C6466b) {
                    AbstractC6464j4 j4Var = this.f24346a;
                    if (j4Var != null) {
                        j4Var.mo1541f(runnable);
                    }
                } else {
                    runnable.run();
                }
                return;
            }
            super.mo1541f(runnable);
        }
    }

    @Override // tencent.p740x3.C6410f5, tencent.p740x3.AbstractC6464j4
    /* renamed from: h */
    public boolean mo1540h(Runnable runnable) {
        ThreadLocal<C6543p2> threadLocal;
        C6543p2 p2Var;
        Thread thread;
        synchronized (this) {
            threadLocal = f24534h;
            p2Var = threadLocal.get();
            threadLocal.set(this);
            thread = this.f24535g;
            this.f24535g = Thread.currentThread();
        }
        try {
            m1581g(runnable);
            synchronized (this) {
                this.f24535g = thread;
                threadLocal.set(p2Var);
            }
            return true;
        } catch (Throwable th) {
            synchronized (this) {
                this.f24535g = thread;
                f24534h.set(p2Var);
                throw th;
            }
        }
    }
}
