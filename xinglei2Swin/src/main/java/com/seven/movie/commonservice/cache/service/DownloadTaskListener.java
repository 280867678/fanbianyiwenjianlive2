package com.seven.movie.commonservice.cache.service;

import com.okdl.movie.download.data.DloadTaskInfo;

public interface DownloadTaskListener {
    void taskStateChange(DloadTaskInfo dloadTaskInfo, int i);
}
