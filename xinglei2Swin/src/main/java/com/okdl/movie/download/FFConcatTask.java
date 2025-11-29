package com.okdl.movie.download;

import com.common.use.util.ArrayUtils;
import com.common.use.util.EncryptUtils;
import com.common.use.util.FileNameUtil;
import com.common.use.util.StorageUtils;
import com.common.use.util.StringUtils;
import com.liulishuo.okdownload.DownloadContext;
import com.liulishuo.okdownload.DownloadContext.Builder;
import com.liulishuo.okdownload.DownloadContext.QueueSet;
import com.liulishuo.okdownload.OkDownloadProvider;
import com.okdl.movie.download.api.FFConcatListener;
import com.okdl.movie.download.api.FFConcatListener$AddState;
import com.okdl.movie.download.data.FFConcat;
import java.io.File;
import java.util.List;

public class FFConcatTask {
    private static final String FFCONCAT_FILE_NAME = "index.ffconcat";
    private static final String FFCONCAT_LOCAL_SERVER = "http://hhhllll.com/";
    private Builder downloadBuilder;
    private DownloadContext downloadContext;
    private FFConcat ffConcat;
    private FFConcatListener mFFConcatListener;

    public void createFFConcatFile(List<String> list, FFConcatListener fFConcatListener) {
        this.mFFConcatListener = fFConcatListener;
        if (ArrayUtils.isEmpty(list) != null) {
            taskListener(false, 1);
            return;
        }
        this.ffConcat = new FFConcat(list);
        fFConcatListener = ffconcatId(list);
        if (StringUtils.isEmpty(fFConcatListener)) {
            taskListener(false, 1);
            return;
        }
        this.ffConcat.setRootPath(fetchCachePath(fFConcatListener));
        this.ffConcat.setFileName(FFCONCAT_FILE_NAME);
        if (this.ffConcat.exitFile() != null) {
            taskListener(true, 2);
            return;
        }
        createQueueTask();
        for (String createFFConcatTask : list) {
            createFFConcatTask(createFFConcatTask);
        }
        startQueueTask();
    }

    public void taskListener(boolean z, @FFConcatListener$AddState int i) {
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
        for (String url : list) {
            stringBuffer.append(FileNameUtil.getUrl(url));
        }
        return stringBuffer.toString();
    }

    public String ffconcatId(List<String> list) {
        list = getFullUrl(list);
        if (StringUtils.isEmpty(list)) {
            return "";
        }
        list = EncryptUtils.encryptMD5ToString(list);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(FFCONCAT_LOCAL_SERVER);
        stringBuilder.append(list);
        stringBuilder.append(File.separator);
        stringBuilder.append(FFCONCAT_FILE_NAME);
        list = stringBuilder.toString();
        this.ffConcat.setLocalUrl(list);
        return EncryptUtils.encryptMD5ToString(list);
    }

    public String fetchCachePath(String str) {
        File file = new File(StorageUtils.getIndividualCacheDirectory(OkDownloadProvider.getBaseContext()), str);
        if (file.exists() == null) {
            file.mkdirs();
        }
        return file.toString();
    }

    private void createQueueTask() {
        this.downloadBuilder = new QueueSet().setSyncBufferIntervalMillis(1000).commit();
    }

    private void startQueueTask() {
        this.downloadContext = this.downloadBuilder.setListener(new FFConcatTask$FFConcatDloadListener(this)).build();
        this.downloadContext.start(new FFConcatTask$M3U8DloadListener(this), true);
    }
}
