package com.one.tomato.entity;

import java.io.Serializable;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class UpdateInfo implements Serializable {
    private int status;
    private ArrayList<VersionListBean> versionList;

    /* loaded from: classes.dex */
    public static class VersionListBean {
        private String createTime;
        private String description;
        private Object endDate;
        private Object flag;
        private int id;
        private String isUpdate;
        private int level;
        private int mobileType;
        private String numberId;
        private String size;
        private Object startDate;
        private String status;
        private int type;
        private String updateTime;
        private String url;
        private String versionId;

        public String getCreateTime() {
            return this.createTime;
        }

        public String getDescription() {
            return this.description;
        }

        public Object getEndDate() {
            return this.endDate;
        }

        public Object getFlag() {
            return this.flag;
        }

        public int getId() {
            return this.id;
        }

        public String getIsUpdate() {
            return this.isUpdate;
        }

        public int getLevel() {
            return this.level;
        }

        public int getMobileType() {
            return this.mobileType;
        }

        public String getNumberId() {
            return this.numberId;
        }

        public String getSize() {
            return this.size;
        }

        public Object getStartDate() {
            return this.startDate;
        }

        public String getStatus() {
            return this.status;
        }

        public int getType() {
            return this.type;
        }

        public String getUpdateTime() {
            return this.updateTime;
        }

        public String getUrl() {
            return this.url;
        }

        public String getVersionId() {
            return this.versionId;
        }

        public void setCreateTime(String str) {
            this.createTime = str;
        }

        public void setDescription(String str) {
            this.description = str;
        }

        public void setEndDate(Object obj) {
            this.endDate = obj;
        }

        public void setFlag(Object obj) {
            this.flag = obj;
        }

        public void setId(int i) {
            this.id = i;
        }

        public void setIsUpdate(String str) {
            this.isUpdate = str;
        }

        public void setLevel(int i) {
            this.level = i;
        }

        public void setMobileType(int i) {
            this.mobileType = i;
        }

        public void setNumberId(String str) {
            this.numberId = str;
        }

        public void setSize(String str) {
            this.size = str;
        }

        public void setStartDate(Object obj) {
            this.startDate = obj;
        }

        public void setStatus(String str) {
            this.status = str;
        }

        public void setType(int i) {
            this.type = i;
        }

        public void setUpdateTime(String str) {
            this.updateTime = str;
        }

        public void setUrl(String str) {
            this.url = str;
        }

        public void setVersionId(String str) {
            this.versionId = str;
        }
    }

    public int getStatus() {
        return this.status;
    }

    public ArrayList<VersionListBean> getVersionList() {
        return this.versionList;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public void setVersionList(ArrayList<VersionListBean> arrayList) {
        this.versionList = arrayList;
    }
}
