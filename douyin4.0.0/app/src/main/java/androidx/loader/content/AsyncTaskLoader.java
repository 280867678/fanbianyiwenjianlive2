package androidx.loader.content;

import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.p032h.TimeUtils;
import androidx.core.p033os.OperationCanceledException;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;

/* renamed from: androidx.loader.content.a */
/* loaded from: classes.dex */
public abstract class AsyncTaskLoader<D> extends Loader<D> {

    /* renamed from: a */
    static final String f7068a = "AsyncTaskLoader";

    /* renamed from: b */
    static final boolean f7069b = false;

    /* renamed from: c */
    volatile AsyncTaskLoader<D>.RunnableC0844a f7070c;

    /* renamed from: d */
    volatile AsyncTaskLoader<D>.RunnableC0844a f7071d;

    /* renamed from: e */
    long f7072e;

    /* renamed from: f */
    long f7073f;

    /* renamed from: g */
    Handler f7074g;

    /* renamed from: h */
    private final Executor f7075h;

    /* renamed from: a */
    public void mo37036a(@Nullable D d) {
    }

    @Nullable
    /* renamed from: d */
    public abstract D mo37030d();

    /* renamed from: f */
    public void mo37029f() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AsyncTaskLoader.java */
    /* renamed from: androidx.loader.content.a$a */
    /* loaded from: classes.dex */
    public final class RunnableC0844a extends ModernAsyncTask<Void, Void, D> implements Runnable {

        /* renamed from: a */
        boolean f7076a;

        /* renamed from: f */
        private final CountDownLatch f7078f = new CountDownLatch(1);

        RunnableC0844a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public D mo37041a(Void... voidArr) {
            try {
                return (D) AsyncTaskLoader.this.m37046e();
            } catch (OperationCanceledException e) {
                if (m37053e()) {
                    return null;
                }
                throw e;
            }
        }

        @Override // androidx.loader.content.ModernAsyncTask
        /* renamed from: a */
        protected void mo37042a(D d) {
            try {
                AsyncTaskLoader.this.m37048b(this, d);
            } finally {
                this.f7078f.countDown();
            }
        }

        @Override // androidx.loader.content.ModernAsyncTask
        /* renamed from: b */
        protected void mo37039b(D d) {
            try {
                AsyncTaskLoader.this.m37049a((AsyncTaskLoader<RunnableC0844a>.RunnableC0844a) this, (RunnableC0844a) d);
            } finally {
                this.f7078f.countDown();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f7076a = false;
            AsyncTaskLoader.this.m37047c();
        }

        /* renamed from: a */
        public void m37043a() {
            try {
                this.f7078f.await();
            } catch (InterruptedException unused) {
            }
        }
    }

    public AsyncTaskLoader(@NonNull Context context) {
        this(context, ModernAsyncTask.f7046c);
    }

    private AsyncTaskLoader(@NonNull Context context, @NonNull Executor executor) {
        super(context);
        this.f7073f = -10000L;
        this.f7075h = executor;
    }

    /* renamed from: a */
    public void m37050a(long j) {
        this.f7072e = j;
        if (j != 0) {
            this.f7074g = new Handler();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.loader.content.Loader
    /* renamed from: a */
    public void mo37014a() {
        super.mo37014a();
        m36995y();
        this.f7070c = new RunnableC0844a();
        m37047c();
    }

    @Override // androidx.loader.content.Loader
    /* renamed from: b */
    protected boolean mo37009b() {
        if (this.f7070c == null) {
            return false;
        }
        if (!this.f7091t) {
            this.f7094w = true;
        }
        if (this.f7071d != null) {
            if (this.f7070c.f7076a) {
                this.f7070c.f7076a = false;
                this.f7074g.removeCallbacks(this.f7070c);
            }
            this.f7070c = null;
            return false;
        } else if (this.f7070c.f7076a) {
            this.f7070c.f7076a = false;
            this.f7074g.removeCallbacks(this.f7070c);
            this.f7070c = null;
            return false;
        } else {
            boolean a = this.f7070c.m37062a(false);
            if (a) {
                this.f7071d = this.f7070c;
                mo37029f();
            }
            this.f7070c = null;
            return a;
        }
    }

    /* renamed from: c */
    void m37047c() {
        if (this.f7071d == null && this.f7070c != null) {
            if (this.f7070c.f7076a) {
                this.f7070c.f7076a = false;
                this.f7074g.removeCallbacks(this.f7070c);
            }
            if (this.f7072e <= 0 || SystemClock.uptimeMillis() >= this.f7073f + this.f7072e) {
                this.f7070c.m37063a(this.f7075h, (Object[]) null);
                return;
            }
            this.f7070c.f7076a = true;
            this.f7074g.postAtTime(this.f7070c, this.f7073f + this.f7072e);
        }
    }

    /* renamed from: a */
    void m37049a(AsyncTaskLoader<D>.RunnableC0844a aVar, D d) {
        mo37036a((AsyncTaskLoader<D>) d);
        if (this.f7071d == aVar) {
            m37016G();
            this.f7073f = SystemClock.uptimeMillis();
            this.f7071d = null;
            m37002r();
            m37047c();
        }
    }

    /* renamed from: b */
    void m37048b(AsyncTaskLoader<D>.RunnableC0844a aVar, D d) {
        if (this.f7070c != aVar) {
            m37049a((AsyncTaskLoader<AsyncTaskLoader<D>.RunnableC0844a>.RunnableC0844a) aVar, (AsyncTaskLoader<D>.RunnableC0844a) d);
        } else if (m36998v()) {
            mo37036a((AsyncTaskLoader<D>) d);
        } else {
            m37017F();
            this.f7073f = SystemClock.uptimeMillis();
            this.f7070c = null;
            mo37007b((AsyncTaskLoader<D>) d);
        }
    }

    @Nullable
    /* renamed from: e */
    protected D m37046e() {
        return mo37030d();
    }

    /* renamed from: g */
    public boolean m37045g() {
        return this.f7071d != null;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: h */
    public void m37044h() {
        AsyncTaskLoader<D>.RunnableC0844a aVar = this.f7070c;
        if (aVar != null) {
            aVar.m37043a();
        }
    }

    @Override // androidx.loader.content.Loader
    @Deprecated
    /* renamed from: a */
    public void mo37010a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.mo37010a(str, fileDescriptor, printWriter, strArr);
        if (this.f7070c != null) {
            printWriter.print(str);
            printWriter.print("mTask=");
            printWriter.print(this.f7070c);
            printWriter.print(" waiting=");
            printWriter.println(this.f7070c.f7076a);
        }
        if (this.f7071d != null) {
            printWriter.print(str);
            printWriter.print("mCancellingTask=");
            printWriter.print(this.f7071d);
            printWriter.print(" waiting=");
            printWriter.println(this.f7071d.f7076a);
        }
        if (this.f7072e != 0) {
            printWriter.print(str);
            printWriter.print("mUpdateThrottle=");
            TimeUtils.m39328a(this.f7072e, printWriter);
            printWriter.print(" mLastLoadCompleteTime=");
            TimeUtils.m39329a(this.f7073f, SystemClock.uptimeMillis(), printWriter);
            printWriter.println();
        }
    }
}
