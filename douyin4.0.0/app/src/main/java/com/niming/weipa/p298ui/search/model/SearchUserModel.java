package com.niming.weipa.p298ui.search.model;

import androidx.annotation.Keep;

@Keep
/* renamed from: com.niming.weipa.ui.search.model.SearchUserModel */
/* loaded from: classes2.dex */
public class SearchUserModel {
    private RealationBean _realation;
    private String cover_path;
    private String created_at;

    /* renamed from: id */
    private int f32032id;
    private String mobile;
    private String name;
    private String nikename;

    public int getId() {
        return this.f32032id;
    }

    public void setId(int i) {
        this.f32032id = i;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public String getNikename() {
        return this.nikename;
    }

    public void setNikename(String str) {
        this.nikename = str;
    }

    public String getMobile() {
        return this.mobile;
    }

    public void setMobile(String str) {
        this.mobile = str;
    }

    public String getCover_path() {
        return this.cover_path;
    }

    public void setCover_path(String str) {
        this.cover_path = str;
    }

    public String getCreated_at() {
        return this.created_at;
    }

    public void setCreated_at(String str) {
        this.created_at = str;
    }

    public RealationBean get_realation() {
        return this._realation;
    }

    public void set_realation(RealationBean realationBean) {
        this._realation = realationBean;
    }

    @Keep
    /* renamed from: com.niming.weipa.ui.search.model.SearchUserModel$RealationBean */
    /* loaded from: classes2.dex */
    public static class RealationBean {
        private int flag;
        private int uid;

        public int getUid() {
            return this.uid;
        }

        public void setUid(int i) {
            this.uid = i;
        }

        public int getFlag() {
            return this.flag;
        }

        public void setFlag(int i) {
            this.flag = i;
        }
    }
}
