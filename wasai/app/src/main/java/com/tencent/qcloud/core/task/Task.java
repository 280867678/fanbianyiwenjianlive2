package com.tencent.qcloud.core.task;

import com.tencent.qcloud.core.common.QCloudClientException;
import com.tencent.qcloud.core.common.QCloudProgressListener;
import com.tencent.qcloud.core.common.QCloudResultListener;
import com.tencent.qcloud.core.common.QCloudServiceException;
import com.tencent.qcloud.core.logger.QCloudLogger;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: classes.dex */
public abstract class Task<T> implements Runnable {
    protected QCloudClientException clientException;
    private boolean closed;
    protected boolean completed;
    protected boolean executed;
    private final String identifier;
    protected T mResult;
    private Executor observerExecutor;
    protected QCloudServiceException serviceException;
    private final Object tag;
    protected ThreadPoolExecutor workerExecutor;
    protected Set<QCloudResultListener<T>> mResultListeners = new HashSet(2);
    protected Set<QCloudProgressListener> mProgressListeners = new HashSet(2);
    protected TaskManager taskManager = TaskManager.getInstance();

    protected abstract T onCommand() throws QCloudClientException, QCloudServiceException;

    /* JADX INFO: Access modifiers changed from: package-private */
    public Task(String str, Object obj) {
        this.identifier = str;
        this.tag = obj;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void scheduleOn(ThreadPoolExecutor threadPoolExecutor) {
        this.taskManager.add(this);
        this.workerExecutor = threadPoolExecutor;
        TaskExecutors.schedule(threadPoolExecutor, this);
    }

    public final Task<T> observeOn(Executor executor) {
        this.observerExecutor = executor;
        return this;
    }

    public final T executeNow() throws QCloudClientException, QCloudServiceException {
        executeNowSilently();
        QCloudClientException qCloudClientException = this.clientException;
        if (qCloudClientException == null) {
            QCloudServiceException qCloudServiceException = this.serviceException;
            if (qCloudServiceException == null) {
                return this.mResult;
            }
            throw qCloudServiceException;
        }
        throw qCloudClientException;
    }

    public final void executeNowSilently() {
        this.taskManager.add(this);
        run();
    }

    public final Task<T> addResultListener(QCloudResultListener<T> qCloudResultListener) {
        if (qCloudResultListener != null) {
            this.mResultListeners.add(qCloudResultListener);
        }
        return this;
    }

    public final Task<T> addResultListeners(List<QCloudResultListener<T>> list) {
        if (list != null) {
            this.mResultListeners.addAll(list);
        }
        return this;
    }

    public final Task<T> removeResultListener(QCloudResultListener<T> qCloudResultListener) {
        if (qCloudResultListener != null) {
            this.mResultListeners.remove(qCloudResultListener);
        }
        return this;
    }

    public final void removeAllListeners() {
        this.mResultListeners.clear();
        this.mProgressListeners.clear();
    }

    public final List<QCloudResultListener<T>> getAllResultListeners() {
        return new ArrayList(this.mResultListeners);
    }

    public final List<QCloudProgressListener> getAllProgressListeners() {
        return new ArrayList(this.mProgressListeners);
    }

    public final Task<T> addProgressListener(QCloudProgressListener qCloudProgressListener) {
        if (qCloudProgressListener != null) {
            this.mProgressListeners.add(qCloudProgressListener);
        }
        return this;
    }

    public final Task<T> addProgressListeners(List<QCloudProgressListener> list) {
        if (list != null) {
            this.mProgressListeners.addAll(list);
        }
        return this;
    }

    public final Task<T> removeProgressListener(QCloudProgressListener qCloudProgressListener) {
        if (qCloudProgressListener != null) {
            this.mProgressListeners.remove(qCloudProgressListener);
        }
        return this;
    }

    public T getResult() {
        return this.mResult;
    }

    public Exception getException() {
        QCloudClientException qCloudClientException = this.clientException;
        return qCloudClientException != null ? qCloudClientException : this.serviceException;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onSuccess() {
        if (this.mResultListeners.size() > 0) {
            executeListener(new Runnable() { // from class: com.tencent.qcloud.core.task.Task.1
                @Override // java.lang.Runnable
                public void run() {
                    for (QCloudResultListener qCloudResultListener : new ArrayList(Task.this.mResultListeners)) {
                        qCloudResultListener.onSuccess(Task.this.mResult);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onFailure() {
        if (this.mResultListeners.size() > 0) {
            executeListener(new Runnable() { // from class: com.tencent.qcloud.core.task.Task.2
                @Override // java.lang.Runnable
                public void run() {
                    for (QCloudResultListener qCloudResultListener : new ArrayList(Task.this.mResultListeners)) {
                        qCloudResultListener.onFailure(Task.this.clientException, Task.this.serviceException);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onProgress(final long j, final long j2) {
        if (this.mProgressListeners.size() > 0) {
            executeListener(new Runnable() { // from class: com.tencent.qcloud.core.task.Task.3
                @Override // java.lang.Runnable
                public void run() {
                    for (QCloudProgressListener qCloudProgressListener : new ArrayList(Task.this.mProgressListeners)) {
                        qCloudProgressListener.onProgress(j, j2);
                    }
                }
            });
        }
    }

    private void executeListener(Runnable runnable) {
        Executor executor = this.observerExecutor;
        if (executor != null) {
            executor.execute(runnable);
        } else {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public synchronized void close() {
        if (!this.closed) {
            this.closed = true;
            this.taskManager.remove(this);
        }
    }

    protected synchronized void onExecute() {
        QCloudLogger.m5424d("QCloudTask", "[Task] %s start execute", getIdentifier());
        this.executed = true;
    }

    protected synchronized void onComplete() {
        QCloudLogger.m5424d("QCloudTask", "[Task] %s complete", getIdentifier());
        close();
        this.completed = true;
    }

    public final String getIdentifier() {
        return this.identifier;
    }

    public final Object getTag() {
        return this.tag;
    }

    public final synchronized boolean isExecuted() {
        return this.executed;
    }

    public final synchronized boolean isCompleted() {
        return this.completed;
    }

    @Override // java.lang.Runnable
    public void run() {
        onExecute();
        try {
            this.mResult = onCommand();
            onSuccess();
        } catch (QCloudClientException e) {
            e.printStackTrace();
            this.clientException = e;
            onFailure();
        } catch (QCloudServiceException e2) {
            e2.printStackTrace();
            this.serviceException = e2;
            onFailure();
        }
        onComplete();
    }
}
