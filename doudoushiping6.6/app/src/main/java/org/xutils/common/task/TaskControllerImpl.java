package org.xutils.common.task;

import android.os.Looper;
import java.util.concurrent.atomic.AtomicInteger;
import org.xutils.C21620x;
import org.xutils.common.Callback;
import org.xutils.common.TaskController;
import org.xutils.common.util.LogUtil;

/* loaded from: classes3.dex */
public final class TaskControllerImpl implements TaskController {

    /* renamed from: a */
    private static volatile TaskController f66807a;

    private TaskControllerImpl() {
    }

    public static void registerInstance() {
        if (f66807a == null) {
            synchronized (TaskController.class) {
                if (f66807a == null) {
                    f66807a = new TaskControllerImpl();
                }
            }
        }
        C21620x.Ext.setTaskController(f66807a);
    }

    @Override // org.xutils.common.TaskController
    public <T> AbsTask<T> start(AbsTask<T> absTask) {
        C21575b bVar;
        if (absTask instanceof C21575b) {
            bVar = (C21575b) absTask;
        } else {
            bVar = new C21575b(absTask);
        }
        try {
            bVar.doBackground();
        } catch (Throwable th) {
            LogUtil.m973e(th.getMessage(), th);
        }
        return bVar;
    }

    @Override // org.xutils.common.TaskController
    public <T> T startSync(AbsTask<T> absTask) throws Throwable {
        T t = null;
        try {
            try {
                absTask.onWaiting();
                absTask.onStarted();
                t = absTask.doBackground();
                absTask.onSuccess(t);
            } catch (Callback.CancelledException e) {
                absTask.onCancelled(e);
            } catch (Throwable th) {
                absTask.onError(th, false);
                throw th;
            }
            return t;
        } finally {
            absTask.onFinished();
        }
    }

    @Override // org.xutils.common.TaskController
    public <T extends AbsTask<?>> Callback.Cancelable startTasks(final Callback.GroupCallback<T> groupCallback, final T... tArr) {
        if (tArr != null) {
            final Runnable runnable = new Runnable() { // from class: org.xutils.common.task.TaskControllerImpl.1

                /* renamed from: d */
                private final int f66811d;

                /* renamed from: e */
                private final AtomicInteger f66812e = new AtomicInteger(0);

                {
                    this.f66811d = tArr.length;
                }

                @Override // java.lang.Runnable
                public void run() {
                    Callback.GroupCallback groupCallback2;
                    if (this.f66812e.incrementAndGet() == this.f66811d && (groupCallback2 = groupCallback) != null) {
                        groupCallback2.onAllFinished();
                    }
                }
            };
            for (final T t : tArr) {
                start(new C21575b(t) { // from class: org.xutils.common.task.TaskControllerImpl.2
                    /* JADX INFO: Access modifiers changed from: protected */
                    @Override // org.xutils.common.task.C21575b, org.xutils.common.task.AbsTask
                    public void onSuccess(Object obj) {
                        super.onSuccess(obj);
                        TaskControllerImpl.this.post(new Runnable() { // from class: org.xutils.common.task.TaskControllerImpl.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                if (groupCallback != null) {
                                    groupCallback.onSuccess(t);
                                }
                            }
                        });
                    }

                    /* JADX INFO: Access modifiers changed from: protected */
                    @Override // org.xutils.common.task.C21575b, org.xutils.common.task.AbsTask
                    public void onCancelled(final Callback.CancelledException cancelledException) {
                        super.onCancelled(cancelledException);
                        TaskControllerImpl.this.post(new Runnable() { // from class: org.xutils.common.task.TaskControllerImpl.2.2
                            @Override // java.lang.Runnable
                            public void run() {
                                if (groupCallback != null) {
                                    groupCallback.onCancelled(t, cancelledException);
                                }
                            }
                        });
                    }

                    /* JADX INFO: Access modifiers changed from: protected */
                    @Override // org.xutils.common.task.C21575b, org.xutils.common.task.AbsTask
                    public void onError(final Throwable th, final boolean z) {
                        super.onError(th, z);
                        TaskControllerImpl.this.post(new Runnable() { // from class: org.xutils.common.task.TaskControllerImpl.2.3
                            @Override // java.lang.Runnable
                            public void run() {
                                if (groupCallback != null) {
                                    groupCallback.onError(t, th, z);
                                }
                            }
                        });
                    }

                    /* JADX INFO: Access modifiers changed from: protected */
                    @Override // org.xutils.common.task.C21575b, org.xutils.common.task.AbsTask
                    public void onFinished() {
                        super.onFinished();
                        TaskControllerImpl.this.post(new Runnable() { // from class: org.xutils.common.task.TaskControllerImpl.2.4
                            @Override // java.lang.Runnable
                            public void run() {
                                if (groupCallback != null) {
                                    groupCallback.onFinished(t);
                                }
                                runnable.run();
                            }
                        });
                    }
                });
            }
            return new Callback.Cancelable() { // from class: org.xutils.common.task.TaskControllerImpl.3
                @Override // org.xutils.common.Callback.Cancelable
                public void cancel() {
                    for (AbsTask absTask : tArr) {
                        absTask.cancel();
                    }
                }

                @Override // org.xutils.common.Callback.Cancelable
                public boolean isCancelled() {
                    boolean z = true;
                    for (AbsTask absTask : tArr) {
                        if (!absTask.isCancelled()) {
                            z = false;
                        }
                    }
                    return z;
                }
            };
        }
        throw new IllegalArgumentException("task must not be null");
    }

    @Override // org.xutils.common.TaskController
    public void autoPost(Runnable runnable) {
        if (runnable != null) {
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                runnable.run();
            } else {
                C21575b.f66829e.post(runnable);
            }
        }
    }

    @Override // org.xutils.common.TaskController
    public void post(Runnable runnable) {
        if (runnable != null) {
            C21575b.f66829e.post(runnable);
        }
    }

    @Override // org.xutils.common.TaskController
    public void postDelayed(Runnable runnable, long j) {
        if (runnable != null) {
            C21575b.f66829e.postDelayed(runnable, j);
        }
    }

    @Override // org.xutils.common.TaskController
    public void run(Runnable runnable) {
        if (!C21575b.f66830f.isBusy()) {
            C21575b.f66830f.execute(runnable);
        } else {
            new Thread(runnable).start();
        }
    }

    @Override // org.xutils.common.TaskController
    public void removeCallbacks(Runnable runnable) {
        C21575b.f66829e.removeCallbacks(runnable);
    }
}
