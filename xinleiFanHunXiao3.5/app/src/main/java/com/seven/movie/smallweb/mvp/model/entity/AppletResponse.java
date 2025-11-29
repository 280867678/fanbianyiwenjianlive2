package com.seven.movie.smallweb.mvp.model.entity;

/* loaded from: classes4.dex */
public class AppletResponse {
    private String appId;
    private String desc;
    private String filePath;

    /* renamed from: id */
    private int f2792id;
    private String imgPath;
    private String keyword;
    private String title;
    private String version;

    public int getId() {
        return this.f2792id;
    }

    public void setId(int i) {
        this.f2792id = i;
    }

    public String getAppId() {
        return this.appId;
    }

    public void setAppId(String str) {
        this.appId = str;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String getKeyword() {
        return this.keyword;
    }

    public void setKeyword(String str) {
        this.keyword = str;
    }

    public String getImgPath() {
        return this.imgPath;
    }

    public void setImgPath(String str) {
        this.imgPath = str;
    }

    public String getVersion() {
        return this.version;
    }

    public void setVersion(String str) {
        this.version = str;
    }

    public String getDesc() {
        return this.desc;
    }

    public void setDesc(String str) {
        this.desc = str;
    }

    public String getFilePath() {
        return this.filePath;
    }

    public void setFilePath(String str) {
        this.filePath = str;
    }
}
