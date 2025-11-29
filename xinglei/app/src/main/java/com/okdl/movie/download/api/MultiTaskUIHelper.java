package com.okdl.movie.download.api;

import android.util.ArrayMap;
import androidx.annotation.NonNull;
import com.common.use.util.StringUtils;
import com.okdl.movie.download.M3U8DloaderTask;
import com.okdl.movie.download.M3U8ParallelDloader;
import com.okdl.movie.download.data.DloadTaskInfo;

/* loaded from: classes8.dex */
public abstract class MultiTaskUIHelper<T> implements M3U8DloadListener {
    protected ArrayMap<String, T> holderMap = new ArrayMap<>();
    private boolean isOriginalListener = true;

    protected void curTaskChangeFileSize(@NonNull T t, @NonNull DloadTaskInfo dloadTaskInfo, long j) {
    }

    protected abstract void curTaskChangeProgress(@NonNull T t, @NonNull DloadTaskInfo dloadTaskInfo, int i);

    protected abstract void curTaskChangeSpeed(@NonNull T t, @NonNull DloadTaskInfo dloadTaskInfo, String str, long j);

    protected abstract void curTaskChangeState(@NonNull T t, @NonNull DloadTaskInfo dloadTaskInfo, int i);

    protected abstract void resetData(T t, M3U8DloaderTask m3U8DloaderTask);

    public void initHolder(@NonNull T t, @NonNull M3U8DloaderTask m3U8DloaderTask) {
        bind(t, m3U8DloaderTask);
        resetData(t, m3U8DloaderTask);
    }

    protected void bind(T t, M3U8DloaderTask m3U8DloaderTask) {
        int size = this.holderMap.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            } else if (this.holderMap.valueAt(i) == t) {
                if (!this.isOriginalListener) {
                    removeListener(m3U8DloaderTask.getId());
                }
                this.holderMap.removeAt(i);
            } else {
                i++;
            }
        }
        if (this.isOriginalListener) {
            m3U8DloaderTask.setM3U8DloadListener(this);
        } else {
            m3U8DloaderTask.addM3U8DloadListener(this);
        }
        this.holderMap.put(m3U8DloaderTask.getId(), t);
    }

    public void unbind() {
        ArrayMap<String, T> arrayMap = this.holderMap;
        if (!(arrayMap == null || arrayMap.size() == 0)) {
            for (String str : this.holderMap.keySet()) {
                removeListener(str);
            }
        }
    }

    private void removeListener(String str) {
        M3U8DloaderTask queryTaskById;
        if (!StringUtils.isEmpty(str) && (queryTaskById = M3U8ParallelDloader.with().parallelQueueHelper().queryTaskById(str)) != null && !this.isOriginalListener) {
            queryTaskById.removeM3U8DloadListener(this);
        }
    }

    @Override // com.okdl.movie.download.api.M3U8DloadListener
    public void taskState(@NonNull DloadTaskInfo dloadTaskInfo, int i) {
        T viewHolder = getViewHolder(dloadTaskInfo);
        if (viewHolder != null) {
            curTaskChangeState(viewHolder, dloadTaskInfo, i);
        }
    }

    @Override // com.okdl.movie.download.api.M3U8DloadListener
    public void speed(@NonNull DloadTaskInfo dloadTaskInfo, String str, long j) {
        T viewHolder = getViewHolder(dloadTaskInfo);
        if (viewHolder != null) {
            curTaskChangeSpeed(viewHolder, dloadTaskInfo, str, j);
        }
    }

    @Override // com.okdl.movie.download.api.M3U8DloadListener
    public void progress(@NonNull DloadTaskInfo dloadTaskInfo, int i) {
        T viewHolder = getViewHolder(dloadTaskInfo);
        if (viewHolder != null) {
            curTaskChangeProgress(viewHolder, dloadTaskInfo, i);
        }
    }

    @Override // com.okdl.movie.download.api.M3U8DloadListener
    public void dloadFileSize(@NonNull DloadTaskInfo dloadTaskInfo, long j) {
        T viewHolder = getViewHolder(dloadTaskInfo);
        if (viewHolder != null) {
            curTaskChangeFileSize(viewHolder, dloadTaskInfo, j);
        }
    }

    private T getViewHolder(@NonNull DloadTaskInfo dloadTaskInfo) {
        T t = this.holderMap.get(dloadTaskInfo.getId());
        if (t == null) {
            return null;
        }
        return t;
    }

    public boolean isOriginalListener() {
        return this.isOriginalListener;
    }

    public void setOriginalListener(boolean z) {
        this.isOriginalListener = z;
    }
}
