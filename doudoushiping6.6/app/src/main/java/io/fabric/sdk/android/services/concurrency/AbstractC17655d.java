package io.fabric.sdk.android.services.concurrency;

import io.fabric.sdk.android.services.concurrency.AsyncTask;
import java.util.Collection;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* renamed from: io.fabric.sdk.android.services.concurrency.d */
/* loaded from: classes.dex */
public abstract class AbstractC17655d<Params, Progress, Result> extends AsyncTask<Params, Progress, Result> implements AbstractC17652a, AbstractC17653b<AbstractC17672k>, AbstractC17660g, AbstractC17672k {

    /* renamed from: a */
    private final C17662i f56033a = new C17662i();

    /* renamed from: a */
    public final void m17724a(ExecutorService executorService, Params... paramsArr) {
        super.m17741a(new ExecutorC17656a(executorService, this), paramsArr);
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        return Priority.compareTo(this, obj);
    }

    /* renamed from: a */
    public void mo17716c(AbstractC17672k kVar) {
        if (m17750I_() == AsyncTask.Status.PENDING) {
            ((AbstractC17653b) ((AbstractC17660g) mo17720c())).mo17716c(kVar);
            return;
        }
        throw new IllegalStateException("Must not add Dependency after task is running");
    }

    @Override // io.fabric.sdk.android.services.concurrency.AbstractC17653b
    /* renamed from: d */
    public Collection<AbstractC17672k> mo17715d() {
        return ((AbstractC17653b) ((AbstractC17660g) mo17720c())).mo17715d();
    }

    @Override // io.fabric.sdk.android.services.concurrency.AbstractC17653b
    /* renamed from: e */
    public boolean mo17714e() {
        return ((AbstractC17653b) ((AbstractC17660g) mo17720c())).mo17714e();
    }

    /* renamed from: b */
    public Priority mo17717b() {
        return ((AbstractC17660g) mo17720c()).mo17717b();
    }

    @Override // io.fabric.sdk.android.services.concurrency.AbstractC17672k
    /* renamed from: b */
    public void mo17684b(boolean z) {
        ((AbstractC17672k) ((AbstractC17660g) mo17720c())).mo17684b(z);
    }

    @Override // io.fabric.sdk.android.services.concurrency.AbstractC17672k
    /* renamed from: h */
    public boolean mo17683h() {
        return ((AbstractC17672k) ((AbstractC17660g) mo17720c())).mo17683h();
    }

    @Override // io.fabric.sdk.android.services.concurrency.AbstractC17672k
    /* renamed from: a */
    public void mo17685a(Throwable th) {
        ((AbstractC17672k) ((AbstractC17660g) mo17720c())).mo17685a(th);
    }

    @Override // io.fabric.sdk.android.services.concurrency.AbstractC17672k
    /* renamed from: i */
    public Throwable mo17682i() {
        return ((AbstractC17672k) ((AbstractC17660g) mo17720c())).mo17682i();
    }

    /* JADX WARN: Incorrect return type in method signature: <T::Lio/fabric/sdk/android/services/concurrency/b<Lio/fabric/sdk/android/services/concurrency/k;>;:Lio/fabric/sdk/android/services/concurrency/g;:Lio/fabric/sdk/android/services/concurrency/k;>()TT; */
    @Override // io.fabric.sdk.android.services.concurrency.AbstractC17652a
    /* renamed from: c */
    public AbstractC17653b mo17720c() {
        return this.f56033a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: io.fabric.sdk.android.services.concurrency.d$a */
    /* loaded from: classes.dex */
    public static class ExecutorC17656a<Result> implements Executor {

        /* renamed from: a */
        private final Executor f56034a;

        /* renamed from: b */
        private final AbstractC17655d f56035b;

        public ExecutorC17656a(Executor executor, AbstractC17655d dVar) {
            this.f56034a = executor;
            this.f56035b = dVar;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.f56034a.execute(new C17659f<Result>(runnable, null) { // from class: io.fabric.sdk.android.services.concurrency.d.a.1
                /* JADX WARN: Incorrect return type in method signature: <T::Lio/fabric/sdk/android/services/concurrency/b<Lio/fabric/sdk/android/services/concurrency/k;>;:Lio/fabric/sdk/android/services/concurrency/g;:Lio/fabric/sdk/android/services/concurrency/k;>()TT; */
                @Override // io.fabric.sdk.android.services.concurrency.C17659f, io.fabric.sdk.android.services.concurrency.AbstractC17652a
                /* renamed from: c */
                public AbstractC17653b mo17720c() {
                    return ExecutorC17656a.this.f56035b;
                }
            });
        }
    }
}
