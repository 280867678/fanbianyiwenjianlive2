package org.xutils.common.task;

import android.os.Looper;
import java.util.concurrent.atomic.AtomicInteger;
import org.xutils.C5236x;
import org.xutils.common.Callback;
import org.xutils.common.TaskController;
import org.xutils.common.util.LogUtil;

public final class TaskControllerImpl implements TaskController {
    private static volatile TaskController instance;

    private TaskControllerImpl() {
    }

    public static void registerInstance() {
        if (instance == null) {
            synchronized (TaskController.class) {
                if (instance == null) {
                    instance = new TaskControllerImpl();
                }
            }
        }
        C5236x.Ext.setTaskController(instance);
    }

    @Override // org.xutils.common.TaskController
    public <T> AbsTask<T> start(AbsTask<T> absTask) {
        TaskProxy taskProxy;
        if (absTask instanceof TaskProxy) {
            taskProxy = (TaskProxy) absTask;
        } else {
            taskProxy = new TaskProxy(absTask);
        }
        try {
            taskProxy.doBackground();
        } catch (Throwable th) {
            LogUtil.m3353e(th.getMessage(), th);
        }
        return taskProxy;
    }

    @Override // org.xutils.common.TaskController
    public <T> T startSync(AbsTask<T> absTask) throws Throwable {
        T t = null;
        try {
            absTask.onWaiting();
            absTask.onStarted();
            t = absTask.doBackground();
            absTask.onSuccess(t);
        } catch (Callback.CancelledException e) {
            absTask.onCancelled(e);
        } catch (Throwable th) {
            absTask.onFinished();
            throw th;
        }
        absTask.onFinished();
        return t;
    }

    @Override // org.xutils.common.TaskController
    public <T extends AbsTask<?>> Callback.Cancelable startTasks(final Callback.GroupCallback<T> groupCallback, final T... tArr) {
        if (tArr != null) {
            final RunnableC52081 r6 = new Runnable(this) {
                /* class org.xutils.common.task.TaskControllerImpl.RunnableC52081 */
                private final AtomicInteger count = new AtomicInteger(0);
                private final int total = tArr.length;

                public void run() {
                    Callback.GroupCallback groupCallback;
                    if (this.count.incrementAndGet() == this.total && (groupCallback = groupCallback) != null) {
                        groupCallback.onAllFinished();
                    }
                }
            };
            for (final T t : tArr) {
                start(new TaskProxy(t) {
                    /* class org.xutils.common.task.TaskControllerImpl.C52092 */

                    /* access modifiers changed from: protected */
                    @Override // org.xutils.common.task.AbsTask, org.xutils.common.task.TaskProxy
                    public void onSuccess(Object obj) {
                        super.onSuccess(obj);
                        TaskControllerImpl.this.post(new Runnable() {
                            /* class org.xutils.common.task.TaskControllerImpl.C52092.RunnableC52101 */

                            public void run() {
                                C52092 r0 = C52092.this;
                                Callback.GroupCallback groupCallback = groupCallback;
                                if (groupCallback != null) {
                                    groupCallback.onSuccess(t);
                                }
                            }
                        });
                    }

                    /* access modifiers changed from: protected */
                    @Override // org.xutils.common.task.AbsTask, org.xutils.common.task.TaskProxy
                    public void onCancelled(final Callback.CancelledException cancelledException) {
                        super.onCancelled(cancelledException);
                        TaskControllerImpl.this.post(new Runnable() {
                            /* class org.xutils.common.task.TaskControllerImpl.C52092.RunnableC52112 */

                            public void run() {
                                C52092 r0 = C52092.this;
                                Callback.GroupCallback groupCallback = groupCallback;
                                if (groupCallback != null) {
                                    groupCallback.onCancelled(t, cancelledException);
                                }
                            }
                        });
                    }

                    /* access modifiers changed from: protected */
                    @Override // org.xutils.common.task.AbsTask, org.xutils.common.task.TaskProxy
                    public void onError(final Throwable th, final boolean z) {
                        super.onError(th, z);
                        TaskControllerImpl.this.post(new Runnable() {
                            /* class org.xutils.common.task.TaskControllerImpl.C52092.RunnableC52123 */

                            public void run() {
                                C52092 r0 = C52092.this;
                                Callback.GroupCallback groupCallback = groupCallback;
                                if (groupCallback != null) {
                                    groupCallback.onError(t, th, z);
                                }
                            }
                        });
                    }

                    /* access modifiers changed from: protected */
                    @Override // org.xutils.common.task.AbsTask, org.xutils.common.task.TaskProxy
                    public void onFinished() {
                        super.onFinished();
                        TaskControllerImpl.this.post(new Runnable() {
                            /* class org.xutils.common.task.TaskControllerImpl.C52092.RunnableC52134 */

                            public void run() {
                                C52092 r0 = C52092.this;
                                Callback.GroupCallback groupCallback = groupCallback;
                                if (groupCallback != null) {
                                    groupCallback.onFinished(t);
                                }
                                r6.run();
                            }
                        });
                    }
                });
            }
            return new Callback.Cancelable(this) {
                /* class org.xutils.common.task.TaskControllerImpl.C52143 */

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
                TaskProxy.sHandler.post(runnable);
            }
        }
    }

    @Override // org.xutils.common.TaskController
    public void post(Runnable runnable) {
        if (runnable != null) {
            TaskProxy.sHandler.post(runnable);
        }
    }

    @Override // org.xutils.common.TaskController
    public void postDelayed(Runnable runnable, long j) {
        if (runnable != null) {
            TaskProxy.sHandler.postDelayed(runnable, j);
        }
    }

    @Override // org.xutils.common.TaskController
    public void run(Runnable runnable) {
        if (!TaskProxy.sDefaultExecutor.isBusy()) {
            TaskProxy.sDefaultExecutor.execute(runnable);
        } else {
            new Thread(runnable).start();
        }
    }

    @Override // org.xutils.common.TaskController
    public void removeCallbacks(Runnable runnable) {
        TaskProxy.sHandler.removeCallbacks(runnable);
    }
}
