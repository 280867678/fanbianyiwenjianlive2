package org.xutils.common.task;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.concurrent.Executor;
import org.xutils.C5236x;
import org.xutils.common.Callback;
import org.xutils.common.task.AbsTask;
import org.xutils.common.util.LogUtil;

/* access modifiers changed from: package-private */
public class TaskProxy<ResultType> extends AbsTask<ResultType> {
    static final PriorityExecutor sDefaultExecutor = new PriorityExecutor(true);
    static final InternalHandler sHandler = new InternalHandler();
    private volatile boolean callOnCanceled = false;
    private volatile boolean callOnFinished = false;
    private final Executor executor;
    private final AbsTask<ResultType> task;

    TaskProxy(AbsTask<ResultType> absTask) {
        super(absTask);
        this.task = absTask;
        this.task.setTaskProxy(this);
        setTaskProxy(null);
        Executor executor2 = absTask.getExecutor();
        this.executor = executor2 == null ? sDefaultExecutor : executor2;
    }

    /* access modifiers changed from: protected */
    @Override // org.xutils.common.task.AbsTask
    public final ResultType doBackground() throws Throwable {
        onWaiting();
        this.executor.execute(new PriorityRunnable(this.task.getPriority(), new Runnable() {
            /* class org.xutils.common.task.TaskProxy.RunnableC52151 */

            /* JADX DEBUG: Multi-variable search result rejected for r0v14, resolved type: org.xutils.common.task.AbsTask */
            /* JADX DEBUG: Multi-variable search result rejected for r0v15, resolved type: org.xutils.common.task.TaskProxy */
            /* JADX DEBUG: Multi-variable search result rejected for r0v19, resolved type: org.xutils.common.task.TaskProxy */
            /* JADX WARN: Multi-variable type inference failed */
            public void run() {
                try {
                    if (TaskProxy.this.callOnCanceled || TaskProxy.this.isCancelled()) {
                        throw new Callback.CancelledException("");
                    }
                    TaskProxy.this.onStarted();
                    if (!TaskProxy.this.isCancelled()) {
                        TaskProxy.this.task.setResult(TaskProxy.this.task.doBackground());
                        TaskProxy.this.setResult(TaskProxy.this.task.getResult());
                        if (!TaskProxy.this.isCancelled()) {
                            TaskProxy.this.onSuccess(TaskProxy.this.task.getResult());
                            TaskProxy.this.onFinished();
                            return;
                        }
                        throw new Callback.CancelledException("");
                    }
                    throw new Callback.CancelledException("");
                } catch (Callback.CancelledException e) {
                    TaskProxy.this.onCancelled(e);
                } catch (Throwable th) {
                    TaskProxy.this.onFinished();
                    throw th;
                }
            }
        }));
        return null;
    }

    /* access modifiers changed from: protected */
    @Override // org.xutils.common.task.AbsTask
    public void onWaiting() {
        setState(AbsTask.State.WAITING);
        sHandler.obtainMessage(1000000001, this).sendToTarget();
    }

    /* access modifiers changed from: protected */
    @Override // org.xutils.common.task.AbsTask
    public void onStarted() {
        setState(AbsTask.State.STARTED);
        sHandler.obtainMessage(1000000002, this).sendToTarget();
    }

    /* access modifiers changed from: protected */
    @Override // org.xutils.common.task.AbsTask
    public void onSuccess(ResultType resulttype) {
        setState(AbsTask.State.SUCCESS);
        sHandler.obtainMessage(1000000003, this).sendToTarget();
    }

    /* access modifiers changed from: protected */
    @Override // org.xutils.common.task.AbsTask
    public void onError(Throwable th, boolean z) {
        setState(AbsTask.State.ERROR);
        sHandler.obtainMessage(1000000004, new ArgsObj(this, th)).sendToTarget();
    }

    /* access modifiers changed from: protected */
    @Override // org.xutils.common.task.AbsTask
    public void onUpdate(int i, Object... objArr) {
        sHandler.obtainMessage(1000000005, i, i, new ArgsObj(this, objArr)).sendToTarget();
    }

    /* access modifiers changed from: protected */
    @Override // org.xutils.common.task.AbsTask
    public void onCancelled(Callback.CancelledException cancelledException) {
        setState(AbsTask.State.CANCELLED);
        sHandler.obtainMessage(1000000006, new ArgsObj(this, cancelledException)).sendToTarget();
    }

    /* access modifiers changed from: protected */
    @Override // org.xutils.common.task.AbsTask
    public void onFinished() {
        sHandler.obtainMessage(1000000007, this).sendToTarget();
    }

    /* access modifiers changed from: package-private */
    @Override // org.xutils.common.task.AbsTask
    public final void setState(AbsTask.State state) {
        super.setState(state);
        this.task.setState(state);
    }

    @Override // org.xutils.common.task.AbsTask
    public final Priority getPriority() {
        return this.task.getPriority();
    }

    @Override // org.xutils.common.task.AbsTask
    public final Executor getExecutor() {
        return this.executor;
    }

    /* access modifiers changed from: private */
    public static class ArgsObj {
        final Object[] args;
        final TaskProxy taskProxy;

        public ArgsObj(TaskProxy taskProxy2, Object... objArr) {
            this.taskProxy = taskProxy2;
            this.args = objArr;
        }
    }

    /* access modifiers changed from: package-private */
    public static final class InternalHandler extends Handler {
        private InternalHandler() {
            super(Looper.getMainLooper());
        }

        /* JADX DEBUG: Multi-variable search result rejected for r0v7, resolved type: org.xutils.common.task.AbsTask */
        /* JADX WARN: Multi-variable type inference failed */
        public void handleMessage(Message message) {
            Object[] objArr;
            Object obj = message.obj;
            if (obj != null) {
                TaskProxy taskProxy = null;
                if (obj instanceof TaskProxy) {
                    taskProxy = (TaskProxy) obj;
                    objArr = null;
                } else if (obj instanceof ArgsObj) {
                    ArgsObj argsObj = (ArgsObj) obj;
                    taskProxy = argsObj.taskProxy;
                    objArr = argsObj.args;
                } else {
                    objArr = null;
                }
                if (taskProxy != null) {
                    try {
                        switch (message.what) {
                            case 1000000001:
                                taskProxy.task.onWaiting();
                                return;
                            case 1000000002:
                                taskProxy.task.onStarted();
                                return;
                            case 1000000003:
                                taskProxy.task.onSuccess(taskProxy.getResult());
                                return;
                            case 1000000004:
                                Throwable th = (Throwable) objArr[0];
                                LogUtil.m3351d(th.getMessage(), th);
                                taskProxy.task.onError(th, false);
                                return;
                            case 1000000005:
                                taskProxy.task.onUpdate(message.arg1, objArr);
                                return;
                            case 1000000006:
                                if (!taskProxy.callOnCanceled) {
                                    taskProxy.callOnCanceled = true;
                                    taskProxy.task.onCancelled((Callback.CancelledException) objArr[0]);
                                    return;
                                }
                                return;
                            case 1000000007:
                                if (!taskProxy.callOnFinished) {
                                    taskProxy.callOnFinished = true;
                                    taskProxy.task.onFinished();
                                    return;
                                }
                                return;
                            default:
                                return;
                        }
                    } catch (Throwable th2) {
                        taskProxy.setState(AbsTask.State.ERROR);
                        if (message.what != 1000000004) {
                            taskProxy.task.onError(th2, true);
                        } else if (C5236x.isDebug()) {
                            throw new RuntimeException(th2);
                        }
                    }
                } else {
                    throw new RuntimeException("msg.obj not instanceof TaskProxy");
                }
            } else {
                throw new IllegalArgumentException("msg must not be null");
            }
        }
    }
}
