package com.okdl.movie.download.dlistener;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.amazonaws.services.p025s3.internal.Constants;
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

/* loaded from: classes8.dex */
public class MovieDLoaderListener implements DownloadContextListener {
    private M3U8DloaderTask eM3U8DloaderTask;
    private DloadTaskHelper mDloadTaskHelper;
    private DloadTaskInfo mDloadTaskInfo;

    public MovieDLoaderListener(M3U8DloaderTask m3U8DloaderTask, DloadTaskHelper dloadTaskHelper) {
        this.eM3U8DloaderTask = m3U8DloaderTask;
        this.mDloadTaskHelper = dloadTaskHelper;
        this.mDloadTaskInfo = this.eM3U8DloaderTask.getmDloadTaskInfo();
    }

    /* renamed from: com.okdl.movie.download.dlistener.MovieDLoaderListener$1 */
    /* loaded from: classes8.dex */
    static /* synthetic */ class C35561 {
        static final /* synthetic */ int[] $SwitchMap$com$liulishuo$okdownload$core$cause$EndCause = new int[EndCause.values().length];

        static {
            try {
                $SwitchMap$com$liulishuo$okdownload$core$cause$EndCause[EndCause.LAST_COMPLETED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$liulishuo$okdownload$core$cause$EndCause[EndCause.COMPLETED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$liulishuo$okdownload$core$cause$EndCause[EndCause.CANCELED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @Override // com.liulishuo.okdownload.DownloadContextListener
    public void taskEnd(@NonNull DownloadContext downloadContext, @NonNull DownloadTask downloadTask, @NonNull EndCause endCause, @Nullable Exception exc, int i) {
        int i2 = C35561.$SwitchMap$com$liulishuo$okdownload$core$cause$EndCause[endCause.ordinal()];
        if (i2 == 1 || i2 == 2) {
            singleTsDownloadSuccess(downloadTask);
        } else if (i2 != 3) {
            singleTsDownloadError(downloadTask, exc);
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

    private void singleTsDownloadError(DownloadTask downloadTask, Exception exc) {
        downloadTask.getFile().delete();
        OkDownload.with().breakpointStore().remove(downloadTask.getId());
        if (exc != null) {
            exc.printStackTrace();
        }
    }

    @Override // com.liulishuo.okdownload.DownloadContextListener
    public void queueEnd(@NonNull DownloadContext downloadContext, @NonNull EndCause endCause, int i) {
        int downState = this.eM3U8DloaderTask.getmDloadTaskInfo().getDownState();
        if (!(downState == 4 || downState == 16)) {
            downState = this.eM3U8DloaderTask.checkLocalTask();
            Log.i("queueEnd", "queueEndqueueEndqueueEnd  curdownState:" + downState);
        }
        if (M3U8ParallelDloader.with().parallelQueueHelper().querySortTopDownloadingTask() == null) {
            M3U8ParallelDloader.with().sdcardSpaceCheck().uncheck();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("queueEnd mDloadTaskInfo state:");
        sb.append(downState);
        sb.append(",retryTimes:");
        sb.append(this.eM3U8DloaderTask.retryTimes);
        sb.append(",cause state:");
        sb.append(endCause == null ? Constants.NULL_VERSION_ID : endCause.name());
        sb.append(",remainCount:");
        sb.append(i);
        Log.i("DDDD", sb.toString());
        if (downState == 4) {
            M3U8ParallelDloader.with().processCallWait();
            this.eM3U8DloaderTask.reset();
        } else if (downState == 7) {
            finishTask();
            M3U8ParallelDloader.with().processCallWait();
            this.eM3U8DloaderTask.reset();
        } else if (downState != 16) {
            errorTask(6);
        } else {
            errorTask(16);
        }
    }

    private void finishTask() {
        this.eM3U8DloaderTask.changeTaskState(7);
        this.mDloadTaskHelper.writeMovieInfoSDCard(this.mDloadTaskInfo);
    }

    private void errorTask(int i) {
        if (!NetworkUtils.isConnected()) {
            this.eM3U8DloaderTask.changeTaskState(12);
            return;
        }
        this.eM3U8DloaderTask.changeTaskState(i);
        this.eM3U8DloaderTask.reset();
        this.mDloadTaskHelper.writeMovieInfoSDCard(this.mDloadTaskInfo);
        M3U8ParallelDloader.with().processCallWait();
    }
}
