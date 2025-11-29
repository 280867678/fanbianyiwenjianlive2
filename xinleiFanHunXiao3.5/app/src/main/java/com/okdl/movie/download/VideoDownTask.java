package com.okdl.movie.download;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.common.use.util.ArrayUtils;
import com.common.use.util.StringUtils;
import com.liulishuo.okdownload.DownloadContext;
import com.liulishuo.okdownload.DownloadContextListener;
import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.SpeedCalculator;
import com.liulishuo.okdownload.core.Util;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.liulishuo.okdownload.core.cause.ResumeFailedCause;
import com.liulishuo.okdownload.core.exception.NetworkPolicyException;
import com.liulishuo.okdownload.core.listener.DownloadListener1;
import com.liulishuo.okdownload.core.listener.DownloadListener3;
import com.liulishuo.okdownload.core.listener.assist.Listener1Assist;
import com.okdl.movie.download.VideoDownTask;
import com.okdl.movie.download.api.M3U8DloadListener;
import com.okdl.movie.download.api.TaskState;
import com.okdl.movie.download.data.DloadTaskHelper;
import com.okdl.movie.download.data.DloadTaskInfo;
import com.okdl.movie.download.data.MovieDloadInfo;
import com.okdl.movie.download.data.MovieInfo;
import com.okdl.movie.download.data.TsInfo;
import com.okdl.movie.download.domain.MatchM3U8;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public class VideoDownTask<E extends MovieInfo> {
    private static int MAX_CONTINUOUS_ERROR_TIMES = 30;
    private static int MAX_RETRY_TIMES = 1;
    private int continuousErrorTimes;
    M3U8DloadListener dloadListener;
    private DloadTaskHelper dloadTaskHelper;
    private DownloadContext.Builder downloadBuilder;
    private DownloadContext downloadContext;

    /* renamed from: id */
    private String f1462id;
    private M3U8DloadListener m3U8DloadListener;
    private List<M3U8DloadListener> m3u8DloadListeners;
    private DownloadTask m3u8DownloadTask;
    private DloadTaskInfo<E> mDloadTaskInfo;
    private int retryTimes;
    private SpeedCalculator speedCalculator;
    private Handler uiHandler;

    static /* synthetic */ int access$408(VideoDownTask videoDownTask) {
        int i = videoDownTask.continuousErrorTimes;
        videoDownTask.continuousErrorTimes = i + 1;
        return i;
    }

    static /* synthetic */ int access$708(VideoDownTask videoDownTask) {
        int i = videoDownTask.retryTimes;
        videoDownTask.retryTimes = i + 1;
        return i;
    }

    private VideoDownTask(@NonNull String str) {
        this.retryTimes = 0;
        this.continuousErrorTimes = 0;
        this.dloadListener = new M3U8DloadListener() { // from class: com.okdl.movie.download.VideoDownTask.2
            @Override // com.okdl.movie.download.api.M3U8DloadListener
            public void taskState(@NonNull DloadTaskInfo dloadTaskInfo, int i) {
                if (VideoDownTask.this.m3U8DloadListener != null) {
                    VideoDownTask.this.m3U8DloadListener.taskState(dloadTaskInfo, i);
                }
                if (!ArrayUtils.isEmpty(VideoDownTask.this.m3u8DloadListeners)) {
                    for (M3U8DloadListener m3U8DloadListener : VideoDownTask.this.m3u8DloadListeners) {
                        m3U8DloadListener.taskState(dloadTaskInfo, i);
                    }
                }
            }

            @Override // com.okdl.movie.download.api.M3U8DloadListener
            public void speed(@NonNull DloadTaskInfo dloadTaskInfo, String str2, long j) {
                if (VideoDownTask.this.m3U8DloadListener != null) {
                    VideoDownTask.this.m3U8DloadListener.speed(dloadTaskInfo, str2, j);
                }
                if (!ArrayUtils.isEmpty(VideoDownTask.this.m3u8DloadListeners)) {
                    for (M3U8DloadListener m3U8DloadListener : VideoDownTask.this.m3u8DloadListeners) {
                        m3U8DloadListener.speed(dloadTaskInfo, str2, j);
                    }
                }
            }

            @Override // com.okdl.movie.download.api.M3U8DloadListener
            public void progress(@NonNull DloadTaskInfo dloadTaskInfo, int i) {
                if (VideoDownTask.this.m3U8DloadListener != null) {
                    VideoDownTask.this.m3U8DloadListener.progress(dloadTaskInfo, i);
                }
                if (!ArrayUtils.isEmpty(VideoDownTask.this.m3u8DloadListeners)) {
                    for (M3U8DloadListener m3U8DloadListener : VideoDownTask.this.m3u8DloadListeners) {
                        m3U8DloadListener.progress(dloadTaskInfo, i);
                    }
                }
            }

            @Override // com.okdl.movie.download.api.M3U8DloadListener
            public void dloadFileSize(@NonNull DloadTaskInfo dloadTaskInfo, long j) {
                if (VideoDownTask.this.m3U8DloadListener != null) {
                    VideoDownTask.this.m3U8DloadListener.dloadFileSize(dloadTaskInfo, j);
                }
                if (!ArrayUtils.isEmpty(VideoDownTask.this.m3u8DloadListeners)) {
                    for (M3U8DloadListener m3U8DloadListener : VideoDownTask.this.m3u8DloadListeners) {
                        m3U8DloadListener.dloadFileSize(dloadTaskInfo, j);
                    }
                }
            }
        };
        this.speedCalculator = new SpeedCalculator();
        this.dloadTaskHelper = new DloadTaskHelper();
        this.mDloadTaskInfo = new DloadTaskInfo<>(str);
        this.dloadTaskHelper.createCacheTaskInfo(this.mDloadTaskInfo);
        init();
    }

    private void init() {
        Util.enableConsoleLog();
        this.uiHandler = new Handler(Looper.getMainLooper());
        this.f1462id = this.mDloadTaskInfo.getId();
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
            this.m3u8DownloadTask.enqueue(new M3u8DownloadListener());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void parseM3U8ToTsTask() {
        this.dloadTaskHelper.attachTsInfos(this.mDloadTaskInfo, this.dloadTaskHelper.getM3U8Path(this.mDloadTaskInfo));
        addTsTask();
        changeTaskState(2);
        M3U8ParallelDloader.with().sdcardSpaceCheck().check();
        changeTaskState(3);
        startQueueTask();
    }

    public void pause() {
        DownloadContext downloadContext;
        if ((this.mDloadTaskInfo.getDownState() == 3 || this.mDloadTaskInfo.getDownState() == 2 || this.mDloadTaskInfo.getDownState() == 0) && (downloadContext = this.downloadContext) != null) {
            downloadContext.stop();
        }
        changeTaskState(4);
    }

    public void stop() {
        DownloadContext downloadContext = this.downloadContext;
        if (downloadContext != null) {
            downloadContext.stop();
        }
    }

    public void delete() {
        pause();
        this.dloadTaskHelper.deleteLocalMovie(this.mDloadTaskInfo.getMoviePath());
        changeTaskState(13);
    }

    public void deleteM3U8File() {
        this.dloadTaskHelper.deleteM3U8File(this.mDloadTaskInfo);
    }

    private void createM3U8DloadTask() {
        this.m3u8DownloadTask = createTask(MatchM3U8.getInstance().fetchSourceUrl(M3U8ParallelDloader.getSingleton().getProxyCacheStrategy().getVideoUrl(this.mDloadTaskInfo.getMovieUrl())), this.mDloadTaskInfo.getMovieDloadInfo().getM3u8Name(), new File(this.mDloadTaskInfo.getMoviePath()));
    }

    private DownloadTask createTask(String str, String str2, File file) {
        return new DownloadTask.Builder(str, file).setFilename(str2).setSyncBufferIntervalMillis(M3U8ParallelDloader.with().getMinIntervalMillisCallbackProcess().intValue()).setConnectionCount(1).setWifiRequired(false).setPriority(100).setPassIfAlreadyCompleted(true).build();
    }

    private void createQueueTask() {
        this.downloadBuilder = new DownloadContext.QueueSet().setSyncBufferIntervalMillis(M3U8ParallelDloader.with().getMinIntervalMillisCallbackProcess().intValue()).setParentPathFile(new File(this.mDloadTaskInfo.getMoviePath())).setWifiRequired(false).commit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startQueueTask() {
        DownloadContext.Builder builder = this.downloadBuilder;
        if (builder == null) {
            start();
            return;
        }
        this.downloadContext = builder.setListener(new MovieDownloadListener()).build();
        this.downloadContext.start(new TSDownloadListener(), true);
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
                        String resultPath = this.dloadTaskHelper.resultPath(baseUrl, aesKey);
                        String localTsName = this.dloadTaskHelper.localTsName(aesKey);
                        if (!resultPath.contains("?")) {
                            resultPath = resultPath + "?type=" + movieDloadInfo.getType();
                        } else if (!resultPath.contains("type=")) {
                            resultPath = resultPath + "&type=" + movieDloadInfo.getType();
                        }
                        this.downloadBuilder.bind(M3U8ParallelDloader.getSingleton().getProxyCacheStrategy().getVideoUrl(resultPath), localTsName);
                    }
                    for (TsInfo tsInfo : tsInfos) {
                        if (tsInfo != null) {
                            String resultPath2 = this.dloadTaskHelper.resultPath(baseUrl, tsInfo.getTsName());
                            String tsPram = tsInfo.getTsPram();
                            if (!StringUtils.isNotEmpty(tsPram)) {
                                String type = movieDloadInfo.getType();
                                if (StringUtils.isNotEmpty(type)) {
                                    resultPath2 = resultPath2.contains("?") ? resultPath2 + "&type=" + type : resultPath2 + "?type=" + type;
                                }
                            } else if (tsPram.contains("type=")) {
                                resultPath2 = resultPath2 + "?" + tsPram;
                            } else {
                                String type2 = movieDloadInfo.getType();
                                resultPath2 = StringUtils.isEmpty(type2) ? resultPath2 + "?" + tsPram : resultPath2 + "?" + tsPram + "&type=" + type2;
                            }
                            this.downloadBuilder.bind(M3U8ParallelDloader.getSingleton().getProxyCacheStrategy().getVideoUrl(resultPath2), this.dloadTaskHelper.localTsName(tsInfo.getTsName()));
                        }
                    }
                }
            }
        }
    }

    public synchronized void changeTaskState(@TaskState.TaskDloadState final int i) {
        this.mDloadTaskInfo.setDownState(i);
        this.uiHandler.post(new Runnable() { // from class: com.okdl.movie.download.VideoDownTask.1
            @Override // java.lang.Runnable
            public void run() {
                VideoDownTask videoDownTask = VideoDownTask.this;
                videoDownTask.dloadListener.taskState(videoDownTask.mDloadTaskInfo, i);
                if (i == 16) {
                    VideoDownTask.this.deleteM3U8File();
                }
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
        return this.f1462id;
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

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes8.dex */
    public class TSDownloadListener extends DownloadListener1 {
        @Override // com.liulishuo.okdownload.core.listener.assist.Listener1Assist.Listener1Callback
        public void connected(@NonNull DownloadTask downloadTask, int i, long j, long j2) {
        }

        @Override // com.liulishuo.okdownload.core.listener.assist.Listener1Assist.Listener1Callback
        public void progress(@NonNull DownloadTask downloadTask, long j, long j2) {
        }

        @Override // com.liulishuo.okdownload.core.listener.assist.Listener1Assist.Listener1Callback
        public void retry(@NonNull DownloadTask downloadTask, @NonNull ResumeFailedCause resumeFailedCause) {
        }

        @Override // com.liulishuo.okdownload.core.listener.assist.Listener1Assist.Listener1Callback
        public void taskStart(@NonNull DownloadTask downloadTask, @NonNull Listener1Assist.Listener1Model listener1Model) {
        }

        TSDownloadListener() {
        }

        @Override // com.liulishuo.okdownload.core.listener.assist.Listener1Assist.Listener1Callback
        public void taskEnd(@NonNull DownloadTask downloadTask, @NonNull EndCause endCause, @Nullable Exception exc, @NonNull Listener1Assist.Listener1Model listener1Model) {
            if (exc != null) {
                exc.printStackTrace();
                String message = exc.getMessage();
                if (StringUtils.isNotEmpty(message) && message.contains("internal 403 with")) {
                    VideoDownTask.this.changeTaskState(16);
                }
            }
        }

        @Override // com.liulishuo.okdownload.core.listener.DownloadListener1, com.liulishuo.okdownload.DownloadListener
        public void fetchProgress(@NonNull DownloadTask downloadTask, int i, long j) {
            super.fetchProgress(downloadTask, i, j);
            VideoDownTask.this.speedCalculator.downloading(j);
            VideoDownTask.this.mDloadTaskInfo.setNetSpeed(VideoDownTask.this.speedCalculator.speed());
            VideoDownTask videoDownTask = VideoDownTask.this;
            videoDownTask.dloadListener.speed(videoDownTask.mDloadTaskInfo, VideoDownTask.this.mDloadTaskInfo.getNetSpeed(), j);
            VideoDownTask videoDownTask2 = VideoDownTask.this;
            videoDownTask2.dloadListener.dloadFileSize(videoDownTask2.mDloadTaskInfo, VideoDownTask.this.mDloadTaskInfo.getDloadSize());
            VideoDownTask.this.mDloadTaskInfo.calDloadPercent();
            VideoDownTask videoDownTask3 = VideoDownTask.this;
            videoDownTask3.dloadListener.progress(videoDownTask3.mDloadTaskInfo, VideoDownTask.this.mDloadTaskInfo.getDownPercent());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes8.dex */
    public class MovieDownloadListener implements DownloadContextListener {
        MovieDownloadListener() {
        }

        @Override // com.liulishuo.okdownload.DownloadContextListener
        public void taskEnd(@NonNull DownloadContext downloadContext, @NonNull DownloadTask downloadTask, @NonNull EndCause endCause, @Nullable Exception exc, int i) {
            if (endCause != EndCause.LAST_COMPLETED) {
                if (endCause == EndCause.COMPLETED || endCause == EndCause.CANCELED) {
                    if (endCause != EndCause.CANCELED) {
                        VideoDownTask.this.continuousErrorTimes = 0;
                        VideoDownTask.this.mDloadTaskInfo.setDloadTsCount(VideoDownTask.this.mDloadTaskInfo.getDloadTsCount() + 1);
                        VideoDownTask.this.mDloadTaskInfo.addDloadSize(downloadTask.getFile().length());
                    } else if (VideoDownTask.this.mDloadTaskInfo.getDownState() == 3 || VideoDownTask.this.mDloadTaskInfo.getDownState() == 8) {
                        VideoDownTask.this.pause();
                    }
                } else if (exc == null || !(VideoDownTask.this.mDloadTaskInfo.getDownState() == 10 || VideoDownTask.this.mDloadTaskInfo.getDownState() == 14 || VideoDownTask.this.mDloadTaskInfo.getDownState() == 12)) {
                    if (VideoDownTask.this.continuousErrorTimes > VideoDownTask.MAX_CONTINUOUS_ERROR_TIMES) {
                        VideoDownTask.this.changeTaskState(12);
                        downloadContext.stop();
                    }
                    VideoDownTask.access$408(VideoDownTask.this);
                } else {
                    return;
                }
                if (VideoDownTask.this.mDloadTaskInfo.getDownState() != 13) {
                    VideoDownTask.this.dloadTaskHelper().writeMovieInfoSDCard(VideoDownTask.this.mDloadTaskInfo);
                }
            }
        }

        @Override // com.liulishuo.okdownload.DownloadContextListener
        public void queueEnd(@NonNull DownloadContext downloadContext, @NonNull EndCause endCause, int i) {
            if (VideoDownTask.this.mDloadTaskInfo != null && VideoDownTask.this.mDloadTaskInfo.getMovieDloadInfo() != null) {
                if (VideoDownTask.this.checkTask() || VideoDownTask.this.retryTimes >= VideoDownTask.MAX_RETRY_TIMES || !(VideoDownTask.this.mDloadTaskInfo.getDownState() == 3 || VideoDownTask.this.mDloadTaskInfo.getDownState() == 8 || VideoDownTask.this.mDloadTaskInfo.getDownState() == 12)) {
                    int dloadTsCount = VideoDownTask.this.mDloadTaskInfo.getDloadTsCount();
                    int totalTsCount = VideoDownTask.this.mDloadTaskInfo.getMovieDloadInfo().getTotalTsCount();
                    Log.i("VVV", "queueEnd completeCount == " + dloadTsCount + "  totalTsCount == " + totalTsCount);
                    if ((endCause == EndCause.COMPLETED || endCause == EndCause.LAST_COMPLETED) && (dloadTsCount >= totalTsCount || VideoDownTask.this.checkTask())) {
                        VideoDownTask.this.changeTaskState(7);
                    } else if (VideoDownTask.this.mDloadTaskInfo.getDownState() == 3) {
                        VideoDownTask.this.changeTaskState(12);
                    }
                    if (VideoDownTask.this.mDloadTaskInfo.getDownState() != 13) {
                        VideoDownTask.this.dloadTaskHelper().writeMovieInfoSDCard(VideoDownTask.this.mDloadTaskInfo);
                        return;
                    }
                    return;
                }
                VideoDownTask.access$708(VideoDownTask.this);
                VideoDownTask.this.continuousErrorTimes = 0;
                downloadContext.stop();
                if (VideoDownTask.this.mDloadTaskInfo.getDownState() == 12) {
                    VideoDownTask.this.changeTaskState(3);
                }
                new Handler().postDelayed(new Runnable() { // from class: com.okdl.movie.download.-$$Lambda$VideoDownTask$MovieDownloadListener$sSceLlKwGPbuHekGRhTWsa-_zAE
                    @Override // java.lang.Runnable
                    public final void run() {
                        VideoDownTask.MovieDownloadListener.this.lambda$queueEnd$0$VideoDownTask$MovieDownloadListener();
                    }
                }, 1000L);
            }
        }

        public /* synthetic */ void lambda$queueEnd$0$VideoDownTask$MovieDownloadListener() {
            VideoDownTask.this.startQueueTask();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean checkTask() {
        int totalTsCount = this.mDloadTaskInfo.getMovieDloadInfo().getTotalTsCount();
        File[] listFiles = new File(this.mDloadTaskInfo.getMoviePath()).listFiles();
        if (listFiles == null) {
            return false;
        }
        int i = 0;
        for (File file : listFiles) {
            String lowerCase = file.getName().toLowerCase();
            if (lowerCase.endsWith(".ts")) {
                i++;
            }
            if (lowerCase.endsWith(".download")) {
                file.delete();
            }
        }
        return i >= totalTsCount;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes8.dex */
    public class M3u8DownloadListener extends DownloadListener3 {
        @Override // com.liulishuo.okdownload.core.listener.DownloadListener3
        protected void canceled(@NonNull DownloadTask downloadTask) {
        }

        @Override // com.liulishuo.okdownload.core.listener.DownloadListener3
        protected void completed(@NonNull DownloadTask downloadTask) {
        }

        @Override // com.liulishuo.okdownload.core.listener.assist.Listener1Assist.Listener1Callback
        public void connected(@NonNull DownloadTask downloadTask, int i, long j, long j2) {
        }

        @Override // com.liulishuo.okdownload.core.listener.DownloadListener3
        protected void error(@NonNull DownloadTask downloadTask, @NonNull Exception exc) {
        }

        @Override // com.liulishuo.okdownload.core.listener.assist.Listener1Assist.Listener1Callback
        public void progress(@NonNull DownloadTask downloadTask, long j, long j2) {
        }

        @Override // com.liulishuo.okdownload.core.listener.assist.Listener1Assist.Listener1Callback
        public void retry(@NonNull DownloadTask downloadTask, @NonNull ResumeFailedCause resumeFailedCause) {
        }

        @Override // com.liulishuo.okdownload.core.listener.DownloadListener3
        protected void started(@NonNull DownloadTask downloadTask) {
        }

        @Override // com.liulishuo.okdownload.core.listener.DownloadListener3
        protected void warn(@NonNull DownloadTask downloadTask) {
        }

        M3u8DownloadListener() {
        }

        @Override // com.liulishuo.okdownload.core.listener.DownloadListener3, com.liulishuo.okdownload.core.listener.assist.Listener1Assist.Listener1Callback
        public void taskEnd(@NonNull DownloadTask downloadTask, @NonNull EndCause endCause, @Nullable Exception exc, @NonNull Listener1Assist.Listener1Model listener1Model) {
            super.taskEnd(downloadTask, endCause, exc, listener1Model);
            if (endCause == EndCause.COMPLETED) {
                VideoDownTask.this.changeTaskState(2);
                VideoDownTask.this.parseM3U8ToTsTask();
            } else if (exc instanceof NetworkPolicyException) {
                VideoDownTask.this.changeTaskState(14);
            } else if (exc == null) {
                VideoDownTask.this.changeTaskState(9);
            } else {
                String message = exc.getMessage();
                if (!StringUtils.isNotEmpty(message) || !message.contains("internal 403 with")) {
                    VideoDownTask.this.changeTaskState(9);
                } else {
                    VideoDownTask.this.changeTaskState(16);
                }
            }
        }
    }

    public static Builder toBuilder(@NonNull String str) {
        return new Builder(str);
    }

    /* loaded from: classes8.dex */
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
}
