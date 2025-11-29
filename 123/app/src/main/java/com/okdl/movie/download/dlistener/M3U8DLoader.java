package com.okdl.movie.download.dlistener;

import androidx.annotation.NonNull;
import com.common.use.util.ArrayUtils;
import com.okdl.movie.download.api.M3U8DloadListener;
import com.okdl.movie.download.data.DloadTaskInfo;
import java.util.List;

/* loaded from: classes8.dex */
public class M3U8DLoader implements M3U8DloadListener {
    private M3U8DloadListener m3U8DloadListener;
    private List<M3U8DloadListener> m3u8DloadListeners;

    public M3U8DLoader(M3U8DloadListener m3U8DloadListener, List<M3U8DloadListener> list) {
        this.m3U8DloadListener = m3U8DloadListener;
        this.m3u8DloadListeners = list;
    }

    @Override // com.okdl.movie.download.api.M3U8DloadListener
    public void taskState(@NonNull DloadTaskInfo dloadTaskInfo, int i) {
        M3U8DloadListener m3U8DloadListener = this.m3U8DloadListener;
        if (m3U8DloadListener != null) {
            m3U8DloadListener.taskState(dloadTaskInfo, i);
        }
        if (ArrayUtils.isNotEmpty(this.m3u8DloadListeners)) {
            for (M3U8DloadListener m3U8DloadListener2 : this.m3u8DloadListeners) {
                m3U8DloadListener2.taskState(dloadTaskInfo, i);
            }
        }
        if (dloadTaskInfo.getDownState() == 7) {
            dloadTaskInfo.setDownPercent(100);
            progress(dloadTaskInfo, 100);
            dloadFileSize(dloadTaskInfo, dloadTaskInfo.getDloadSize());
            speed(dloadTaskInfo, "", 0L);
        }
    }

    @Override // com.okdl.movie.download.api.M3U8DloadListener
    public void speed(@NonNull DloadTaskInfo dloadTaskInfo, String str, long j) {
        M3U8DloadListener m3U8DloadListener = this.m3U8DloadListener;
        if (m3U8DloadListener != null) {
            m3U8DloadListener.speed(dloadTaskInfo, str, j);
        }
        if (!ArrayUtils.isEmpty(this.m3u8DloadListeners)) {
            for (M3U8DloadListener m3U8DloadListener2 : this.m3u8DloadListeners) {
                m3U8DloadListener2.speed(dloadTaskInfo, str, j);
            }
        }
    }

    @Override // com.okdl.movie.download.api.M3U8DloadListener
    public void progress(@NonNull DloadTaskInfo dloadTaskInfo, int i) {
        M3U8DloadListener m3U8DloadListener = this.m3U8DloadListener;
        if (m3U8DloadListener != null) {
            m3U8DloadListener.progress(dloadTaskInfo, i);
        }
        if (!ArrayUtils.isEmpty(this.m3u8DloadListeners)) {
            for (M3U8DloadListener m3U8DloadListener2 : this.m3u8DloadListeners) {
                m3U8DloadListener2.progress(dloadTaskInfo, i);
            }
        }
    }

    @Override // com.okdl.movie.download.api.M3U8DloadListener
    public void dloadFileSize(@NonNull DloadTaskInfo dloadTaskInfo, long j) {
        M3U8DloadListener m3U8DloadListener = this.m3U8DloadListener;
        if (m3U8DloadListener != null) {
            m3U8DloadListener.dloadFileSize(dloadTaskInfo, j);
        }
        if (!ArrayUtils.isEmpty(this.m3u8DloadListeners)) {
            for (M3U8DloadListener m3U8DloadListener2 : this.m3u8DloadListeners) {
                m3U8DloadListener2.dloadFileSize(dloadTaskInfo, j);
            }
        }
    }

    public void setM3U8DloadListener(M3U8DloadListener m3U8DloadListener) {
        this.m3U8DloadListener = m3U8DloadListener;
    }
}
