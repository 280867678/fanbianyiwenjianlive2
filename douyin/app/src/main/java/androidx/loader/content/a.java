package androidx.loader.content;

import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.i.l;
import androidx.core.os.OperationCanceledException;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;

/* compiled from: AsyncTaskLoader.java */
/* loaded from: classes.dex */
public abstract class a<D> extends c<D> {
    static final String p = "AsyncTaskLoader";
    static final boolean q = false;
    private final Executor j;
    volatile a<D>.RunnableC0045a k;
    volatile a<D>.RunnableC0045a l;
    long m;
    long n;
    Handler o;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AsyncTaskLoader.java */
    /* renamed from: androidx.loader.content.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public final class RunnableC0045a extends ModernAsyncTask<Void, Void, D> implements Runnable {
        private final CountDownLatch E0 = new CountDownLatch(1);
        boolean F0;

        RunnableC0045a() {
        }

        @Override // androidx.loader.content.ModernAsyncTask
        protected void b(D d2) {
            try {
                a.this.a((a<RunnableC0045a>.RunnableC0045a) this, (RunnableC0045a) d2);
            } finally {
                this.E0.countDown();
            }
        }

        @Override // androidx.loader.content.ModernAsyncTask
        protected void c(D d2) {
            try {
                a.this.b(this, d2);
            } finally {
                this.E0.countDown();
            }
        }

        public void f() {
            try {
                this.E0.await();
            } catch (InterruptedException unused) {
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.F0 = false;
            a.this.x();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public D a(Void... voidArr) {
            try {
                return (D) a.this.A();
            } catch (OperationCanceledException e) {
                if (c()) {
                    return null;
                }
                throw e;
            }
        }
    }

    public a(@NonNull Context context) {
        this(context, ModernAsyncTask.z0);
    }

    @Nullable
    protected D A() {
        return z();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void B() {
        a<D>.RunnableC0045a aVar = this.k;
        if (aVar != null) {
            aVar.f();
        }
    }

    public void a(long j) {
        this.m = j;
        if (j != 0) {
            this.o = new Handler();
        }
    }

    void b(a<D>.RunnableC0045a aVar, D d2) {
        if (this.k != aVar) {
            a((a<a<D>.RunnableC0045a>.RunnableC0045a) aVar, (a<D>.RunnableC0045a) d2);
        } else if (h()) {
            c(d2);
        } else {
            c();
            this.n = SystemClock.uptimeMillis();
            this.k = null;
            b((a<D>) d2);
        }
    }

    public void c(@Nullable D d2) {
    }

    @Override // androidx.loader.content.c
    protected boolean l() {
        if (this.k == null) {
            return false;
        }
        if (!this.e) {
            this.h = true;
        }
        if (this.l != null) {
            if (this.k.F0) {
                this.k.F0 = false;
                this.o.removeCallbacks(this.k);
            }
            this.k = null;
            return false;
        } else if (this.k.F0) {
            this.k.F0 = false;
            this.o.removeCallbacks(this.k);
            this.k = null;
            return false;
        } else {
            boolean a2 = this.k.a(false);
            if (a2) {
                this.l = this.k;
                w();
            }
            this.k = null;
            return a2;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.loader.content.c
    public void n() {
        super.n();
        b();
        this.k = new RunnableC0045a();
        x();
    }

    public void w() {
    }

    void x() {
        if (this.l == null && this.k != null) {
            if (this.k.F0) {
                this.k.F0 = false;
                this.o.removeCallbacks(this.k);
            }
            if (this.m <= 0 || SystemClock.uptimeMillis() >= this.n + this.m) {
                this.k.a(this.j, (Object[]) null);
                return;
            }
            this.k.F0 = true;
            this.o.postAtTime(this.k, this.n + this.m);
        }
    }

    public boolean y() {
        return this.l != null;
    }

    @Nullable
    public abstract D z();

    private a(@NonNull Context context, @NonNull Executor executor) {
        super(context);
        this.n = -10000L;
        this.j = executor;
    }

    void a(a<D>.RunnableC0045a aVar, D d2) {
        c(d2);
        if (this.l == aVar) {
            s();
            this.n = SystemClock.uptimeMillis();
            this.l = null;
            d();
            x();
        }
    }

    @Override // androidx.loader.content.c
    @Deprecated
    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.a(str, fileDescriptor, printWriter, strArr);
        if (this.k != null) {
            printWriter.print(str);
            printWriter.print("mTask=");
            printWriter.print(this.k);
            printWriter.print(" waiting=");
            printWriter.println(this.k.F0);
        }
        if (this.l != null) {
            printWriter.print(str);
            printWriter.print("mCancellingTask=");
            printWriter.print(this.l);
            printWriter.print(" waiting=");
            printWriter.println(this.l.F0);
        }
        if (this.m != 0) {
            printWriter.print(str);
            printWriter.print("mUpdateThrottle=");
            l.a(this.m, printWriter);
            printWriter.print(" mLastLoadCompleteTime=");
            l.a(this.n, SystemClock.uptimeMillis(), printWriter);
            printWriter.println();
        }
    }
}
