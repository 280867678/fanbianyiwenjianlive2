package com.okdl.movie.download.api;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.DownloadListener;
import com.okdl.movie.download.api.M3U8DloadListener;
import com.okdl.movie.download.data.DloadTaskInfo;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public class M3U8DloadListenerBunch implements M3U8DloadListener {
    @NonNull
    final M3U8DloadListener[] listenerList;

    @Override // com.okdl.movie.download.api.M3U8DloadListener
    public /* synthetic */ void dloadFileSize(@NonNull DloadTaskInfo dloadTaskInfo, long j) {
        M3U8DloadListener.CC.$default$dloadFileSize(this, dloadTaskInfo, j);
    }

    M3U8DloadListenerBunch(@NonNull M3U8DloadListener[] m3U8DloadListenerArr) {
        this.listenerList = m3U8DloadListenerArr;
    }

    @Override // com.okdl.movie.download.api.M3U8DloadListener
    public void taskState(@NonNull DloadTaskInfo dloadTaskInfo, int i) {
        for (M3U8DloadListener m3U8DloadListener : this.listenerList) {
            m3U8DloadListener.taskState(dloadTaskInfo, i);
        }
    }

    @Override // com.okdl.movie.download.api.M3U8DloadListener
    public void speed(@NonNull DloadTaskInfo dloadTaskInfo, String str, long j) {
        for (M3U8DloadListener m3U8DloadListener : this.listenerList) {
            m3U8DloadListener.speed(dloadTaskInfo, str, j);
        }
    }

    @Override // com.okdl.movie.download.api.M3U8DloadListener
    public void progress(@NonNull DloadTaskInfo dloadTaskInfo, int i) {
        for (M3U8DloadListener m3U8DloadListener : this.listenerList) {
            m3U8DloadListener.progress(dloadTaskInfo, i);
        }
    }

    /* loaded from: classes7.dex */
    public static class Builder {
        private List<M3U8DloadListener> listenerList = new ArrayList();

        public M3U8DloadListenerBunch build() {
            List<M3U8DloadListener> list = this.listenerList;
            return new M3U8DloadListenerBunch((M3U8DloadListener[]) list.toArray(new M3U8DloadListener[list.size()]));
        }

        public Builder toBuilder() {
            return new Builder();
        }

        public Builder append(@Nullable M3U8DloadListener m3U8DloadListener) {
            if (m3U8DloadListener != null && !this.listenerList.contains(m3U8DloadListener)) {
                this.listenerList.add(m3U8DloadListener);
            }
            return this;
        }

        public boolean remove(DownloadListener downloadListener) {
            return this.listenerList.remove(downloadListener);
        }
    }
}
