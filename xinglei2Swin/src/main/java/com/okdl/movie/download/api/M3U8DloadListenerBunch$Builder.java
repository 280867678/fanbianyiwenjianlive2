package com.okdl.movie.download.api;

import androidx.annotation.Nullable;
import com.liulishuo.okdownload.DownloadListener;
import java.util.ArrayList;
import java.util.List;

public class M3U8DloadListenerBunch$Builder {
    private List<M3U8DloadListener> listenerList = new ArrayList();

    public M3U8DloadListenerBunch build() {
        List list = this.listenerList;
        return new M3U8DloadListenerBunch((M3U8DloadListener[]) list.toArray(new M3U8DloadListener[list.size()]));
    }

    public M3U8DloadListenerBunch$Builder toBuilder() {
        return new M3U8DloadListenerBunch$Builder();
    }

    public M3U8DloadListenerBunch$Builder append(@Nullable M3U8DloadListener m3U8DloadListener) {
        if (!(m3U8DloadListener == null || this.listenerList.contains(m3U8DloadListener))) {
            this.listenerList.add(m3U8DloadListener);
        }
        return this;
    }

    public boolean remove(DownloadListener downloadListener) {
        return this.listenerList.remove(downloadListener);
    }
}
