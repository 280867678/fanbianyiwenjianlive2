package com.niming.weipa.ui.hot_video;

import com.niming.weipa.model.VideoInfo2;
import java.io.Serializable;
import java.util.List;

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

    public int getCurrentPage() {
        return this.currentPage;
    }

    public String getKeyWord() {
        return this.keyWord;
    }

    public int getKeysId() {
        return this.keysId;
    }

    public int getLoadDataType() {
        return this.loadDataType;
    }

    public int getPosition() {
        return this.position;
    }

    public List<VideoInfo2> getVideoInfos() {
        return this.videoInfos;
    }

    public boolean isAllowLoadMore() {
        return this.isAllowLoadMore;
    }

    public boolean isAuth() {
        return this.isAuth;
    }

    public boolean isBackToMain() {
        return this.backToMain;
    }

    public void setAllowLoadMore(boolean z) {
        this.isAllowLoadMore = z;
    }

    public void setAuth(boolean z) {
        this.isAuth = z;
    }

    public void setBackToMain(boolean z) {
        this.backToMain = z;
    }

    public void setCurrentPage(int i) {
        this.currentPage = i;
    }

    public void setKeyWord(String str) {
        this.keyWord = str;
    }

    public void setKeysId(int i) {
        this.keysId = i;
    }

    public void setLoadDataType(int i) {
        this.loadDataType = i;
    }

    public void setPosition(int i) {
        this.position = i;
    }

    public void setVideoInfos(List<VideoInfo2> list) {
        this.videoInfos = list;
    }
}
