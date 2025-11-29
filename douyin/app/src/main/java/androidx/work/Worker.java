package androidx.work;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import androidx.work.ListenableWorker;
import androidx.work.impl.utils.r.c;

/* loaded from: classes.dex */
public abstract class Worker extends ListenableWorker {
    c<ListenableWorker.a> t0;

    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Worker.this.t0.a((c<ListenableWorker.a>) Worker.this.s());
            } catch (Throwable th) {
                Worker.this.t0.a(th);
            }
        }
    }

    @Keep
    @SuppressLint({"BanKeepAnnotation"})
    public Worker(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    @Override // androidx.work.ListenableWorker
    @NonNull
    public final c.c.b.a.a.a<ListenableWorker.a> q() {
        this.t0 = c.e();
        b().execute(new a());
        return this.t0;
    }

    @NonNull
    @WorkerThread
    public abstract ListenableWorker.a s();
}
