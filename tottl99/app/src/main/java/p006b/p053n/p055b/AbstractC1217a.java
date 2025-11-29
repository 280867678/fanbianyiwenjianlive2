package p006b.p053n.p055b;

import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import p006b.p028g.p034h.C1023c;
import p006b.p028g.p037k.C1064i;

/* renamed from: b.n.b.a */
/* loaded from: classes.dex */
public abstract class AbstractC1217a<D> extends C1220c<D> {

    /* renamed from: j */
    private final Executor f6045j;

    /* renamed from: k */
    volatile AbstractC1217a<D>.RunnableC1218a f6046k;

    /* renamed from: l */
    volatile AbstractC1217a<D>.RunnableC1218a f6047l;

    /* renamed from: m */
    long f6048m;

    /* renamed from: n */
    long f6049n;

    /* renamed from: o */
    Handler f6050o;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.n.b.a$a */
    /* loaded from: classes.dex */
    public final class RunnableC1218a extends AbstractC1224d<Void, Void, D> implements Runnable {

        /* renamed from: k */
        private final CountDownLatch f6051k = new CountDownLatch(1);

        /* renamed from: l */
        boolean f6052l;

        RunnableC1218a() {
        }

        @Override // p006b.p053n.p055b.AbstractC1224d
        /* renamed from: h */
        protected void mo6316h(D d) {
            try {
                AbstractC1217a.this.mo6304A(this, d);
            } finally {
                this.f6051k.countDown();
            }
        }

        @Override // p006b.p053n.p055b.AbstractC1224d
        /* renamed from: i */
        protected void mo6317i(D d) {
            try {
                AbstractC1217a.this.mo6305B(this, d);
            } finally {
                this.f6051k.countDown();
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p006b.p053n.p055b.AbstractC1224d
        /* renamed from: n */
        public D mo6315b(Void... voidArr) {
            try {
                return (D) AbstractC1217a.this.mo6310G();
            } catch (C1023c e) {
                if (!mo6352f()) {
                    throw e;
                }
                return null;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f6052l = false;
            AbstractC1217a.this.mo6306C();
        }
    }

    public AbstractC1217a(Context context) {
        this(context, AbstractC1224d.f6074c);
    }

    private AbstractC1217a(Context context, Executor executor) {
        super(context);
        this.f6049n = -10000L;
        this.f6045j = executor;
    }

    /* renamed from: A */
    void mo6304A(AbstractC1217a<D>.RunnableC1218a runnableC1218a, D d) {
        mo6309F(d);
        if (this.f6047l == runnableC1218a) {
            mo6341u();
            this.f6049n = SystemClock.uptimeMillis();
            this.f6047l = null;
            mo6331e();
            mo6306C();
        }
    }

    /* renamed from: B */
    void mo6305B(AbstractC1217a<D>.RunnableC1218a runnableC1218a, D d) {
        if (this.f6046k != runnableC1218a) {
            mo6304A(runnableC1218a, d);
        } else if (mo6334j()) {
            mo6309F(d);
        } else {
            mo6329c();
            this.f6049n = SystemClock.uptimeMillis();
            this.f6046k = null;
            mo6323f(d);
        }
    }

    /* renamed from: C */
    void mo6306C() {
        if (this.f6047l != null || this.f6046k == null) {
            return;
        }
        if (this.f6046k.f6052l) {
            this.f6046k.f6052l = false;
            this.f6050o.removeCallbacks(this.f6046k);
        }
        if (this.f6048m <= 0 || SystemClock.uptimeMillis() >= this.f6049n + this.f6048m) {
            this.f6046k.mo6350c(this.f6045j, null);
            return;
        }
        this.f6046k.f6052l = true;
        this.f6050o.postAtTime(this.f6046k, this.f6049n + this.f6048m);
    }

    /* renamed from: D */
    public boolean mo6307D() {
        return this.f6047l != null;
    }

    /* renamed from: E */
    public abstract D mo6308E();

    /* renamed from: F */
    public abstract void mo6309F(D d);

    /* renamed from: G */
    protected D mo6310G() {
        return mo6308E();
    }

    @Override // p006b.p053n.p055b.C1220c
    @Deprecated
    /* renamed from: g */
    public void mo6311g(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.mo6311g(str, fileDescriptor, printWriter, strArr);
        if (this.f6046k != null) {
            printWriter.print(str);
            printWriter.print("mTask=");
            printWriter.print(this.f6046k);
            printWriter.print(" waiting=");
            printWriter.println(this.f6046k.f6052l);
        }
        if (this.f6047l != null) {
            printWriter.print(str);
            printWriter.print("mCancellingTask=");
            printWriter.print(this.f6047l);
            printWriter.print(" waiting=");
            printWriter.println(this.f6047l.f6052l);
        }
        if (this.f6048m != 0) {
            printWriter.print(str);
            printWriter.print("mUpdateThrottle=");
            C1064i.m5969c(this.f6048m, printWriter);
            printWriter.print(" mLastLoadCompleteTime=");
            C1064i.m5968b(this.f6049n, SystemClock.uptimeMillis(), printWriter);
            printWriter.println();
        }
    }

    @Override // p006b.p053n.p055b.C1220c
    /* renamed from: n */
    protected boolean mo6312n() {
        if (this.f6046k != null) {
            if (!this.f6066e) {
                this.f6069h = true;
            }
            if (this.f6047l != null) {
                if (this.f6046k.f6052l) {
                    this.f6046k.f6052l = false;
                    this.f6050o.removeCallbacks(this.f6046k);
                }
                this.f6046k = null;
                return false;
            } else if (this.f6046k.f6052l) {
                this.f6046k.f6052l = false;
                this.f6050o.removeCallbacks(this.f6046k);
                this.f6046k = null;
                return false;
            } else {
                boolean mo6349a = this.f6046k.mo6349a(false);
                if (mo6349a) {
                    this.f6047l = this.f6046k;
                    mo6314z();
                }
                this.f6046k = null;
                return mo6349a;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p006b.p053n.p055b.C1220c
    /* renamed from: p */
    public void mo6313p() {
        super.mo6313p();
        mo6328b();
        this.f6046k = new RunnableC1218a();
        mo6306C();
    }

    /* renamed from: z */
    public void mo6314z() {
    }
}
