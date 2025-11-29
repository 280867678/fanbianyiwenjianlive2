package com.okdl.movie.download.api;

import androidx.annotation.NonNull;
import com.okdl.movie.download.data.DloadTaskInfo;

public interface M3U8DloadListener {

    public final /* synthetic */ class -CC {
        public static void $default$dloadFileSize(@NonNull M3U8DloadListener m3U8DloadListener, DloadTaskInfo dloadTaskInfo, long j) {
        }

        public static void $default$progress(@NonNull M3U8DloadListener m3U8DloadListener, DloadTaskInfo dloadTaskInfo, int i) {
        }

        public static void $default$speed(@NonNull M3U8DloadListener m3U8DloadListener, DloadTaskInfo dloadTaskInfo, String str, long j) {
        }
    }

    void dloadFileSize(@NonNull DloadTaskInfo dloadTaskInfo, long j);

    void progress(@NonNull DloadTaskInfo dloadTaskInfo, int i);

    void speed(@NonNull DloadTaskInfo dloadTaskInfo, String str, long j);

    void taskState(@NonNull DloadTaskInfo dloadTaskInfo, @TaskState$TaskDloadState int i);
}
