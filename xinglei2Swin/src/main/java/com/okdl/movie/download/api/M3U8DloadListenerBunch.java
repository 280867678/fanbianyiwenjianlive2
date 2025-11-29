package com.okdl.movie.download.api;

import androidx.annotation.NonNull;
import com.okdl.movie.download.api.M3U8DloadListener.-CC;
import com.okdl.movie.download.data.DloadTaskInfo;

public class M3U8DloadListenerBunch implements M3U8DloadListener {
    @NonNull
    final M3U8DloadListener[] listenerList;

    public /* synthetic */ void dloadFileSize(@NonNull DloadTaskInfo dloadTaskInfo, long j) {
        -CC.$default$dloadFileSize(this, dloadTaskInfo, j);
    }

    M3U8DloadListenerBunch(@NonNull M3U8DloadListener[] m3U8DloadListenerArr) {
        this.listenerList = m3U8DloadListenerArr;
    }

    public void taskState(@NonNull DloadTaskInfo dloadTaskInfo, int i) {
        for (M3U8DloadListener taskState : this.listenerList) {
            taskState.taskState(dloadTaskInfo, i);
        }
    }

    public void speed(@NonNull DloadTaskInfo dloadTaskInfo, String str, long j) {
        for (M3U8DloadListener speed : this.listenerList) {
            speed.speed(dloadTaskInfo, str, j);
        }
    }

    public void progress(@NonNull DloadTaskInfo dloadTaskInfo, int i) {
        for (M3U8DloadListener progress : this.listenerList) {
            progress.progress(dloadTaskInfo, i);
        }
    }
}
