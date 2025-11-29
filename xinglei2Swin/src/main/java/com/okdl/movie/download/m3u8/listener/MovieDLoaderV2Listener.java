package com.okdl.movie.download.m3u8.listener;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.DownloadContext;
import com.liulishuo.okdownload.DownloadContextListener;
import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.okdl.movie.download.data.DloadTaskInfo;

public class MovieDLoaderV2Listener implements DownloadContextListener {
    private DloadTaskInfo mDloadTaskInfo;

    public void queueEnd(@NonNull DownloadContext downloadContext, @NonNull EndCause endCause, int i) {
    }

    public void taskEnd(@NonNull DownloadContext downloadContext, @NonNull DownloadTask downloadTask, @NonNull EndCause endCause, @Nullable Exception exception, int i) {
    }

    public MovieDLoaderV2Listener(DloadTaskInfo dloadTaskInfo) {
        this.mDloadTaskInfo = dloadTaskInfo;
    }
}
