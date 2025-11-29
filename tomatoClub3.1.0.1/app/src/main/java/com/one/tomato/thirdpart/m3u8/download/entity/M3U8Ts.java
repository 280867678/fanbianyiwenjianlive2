package com.one.tomato.thirdpart.m3u8.download.entity;

/* loaded from: classes.dex */
public class M3U8Ts implements Comparable<M3U8Ts> {
    private long fileSize;
    private float seconds;
    private String url;

    public M3U8Ts(String str, float f) {
        this.url = str;
        this.seconds = f;
    }

    public long getFileSize() {
        return this.fileSize;
    }

    public float getSeconds() {
        return this.seconds;
    }

    public String getUrl() {
        return this.url;
    }

    public void setFileSize(long j) {
        this.fileSize = j;
    }

    public void setSeconds(float f) {
        this.seconds = f;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public String toString() {
        return "url = " + this.url;
    }

    public int compareTo(M3U8Ts m3U8Ts) {
        return this.url.compareTo(m3U8Ts.url);
    }
}
