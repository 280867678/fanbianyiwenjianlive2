package com.okdl.movie.download.m3u8;

import com.common.use.util.PathUtils;
import com.common.use.util.StringUtils;
import java.io.File;

public class M3U8ParallelV2DLoader$Builder {
    private int maxDownloadQueueCount = 30;
    private int maxParallelRunningCount = 3;
    private Integer minIntervalMillisCallbackProcess = Integer.valueOf(1000);
    private String rootPath;
    private boolean wifiRequired = false;

    public int getMaxParallelRunningCount() {
        return this.maxParallelRunningCount;
    }

    public M3U8ParallelV2DLoader$Builder setMaxParallelRunningCount(int i) {
        this.maxParallelRunningCount = i;
        return this;
    }

    public M3U8ParallelV2DLoader$Builder setMinIntervalMillisCallbackProcess(Integer num) {
        this.minIntervalMillisCallbackProcess = num;
        return this;
    }

    public M3U8ParallelV2DLoader$Builder setRootPath(String str) {
        this.rootPath = str;
        return this;
    }

    public M3U8ParallelV2DLoader$Builder setMaxDownloadQueueCount(int i) {
        this.maxDownloadQueueCount = i;
        return this;
    }

    public M3U8ParallelV2DLoader$Builder setWifiRequired(boolean z) {
        this.wifiRequired = z;
        return this;
    }

    public M3U8ParallelV2DLoader build() {
        if (StringUtils.isEmpty(this.rootPath)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(PathUtils.getExternalStoragePath());
            stringBuilder.append(File.separator);
            stringBuilder.append("hlw-m3u8-dloader");
            stringBuilder.append(File.separator);
            this.rootPath = stringBuilder.toString();
        }
        M3U8ParallelV2DLoader m3U8ParallelV2DLoader = new M3U8ParallelV2DLoader(null);
        if (this.minIntervalMillisCallbackProcess != null) {
            m3U8ParallelV2DLoader.setMinIntervalMillisCallbackProcess(Integer.valueOf(this.maxParallelRunningCount));
        }
        m3U8ParallelV2DLoader.setRootPath(this.rootPath);
        m3U8ParallelV2DLoader.setMaxDownloadQueueCount(this.maxDownloadQueueCount);
        m3U8ParallelV2DLoader.setCacheRootPath(this.rootPath);
        m3U8ParallelV2DLoader.setWifiRequired(this.wifiRequired);
        m3U8ParallelV2DLoader.setMaxParallelRunningCount(this.maxParallelRunningCount);
        return m3U8ParallelV2DLoader;
    }
}
