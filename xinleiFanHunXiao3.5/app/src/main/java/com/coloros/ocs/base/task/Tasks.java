package com.coloros.ocs.base.task;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import com.coloros.ocs.base.p026a.C1604c;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes7.dex */
public class Tasks {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.coloros.ocs.base.task.Tasks$c */
    /* loaded from: classes7.dex */
    public interface AbstractC1629c extends OnCanceledListener, OnFailureListener, OnSuccessListener<Object> {
    }

    /* renamed from: com.coloros.ocs.base.task.Tasks$b */
    /* loaded from: classes7.dex */
    static class C1628b implements AbstractC1629c {

        /* renamed from: a */
        CountDownLatch f1019a;

        private C1628b() {
            this.f1019a = new CountDownLatch(1);
        }

        @Override // com.coloros.ocs.base.task.OnSuccessListener
        public final void onSuccess(Object obj) {
            this.f1019a.countDown();
        }

        @Override // com.coloros.ocs.base.task.OnFailureListener
        public final void onFailure(@NonNull Exception exc) {
            this.f1019a.countDown();
        }

        @Override // com.coloros.ocs.base.task.OnCanceledListener
        public final void onCanceled() {
            this.f1019a.countDown();
        }

        C1628b(byte b) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.coloros.ocs.base.task.Tasks$a */
    /* loaded from: classes7.dex */
    public static class C1627a implements AbstractC1629c {

        /* renamed from: a */
        private final Object f1011a = new Object();

        /* renamed from: b */
        private TaskImpl<Void> f1012b;
        @GuardedBy("mLock")

        /* renamed from: c */
        private Exception f1013c;

        /* renamed from: d */
        private volatile int f1014d;
        @GuardedBy("mLock")

        /* renamed from: e */
        private volatile int f1015e;
        @GuardedBy("mLock")

        /* renamed from: f */
        private volatile int f1016f;
        @GuardedBy("mLock")

        /* renamed from: g */
        private volatile int f1017g;
        @GuardedBy("mLock")

        /* renamed from: h */
        private volatile boolean f1018h;

        public C1627a(int i, TaskImpl<Void> taskImpl) {
            this.f1014d = i;
            this.f1012b = taskImpl;
        }

        @Override // com.coloros.ocs.base.task.OnFailureListener
        public final void onFailure(@NonNull Exception exc) {
            synchronized (this.f1011a) {
                this.f1016f++;
                this.f1013c = exc;
                m1682a();
            }
        }

        @Override // com.coloros.ocs.base.task.OnSuccessListener
        public final void onSuccess(Object obj) {
            synchronized (this.f1011a) {
                this.f1015e++;
                m1682a();
            }
        }

        @Override // com.coloros.ocs.base.task.OnCanceledListener
        public final void onCanceled() {
            synchronized (this.f1011a) {
                this.f1017g++;
                this.f1018h = true;
                m1682a();
            }
        }

        @GuardedBy("mLock")
        /* renamed from: a */
        private void m1682a() {
            synchronized (this.f1011a) {
                if (this.f1015e + this.f1016f + this.f1017g == this.f1014d) {
                    if (this.f1013c != null) {
                        TaskImpl<Void> taskImpl = this.f1012b;
                        int i = this.f1016f;
                        taskImpl.setException(new ExecutionException(i + " out of " + this.f1014d + " underlying tasks failed", this.f1013c));
                    } else if (this.f1018h) {
                        this.f1012b.tryCancel();
                    } else {
                        this.f1012b.setResult(null);
                    }
                }
            }
        }
    }

    public static <TResult> Task<TResult> forResult(TResult tresult) {
        TaskImpl taskImpl = new TaskImpl();
        taskImpl.setResult(tresult);
        return taskImpl;
    }

    public static <TResult> Task<TResult> forException(@NonNull Exception exc) {
        TaskImpl taskImpl = new TaskImpl();
        taskImpl.setException(exc);
        return taskImpl;
    }

    public static <TResult> Task<TResult> forCanceled() {
        TaskImpl taskImpl = new TaskImpl();
        taskImpl.tryCancel();
        return taskImpl;
    }

    public static <TResult> Task<TResult> call(@NonNull Callable<TResult> callable) {
        return call(TaskExecutors.MAIN_THREAD, callable);
    }

    public static <TResult> Task<TResult> call(@NonNull Executor executor, @NonNull Callable<TResult> callable) {
        C1604c.m1740a(executor, "Executor must not be null");
        C1604c.m1740a(callable, "Callback must not be null");
        TaskImpl taskImpl = new TaskImpl();
        executor.execute(new RunnableC1630a(taskImpl, callable));
        return taskImpl;
    }

    public static Task<Void> whenAll(Collection<? extends Task<?>> collection) {
        if (collection.isEmpty()) {
            return forResult(null);
        }
        Iterator<? extends Task<?>> it2 = collection.iterator();
        while (it2.hasNext()) {
            if (((Task) it2.next()) == null) {
                throw new NullPointerException("null tasks are not accepted");
            }
        }
        TaskImpl taskImpl = new TaskImpl();
        C1627a aVar = new C1627a(collection.size(), taskImpl);
        Iterator<? extends Task<?>> it3 = collection.iterator();
        while (it3.hasNext()) {
            m1683a((Task) it3.next(), aVar);
        }
        return taskImpl;
    }

    public static Task<Void> whenAll(Task<?>... taskArr) {
        if (taskArr.length == 0) {
            return forResult(null);
        }
        return whenAll(Arrays.asList(taskArr));
    }

    public static <TResult> Task<List<TResult>> whenAllSuccess(Collection<? extends Task<?>> collection) {
        return (Task<List<TResult>>) whenAll(collection).continueWith(new C1645p(collection));
    }

    public static <TResult> Task<List<TResult>> whenAllSuccess(Task<?>... taskArr) {
        return whenAllSuccess(Arrays.asList(taskArr));
    }

    public static Task<List<Task<?>>> whenAllComplete(Collection<? extends Task<?>> collection) {
        return whenAll(collection).continueWithTask(new C1644o(collection));
    }

    public static Task<List<Task<?>>> whenAllComplete(Task<?>... taskArr) {
        return whenAllComplete(Arrays.asList(taskArr));
    }

    /* renamed from: a */
    private static <TResult> TResult m1684a(Task<TResult> task) throws ExecutionException {
        if (task.isSuccessful()) {
            return task.getResult();
        }
        if (task.isCanceled()) {
            throw new CancellationException("Task is already canceled");
        }
        throw new ExecutionException(task.getException());
    }

    /* renamed from: a */
    private static <TResult> void m1683a(Task<TResult> task, AbstractC1629c cVar) {
        task.addOnSuccessListener(TaskExecutors.CURRENT_THREAD, cVar);
        task.addOnFailureListener(TaskExecutors.CURRENT_THREAD, cVar);
        task.addOnCanceledListener(TaskExecutors.CURRENT_THREAD, cVar);
    }

    private Tasks() {
    }

    public static <TResult> TResult await(@NonNull Task<TResult> task) throws ExecutionException, InterruptedException {
        C1604c.m1737b("Must not be called on the main application thread");
        C1604c.m1740a(task, "Task must not be null");
        if (task.isComplete()) {
            return (TResult) m1684a(task);
        }
        C1628b bVar = new C1628b((byte) 0);
        m1683a(task, bVar);
        bVar.f1019a.await();
        return (TResult) m1684a(task);
    }

    public static <TResult> TResult await(@NonNull Task<TResult> task, long j, @NonNull TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        C1604c.m1737b("Must not be called on the main application thread");
        C1604c.m1740a(task, "Task must not be null");
        C1604c.m1740a(timeUnit, "TimeUnit must not be null");
        if (task.isComplete()) {
            return (TResult) m1684a(task);
        }
        C1628b bVar = new C1628b((byte) 0);
        m1683a(task, bVar);
        if (bVar.f1019a.await(j, timeUnit)) {
            return (TResult) m1684a(task);
        }
        throw new TimeoutException("Timed out waiting for Task");
    }
}
