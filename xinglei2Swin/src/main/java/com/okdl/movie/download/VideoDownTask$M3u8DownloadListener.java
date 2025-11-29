package com.okdl.movie.download;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.liulishuo.okdownload.core.cause.ResumeFailedCause;
import com.liulishuo.okdownload.core.exception.NetworkPolicyException;
import com.liulishuo.okdownload.core.listener.DownloadListener3;
import com.liulishuo.okdownload.core.listener.assist.Listener1Assist.Listener1Model;

class VideoDownTask$M3u8DownloadListener extends DownloadListener3 {
    final /* synthetic */ VideoDownTask this$0;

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

    VideoDownTask$M3u8DownloadListener(VideoDownTask videoDownTask) {
        this.this$0 = videoDownTask;
    }

    public void taskEnd(@NonNull DownloadTask downloadTask, @NonNull EndCause endCause, @Nullable Exception exception, @NonNull Listener1Model listener1Model) {
        super.taskEnd(downloadTask, endCause, exception, listener1Model);
        if (endCause == EndCause.COMPLETED) {
            this.this$0.changeTaskState(2);
            VideoDownTask.access$1000(this.this$0);
        } else if ((exception instanceof NetworkPolicyException) != null) {
            this.this$0.changeTaskState(14);
        } else {
            this.this$0.changeTaskState(9);
        }
    }
}
