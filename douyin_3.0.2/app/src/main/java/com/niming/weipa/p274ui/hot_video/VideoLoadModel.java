package com.niming.weipa.p274ui.hot_video;

import com.niming.weipa.model.VideoInfo2;
import java.io.Serializable;
import java.util.List;

/* renamed from: com.niming.weipa.ui.hot_video.VideoLoadModel */
/* loaded from: classes2.dex */
public class VideoLoadModel implements Serializable {
    private boolean backToMain;
    private int currentPage;
    private boolean isAllowLoadMore = true;
    private boolean isAuth;
    private String keyWord;
    private int keysId;
    private int loadDataType;
    private int position;
    private List<VideoInfo2> videoInfos;

    public boolean isBackToMain() {
        return this.backToMain;
    }

    public void setBackToMain(boolean z) {
        this.backToMain = z;
    }

    public String getKeyWord() {
        return this.keyWord;
    }

    public void setKeyWord(String str) {
        this.keyWord = str;
    }

    public List<VideoInfo2> getVideoInfos() {
        return this.videoInfos;
    }

    public void setVideoInfos(List<VideoInfo2> list) {
        this.videoInfos = list;
    }

    public int getPosition() {
        return this.position;
    }

    public void setPosition(int i) {
        this.position = i;
    }

    public int getCurrentPage() {
        return this.currentPage;
    }

    public void setCurrentPage(int i) {
        this.currentPage = i;
    }

    public boolean isAuth() {
        return this.isAuth;
    }

    public void setAuth(boolean z) {
        this.isAuth = z;
    }

    public boolean isAllowLoadMore() {
        return this.isAllowLoadMore;
    }

    public void setAllowLoadMore(boolean z) {
        this.isAllowLoadMore = z;
    }

    public int getLoadDataType() {
        return this.loadDataType;
    }

    public void setLoadDataType(int i) {
        this.loadDataType = i;
    }

    public int getKeysId() {
        return this.keysId;
    }

    public void setKeysId(int i) {
        this.keysId = i;
    }
}
