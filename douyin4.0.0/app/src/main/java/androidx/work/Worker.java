package androidx.work;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import androidx.work.ListenableWorker;
import androidx.work.impl.utils.p068a.SettableFuture;
import com.google.p177a.p178a.p179a.ListenableFuture;

/* loaded from: classes.dex */
public abstract class Worker extends ListenableWorker {

    /* renamed from: a */
    SettableFuture<ListenableWorker.AbstractC1286a> f9428a;

    @NonNull
    @WorkerThread
    /* renamed from: s */
    public abstract ListenableWorker.AbstractC1286a mo6042s();

    @Keep
    @SuppressLint({"BanKeepAnnotation"})
    public Worker(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    @Override // androidx.work.ListenableWorker
    @NonNull
    /* renamed from: i */
    public final ListenableFuture<ListenableWorker.AbstractC1286a> mo34430i() {
        this.f9428a = SettableFuture.m34490e();
        m34992p().execute(new Runnable() { // from class: androidx.work.Worker.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Worker.this.f9428a.mo34492a((SettableFuture<ListenableWorker.AbstractC1286a>) Worker.this.mo6042s());
                } catch (Throwable th) {
                    Worker.this.f9428a.mo34491a(th);
                }
            }
        });
        return this.f9428a;
    }
}
