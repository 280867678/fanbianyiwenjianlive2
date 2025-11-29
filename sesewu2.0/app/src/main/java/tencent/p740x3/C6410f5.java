package tencent.p740x3;

import java.util.Deque;
import java.util.LinkedList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Future;
import tencent.p740x3.AbstractC6464j4;

/* renamed from: tencent.x3.f5 */
/* loaded from: classes.dex */
public class C6410f5 extends AbstractC6464j4 {

    /* renamed from: e */
    public final Deque<AbstractC6464j4.C6466b> f24231e = new LinkedList();

    /* renamed from: f */
    public AbstractC6464j4.C6466b f24232f;

    /* renamed from: tencent.x3.f5$a */
    /* loaded from: classes.dex */
    public class C6411a extends AbstractC6464j4.C6466b {
        public C6411a(C6410f5 f5Var, C6410f5 f5Var2, AbstractC6464j4 j4Var, Runnable runnable) {
            super(f5Var2, j4Var, runnable);
        }

        @Override // java.util.concurrent.FutureTask
        public final void done() {
            this.f24349a.mo1582c(this);
        }
    }

    public C6410f5(String str, AbstractC6464j4 j4Var, boolean z) {
        super(str, j4Var, z);
    }

    /* renamed from: a */
    private synchronized void m1605a() {
        if (this.f24347b) {
            while (this.f24231e.size() > 0) {
                AbstractC6464j4.C6466b remove = this.f24231e.remove();
                if (!remove.isDone()) {
                    this.f24232f = remove;
                    if (!mo1577i(remove)) {
                        this.f24232f = null;
                        this.f24231e.addFirst(remove);
                        return;
                    }
                }
            }
        } else if (this.f24232f == null && this.f24231e.size() > 0) {
            AbstractC6464j4.C6466b remove2 = this.f24231e.remove();
            if (!remove2.isDone()) {
                this.f24232f = remove2;
                if (!mo1577i(remove2)) {
                    this.f24232f = null;
                    this.f24231e.addFirst(remove2);
                }
            }
        }
    }

    @Override // tencent.p740x3.AbstractC6464j4
    /* renamed from: c */
    public void mo1582c(Runnable runnable) {
        synchronized (this) {
            if (this.f24232f == runnable) {
                this.f24232f = null;
            }
        }
        m1605a();
    }

    @Override // tencent.p740x3.AbstractC6464j4
    /* renamed from: e */
    public Future<Void> mo1542e(Runnable runnable) {
        AbstractC6464j4.C6466b bVar;
        if (runnable instanceof AbstractC6464j4.C6466b) {
            bVar = (AbstractC6464j4.C6466b) runnable;
        } else {
            bVar = new C6411a(this, this, this, runnable);
        }
        synchronized (this) {
            this.f24231e.add(bVar);
            m1605a();
        }
        return bVar;
    }

    @Override // tencent.p740x3.AbstractC6464j4
    /* renamed from: f */
    public void mo1541f(Runnable runnable) {
        AbstractC6464j4.C6466b bVar = new AbstractC6464j4.C6466b(this, this, AbstractC6464j4.f24345d);
        synchronized (this) {
            this.f24231e.add(bVar);
            m1605a();
        }
        if (this.f24348c) {
            for (AbstractC6464j4 j4Var = this.f24346a; j4Var != null; j4Var = j4Var.f24346a) {
                j4Var.mo1543d(bVar);
            }
        }
        while (!bVar.isDone()) {
            try {
                bVar.get();
            } catch (CancellationException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
        if (!mo1540h(runnable)) {
            m1581g(runnable);
        }
        mo1582c(bVar);
    }

    @Override // tencent.p740x3.AbstractC6464j4
    /* renamed from: h */
    public boolean mo1540h(Runnable runnable) {
        return false;
    }

    /* renamed from: i */
    public boolean mo1577i(AbstractC6464j4.C6466b bVar) {
        AbstractC6464j4 j4Var = this.f24346a;
        if (j4Var == null) {
            return true;
        }
        j4Var.mo1542e(bVar);
        return true;
    }
}
