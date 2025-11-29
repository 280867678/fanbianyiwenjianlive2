package com.yaoxiaowen.download;

import com.yaoxiaowen.download.utils.DebugUtils;
import java.io.Serializable;

/* loaded from: classes6.dex */
public class FileInfo implements Serializable {
    private long downloadLocation;
    private int downloadStatus = 45;
    private String downloadUrl;
    private String filePath;
    private String id;
    private long size;

    public String getId() {
        return this.id;
    }

    public void setId(String str) {
        this.id = str;
    }

    public String getDownloadUrl() {
        return this.downloadUrl;
    }

    public void setDownloadUrl(String str) {
        this.downloadUrl = str;
    }

    public String getFilePath() {
        return this.filePath;
    }

    public void setFilePath(String str) {
        this.filePath = str;
    }

    public long getSize() {
        return this.size;
    }

    public void setSize(long j) {
        this.size = j;
    }

    public long getDownloadLocation() {
        return this.downloadLocation;
    }

    public void setDownloadLocation(long j) {
        this.downloadLocation = j;
    }

    public int getDownloadStatus() {
        return this.downloadStatus;
    }

    public void setDownloadStatus(int i) {
        this.downloadStatus = i;
    }

    public String toString() {
        return "FileInfo{id='" + this.id + "', downloadUrl='" + this.downloadUrl + "', filePath='" + this.filePath + "', size=" + this.size + ", downloadLocation=" + this.downloadLocation + ", downloadStatus=" + DebugUtils.getStatusDesc(this.downloadStatus) + '}';
    }
}
