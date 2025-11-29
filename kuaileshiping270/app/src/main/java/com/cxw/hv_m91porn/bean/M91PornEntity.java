package com.cxw.hv_m91porn.bean;

/* loaded from: classes7.dex */
public class M91PornEntity {
    public String duration;
    public String imgUrl;
    public String info;
    public String title;
    public String videoUrl;
    public String viewKey;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || M91PornEntity.class != obj.getClass()) {
            return false;
        }
        return this.videoUrl.equals(((M91PornEntity) obj).videoUrl);
    }

    public String getDuration() {
        return this.duration;
    }

    public String getImgUrl() {
        return this.imgUrl;
    }

    public String getInfo() {
        return this.info;
    }

    public String getTitle() {
        return this.title;
    }

    public String getVideoUrl() {
        return this.videoUrl;
    }

    public String getViewKey() {
        return this.viewKey;
    }

    public int hashCode() {
        String str = this.viewKey;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public void setDuration(String str) {
        this.duration = str;
    }

    public void setImgUrl(String str) {
        this.imgUrl = str;
    }

    public void setInfo(String str) {
        this.info = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setVideoUrl(String str) {
        this.videoUrl = str;
    }

    public void setViewKey(String str) {
        this.viewKey = str;
    }
}
