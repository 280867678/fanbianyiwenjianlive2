package com.okdl.movie.download.dlistener;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.amazonaws.services.s3.internal.Constants;
import com.common.use.util.NetworkUtils;
import com.liulishuo.okdownload.DownloadContext;
import com.liulishuo.okdownload.DownloadContextListener;
import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.OkDownload;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.okdl.movie.download.M3U8DloaderTask;
import com.okdl.movie.download.M3U8ParallelDloader;
import com.okdl.movie.download.data.DloadTaskHelper;
import com.okdl.movie.download.data.DloadTaskInfo;

public class MovieDLoaderListener implements DownloadContextListener {
    private M3U8DloaderTask eM3U8DloaderTask;
    private DloadTaskHelper mDloadTaskHelper;
    private DloadTaskInfo mDloadTaskInfo = this.eM3U8DloaderTask.getmDloadTaskInfo();

    public MovieDLoaderListener(M3U8DloaderTask m3U8DloaderTask, DloadTaskHelper dloadTaskHelper) {
        this.eM3U8DloaderTask = m3U8DloaderTask;
        this.mDloadTaskHelper = dloadTaskHelper;
    }

    public void taskEnd(@NonNull DownloadContext downloadContext, @NonNull DownloadTask downloadTask, @NonNull EndCause endCause, @Nullable Exception exception, int i) {
        downloadContext = MovieDLoaderListener$1.$SwitchMap$com$liulishuo$okdownload$core$cause$EndCause[endCause.ordinal()];
        if (downloadContext == 1 || downloadContext == 2) {
            singleTsDownloadSuccess(downloadTask);
        } else if (downloadContext != 3) {
            singleTsDownloadError(downloadTask, exception);
        } else {
            singleTsDownloadCancel();
        }
    }

    private void singleTsDownloadSuccess(DownloadTask downloadTask) {
        this.mDloadTaskInfo.addDloadLocalTs();
        this.mDloadTaskInfo.addDloadSize(downloadTask.getFile().length());
        this.mDloadTaskHelper.writeMovieInfoSDCard(this.mDloadTaskInfo);
    }

    private void singleTsDownloadCancel() {
        if (this.mDloadTaskInfo.getDownState() == 3 || this.mDloadTaskInfo.getDownState() == 8) {
            this.eM3U8DloaderTask.pause();
        }
    }

    private void singleTsDownloadError(DownloadTask downloadTask, Exception exception) {
        downloadTask.getFile().delete();
        OkDownload.with().breakpointStore().remove(downloadTask.getId());
        if (exception != null) {
            exception.printStackTrace();
        }
    }

    public void queueEnd(@NonNull DownloadContext downloadContext, @NonNull EndCause endCause, int i) {
        StringBuilder stringBuilder;
        downloadContext = this.eM3U8DloaderTask.getmDloadTaskInfo().getDownState();
        if (downloadContext != 4) {
            downloadContext = this.eM3U8DloaderTask.checkLocalTask();
            stringBuilder = new StringBuilder();
            stringBuilder.append("queueEndqueueEndqueueEnd  curdownState:");
            stringBuilder.append(downloadContext);
            Log.i("queueEnd", stringBuilder.toString());
        }
        if (M3U8ParallelDloader.with().parallelQueueHelper().querySortTopDownloadingTask() == null) {
            M3U8ParallelDloader.with().sdcardSpaceCheck().uncheck();
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append("queueEnd mDloadTaskInfo state:");
        stringBuilder.append(downloadContext);
        stringBuilder.append(",retryTimes:");
        stringBuilder.append(this.eM3U8DloaderTask.retryTimes);
        stringBuilder.append(",cause state:");
        stringBuilder.append(endCause == null ? Constants.NULL_VERSION_ID : endCause.name());
        stringBuilder.append(",remainCount:");
        stringBuilder.append(i);
        Log.i("DDDD", stringBuilder.toString());
        if (downloadContext == 4) {
            M3U8ParallelDloader.with().processCallWait();
            this.eM3U8DloaderTask.reset();
        } else if (downloadContext != 7) {
            errorTask();
        } else {
            finishTask();
            M3U8ParallelDloader.with().processCallWait();
            this.eM3U8DloaderTask.reset();
        }
    }

    private void finishTask() {
        this.eM3U8DloaderTask.changeTaskState(7);
        this.mDloadTaskHelper.writeMovieInfoSDCard(this.mDloadTaskInfo);
    }

    private void errorTask() {
        if (NetworkUtils.isConnected()) {
            this.eM3U8DloaderTask.changeTaskState(6);
            this.eM3U8DloaderTask.reset();
            this.mDloadTaskHelper.writeMovieInfoSDCard(this.mDloadTaskInfo);
            M3U8ParallelDloader.with().processCallWait();
            return;
        }
        this.eM3U8DloaderTask.changeTaskState(12);
    }
}
