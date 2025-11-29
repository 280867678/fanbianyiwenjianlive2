package com.okdl.movie.download;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.common.use.util.ArrayUtils;
import com.common.use.util.EncryptUtils;
import com.common.use.util.FileNameUtil;
import com.common.use.util.StorageUtils;
import com.common.use.util.StringUtils;
import com.liulishuo.okdownload.DownloadContext;
import com.liulishuo.okdownload.DownloadContextListener;
import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.OkDownloadProvider;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.liulishuo.okdownload.core.cause.ResumeFailedCause;
import com.liulishuo.okdownload.core.listener.DownloadListener1;
import com.liulishuo.okdownload.core.listener.assist.Listener1Assist;
import com.okdl.movie.download.api.FFConcatListener;
import com.okdl.movie.download.data.FFConcat;
import java.io.File;
import java.util.List;
import timber.log.Timber;

/* loaded from: classes8.dex */
public class FFConcatTask {
    private static final String FFCONCAT_FILE_NAME = "index.ffconcat";
    private static final String FFCONCAT_LOCAL_SERVER = "http://hhhllll.com/";
    private DownloadContext.Builder downloadBuilder;
    private DownloadContext downloadContext;
    private FFConcat ffConcat;
    private FFConcatListener mFFConcatListener;

    public void createFFConcatFile(List<String> list, FFConcatListener fFConcatListener) {
        this.mFFConcatListener = fFConcatListener;
        if (ArrayUtils.isEmpty(list)) {
            taskListener(false, 1);
            return;
        }
        this.ffConcat = new FFConcat(list);
        String ffconcatId = ffconcatId(list);
        if (StringUtils.isEmpty(ffconcatId)) {
            taskListener(false, 1);
            return;
        }
        this.ffConcat.setRootPath(fetchCachePath(ffconcatId));
        this.ffConcat.setFileName(FFCONCAT_FILE_NAME);
        if (this.ffConcat.exitFile()) {
            taskListener(true, 2);
            return;
        }
        createQueueTask();
        for (String str : list) {
            createFFConcatTask(str);
        }
        startQueueTask();
    }

    public void taskListener(boolean z, @FFConcatListener.AddState int i) {
        FFConcatListener fFConcatListener = this.mFFConcatListener;
        if (fFConcatListener != null) {
            if (z) {
                fFConcatListener.onCreateFFconcatSuccess(this.ffConcat);
            } else {
                fFConcatListener.onCreateFFconcatFail(this.ffConcat, i);
            }
        }
    }

    private void createFFConcatTask(String str) {
        File file = new File(StorageUtils.getIndividualCacheDirectory(OkDownloadProvider.getBaseContext()), EncryptUtils.encryptMD5ToString(str));
        if (!file.exists()) {
            file.mkdirs();
        }
        this.downloadBuilder.bind(str, file, FileNameUtil.generateFileName(str));
    }

    public String getFullUrl(List<String> list) {
        if (ArrayUtils.isEmpty(list)) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (String str : list) {
            stringBuffer.append(FileNameUtil.getUrl(str));
        }
        return stringBuffer.toString();
    }

    public String ffconcatId(List<String> list) {
        String fullUrl = getFullUrl(list);
        if (StringUtils.isEmpty(fullUrl)) {
            return "";
        }
        String str = FFCONCAT_LOCAL_SERVER + EncryptUtils.encryptMD5ToString(fullUrl) + File.separator + FFCONCAT_FILE_NAME;
        this.ffConcat.setLocalUrl(str);
        return EncryptUtils.encryptMD5ToString(str);
    }

    public String fetchCachePath(String str) {
        File file = new File(StorageUtils.getIndividualCacheDirectory(OkDownloadProvider.getBaseContext()), str);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.toString();
    }

    private void createQueueTask() {
        this.downloadBuilder = new DownloadContext.QueueSet().setSyncBufferIntervalMillis(1000).commit();
    }

    private void startQueueTask() {
        this.downloadContext = this.downloadBuilder.setListener(new FFConcatDloadListener()).build();
        this.downloadContext.start(new M3U8DloadListener(), true);
    }

    /* loaded from: classes8.dex */
    public class FFConcatDloadListener implements DownloadContextListener {
        public FFConcatDloadListener() {
        }

        @Override // com.liulishuo.okdownload.DownloadContextListener
        public void taskEnd(@NonNull DownloadContext downloadContext, @NonNull DownloadTask downloadTask, @NonNull EndCause endCause, @Nullable Exception exc, int i) {
            Timber.Tree tag = Timber.tag("DDD");
            tag.mo18i("taskEnd remainCount:" + i + " file:" + downloadTask.getFile().getPath() + " cause:" + endCause.name() + " url:" + downloadTask.getUrl(), new Object[0]);
            if (endCause == EndCause.COMPLETED) {
                FFConcatTask.this.ffConcat.dloadFinishM3U8(downloadTask.getFile().getPath());
            }
        }

        @Override // com.liulishuo.okdownload.DownloadContextListener
        public void queueEnd(@NonNull DownloadContext downloadContext, @NonNull EndCause endCause, int i) {
            Timber.tag("DDD").mo18i("queueEnd", new Object[0]);
            if (FFConcatTask.this.ffConcat.dloadFinish()) {
                FFConcatTask.this.ffConcat.createFFConcatFile();
                FFConcatTask.this.taskListener(true, 0);
                return;
            }
            FFConcatTask.this.downloadContext.stop();
            FFConcatTask.this.taskListener(false, 3);
        }
    }

    /* loaded from: classes8.dex */
    public class M3U8DloadListener extends DownloadListener1 {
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
        public void taskEnd(@NonNull DownloadTask downloadTask, @NonNull EndCause endCause, @Nullable Exception exc, @NonNull Listener1Assist.Listener1Model listener1Model) {
        }

        @Override // com.liulishuo.okdownload.core.listener.assist.Listener1Assist.Listener1Callback
        public void taskStart(@NonNull DownloadTask downloadTask, @NonNull Listener1Assist.Listener1Model listener1Model) {
        }

        public M3U8DloadListener() {
        }
    }
}
