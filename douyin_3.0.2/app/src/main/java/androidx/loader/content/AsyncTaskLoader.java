package androidx.loader.content;

import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.p029h.TimeUtils;
import androidx.core.p030os.OperationCanceledException;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;

/* renamed from: androidx.loader.content.a */
/* loaded from: classes.dex */
public abstract class AsyncTaskLoader<D> extends Loader<D> {

    /* renamed from: a */
    static final String f5625a = "AsyncTaskLoader";

    /* renamed from: b */
    static final boolean f5626b = false;

    /* renamed from: c */
    volatile AsyncTaskLoader<D>.RunnableC0718a f5627c;

    /* renamed from: d */
    volatile AsyncTaskLoader<D>.RunnableC0718a f5628d;

    /* renamed from: e */
    long f5629e;

    /* renamed from: f */
    long f5630f;

    /* renamed from: g */
    Handler f5631g;

    /* renamed from: h */
    private final Executor f5632h;

    /* renamed from: a */
    public void mo33338a(@Nullable D d) {
    }

    @Nullable
    /* renamed from: d */
    public abstract D mo33332d();

    /* renamed from: f */
    public void mo33331f() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AsyncTaskLoader.java */
    /* renamed from: androidx.loader.content.a$a */
    /* loaded from: classes.dex */
    public final class RunnableC0718a extends ModernAsyncTask<Void, Void, D> implements Runnable {

        /* renamed from: a */
        boolean f5633a;

        /* renamed from: f */
        private final CountDownLatch f5635f = new CountDownLatch(1);

        RunnableC0718a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public D mo33343a(Void... voidArr) {
            try {
                return (D) AsyncTaskLoader.this.m33348e();
            } catch (OperationCanceledException e) {
                if (m33355e()) {
                    return null;
                }
                throw e;
            }
        }

        @Override // androidx.loader.content.ModernAsyncTask
        /* renamed from: a */
        protected void mo33344a(D d) {
            try {
                AsyncTaskLoader.this.m33350b(this, d);
            } finally {
                this.f5635f.countDown();
            }
        }

        @Override // androidx.loader.content.ModernAsyncTask
        /* renamed from: b */
        protected void mo33341b(D d) {
            try {
                AsyncTaskLoader.this.m33351a((AsyncTaskLoader<RunnableC0718a>.RunnableC0718a) this, (RunnableC0718a) d);
            } finally {
                this.f5635f.countDown();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f5633a = false;
            AsyncTaskLoader.this.m33349c();
        }

        /* renamed from: a */
        public void m33345a() {
            try {
                this.f5635f.await();
            } catch (InterruptedException unused) {
            }
        }
    }

    public AsyncTaskLoader(@NonNull Context context) {
        this(context, ModernAsyncTask.f5603c);
    }

    private AsyncTaskLoader(@NonNull Context context, @NonNull Executor executor) {
        super(context);
        this.f5630f = -10000L;
        this.f5632h = executor;
    }

    /* renamed from: a */
    public void m33352a(long j) {
        this.f5629e = j;
        if (j != 0) {
            this.f5631g = new Handler();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.loader.content.Loader
    /* renamed from: a */
    public void mo33316a() {
        super.mo33316a();
        m33297y();
        this.f5627c = new RunnableC0718a();
        m33349c();
    }

    @Override // androidx.loader.content.Loader
    /* renamed from: b */
    protected boolean mo33311b() {
        if (this.f5627c == null) {
            return false;
        }
        if (!this.f5648t) {
            this.f5651w = true;
        }
        if (this.f5628d != null) {
            if (this.f5627c.f5633a) {
                this.f5627c.f5633a = false;
                this.f5631g.removeCallbacks(this.f5627c);
            }
            this.f5627c = null;
            return false;
        } else if (this.f5627c.f5633a) {
            this.f5627c.f5633a = false;
            this.f5631g.removeCallbacks(this.f5627c);
            this.f5627c = null;
            return false;
        } else {
            boolean a = this.f5627c.m33364a(false);
            if (a) {
                this.f5628d = this.f5627c;
                mo33331f();
            }
            this.f5627c = null;
            return a;
        }
    }

    /* renamed from: c */
    void m33349c() {
        if (this.f5628d == null && this.f5627c != null) {
            if (this.f5627c.f5633a) {
                this.f5627c.f5633a = false;
                this.f5631g.removeCallbacks(this.f5627c);
            }
            if (this.f5629e <= 0 || SystemClock.uptimeMillis() >= this.f5630f + this.f5629e) {
                this.f5627c.m33365a(this.f5632h, (Object[]) null);
                return;
            }
            this.f5627c.f5633a = true;
            this.f5631g.postAtTime(this.f5627c, this.f5630f + this.f5629e);
        }
    }

    /* renamed from: a */
    void m33351a(AsyncTaskLoader<D>.RunnableC0718a aVar, D d) {
        mo33338a((AsyncTaskLoader<D>) d);
        if (this.f5628d == aVar) {
            m33318G();
            this.f5630f = SystemClock.uptimeMillis();
            this.f5628d = null;
            m33304r();
            m33349c();
        }
    }

    /* renamed from: b */
    void m33350b(AsyncTaskLoader<D>.RunnableC0718a aVar, D d) {
        if (this.f5627c != aVar) {
            m33351a((AsyncTaskLoader<AsyncTaskLoader<D>.RunnableC0718a>.RunnableC0718a) aVar, (AsyncTaskLoader<D>.RunnableC0718a) d);
        } else if (m33300v()) {
            mo33338a((AsyncTaskLoader<D>) d);
        } else {
            m33319F();
            this.f5630f = SystemClock.uptimeMillis();
            this.f5627c = null;
            mo33309b((AsyncTaskLoader<D>) d);
        }
    }

    @Nullable
    /* renamed from: e */
    protected D m33348e() {
        return mo33332d();
    }

    /* renamed from: g */
    public boolean m33347g() {
        return this.f5628d != null;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: h */
    public void m33346h() {
        AsyncTaskLoader<D>.RunnableC0718a aVar = this.f5627c;
        if (aVar != null) {
            aVar.m33345a();
        }
    }

    @Override // androidx.loader.content.Loader
    @Deprecated
    /* renamed from: a */
    public void mo33312a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.mo33312a(str, fileDescriptor, printWriter, strArr);
        if (this.f5627c != null) {
            printWriter.print(str);
            printWriter.print("mTask=");
            printWriter.print(this.f5627c);
            printWriter.print(" waiting=");
            printWriter.println(this.f5627c.f5633a);
        }
        if (this.f5628d != null) {
            printWriter.print(str);
            printWriter.print("mCancellingTask=");
            printWriter.print(this.f5628d);
            printWriter.print(" waiting=");
            printWriter.println(this.f5628d.f5633a);
        }
        if (this.f5629e != 0) {
            printWriter.print(str);
            printWriter.print("mUpdateThrottle=");
            TimeUtils.m35554a(this.f5629e, printWriter);
            printWriter.print(" mLastLoadCompleteTime=");
            TimeUtils.m35555a(this.f5630f, SystemClock.uptimeMillis(), printWriter);
            printWriter.println();
        }
    }
}
