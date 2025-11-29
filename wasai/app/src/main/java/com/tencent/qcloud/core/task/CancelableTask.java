package com.tencent.qcloud.core.task;

import com.tencent.qcloud.core.logger.QCloudLogger;

/* loaded from: classes.dex */
public abstract class CancelableTask<T> extends Task<T> {
    private boolean canceled;

    protected abstract boolean onCancel();

    public CancelableTask(String str, Object obj) {
        super(str, obj);
    }

    @Override // com.tencent.qcloud.core.task.Task, java.lang.Runnable
    public void run() {
        if (!isCanceled()) {
            super.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.qcloud.core.task.Task
    public void onProgress(long j, long j2) {
        if (!isCanceled()) {
            super.onProgress(j, j2);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.qcloud.core.task.Task
    public void onSuccess() {
        if (!isCanceled()) {
            super.onSuccess();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.qcloud.core.task.Task
    public void onFailure() {
        if (!isCanceled()) {
            super.onFailure();
        }
    }

    public synchronized boolean isCanceled() {
        return this.canceled;
    }

    public final synchronized void cancel() {
        if (!this.canceled && !this.completed) {
            if (onCancel()) {
                if (this.workerExecutor != null) {
                    this.workerExecutor.remove(this);
                }
                close();
                this.canceled = true;
                QCloudLogger.m5424d("QCloudTask", "[Call] %s cancel", this);
            }
        }
    }
}
