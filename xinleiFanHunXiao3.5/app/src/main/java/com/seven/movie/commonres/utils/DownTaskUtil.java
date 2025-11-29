package com.seven.movie.commonres.utils;

import com.okdl.movie.download.M3U8DloaderTask;
import com.okdl.movie.download.M3U8ParallelDloader;
import com.seven.movie.commonservice.cache.bean.DownloadData;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class DownTaskUtil {
    public static M3U8DloaderTask getDownTaskByVideoId(int i) {
        for (M3U8DloaderTask m3U8DloaderTask : M3U8ParallelDloader.with().queryAllTask()) {
            if (((DownloadData) m3U8DloaderTask.getmDloadTaskInfo().getMovieDloadInfo().getMovieInfo()).getVideoInfoId() == i) {
                return m3U8DloaderTask;
            }
        }
        return null;
    }

    public static M3U8DloaderTask getDownTaskByVideoId(String str) {
        for (M3U8DloaderTask m3U8DloaderTask : M3U8ParallelDloader.with().queryAllTask()) {
            if (((DownloadData) m3U8DloaderTask.getmDloadTaskInfo().getMovieDloadInfo().getMovieInfo()).getId().equals(str)) {
                return m3U8DloaderTask;
            }
        }
        return null;
    }

    public static List<M3U8DloaderTask> getCompleteTasksByVideoInfoId(long j) {
        List<M3U8DloaderTask> queryAllCompleteTask = M3U8ParallelDloader.with().parallelQueueHelper().queryAllCompleteTask();
        ArrayList arrayList = new ArrayList();
        for (M3U8DloaderTask m3U8DloaderTask : queryAllCompleteTask) {
            if (j == ((DownloadData) m3U8DloaderTask.getmDloadTaskInfo().getMovieDloadInfo().getMovieInfo()).getVideoInfoId()) {
                arrayList.add(m3U8DloaderTask);
            }
        }
        return arrayList;
    }
}
