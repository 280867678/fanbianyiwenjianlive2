package com.seven.movie.player.mvp.model;

import com.seven.movie.commonservice.content.bean.VideoListBean;
import com.seven.movie.commonservice.content.bean.VideoPageListBean;
import java.util.List;

/* loaded from: classes2.dex */
public class VideoInfo {
    boolean isLike;
    PreviewBean previewBean;
    List<VideoListBean> videoList;
    List<VideoPageListBean> videoPageList;
    int videoType;

    public boolean isLike() {
        return this.isLike;
    }

    public void setLike(boolean z) {
        this.isLike = z;
    }

    public PreviewBean getPreviewBean() {
        return this.previewBean;
    }

    public void setPreviewBean(PreviewBean previewBean) {
        this.previewBean = previewBean;
    }

    public int getVideoType() {
        return this.videoType;
    }

    public void setVideoType(int i) {
        this.videoType = i;
    }

    public List<VideoPageListBean> getVideoPageList() {
        return this.videoPageList;
    }

    public void setVideoPageList(List<VideoPageListBean> list) {
        this.videoPageList = list;
    }

    public List<VideoListBean> getVideoList() {
        return this.videoList;
    }

    public void setVideoList(List<VideoListBean> list) {
        this.videoList = list;
    }
}
