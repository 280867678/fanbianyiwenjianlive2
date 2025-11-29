package com.seven.movie.commondata.entity.rep;

import java.util.List;

/* loaded from: classes10.dex */
public class GroupPoster {
    public static final int MODULE_TYPE_ACTRESS = 2;
    public static final int MODULE_TYPE_FILM = 1;
    public static final int MODULE_TYPE_MCN = 8;
    public static final int MODULE_TYPE_UP = 9;
    private List<PosterInfo> contentList;
    private int coverType;
    private String moduleAdKey;
    private int moduleId;
    private String moduleName;
    private int moduleOrder;
    private int moduleType;
    private boolean supportHead;
    private int vodType;

    public int getModuleId() {
        return this.moduleId;
    }

    public void setModuleId(int i) {
        this.moduleId = i;
    }

    public String getModuleName() {
        return this.moduleName;
    }

    public void setModuleName(String str) {
        this.moduleName = str;
    }

    public int getModuleType() {
        return this.moduleType;
    }

    public void setModuleType(int i) {
        this.moduleType = i;
    }

    public int getVodType() {
        return this.vodType;
    }

    public void setVodType(int i) {
        this.vodType = i;
    }

    public int getCoverType() {
        return this.coverType;
    }

    public void setCoverType(int i) {
        this.coverType = i;
    }

    public int getModuleOrder() {
        return this.moduleOrder;
    }

    public void setModuleOrder(int i) {
        this.moduleOrder = i;
    }

    public boolean isSupportHead() {
        return this.supportHead;
    }

    public void setSupportHead(boolean z) {
        this.supportHead = z;
    }

    public String getModuleAdKey() {
        return this.moduleAdKey;
    }

    public void setModuleAdKey(String str) {
        this.moduleAdKey = str;
    }

    public List<PosterInfo> getContentList() {
        return this.contentList;
    }

    public void setContentList(List<PosterInfo> list) {
        this.contentList = list;
    }
}
