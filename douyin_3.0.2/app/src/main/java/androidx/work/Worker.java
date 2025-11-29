package androidx.work;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import androidx.work.ListenableWorker;
import androidx.work.impl.utils.p066a.SettableFuture;
import com.google.p157a.p158a.p159a.ListenableFuture;

/* loaded from: classes.dex */
public abstract class Worker extends ListenableWorker {

    /* renamed from: a */
    SettableFuture<ListenableWorker.AbstractC1103a> f8039a;

    @NonNull
    @WorkerThread
    /* renamed from: r */
    public abstract ListenableWorker.AbstractC1103a mo6118r();

    @Keep
    @SuppressLint({"BanKeepAnnotation"})
    public Worker(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    @Override // androidx.work.ListenableWorker
    @NonNull
    /* renamed from: i */
    public final ListenableFuture<ListenableWorker.AbstractC1103a> mo30532i() {
        this.f8039a = SettableFuture.m30579e();
        m31009o().execute(new Runnable() { // from class: androidx.work.Worker.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Worker.this.f8039a.mo30581a((SettableFuture<ListenableWorker.AbstractC1103a>) Worker.this.mo6118r());
                } catch (Throwable th) {
                    Worker.this.f8039a.mo30580a(th);
                }
            }
        });
        return this.f8039a;
    }
}
