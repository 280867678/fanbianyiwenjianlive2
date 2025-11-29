package com.gg.ssp.ggs.entity;

import com.gg.ssp.net.x.n.db.annotation.Column;
import com.gg.ssp.net.x.n.db.annotation.Table;

@Table(name = "sspvideopreload", onCreated = "CREATE UNIQUE INDEX index_name ON sspvideopreload(videoType,isLandscape,saveTime,savePath,data)")
public class SspVideoPreload {
    @Column(name = "data")
    private String data;
    @Column(isId = true, name = "id")
    private int id;
    @Column(name = "isLandscape")
    private boolean isLandscape;
    @Column(name = "savePath")
    private String savePath;
    @Column(name = "saveTime")
    private long saveTime;
    @Column(name = "videoType")
    private String videoType;
    private String videoUrl;

    public int getId() {
        return this.id;
    }

    public void setId(int i) {
        this.id = i;
    }

    public String getVideoType() {
        String str = this.videoType;
        return str == null ? "" : str;
    }

    public void setVideoType(String str) {
        this.videoType = str;
    }

    public boolean isLandscape() {
        return this.isLandscape;
    }

    public void setLandscape(boolean z) {
        this.isLandscape = z;
    }

    public long getSaveTime() {
        return this.saveTime;
    }

    public void setSaveTime(long j) {
        this.saveTime = j;
    }

    public String getSavePath() {
        String str = this.savePath;
        return str == null ? "" : str;
    }

    public void setSavePath(String str) {
        this.savePath = str;
    }

    public String getData() {
        String str = this.data;
        return str == null ? "" : str;
    }

    public void setData(String str) {
        this.data = str;
    }

    public String getVideoUrl() {
        String str = this.videoUrl;
        return str == null ? "" : str;
    }

    public void setVideoUrl(String str) {
        this.videoUrl = str;
    }
}
