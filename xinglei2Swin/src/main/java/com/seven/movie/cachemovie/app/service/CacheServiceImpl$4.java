package com.seven.movie.cachemovie.app.service;

import com.okdl.movie.download.M3U8DloaderTask;
import com.seven.movie.commonservice.cache.bean.DownloadData;
import java.util.Comparator;

class CacheServiceImpl$4 implements Comparator<M3U8DloaderTask> {
    final /* synthetic */ CacheServiceImpl this$0;

    CacheServiceImpl$4(CacheServiceImpl cacheServiceImpl) {
        this.this$0 = cacheServiceImpl;
    }

    public int compare(M3U8DloaderTask m3U8DloaderTask, M3U8DloaderTask m3U8DloaderTask2) {
        return ((DownloadData) m3U8DloaderTask.getmDloadTaskInfo().getMovieDloadInfo().getMovieInfo()).getSortNum() - ((DownloadData) m3U8DloaderTask2.getmDloadTaskInfo().getMovieDloadInfo().getMovieInfo()).getSortNum();
    }
}
