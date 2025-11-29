package com.one.tomato.thirdpart.m3u8.download.entity;

import com.one.tomato.utils.m;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public class M3U8 {
    private String baseUrl;
    private String dirFilePath;
    private long fileSize;
    private boolean preDownload;
    private long totalTime;
    private List<M3U8Ts> tsList = new ArrayList();
    private String url;

    public void addTs(M3U8Ts m3U8Ts) {
        this.tsList.add(m3U8Ts);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || M3U8.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(gl.e(this.url), gl.e(((M3U8) obj).url));
    }

    public String getBaseUrl() {
        return this.baseUrl;
    }

    public String getDirFilePath() {
        return this.dirFilePath;
    }

    public long getFileSize() {
        this.fileSize = 0L;
        for (M3U8Ts m3U8Ts : this.tsList) {
            this.fileSize += m3U8Ts.getFileSize();
        }
        return this.fileSize;
    }

    public String getFormatFileSize() {
        this.fileSize = getFileSize();
        long j = this.fileSize;
        return j == 0 ? "" : m.a(j);
    }

    public long getTotalTime() {
        this.totalTime = 0L;
        for (M3U8Ts m3U8Ts : this.tsList) {
            this.totalTime += (int) (m3U8Ts.getSeconds() * 1000.0f);
        }
        return this.totalTime;
    }

    public List<M3U8Ts> getTsList() {
        return this.tsList;
    }

    public String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return Objects.hash(gl.e(this.url));
    }

    public boolean isPreDownload() {
        return this.preDownload;
    }

    public void setBaseUrl(String str) {
        this.baseUrl = str;
    }

    public void setDirFilePath(String str) {
        this.dirFilePath = str;
    }

    public void setFileSize(long j) {
        this.fileSize = j;
    }

    public void setPreDownload(boolean z) {
        this.preDownload = z;
    }

    public void setTotalTime(long j) {
        this.totalTime = j;
    }

    public void setTsList(List<M3U8Ts> list) {
        this.tsList = list;
    }

    public void setUrl(String str) {
        this.url = str;
    }
}
