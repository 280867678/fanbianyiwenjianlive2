package com.seven.movie.commonservice.cache.service;

import com.okdl.movie.download.data.DloadTaskInfo;

/* loaded from: classes10.dex */
public interface DownloadTaskListener {
    void taskStateChange(DloadTaskInfo dloadTaskInfo, int i);
}
