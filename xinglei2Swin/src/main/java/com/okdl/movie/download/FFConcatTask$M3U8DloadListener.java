package com.okdl.movie.download;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.liulishuo.okdownload.core.cause.ResumeFailedCause;
import com.liulishuo.okdownload.core.listener.DownloadListener1;
import com.liulishuo.okdownload.core.listener.assist.Listener1Assist.Listener1Model;

public class FFConcatTask$M3U8DloadListener extends DownloadListener1 {
    final /* synthetic */ FFConcatTask this$0;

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

    public FFConcatTask$M3U8DloadListener(FFConcatTask fFConcatTask) {
        this.this$0 = fFConcatTask;
    }
}
