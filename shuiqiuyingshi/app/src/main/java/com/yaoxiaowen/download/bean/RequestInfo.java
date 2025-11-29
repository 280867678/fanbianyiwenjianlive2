package com.yaoxiaowen.download.bean;

import com.yaoxiaowen.download.utils.DebugUtils;
import java.io.Serializable;

/* loaded from: classes6.dex */
public class RequestInfo implements Serializable {
    private int dictate;
    private DownloadInfo downloadInfo;

    public int getDictate() {
        return this.dictate;
    }

    public void setDictate(int i) {
        this.dictate = i;
    }

    public DownloadInfo getDownloadInfo() {
        return this.downloadInfo;
    }

    public void setDownloadInfo(DownloadInfo downloadInfo) {
        this.downloadInfo = downloadInfo;
    }

    public String toString() {
        return "RequestInfo{dictate=" + DebugUtils.getRequestDictateDesc(this.dictate) + ", downloadInfo=" + this.downloadInfo + '}';
    }
}
