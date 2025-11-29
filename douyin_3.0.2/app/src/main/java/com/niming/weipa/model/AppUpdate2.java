package com.niming.weipa.model;

import java.io.Serializable;

/* loaded from: classes2.dex */
public class AppUpdate2 implements Serializable {
    private String app_url;
    private String created_at;
    private String device_type;
    private int force;

    /* renamed from: id */
    private int f27023id;
    private String package_path;
    private String remark;
    private int status;
    private String title;
    private String updated_at;
    private String version_code;
    private String version_type;

    public String getVersion_type() {
        return this.version_type;
    }

    public void setVersion_type(String str) {
        this.version_type = str;
    }

    public String getApp_url() {
        return this.app_url;
    }

    public void setApp_url(String str) {
        this.app_url = str;
    }

    public int getId() {
        return this.f27023id;
    }

    public void setId(int i) {
        this.f27023id = i;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String getRemark() {
        return this.remark;
    }

    public void setRemark(String str) {
        this.remark = str;
    }

    public String getDevice_type() {
        return this.device_type;
    }

    public void setDevice_type(String str) {
        this.device_type = str;
    }

    public int getForce() {
        return this.force;
    }

    public void setForce(int i) {
        this.force = i;
    }

    public String getVersion_code() {
        return this.version_code;
    }

    public void setVersion_code(String str) {
        this.version_code = str;
    }

    public String getPackage_path() {
        return this.package_path;
    }

    public void setPackage_path(String str) {
        this.package_path = str;
    }

    public int getStatus() {
        return this.status;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public String getCreated_at() {
        return this.created_at;
    }

    public void setCreated_at(String str) {
        this.created_at = str;
    }

    public String getUpdated_at() {
        return this.updated_at;
    }

    public void setUpdated_at(String str) {
        this.updated_at = str;
    }
}
