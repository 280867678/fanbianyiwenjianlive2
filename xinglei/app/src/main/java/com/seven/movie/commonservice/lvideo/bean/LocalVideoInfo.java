package com.seven.movie.commonservice.lvideo.bean;

import android.media.MediaMetadataRetriever;
import java.io.File;
import java.io.FileInputStream;

/* loaded from: classes10.dex */
public class LocalVideoInfo {
    private long size;
    private String videoUrl;
    private MediaMetadataRetriever mMediaMetadataRetriever = new MediaMetadataRetriever();
    private String duration = this.mMediaMetadataRetriever.extractMetadata(9);
    private String height = this.mMediaMetadataRetriever.extractMetadata(19);
    private String width = this.mMediaMetadataRetriever.extractMetadata(18);
    private String dimension = this.width + "*" + this.height;

    public LocalVideoInfo(String str) {
        this.videoUrl = str;
        this.mMediaMetadataRetriever.setDataSource(str);
        this.size = getFileSize(str);
    }

    public int getDuration() {
        try {
            return Integer.valueOf(this.duration).intValue();
        } catch (Exception unused) {
            return 0;
        }
    }

    public void setDuration(String str) {
        this.duration = str;
    }

    public long getSize() {
        return this.size;
    }

    public void setSize(long j) {
        this.size = j;
    }

    public String getVideoUrl() {
        return this.videoUrl;
    }

    public void setVideoUrl(String str) {
        this.videoUrl = str;
    }

    public MediaMetadataRetriever getMediaMetadataRetriever() {
        return this.mMediaMetadataRetriever;
    }

    public void setMediaMetadataRetriever(MediaMetadataRetriever mediaMetadataRetriever) {
        this.mMediaMetadataRetriever = mediaMetadataRetriever;
    }

    public String getHeight() {
        return this.height;
    }

    public void setHeight(String str) {
        this.height = str;
    }

    public String getWidth() {
        return this.width;
    }

    public void setWidth(String str) {
        this.width = str;
    }

    public String getDimension() {
        return this.dimension;
    }

    public void setDimension(String str) {
        this.dimension = str;
    }

    public long getFileSize(String str) {
        File file = new File(str);
        if (file.exists()) {
            try {
                return new FileInputStream(file).available();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return 0L;
    }
}
