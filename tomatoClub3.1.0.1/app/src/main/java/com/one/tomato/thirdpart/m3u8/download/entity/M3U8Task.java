package com.one.tomato.thirdpart.m3u8.download.entity;

import com.one.tomato.utils.m;
import java.util.Objects;

/* loaded from: classes.dex */
public class M3U8Task {
    private M3U8 m3U8;
    private boolean preDownload;
    private float progress;
    private long speed;
    private int state = 0;
    private String url;

    public M3U8Task(String str) {
        this.url = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || M3U8Task.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(gl.e(this.url), gl.e(((M3U8Task) obj).url));
    }

    public String getFormatSpeed() {
        if (this.speed == 0) {
            return "";
        }
        return m.a(this.speed) + "/s";
    }

    public String getFormatTotalSize() {
        M3U8 m3u8 = this.m3U8;
        return m3u8 == null ? "" : m3u8.getFormatFileSize();
    }

    public M3U8 getM3U8() {
        return this.m3U8;
    }

    public float getProgress() {
        return this.progress;
    }

    public long getSpeed() {
        return this.speed;
    }

    public int getState() {
        return this.state;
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

    public void setM3U8(M3U8 m3u8) {
        this.m3U8 = m3u8;
    }

    public void setPreDownload(boolean z) {
        this.preDownload = z;
    }

    public void setProgress(float f) {
        this.progress = f;
    }

    public void setSpeed(long j) {
        this.speed = j;
    }

    public void setState(int i) {
        this.state = i;
    }

    public void setUrl(String str) {
        this.url = str;
    }
}
