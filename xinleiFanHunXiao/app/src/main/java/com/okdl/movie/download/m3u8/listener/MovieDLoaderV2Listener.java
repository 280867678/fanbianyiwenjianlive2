package com.okdl.movie.download.m3u8.listener;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.DownloadContext;
import com.liulishuo.okdownload.DownloadContextListener;
import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.okdl.movie.download.data.DloadTaskInfo;

/* loaded from: classes8.dex */
public class MovieDLoaderV2Listener implements DownloadContextListener {
    private DloadTaskInfo mDloadTaskInfo;

    @Override // com.liulishuo.okdownload.DownloadContextListener
    public void queueEnd(@NonNull DownloadContext downloadContext, @NonNull EndCause endCause, int i) {
    }

    @Override // com.liulishuo.okdownload.DownloadContextListener
    public void taskEnd(@NonNull DownloadContext downloadContext, @NonNull DownloadTask downloadTask, @NonNull EndCause endCause, @Nullable Exception exc, int i) {
    }

    public MovieDLoaderV2Listener(DloadTaskInfo dloadTaskInfo) {
        this.mDloadTaskInfo = dloadTaskInfo;
    }
}
