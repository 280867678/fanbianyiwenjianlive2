package com.one.cucumber.entity;

import java.io.Serializable;

/* loaded from: classes4.dex */
public class UpdateInfo implements Serializable {
    private String appLink;
    private String detail;
    private String extrViewMsg;
    private String gmtCreate;
    private int isForceUpdate;
    private String pkgAddress;
    private String pkgName;
    private String pkgSize;
    private String publishType;
    private int state;
    private String version;
    private int viewIsEffective;

    public String getExtrViewMsg() {
        return this.extrViewMsg;
    }

    public void setExtrViewMsg(String str) {
        this.extrViewMsg = str;
    }

    public void setViewIsEffective(int i) {
        this.viewIsEffective = i;
    }

    public int getViewIsEffective() {
        return this.viewIsEffective;
    }

    public String getVersion() {
        return this.version;
    }

    public void setVersion(String str) {
        this.version = str;
    }

    public String getPkgName() {
        return this.pkgName;
    }

    public void setPkgName(String str) {
        this.pkgName = str;
    }

    public String getPublishType() {
        return this.publishType;
    }

    public void setPublishType(String str) {
        this.publishType = str;
    }

    public String getPkgAddress() {
        return this.pkgAddress;
    }

    public void setPkgAddress(String str) {
        this.pkgAddress = str;
    }

    public String getPkgSize() {
        return this.pkgSize;
    }

    public void setPkgSize(String str) {
        this.pkgSize = str;
    }

    public String getAppLink() {
        return this.appLink;
    }

    public void setAppLink(String str) {
        this.appLink = str;
    }

    public int getIsForceUpdate() {
        return this.isForceUpdate;
    }

    public void setIsForceUpdate(int i) {
        this.isForceUpdate = i;
    }

    public String getDetail() {
        return this.detail;
    }

    public void setDetail(String str) {
        this.detail = str;
    }

    public String getGmtCreate() {
        return this.gmtCreate;
    }

    public void setGmtCreate(String str) {
        this.gmtCreate = str;
    }

    public int getState() {
        return this.state;
    }

    public void setState(int i) {
        this.state = i;
    }
}
