package com.google.firebase.crashlytics.internal.common;

import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* loaded from: classes2.dex */
public class CrashlyticsBackgroundWorker {

    /* renamed from: a */
    public final ExecutorService f26887a;

    /* renamed from: b */
    public Task<Void> f26888b = Tasks.m21879a((Object) null);

    /* renamed from: c */
    public final Object f26889c = new Object();

    /* renamed from: d */
    public ThreadLocal<Boolean> f26890d = new ThreadLocal<>();

    public CrashlyticsBackgroundWorker(ExecutorService executorService) {
        this.f26887a = executorService;
        executorService.submit(new Runnable() { // from class: com.google.firebase.crashlytics.internal.common.CrashlyticsBackgroundWorker.1
            @Override // java.lang.Runnable
            public void run() {
                CrashlyticsBackgroundWorker.this.f26890d.set(true);
            }
        });
    }

    /* renamed from: b */
    public Executor m16447b() {
        return this.f26887a;
    }

    /* renamed from: c */
    public final boolean m16445c() {
        return Boolean.TRUE.equals(this.f26890d.get());
    }

    /* renamed from: a */
    public void m16452a() {
        if (!m16445c()) {
            throw new IllegalStateException("Not running on background worker thread as intended.");
        }
    }

    /* renamed from: b */
    public <T> Task<T> m16446b(Callable<T> callable) {
        Task<T> a;
        synchronized (this.f26889c) {
            a = this.f26888b.mo21848a((Executor) this.f26887a, (Continuation<Void, TContinuationResult>) m16448a(callable));
            this.f26888b = m16451a(a);
        }
        return a;
    }

    /* renamed from: c */
    public <T> Task<T> m16444c(Callable<Task<T>> callable) {
        Task<T> b;
        synchronized (this.f26889c) {
            b = this.f26888b.mo21840b(this.f26887a, m16448a(callable));
            this.f26888b = m16451a(b);
        }
        return b;
    }

    /* renamed from: a */
    public Task<Void> m16449a(final Runnable runnable) {
        return m16446b(new Callable<Void>() { // from class: com.google.firebase.crashlytics.internal.common.CrashlyticsBackgroundWorker.2
            @Override // java.util.concurrent.Callable
            public Void call() throws Exception {
                runnable.run();
                return null;
            }
        });
    }

    /* renamed from: a */
    public final <T> Continuation<Void, T> m16448a(final Callable<T> callable) {
        return new Continuation<Void, T>() { // from class: com.google.firebase.crashlytics.internal.common.CrashlyticsBackgroundWorker.3
            /* JADX WARN: Type inference failed for: r1v2, types: [T, java.lang.Object] */
            @Override // com.google.android.gms.tasks.Continuation
            /* renamed from: a */
            public T mo16221a(@NonNull Task<Void> task) throws Exception {
                return callable.call();
            }
        };
    }

    /* renamed from: a */
    public final <T> Task<Void> m16451a(Task<T> task) {
        return task.mo21848a(this.f26887a, (Continuation<T, Void>) new Continuation<T, Void>() { // from class: com.google.firebase.crashlytics.internal.common.CrashlyticsBackgroundWorker.4
            @Override // com.google.android.gms.tasks.Continuation
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public Void mo16221a(@NonNull Task<T> task2) throws Exception {
                return null;
            }
        });
    }
}
