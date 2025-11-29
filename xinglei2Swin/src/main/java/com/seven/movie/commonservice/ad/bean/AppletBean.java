package com.seven.movie.commonservice.ad.bean;

import kotlin.text.Typography;

public class AppletBean {
    private String appId;
    private String appletAppId;
    private String appletAppKey;
    private String appletDomain;
    private String filePath;
    private String filterPackageId;
    private int filterType;
    private int id;
    private String imgPath;
    private int isAuth;
    private String title;

    public boolean isAuth() {
        return this.isAuth == 1;
    }

    public void setIsAuth(int i) {
        this.isAuth = i;
    }

    public String getAppId() {
        return this.appId;
    }

    public void setAppId(String str) {
        this.appId = str;
    }

    public String getAppletAppId() {
        return this.appletAppId;
    }

    public void setAppletAppId(String str) {
        this.appletAppId = str;
    }

    public String getAppletAppKey() {
        return this.appletAppKey;
    }

    public void setAppletAppKey(String str) {
        this.appletAppKey = str;
    }

    public String getAppletDomain() {
        return this.appletDomain;
    }

    public void setAppletDomain(String str) {
        this.appletDomain = str;
    }

    public String getFilePath() {
        return this.filePath;
    }

    public void setFilePath(String str) {
        this.filePath = str;
    }

    public String getFilterPackageId() {
        return this.filterPackageId;
    }

    public void setFilterPackageId(String str) {
        this.filterPackageId = str;
    }

    public int getFilterType() {
        return this.filterType;
    }

    public void setFilterType(int i) {
        this.filterType = i;
    }

    public int getId() {
        return this.id;
    }

    public void setId(int i) {
        this.id = i;
    }

    public String getImgPath() {
        return this.imgPath;
    }

    public void setImgPath(String str) {
        this.imgPath = str;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder("{");
        stringBuilder.append("\"appId\":\"");
        stringBuilder.append(this.appId);
        stringBuilder.append(Typography.quote);
        stringBuilder.append(",\"appletAppId\":\"");
        stringBuilder.append(this.appletAppId);
        stringBuilder.append(Typography.quote);
        stringBuilder.append(",\"appletAppKey\":\"");
        stringBuilder.append(this.appletAppKey);
        stringBuilder.append(Typography.quote);
        stringBuilder.append(",\"appletDomain\":\"");
        stringBuilder.append(this.appletDomain);
        stringBuilder.append(Typography.quote);
        stringBuilder.append(",\"filePath\":\"");
        stringBuilder.append(this.filePath);
        stringBuilder.append(Typography.quote);
        stringBuilder.append(",\"filterPackageId\":\"");
        stringBuilder.append(this.filterPackageId);
        stringBuilder.append(Typography.quote);
        stringBuilder.append(",\"filterType\":");
        stringBuilder.append(this.filterType);
        stringBuilder.append(",\"id\":");
        stringBuilder.append(this.id);
        stringBuilder.append(",\"imgPath\":\"");
        stringBuilder.append(this.imgPath);
        stringBuilder.append(Typography.quote);
        stringBuilder.append(",\"title\":\"");
        stringBuilder.append(this.title);
        stringBuilder.append(Typography.quote);
        stringBuilder.append(",\"isAuth\":");
        stringBuilder.append(this.isAuth);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}
