package com.okdl.movie.download;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.liulishuo.okdownload.core.cause.ResumeFailedCause;
import com.liulishuo.okdownload.core.listener.DownloadListener1;
import com.liulishuo.okdownload.core.listener.assist.Listener1Assist.Listener1Model;

class VideoDownTask$TSDownloadListener extends DownloadListener1 {
    final /* synthetic */ VideoDownTask this$0;

    public void connected(@NonNull DownloadTask downloadTask, int i, long j, long j2) {
    }

    public void progress(@NonNull DownloadTask downloadTask, long j, long j2) {
    }

    public void retry(@NonNull DownloadTask downloadTask, @NonNull ResumeFailedCause resumeFailedCause) {
    }

    public void taskEnd(@NonNull DownloadTask downloadTask, @NonNull EndCause endCause, @Nullable Exception exception, @NonNull Listener1Model listener1Model) {
    }

    public void taskStart(@NonNull DownloadTask downloadTask, @NonNull Listener1Model listener1Model) {
    }

    VideoDownTask$TSDownloadListener(VideoDownTask videoDownTask) {
        this.this$0 = videoDownTask;
    }

    public void fetchProgress(@NonNull DownloadTask downloadTask, int i, long j) {
        super.fetchProgress(downloadTask, i, j);
        VideoDownTask.access$300(this.this$0).downloading(j);
        VideoDownTask.access$000(this.this$0).setNetSpeed(VideoDownTask.access$300(this.this$0).speed());
        downloadTask = this.this$0;
        downloadTask.dloadListener.speed(VideoDownTask.access$000(downloadTask), VideoDownTask.access$000(this.this$0).getNetSpeed(), j);
        downloadTask = this.this$0;
        downloadTask.dloadListener.dloadFileSize(VideoDownTask.access$000(downloadTask), VideoDownTask.access$000(this.this$0).getDloadSize());
        VideoDownTask.access$000(this.this$0).calDloadPercent();
        downloadTask = this.this$0;
        downloadTask.dloadListener.progress(VideoDownTask.access$000(downloadTask), VideoDownTask.access$000(this.this$0).getDownPercent());
    }
}
