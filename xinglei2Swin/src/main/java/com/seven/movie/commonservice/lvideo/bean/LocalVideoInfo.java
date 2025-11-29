package com.seven.movie.commonservice.lvideo.bean;

import android.media.MediaMetadataRetriever;
import java.io.File;
import java.io.FileInputStream;

public class LocalVideoInfo {
    private String dimension;
    private String duration;
    private String height;
    private MediaMetadataRetriever mMediaMetadataRetriever = new MediaMetadataRetriever();
    private long size;
    private String videoUrl;
    private String width;

    public LocalVideoInfo(String str) {
        this.videoUrl = str;
        this.mMediaMetadataRetriever.setDataSource(str);
        this.duration = this.mMediaMetadataRetriever.extractMetadata(9);
        this.height = this.mMediaMetadataRetriever.extractMetadata(19);
        this.width = this.mMediaMetadataRetriever.extractMetadata(18);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.width);
        stringBuilder.append("*");
        stringBuilder.append(this.height);
        this.dimension = stringBuilder.toString();
        this.size = getFileSize(str);
    }

    public int getDuration() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = this;
        r0 = r1.duration;	 Catch:{ Exception -> 0x000b }
        r0 = java.lang.Integer.valueOf(r0);	 Catch:{ Exception -> 0x000b }
        r0 = r0.intValue();	 Catch:{ Exception -> 0x000b }
        return r0;
    L_0x000b:
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.commonservice.lvideo.bean.LocalVideoInfo.getDuration():int");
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
        if (file.exists() != null) {
            try {
                return (long) new FileInputStream(file).available();
            } catch (String str2) {
                str2.printStackTrace();
            }
        }
        return 0;
    }
}
