package com.niming.weipa.ui.search.model;

import androidx.annotation.Keep;

@Keep
/* loaded from: classes2.dex */
public class SearchUserModel {
    private RealationBean _realation;
    private String cover_path;
    private String created_at;
    private int id;
    private String mobile;
    private String name;
    private String nikename;

    @Keep
    /* loaded from: classes2.dex */
    public static class RealationBean {
        private int flag;
        private int uid;

        public int getFlag() {
            return this.flag;
        }

        public int getUid() {
            return this.uid;
        }

        public void setFlag(int i) {
            this.flag = i;
        }

        public void setUid(int i) {
            this.uid = i;
        }
    }

    public String getCover_path() {
        return this.cover_path;
    }

    public String getCreated_at() {
        return this.created_at;
    }

    public int getId() {
        return this.id;
    }

    public String getMobile() {
        return this.mobile;
    }

    public String getName() {
        return this.name;
    }

    public String getNikename() {
        return this.nikename;
    }

    public RealationBean get_realation() {
        return this._realation;
    }

    public void setCover_path(String str) {
        this.cover_path = str;
    }

    public void setCreated_at(String str) {
        this.created_at = str;
    }

    public void setId(int i) {
        this.id = i;
    }

    public void setMobile(String str) {
        this.mobile = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setNikename(String str) {
        this.nikename = str;
    }

    public void set_realation(RealationBean realationBean) {
        this._realation = realationBean;
    }
}
