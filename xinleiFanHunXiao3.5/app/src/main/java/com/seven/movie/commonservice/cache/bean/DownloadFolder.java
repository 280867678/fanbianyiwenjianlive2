package com.seven.movie.commonservice.cache.bean;

import com.common.use.util.StringUtils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class DownloadFolder {

    /* renamed from: id */
    private String f1911id;
    private List<DownloadData> tvList = new ArrayList();
    private int type;
    private long videoInfoId;
    private String videoPreviewUrl;
    private String videoTitle;

    public DownloadFolder(DownloadData downloadData) {
        this.f1911id = downloadData.getId();
        this.videoInfoId = downloadData.getVideoInfoId();
        this.type = downloadData.getType();
        this.videoPreviewUrl = downloadData.getVideoPreviewUrl();
        this.videoTitle = downloadData.getVideoTitle();
        this.tvList.add(downloadData);
    }

    public String getId() {
        return this.f1911id;
    }

    public void setId(String str) {
        this.f1911id = str;
    }

    public long getVideoInfoId() {
        return this.videoInfoId;
    }

    public void setVideoInfoId(long j) {
        this.videoInfoId = j;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public String getVideoPreviewUrl() {
        return StringUtils.emptyString(this.videoPreviewUrl);
    }

    public void setVideoPreviewUrl(String str) {
        this.videoPreviewUrl = str;
    }

    public String getVideoTitle() {
        return StringUtils.emptyString(this.videoTitle);
    }

    public void setVideoTitle(String str) {
        this.videoTitle = str;
    }

    public List<DownloadData> getTvList() {
        return this.tvList;
    }

    public void setTvList(List<DownloadData> list) {
        this.tvList = list;
    }
}
