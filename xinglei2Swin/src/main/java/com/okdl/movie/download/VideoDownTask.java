package com.okdl.movie.download;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.common.use.util.ArrayUtils;
import com.common.use.util.StringUtils;
import com.liulishuo.okdownload.DownloadContext;
import com.liulishuo.okdownload.DownloadContext.QueueSet;
import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.DownloadTask$Builder;
import com.liulishuo.okdownload.SpeedCalculator;
import com.liulishuo.okdownload.core.Util;
import com.okdl.movie.download.api.M3U8DloadListener;
import com.okdl.movie.download.api.TaskState$TaskDloadState;
import com.okdl.movie.download.data.DloadTaskHelper;
import com.okdl.movie.download.data.DloadTaskInfo;
import com.okdl.movie.download.data.MovieDloadInfo;
import com.okdl.movie.download.data.MovieInfo;
import com.okdl.movie.download.data.TsInfo;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class VideoDownTask<E extends MovieInfo> {
    private static int MAX_CONTINUOUS_ERROR_TIMES = 30;
    private static int MAX_RETRY_TIMES = 1;
    private int continuousErrorTimes;
    M3U8DloadListener dloadListener;
    private DloadTaskHelper dloadTaskHelper;
    private com.liulishuo.okdownload.DownloadContext.Builder downloadBuilder;
    private DownloadContext downloadContext;
    private String id;
    private M3U8DloadListener m3U8DloadListener;
    private List<M3U8DloadListener> m3u8DloadListeners;
    private DownloadTask m3u8DownloadTask;
    private DloadTaskInfo<E> mDloadTaskInfo;
    private int retryTimes;
    private SpeedCalculator speedCalculator;
    private Handler uiHandler;

    public static class Builder<E extends MovieInfo> {
        private M3U8DloadListener m3U8DloadListener;
        private String movieUrl;

        public Builder(String str) {
            this.movieUrl = str;
        }

        public Builder setMovieUrl(String str) {
            this.movieUrl = str;
            return this;
        }

        public Builder setDownListener(M3U8DloadListener m3U8DloadListener) {
            this.m3U8DloadListener = m3U8DloadListener;
            return this;
        }

        public VideoDownTask builder() {
            VideoDownTask videoDownTask = new VideoDownTask(this.movieUrl);
            M3U8DloadListener m3U8DloadListener = this.m3U8DloadListener;
            if (m3U8DloadListener != null) {
                videoDownTask.setM3U8DloadListener(m3U8DloadListener);
            }
            return videoDownTask;
        }
    }

    private VideoDownTask(@NonNull String str) {
        this.retryTimes = 0;
        this.continuousErrorTimes = 0;
        this.dloadListener = new VideoDownTask$2(this);
        this.speedCalculator = new SpeedCalculator();
        this.dloadTaskHelper = new DloadTaskHelper();
        this.mDloadTaskInfo = new DloadTaskInfo(str);
        this.dloadTaskHelper.createCacheTaskInfo(this.mDloadTaskInfo);
        init();
    }

    private void init() {
        Util.enableConsoleLog();
        this.uiHandler = new Handler(Looper.getMainLooper());
        this.id = this.mDloadTaskInfo.getId();
        this.m3u8DloadListeners = new ArrayList();
        createM3U8DloadTask();
    }

    public void start() {
        this.retryTimes = 0;
        this.continuousErrorTimes = 0;
        pause();
        loadM3U8();
    }

    public String getM3U8Path() {
        return this.dloadTaskHelper.getM3U8Path(this.mDloadTaskInfo);
    }

    public void loadM3U8() {
        changeTaskState(1);
        if (this.dloadTaskHelper.checkM3U8Exits(this.mDloadTaskInfo)) {
            parseM3U8ToTsTask();
        } else {
            this.m3u8DownloadTask.enqueue(new VideoDownTask$M3u8DownloadListener(this));
        }
    }

    private synchronized void parseM3U8ToTsTask() {
        this.dloadTaskHelper.attachTsInfos(this.mDloadTaskInfo, this.dloadTaskHelper.getM3U8Path(this.mDloadTaskInfo));
        addTsTask();
        changeTaskState(2);
        M3U8ParallelDloader.with().sdcardSpaceCheck().check();
        changeTaskState(3);
        startQueueTask();
    }

    public void pause() {
        if (this.mDloadTaskInfo.getDownState() == 3 || this.mDloadTaskInfo.getDownState() == 2 || this.mDloadTaskInfo.getDownState() == 0) {
            DownloadContext downloadContext = this.downloadContext;
            if (downloadContext != null) {
                downloadContext.stop();
            }
        }
        changeTaskState(4);
    }

    public void delete() {
        pause();
        this.dloadTaskHelper.deleteLocalMovie(this.mDloadTaskInfo.getMoviePath());
        changeTaskState(13);
    }

    private void createM3U8DloadTask() {
        this.m3u8DownloadTask = createTask(M3U8ParallelDloader.getSingleton().getProxyCacheStrategy().getVideoUrl(this.mDloadTaskInfo.getMovieUrl()), this.mDloadTaskInfo.getMovieDloadInfo().getM3u8Name(), new File(this.mDloadTaskInfo.getMoviePath()));
    }

    private DownloadTask createTask(String str, String str2, File file) {
        return new DownloadTask$Builder(str, file).setFilename(str2).setSyncBufferIntervalMillis(M3U8ParallelDloader.with().getMinIntervalMillisCallbackProcess().intValue()).setConnectionCount(1).setWifiRequired(null).setPriority(100).setPassIfAlreadyCompleted(true).build();
    }

    private void createQueueTask() {
        this.downloadBuilder = new QueueSet().setSyncBufferIntervalMillis(M3U8ParallelDloader.with().getMinIntervalMillisCallbackProcess().intValue()).setParentPathFile(new File(this.mDloadTaskInfo.getMoviePath())).setWifiRequired(Boolean.valueOf(false)).commit();
    }

    private void startQueueTask() {
        com.liulishuo.okdownload.DownloadContext.Builder builder = this.downloadBuilder;
        if (builder == null) {
            start();
            return;
        }
        this.downloadContext = builder.setListener(new VideoDownTask$MovieDownloadListener(this)).build();
        this.downloadContext.start(new VideoDownTask$TSDownloadListener(this), true);
    }

    public void addTsTask() {
        createQueueTask();
        MovieDloadInfo movieDloadInfo = this.mDloadTaskInfo.getMovieDloadInfo();
        if (movieDloadInfo != null) {
            List<TsInfo> tsInfos = movieDloadInfo.getTsInfos();
            if (!ArrayUtils.isEmpty(tsInfos)) {
                String baseUrl = movieDloadInfo.getBaseUrl();
                if (!StringUtils.isEmpty(baseUrl)) {
                    String aesKey = movieDloadInfo.getAesKey();
                    if (StringUtils.isNotEmpty(aesKey)) {
                        this.downloadBuilder.bind(this.dloadTaskHelper.resultPath(baseUrl, aesKey), this.dloadTaskHelper.localTsName(aesKey));
                    }
                    for (TsInfo tsInfo : tsInfos) {
                        if (tsInfo != null) {
                            String resultPath = this.dloadTaskHelper.resultPath(baseUrl, tsInfo.getTsName());
                            String localTsName = this.dloadTaskHelper.localTsName(tsInfo.getTsName());
                            this.downloadBuilder.bind(M3U8ParallelDloader.getSingleton().getProxyCacheStrategy().getVideoUrl(resultPath), localTsName);
                        }
                    }
                }
            }
        }
    }

    public synchronized void changeTaskState(@TaskState$TaskDloadState final int i) {
        this.mDloadTaskInfo.setDownState(i);
        this.uiHandler.post(new Runnable() {
            public void run() {
                VideoDownTask videoDownTask = VideoDownTask.this;
                videoDownTask.dloadListener.taskState(videoDownTask.mDloadTaskInfo, i);
            }
        });
    }

    public DloadTaskInfo getmDloadTaskInfo() {
        return this.mDloadTaskInfo;
    }

    public void setmDloadTaskInfo(DloadTaskInfo<E> dloadTaskInfo) {
        this.mDloadTaskInfo = dloadTaskInfo;
    }

    public String getId() {
        return this.id;
    }

    public DloadTaskHelper dloadTaskHelper() {
        return this.dloadTaskHelper;
    }

    public void setM3U8DloadListener(M3U8DloadListener m3U8DloadListener) {
        this.m3U8DloadListener = m3U8DloadListener;
    }

    public M3U8DloadListener getM3U8DloadListener() {
        return this.m3U8DloadListener;
    }

    public void addM3U8DloadListener(M3U8DloadListener m3U8DloadListener) {
        if (m3U8DloadListener != null) {
            this.m3u8DloadListeners.add(m3U8DloadListener);
        }
    }

    public void removeM3U8DloadListener(M3U8DloadListener m3U8DloadListener) {
        if (m3U8DloadListener != null && this.m3u8DloadListeners.size() != 0 && this.m3u8DloadListeners.contains(m3U8DloadListener)) {
            this.m3u8DloadListeners.remove(m3U8DloadListener);
        }
    }

    private boolean checkTask() {
        int totalTsCount = this.mDloadTaskInfo.getMovieDloadInfo().getTotalTsCount();
        File[] listFiles = new File(this.mDloadTaskInfo.getMoviePath()).listFiles();
        boolean z = false;
        if (listFiles == null) {
            return false;
        }
        int i = 0;
        for (File file : listFiles) {
            String toLowerCase = file.getName().toLowerCase();
            if (toLowerCase.endsWith(".ts")) {
                i++;
            }
            if (toLowerCase.endsWith(".download")) {
                file.delete();
            }
        }
        if (i >= totalTsCount) {
            z = true;
        }
        return z;
    }

    public static Builder toBuilder(@NonNull String str) {
        return new Builder(str);
    }
}
