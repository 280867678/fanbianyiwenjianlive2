package com.liulishuo.okdownload.core.listener;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.core.Util;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.liulishuo.okdownload.core.listener.assist.Listener1Assist;

public abstract class DownloadListener3 extends DownloadListener1 {
    /* access modifiers changed from: protected */
    public abstract void canceled(@NonNull DownloadTask downloadTask);

    /* access modifiers changed from: protected */
    public abstract void completed(@NonNull DownloadTask downloadTask);

    /* access modifiers changed from: protected */
    public abstract void error(@NonNull DownloadTask downloadTask, @NonNull Exception exc);

    /* access modifiers changed from: protected */
    public abstract void started(@NonNull DownloadTask downloadTask);

    /* access modifiers changed from: protected */
    public abstract void warn(@NonNull DownloadTask downloadTask);

    @Override // com.liulishuo.okdownload.core.listener.assist.Listener1Assist.Listener1Callback
    public final void taskStart(@NonNull DownloadTask downloadTask, @NonNull Listener1Assist.Listener1Model listener1Model) {
        started(downloadTask);
    }

    @Override // com.liulishuo.okdownload.core.listener.assist.Listener1Assist.Listener1Callback
    public void taskEnd(@NonNull DownloadTask downloadTask, @NonNull EndCause endCause, @Nullable Exception exc, @NonNull Listener1Assist.Listener1Model listener1Model) {
        switch (endCause) {
            case COMPLETED:
                completed(downloadTask);
                return;
            case CANCELED:
                canceled(downloadTask);
                return;
            case ERROR:
            case PRE_ALLOCATE_FAILED:
                error(downloadTask, exc);
                return;
            case FILE_BUSY:
            case SAME_TASK_BUSY:
                warn(downloadTask);
                return;
            default:
                Util.w("DownloadListener3", "Don't support " + endCause);
                return;
        }
    }
}
