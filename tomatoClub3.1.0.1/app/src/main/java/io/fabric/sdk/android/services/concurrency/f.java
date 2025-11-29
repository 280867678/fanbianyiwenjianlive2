package io.fabric.sdk.android.services.concurrency;

import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* compiled from: PriorityFutureTask.java */
/* loaded from: classes2.dex */
public class f<V> extends FutureTask<V> implements b<j>, g, j, a {
    final Object a;

    public f(Callable<V> callable) {
        super(callable);
        this.a = b(callable);
    }

    @Override // io.fabric.sdk.android.services.concurrency.b
    public boolean b() {
        return ((b) ((g) d())).b();
    }

    @Override // io.fabric.sdk.android.services.concurrency.b
    public Collection<j> c() {
        return ((b) ((g) d())).c();
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        return ((g) d()).compareTo(obj);
    }

    /* JADX WARN: Incorrect return type in method signature: <T::Lio/fabric/sdk/android/services/concurrency/b<Lio/fabric/sdk/android/services/concurrency/j;>;:Lio/fabric/sdk/android/services/concurrency/g;:Lio/fabric/sdk/android/services/concurrency/j;>()TT; */
    public b d() {
        return (b) this.a;
    }

    @Override // io.fabric.sdk.android.services.concurrency.g
    public Priority getPriority() {
        return ((g) d()).getPriority();
    }

    public void a(j jVar) {
        ((b) ((g) d())).a(jVar);
    }

    /* JADX WARN: Incorrect return type in method signature: <T::Lio/fabric/sdk/android/services/concurrency/b<Lio/fabric/sdk/android/services/concurrency/j;>;:Lio/fabric/sdk/android/services/concurrency/g;:Lio/fabric/sdk/android/services/concurrency/j;>(Ljava/lang/Object;)TT; */
    protected b b(Object obj) {
        if (h.b(obj)) {
            return (b) obj;
        }
        return new h();
    }

    public f(Runnable runnable, V v) {
        super(runnable, v);
        this.a = b(runnable);
    }

    @Override // io.fabric.sdk.android.services.concurrency.j
    public void a(boolean z) {
        ((j) ((g) d())).a(z);
    }

    @Override // io.fabric.sdk.android.services.concurrency.j
    public boolean a() {
        return ((j) ((g) d())).a();
    }

    @Override // io.fabric.sdk.android.services.concurrency.j
    public void a(Throwable th) {
        ((j) ((g) d())).a(th);
    }
}
