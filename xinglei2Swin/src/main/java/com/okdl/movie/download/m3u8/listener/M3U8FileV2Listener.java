package com.okdl.movie.download.m3u8.listener;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.liulishuo.okdownload.core.cause.ResumeFailedCause;
import com.liulishuo.okdownload.core.exception.NetworkPolicyException;
import com.liulishuo.okdownload.core.listener.DownloadListener3;
import com.liulishuo.okdownload.core.listener.assist.Listener1Assist.Listener1Model;
import com.okdl.movie.download.m3u8.M3U8DLoaderV2Task;

public class M3U8FileV2Listener extends DownloadListener3 {
    private M3U8DLoaderV2Task dLoaderTask;

    protected void canceled(@NonNull DownloadTask downloadTask) {
    }

    protected void completed(@NonNull DownloadTask downloadTask) {
    }

    public void connected(@NonNull DownloadTask downloadTask, int i, long j, long j2) {
    }

    protected void error(@NonNull DownloadTask downloadTask, @NonNull Exception exception) {
    }

    public void progress(@NonNull DownloadTask downloadTask, long j, long j2) {
    }

    public void retry(@NonNull DownloadTask downloadTask, @NonNull ResumeFailedCause resumeFailedCause) {
    }

    protected void started(@NonNull DownloadTask downloadTask) {
    }

    protected void warn(@NonNull DownloadTask downloadTask) {
    }

    public M3U8FileV2Listener(M3U8DLoaderV2Task m3U8DLoaderV2Task) {
        this.dLoaderTask = m3U8DLoaderV2Task;
    }

    public void taskEnd(@NonNull DownloadTask downloadTask, @NonNull EndCause endCause, @Nullable Exception exception, @NonNull Listener1Model listener1Model) {
        super.taskEnd(downloadTask, endCause, exception, listener1Model);
        if (endCause == EndCause.COMPLETED) {
            this.dLoaderTask.changeTaskState(2);
            this.dLoaderTask.parseM3U8ToTsTask();
        } else if ((exception instanceof NetworkPolicyException) != null) {
            this.dLoaderTask.changeTaskState(14);
        } else {
            this.dLoaderTask.changeTaskState(9);
        }
    }
}
