package com.google.stat.bean;

import java.util.List;

/* loaded from: classes7.dex */
public class PackageBean {
    private String appid;
    private String devId;
    private List<String[]> packages;
    private String pkg;

    public List<String[]> getPackages() {
        return this.packages;
    }

    public void setPackages(List<String[]> list) {
        this.packages = list;
    }

    public String getPkg() {
        return this.pkg;
    }

    public void setPkg(String str) {
        this.pkg = str;
    }

    public String getAppid() {
        return this.appid;
    }

    public void setAppid(String str) {
        this.appid = str;
    }

    public String getDevId() {
        return this.devId;
    }

    public void setDevId(String str) {
        this.devId = str;
    }
}
