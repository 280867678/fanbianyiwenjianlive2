package io.fabric.sdk.android.services.concurrency;

import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* renamed from: io.fabric.sdk.android.services.concurrency.f */
/* loaded from: classes.dex */
public class C17659f<V> extends FutureTask<V> implements AbstractC17652a, AbstractC17653b<AbstractC17672k>, AbstractC17660g, AbstractC17672k {

    /* renamed from: b */
    final Object f56037b;

    public C17659f(Callable<V> callable) {
        super(callable);
        this.f56037b = m17721a(callable);
    }

    public C17659f(Runnable runnable, V v) {
        super(runnable, v);
        this.f56037b = m17721a(runnable);
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        return ((AbstractC17660g) mo17720c()).compareTo(obj);
    }

    /* renamed from: a */
    public void mo17716c(AbstractC17672k kVar) {
        ((AbstractC17653b) ((AbstractC17660g) mo17720c())).mo17716c(kVar);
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

    @Override // io.fabric.sdk.android.services.concurrency.AbstractC17660g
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
    /* renamed from: c */
    public AbstractC17653b mo17720c() {
        return (AbstractC17653b) this.f56037b;
    }

    /* JADX WARN: Incorrect return type in method signature: <T::Lio/fabric/sdk/android/services/concurrency/b<Lio/fabric/sdk/android/services/concurrency/k;>;:Lio/fabric/sdk/android/services/concurrency/g;:Lio/fabric/sdk/android/services/concurrency/k;>(Ljava/lang/Object;)TT; */
    /* renamed from: a */
    protected AbstractC17653b m17721a(Object obj) {
        if (C17662i.m17718a(obj)) {
            return (AbstractC17653b) obj;
        }
        return new C17662i();
    }
}
