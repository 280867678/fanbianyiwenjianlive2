package androidx.loader.content;

import android.os.Handler;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import androidx.core.p007os.OperationCanceledException;
import androidx.core.util.TimeUtils;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public abstract class AsyncTaskLoader<D> extends Loader<D> {

    /* renamed from: j */
    public final Executor f4701j;

    /* renamed from: k */
    public volatile AsyncTaskLoader<D>.LoadTask f4702k;

    /* renamed from: l */
    public volatile AsyncTaskLoader<D>.LoadTask f4703l;

    /* renamed from: m */
    public long f4704m;

    /* renamed from: n */
    public long f4705n;

    /* renamed from: o */
    public Handler f4706o;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public final class LoadTask extends ModernAsyncTask<Void, Void, D> implements Runnable {

        /* renamed from: k */
        public final CountDownLatch f4707k = new CountDownLatch(1);

        /* renamed from: l */
        public boolean f4708l;

        public LoadTask() {
        }

        @Override // androidx.loader.content.ModernAsyncTask
        /* renamed from: b */
        public void mo38106b(D d) {
            try {
                AsyncTaskLoader.this.m38150a(this, d);
            } finally {
                this.f4707k.countDown();
            }
        }

        @Override // androidx.loader.content.ModernAsyncTask
        /* renamed from: c */
        public void mo38103c(D d) {
            try {
                AsyncTaskLoader.this.m38149b(this, d);
            } finally {
                this.f4707k.countDown();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f4708l = false;
            AsyncTaskLoader.this.m38148w();
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public D mo38108a(Void... voidArr) {
            try {
                return (D) AsyncTaskLoader.this.m38146z();
            } catch (OperationCanceledException e) {
                if (m38107b()) {
                    return null;
                }
                throw e;
            }
        }
    }

    /* renamed from: a */
    public void m38150a(AsyncTaskLoader<D>.LoadTask loadTask, D d) {
        mo38142c(d);
        if (this.f4703l == loadTask) {
            m38118r();
            this.f4705n = SystemClock.uptimeMillis();
            this.f4703l = null;
            m38132d();
            m38148w();
        }
    }

    /* renamed from: b */
    public void m38149b(AsyncTaskLoader<D>.LoadTask loadTask, D d) {
        if (this.f4702k != loadTask) {
            m38150a(loadTask, d);
        } else if (m38129g()) {
            mo38142c(d);
        } else {
            m38133c();
            this.f4705n = SystemClock.uptimeMillis();
            this.f4702k = null;
            mo38134b(d);
        }
    }

    /* renamed from: c */
    public void mo38142c(@Nullable D d) {
    }

    @Override // androidx.loader.content.Loader
    /* renamed from: k */
    public boolean mo38125k() {
        if (this.f4702k == null) {
            return false;
        }
        if (!this.f4721e) {
            this.f4724h = true;
        }
        if (this.f4703l != null) {
            if (this.f4702k.f4708l) {
                this.f4702k.f4708l = false;
                this.f4706o.removeCallbacks(this.f4702k);
            }
            this.f4702k = null;
            return false;
        } else if (this.f4702k.f4708l) {
            this.f4702k.f4708l = false;
            this.f4706o.removeCallbacks(this.f4702k);
            this.f4702k = null;
            return false;
        } else {
            boolean a = this.f4702k.m38109a(false);
            if (a) {
                this.f4703l = this.f4702k;
                mo38141v();
            }
            this.f4702k = null;
            return a;
        }
    }

    @Override // androidx.loader.content.Loader
    /* renamed from: m */
    public void mo38123m() {
        super.mo38123m();
        m38135b();
        this.f4702k = new LoadTask();
        m38148w();
    }

    /* renamed from: v */
    public void mo38141v() {
    }

    /* renamed from: w */
    public void m38148w() {
        if (this.f4703l == null && this.f4702k != null) {
            if (this.f4702k.f4708l) {
                this.f4702k.f4708l = false;
                this.f4706o.removeCallbacks(this.f4702k);
            }
            if (this.f4704m <= 0 || SystemClock.uptimeMillis() >= this.f4705n + this.f4704m) {
                this.f4702k.m38110a(this.f4701j, null);
                return;
            }
            this.f4702k.f4708l = true;
            this.f4706o.postAtTime(this.f4702k, this.f4705n + this.f4704m);
        }
    }

    /* renamed from: x */
    public boolean m38147x() {
        return this.f4703l != null;
    }

    @Nullable
    /* renamed from: y */
    public abstract D mo38140y();

    @Nullable
    /* renamed from: z */
    public D m38146z() {
        return mo38140y();
    }

    @Override // androidx.loader.content.Loader
    @Deprecated
    /* renamed from: a */
    public void mo38136a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.mo38136a(str, fileDescriptor, printWriter, strArr);
        if (this.f4702k != null) {
            printWriter.print(str);
            printWriter.print("mTask=");
            printWriter.print(this.f4702k);
            printWriter.print(" waiting=");
            printWriter.println(this.f4702k.f4708l);
        }
        if (this.f4703l != null) {
            printWriter.print(str);
            printWriter.print("mCancellingTask=");
            printWriter.print(this.f4703l);
            printWriter.print(" waiting=");
            printWriter.println(this.f4703l.f4708l);
        }
        if (this.f4704m != 0) {
            printWriter.print(str);
            printWriter.print("mUpdateThrottle=");
            TimeUtils.m39777a(this.f4704m, printWriter);
            printWriter.print(" mLastLoadCompleteTime=");
            TimeUtils.m39778a(this.f4705n, SystemClock.uptimeMillis(), printWriter);
            printWriter.println();
        }
    }
}
