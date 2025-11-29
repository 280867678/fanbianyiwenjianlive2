package com.okdl.movie.download;

import android.os.Handler;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.DownloadContext;
import com.liulishuo.okdownload.DownloadContextListener;
import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.core.cause.EndCause;

class VideoDownTask$MovieDownloadListener implements DownloadContextListener {
    final /* synthetic */ VideoDownTask this$0;

    VideoDownTask$MovieDownloadListener(VideoDownTask videoDownTask) {
        this.this$0 = videoDownTask;
    }

    public void taskEnd(@NonNull DownloadContext downloadContext, @NonNull DownloadTask downloadTask, @NonNull EndCause endCause, @Nullable Exception exception, int i) {
        if (endCause != EndCause.LAST_COMPLETED) {
            if (endCause == EndCause.COMPLETED || endCause == EndCause.CANCELED) {
                if (endCause != EndCause.CANCELED) {
                    VideoDownTask.access$402(this.this$0, null);
                    VideoDownTask.access$000(this.this$0).setDloadTsCount(VideoDownTask.access$000(this.this$0).getDloadTsCount() + 1);
                    VideoDownTask.access$000(this.this$0).addDloadSize(downloadTask.getFile().length());
                } else if (VideoDownTask.access$000(this.this$0).getDownState() == 3 || VideoDownTask.access$000(this.this$0).getDownState() == 8) {
                    this.this$0.pause();
                }
            } else if (exception == null || !(VideoDownTask.access$000(this.this$0).getDownState() == 10 || VideoDownTask.access$000(this.this$0).getDownState() == 14 || VideoDownTask.access$000(this.this$0).getDownState() == 12)) {
                if (VideoDownTask.access$400(this.this$0) > VideoDownTask.access$500()) {
                    this.this$0.changeTaskState(12);
                    downloadContext.stop();
                }
                VideoDownTask.access$408(this.this$0);
            } else {
                return;
            }
            if (VideoDownTask.access$000(this.this$0).getDownState() != 13) {
                this.this$0.dloadTaskHelper().writeMovieInfoSDCard(VideoDownTask.access$000(this.this$0));
            }
        }
    }

    public void queueEnd(@NonNull DownloadContext downloadContext, @NonNull EndCause endCause, int i) {
        if (VideoDownTask.access$000(this.this$0) != 0 && VideoDownTask.access$000(this.this$0).getMovieDloadInfo() != 0) {
            if (VideoDownTask.access$600(this.this$0) == 0 && VideoDownTask.access$700(this.this$0) < VideoDownTask.access$800() && (VideoDownTask.access$000(this.this$0).getDownState() == 3 || VideoDownTask.access$000(this.this$0).getDownState() == 8 || VideoDownTask.access$000(this.this$0).getDownState() == 12)) {
                VideoDownTask.access$708(this.this$0);
                VideoDownTask.access$402(this.this$0, 0);
                downloadContext.stop();
                if (VideoDownTask.access$000(this.this$0).getDownState() == 12) {
                    this.this$0.changeTaskState(3);
                }
                new Handler().postDelayed(new -$$Lambda$VideoDownTask$MovieDownloadListener$sSceLlKwGPbuHekGRhTWsa-_zAE(this), 1000);
                return;
            }
            downloadContext = VideoDownTask.access$000(this.this$0).getDloadTsCount();
            i = VideoDownTask.access$000(this.this$0).getMovieDloadInfo().getTotalTsCount();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("queueEnd completeCount == ");
            stringBuilder.append(downloadContext);
            stringBuilder.append("  totalTsCount == ");
            stringBuilder.append(i);
            Log.i("VVV", stringBuilder.toString());
            if (endCause == EndCause.COMPLETED || endCause == EndCause.LAST_COMPLETED) {
                if (downloadContext < i) {
                    if (VideoDownTask.access$600(this.this$0) != null) {
                    }
                }
                this.this$0.changeTaskState(7);
                if (VideoDownTask.access$000(this.this$0).getDownState() != 13) {
                    this.this$0.dloadTaskHelper().writeMovieInfoSDCard(VideoDownTask.access$000(this.this$0));
                }
            }
            if (VideoDownTask.access$000(this.this$0).getDownState() == 3) {
                this.this$0.changeTaskState(12);
            }
            if (VideoDownTask.access$000(this.this$0).getDownState() != 13) {
                this.this$0.dloadTaskHelper().writeMovieInfoSDCard(VideoDownTask.access$000(this.this$0));
            }
        }
    }

    public /* synthetic */ void lambda$queueEnd$0$VideoDownTask$MovieDownloadListener() {
        VideoDownTask.access$900(this.this$0);
    }
}
