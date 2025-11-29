package p006b.p053n.p055b;

import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import p006b.p028g.p034h.C1049c;
import p006b.p028g.p037k.C1090i;

/* renamed from: b.n.b.a */
/* loaded from: classes.dex */
public abstract class AbstractC1243a<D> extends C1246c<D> {

    /* renamed from: j */
    private final Executor f6036j;

    /* renamed from: k */
    volatile AbstractC1243a<D>.RunnableC1244a f6037k;

    /* renamed from: l */
    volatile AbstractC1243a<D>.RunnableC1244a f6038l;

    /* renamed from: m */
    long f6039m;

    /* renamed from: n */
    long f6040n;

    /* renamed from: o */
    Handler f6041o;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.n.b.a$a */
    /* loaded from: classes.dex */
    public final class RunnableC1244a extends AbstractC1250d<Void, Void, D> implements Runnable {

        /* renamed from: k */
        private final CountDownLatch f6042k = new CountDownLatch(1);

        /* renamed from: l */
        boolean f6043l;

        RunnableC1244a() {
        }

        @Override // p006b.p053n.p055b.AbstractC1250d
        /* renamed from: h */
        protected void mo22202h(D d) {
            try {
                AbstractC1243a.this.m22248A(this, d);
            } finally {
                this.f6042k.countDown();
            }
        }

        @Override // p006b.p053n.p055b.AbstractC1250d
        /* renamed from: i */
        protected void mo22201i(D d) {
            try {
                AbstractC1243a.this.m22247B(this, d);
            } finally {
                this.f6042k.countDown();
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p006b.p053n.p055b.AbstractC1250d
        /* renamed from: n */
        public D mo22208b(Void... voidArr) {
            try {
                return (D) AbstractC1243a.this.m22244G();
            } catch (C1049c e) {
                if (!m22204f()) {
                    throw e;
                }
                return null;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f6043l = false;
            AbstractC1243a.this.m22246C();
        }
    }

    public AbstractC1243a(Context context) {
        this(context, AbstractC1250d.f6065c);
    }

    private AbstractC1243a(Context context, Executor executor) {
        super(context);
        this.f6040n = -10000L;
        this.f6036j = executor;
    }

    /* renamed from: A */
    void m22248A(AbstractC1243a<D>.RunnableC1244a runnableC1244a, D d) {
        mo22241F(d);
        if (this.f6038l == runnableC1244a) {
            m22216u();
            this.f6040n = SystemClock.uptimeMillis();
            this.f6038l = null;
            m22232e();
            m22246C();
        }
    }

    /* renamed from: B */
    void m22247B(AbstractC1243a<D>.RunnableC1244a runnableC1244a, D d) {
        if (this.f6037k != runnableC1244a) {
            m22248A(runnableC1244a, d);
        } else if (m22227j()) {
            mo22241F(d);
        } else {
            m22234c();
            this.f6040n = SystemClock.uptimeMillis();
            this.f6037k = null;
            mo22231f(d);
        }
    }

    /* renamed from: C */
    void m22246C() {
        if (this.f6038l != null || this.f6037k == null) {
            return;
        }
        if (this.f6037k.f6043l) {
            this.f6037k.f6043l = false;
            this.f6041o.removeCallbacks(this.f6037k);
        }
        if (this.f6039m <= 0 || SystemClock.uptimeMillis() >= this.f6040n + this.f6039m) {
            this.f6037k.m22207c(this.f6036j, null);
            return;
        }
        this.f6037k.f6043l = true;
        this.f6041o.postAtTime(this.f6037k, this.f6040n + this.f6039m);
    }

    /* renamed from: D */
    public boolean m22245D() {
        return this.f6038l != null;
    }

    /* renamed from: E */
    public abstract D mo22242E();

    /* renamed from: F */
    public abstract void mo22241F(D d);

    /* renamed from: G */
    protected D m22244G() {
        return mo22242E();
    }

    @Override // p006b.p053n.p055b.C1246c
    @Deprecated
    /* renamed from: g */
    public void mo22230g(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.mo22230g(str, fileDescriptor, printWriter, strArr);
        if (this.f6037k != null) {
            printWriter.print(str);
            printWriter.print("mTask=");
            printWriter.print(this.f6037k);
            printWriter.print(" waiting=");
            printWriter.println(this.f6037k.f6043l);
        }
        if (this.f6038l != null) {
            printWriter.print(str);
            printWriter.print("mCancellingTask=");
            printWriter.print(this.f6038l);
            printWriter.print(" waiting=");
            printWriter.println(this.f6038l.f6043l);
        }
        if (this.f6039m != 0) {
            printWriter.print(str);
            printWriter.print("mUpdateThrottle=");
            C1090i.m22892c(this.f6039m, printWriter);
            printWriter.print(" mLastLoadCompleteTime=");
            C1090i.m22893b(this.f6040n, SystemClock.uptimeMillis(), printWriter);
            printWriter.println();
        }
    }

    @Override // p006b.p053n.p055b.C1246c
    /* renamed from: n */
    protected boolean mo22223n() {
        if (this.f6037k != null) {
            if (!this.f6057e) {
                this.f6060h = true;
            }
            if (this.f6038l != null) {
                if (this.f6037k.f6043l) {
                    this.f6037k.f6043l = false;
                    this.f6041o.removeCallbacks(this.f6037k);
                }
                this.f6037k = null;
                return false;
            } else if (this.f6037k.f6043l) {
                this.f6037k.f6043l = false;
                this.f6041o.removeCallbacks(this.f6037k);
                this.f6037k = null;
                return false;
            } else {
                boolean m22209a = this.f6037k.m22209a(false);
                if (m22209a) {
                    this.f6038l = this.f6037k;
                    mo22237z();
                }
                this.f6037k = null;
                return m22209a;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p006b.p053n.p055b.C1246c
    /* renamed from: p */
    public void mo22221p() {
        super.mo22221p();
        m22235b();
        this.f6037k = new RunnableC1244a();
        m22246C();
    }

    /* renamed from: z */
    public void mo22237z() {
    }
}
