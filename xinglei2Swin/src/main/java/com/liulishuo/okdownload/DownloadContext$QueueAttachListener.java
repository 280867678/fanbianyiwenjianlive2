package com.liulishuo.okdownload;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.core.Util;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.liulishuo.okdownload.core.listener.DownloadListener2;
import java.util.concurrent.atomic.AtomicInteger;

class DownloadContext$QueueAttachListener extends DownloadListener2 {
    @NonNull
    private final DownloadContextListener contextListener;
    @NonNull
    private final DownloadContext hostContext;
    private final AtomicInteger remainCount;

    public void taskStart(@NonNull DownloadTask downloadTask) {
    }

    DownloadContext$QueueAttachListener(@NonNull DownloadContext downloadContext, @NonNull DownloadContextListener downloadContextListener, int i) {
        this.remainCount = new AtomicInteger(i);
        this.contextListener = downloadContextListener;
        this.hostContext = downloadContext;
    }

    public void taskEnd(@NonNull DownloadTask downloadTask, @NonNull EndCause endCause, @Nullable Exception exception) {
        int decrementAndGet = this.remainCount.decrementAndGet();
        this.contextListener.taskEnd(this.hostContext, downloadTask, endCause, exception, decrementAndGet);
        if (decrementAndGet <= 0) {
            this.contextListener.queueEnd(this.hostContext, endCause, decrementAndGet);
            downloadTask = new StringBuilder();
            downloadTask.append("taskEnd and remainCount ");
            downloadTask.append(decrementAndGet);
            Util.d("DownloadContext", downloadTask.toString());
        }
    }
}
