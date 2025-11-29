package com.okdl.movie.download;

import androidx.annotation.NonNull;
import com.common.use.util.ArrayUtils;
import com.okdl.movie.download.api.M3U8DloadListener;
import com.okdl.movie.download.data.DloadTaskInfo;

class VideoDownTask$2 implements M3U8DloadListener {
    final /* synthetic */ VideoDownTask this$0;

    VideoDownTask$2(VideoDownTask videoDownTask) {
        this.this$0 = videoDownTask;
    }

    public void taskState(@NonNull DloadTaskInfo dloadTaskInfo, int i) {
        if (VideoDownTask.access$100(this.this$0) != null) {
            VideoDownTask.access$100(this.this$0).taskState(dloadTaskInfo, i);
        }
        if (!ArrayUtils.isEmpty(VideoDownTask.access$200(this.this$0))) {
            for (M3U8DloadListener taskState : VideoDownTask.access$200(this.this$0)) {
                taskState.taskState(dloadTaskInfo, i);
            }
        }
    }

    public void speed(@NonNull DloadTaskInfo dloadTaskInfo, String str, long j) {
        if (VideoDownTask.access$100(this.this$0) != null) {
            VideoDownTask.access$100(this.this$0).speed(dloadTaskInfo, str, j);
        }
        if (!ArrayUtils.isEmpty(VideoDownTask.access$200(this.this$0))) {
            for (M3U8DloadListener speed : VideoDownTask.access$200(this.this$0)) {
                speed.speed(dloadTaskInfo, str, j);
            }
        }
    }

    public void progress(@NonNull DloadTaskInfo dloadTaskInfo, int i) {
        if (VideoDownTask.access$100(this.this$0) != null) {
            VideoDownTask.access$100(this.this$0).progress(dloadTaskInfo, i);
        }
        if (!ArrayUtils.isEmpty(VideoDownTask.access$200(this.this$0))) {
            for (M3U8DloadListener progress : VideoDownTask.access$200(this.this$0)) {
                progress.progress(dloadTaskInfo, i);
            }
        }
    }

    public void dloadFileSize(@NonNull DloadTaskInfo dloadTaskInfo, long j) {
        if (VideoDownTask.access$100(this.this$0) != null) {
            VideoDownTask.access$100(this.this$0).dloadFileSize(dloadTaskInfo, j);
        }
        if (!ArrayUtils.isEmpty(VideoDownTask.access$200(this.this$0))) {
            for (M3U8DloadListener dloadFileSize : VideoDownTask.access$200(this.this$0)) {
                dloadFileSize.dloadFileSize(dloadTaskInfo, j);
            }
        }
    }
}
