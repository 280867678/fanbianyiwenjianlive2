package p006b.p053n.p055b;

import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import p006b.p028g.p034h.C1041c;
import p006b.p028g.p037k.C1082i;

/* renamed from: b.n.b.a */
/* loaded from: classes.dex */
public abstract class AbstractC1235a<D> extends C1238c<D> {

    /* renamed from: j */
    private final Executor f6051j;

    /* renamed from: k */
    volatile AbstractC1235a<D>.RunnableC1236a f6052k;

    /* renamed from: l */
    volatile AbstractC1235a<D>.RunnableC1236a f6053l;

    /* renamed from: m */
    long f6054m;

    /* renamed from: n */
    long f6055n;

    /* renamed from: o */
    Handler f6056o;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.n.b.a$a */
    /* loaded from: classes.dex */
    public final class RunnableC1236a extends AbstractC1242d<Void, Void, D> implements Runnable {

        /* renamed from: k */
        private final CountDownLatch f6057k = new CountDownLatch(1);

        /* renamed from: l */
        boolean f6058l;

        RunnableC1236a() {
        }

        @Override // p006b.p053n.p055b.AbstractC1242d
        /* renamed from: h */
        protected void mo21157h(D d) {
            try {
                AbstractC1235a.this.m21203A(this, d);
            } finally {
                this.f6057k.countDown();
            }
        }

        @Override // p006b.p053n.p055b.AbstractC1242d
        /* renamed from: i */
        protected void mo21156i(D d) {
            try {
                AbstractC1235a.this.m21202B(this, d);
            } finally {
                this.f6057k.countDown();
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p006b.p053n.p055b.AbstractC1242d
        /* renamed from: n */
        public D mo21163b(Void... voidArr) {
            try {
                return (D) AbstractC1235a.this.m21199G();
            } catch (C1041c e) {
                if (!m21159f()) {
                    throw e;
                }
                return null;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f6058l = false;
            AbstractC1235a.this.m21201C();
        }
    }

    public AbstractC1235a(Context context) {
        this(context, AbstractC1242d.f6080c);
    }

    private AbstractC1235a(Context context, Executor executor) {
        super(context);
        this.f6055n = -10000L;
        this.f6051j = executor;
    }

    /* renamed from: A */
    void m21203A(AbstractC1235a<D>.RunnableC1236a runnableC1236a, D d) {
        mo21196F(d);
        if (this.f6053l == runnableC1236a) {
            m21171u();
            this.f6055n = SystemClock.uptimeMillis();
            this.f6053l = null;
            m21187e();
            m21201C();
        }
    }

    /* renamed from: B */
    void m21202B(AbstractC1235a<D>.RunnableC1236a runnableC1236a, D d) {
        if (this.f6052k != runnableC1236a) {
            m21203A(runnableC1236a, d);
        } else if (m21182j()) {
            mo21196F(d);
        } else {
            m21189c();
            this.f6055n = SystemClock.uptimeMillis();
            this.f6052k = null;
            mo21186f(d);
        }
    }

    /* renamed from: C */
    void m21201C() {
        if (this.f6053l != null || this.f6052k == null) {
            return;
        }
        if (this.f6052k.f6058l) {
            this.f6052k.f6058l = false;
            this.f6056o.removeCallbacks(this.f6052k);
        }
        if (this.f6054m <= 0 || SystemClock.uptimeMillis() >= this.f6055n + this.f6054m) {
            this.f6052k.m21162c(this.f6051j, null);
            return;
        }
        this.f6052k.f6058l = true;
        this.f6056o.postAtTime(this.f6052k, this.f6055n + this.f6054m);
    }

    /* renamed from: D */
    public boolean m21200D() {
        return this.f6053l != null;
    }

    /* renamed from: E */
    public abstract D mo21197E();

    /* renamed from: F */
    public abstract void mo21196F(D d);

    /* renamed from: G */
    protected D m21199G() {
        return mo21197E();
    }

    @Override // p006b.p053n.p055b.C1238c
    @Deprecated
    /* renamed from: g */
    public void mo21185g(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.mo21185g(str, fileDescriptor, printWriter, strArr);
        if (this.f6052k != null) {
            printWriter.print(str);
            printWriter.print("mTask=");
            printWriter.print(this.f6052k);
            printWriter.print(" waiting=");
            printWriter.println(this.f6052k.f6058l);
        }
        if (this.f6053l != null) {
            printWriter.print(str);
            printWriter.print("mCancellingTask=");
            printWriter.print(this.f6053l);
            printWriter.print(" waiting=");
            printWriter.println(this.f6053l.f6058l);
        }
        if (this.f6054m != 0) {
            printWriter.print(str);
            printWriter.print("mUpdateThrottle=");
            C1082i.m21847c(this.f6054m, printWriter);
            printWriter.print(" mLastLoadCompleteTime=");
            C1082i.m21848b(this.f6055n, SystemClock.uptimeMillis(), printWriter);
            printWriter.println();
        }
    }

    @Override // p006b.p053n.p055b.C1238c
    /* renamed from: n */
    protected boolean mo21178n() {
        if (this.f6052k != null) {
            if (!this.f6072e) {
                this.f6075h = true;
            }
            if (this.f6053l != null) {
                if (this.f6052k.f6058l) {
                    this.f6052k.f6058l = false;
                    this.f6056o.removeCallbacks(this.f6052k);
                }
                this.f6052k = null;
                return false;
            } else if (this.f6052k.f6058l) {
                this.f6052k.f6058l = false;
                this.f6056o.removeCallbacks(this.f6052k);
                this.f6052k = null;
                return false;
            } else {
                boolean m21164a = this.f6052k.m21164a(false);
                if (m21164a) {
                    this.f6053l = this.f6052k;
                    mo21192z();
                }
                this.f6052k = null;
                return m21164a;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p006b.p053n.p055b.C1238c
    /* renamed from: p */
    public void mo21176p() {
        super.mo21176p();
        m21190b();
        this.f6052k = new RunnableC1236a();
        m21201C();
    }

    /* renamed from: z */
    public void mo21192z() {
    }
}
