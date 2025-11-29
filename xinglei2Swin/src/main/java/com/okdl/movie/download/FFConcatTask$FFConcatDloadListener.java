package com.okdl.movie.download;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.DownloadContext;
import com.liulishuo.okdownload.DownloadContextListener;
import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.core.cause.EndCause;
import timber.log.Timber;

public class FFConcatTask$FFConcatDloadListener implements DownloadContextListener {
    final /* synthetic */ FFConcatTask this$0;

    public FFConcatTask$FFConcatDloadListener(FFConcatTask fFConcatTask) {
        this.this$0 = fFConcatTask;
    }

    public void taskEnd(@NonNull DownloadContext downloadContext, @NonNull DownloadTask downloadTask, @NonNull EndCause endCause, @Nullable Exception exception, int i) {
        downloadContext = Timber.tag("DDD");
        exception = new StringBuilder();
        exception.append("taskEnd remainCount:");
        exception.append(i);
        exception.append(" file:");
        exception.append(downloadTask.getFile().getPath());
        exception.append(" cause:");
        exception.append(endCause.name());
        exception.append(" url:");
        exception.append(downloadTask.getUrl());
        downloadContext.i(exception.toString(), new Object[0]);
        if (endCause == EndCause.COMPLETED) {
            FFConcatTask.access$000(this.this$0).dloadFinishM3U8(downloadTask.getFile().getPath());
        }
    }

    public void queueEnd(@NonNull DownloadContext downloadContext, @NonNull EndCause endCause, int i) {
        Timber.tag("DDD").i("queueEnd", new Object[0]);
        if (FFConcatTask.access$000(this.this$0).dloadFinish() != null) {
            FFConcatTask.access$000(this.this$0).createFFConcatFile();
            this.this$0.taskListener(1, 0);
            return;
        }
        FFConcatTask.access$100(this.this$0).stop();
        this.this$0.taskListener(false, 3);
    }
}
