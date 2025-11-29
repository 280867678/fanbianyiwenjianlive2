package com.blmvl.blvl.bean;

import com.comod.baselib.list.BaseListViewAdapter;

/* loaded from: classes.dex */
public class VideoIncomeDetailBean extends BaseListViewAdapter.C0890c {
    public String action;
    public String add_time_str;

    /* renamed from: id */
    public int f1062id;
    public int totalcoin;
    public int touid;
    public String type;
    public int uid;
    public UserBean with_user;

    public String getAction() {
        return this.action;
    }

    public String getAdd_time_str() {
        return this.add_time_str;
    }

    public int getId() {
        return this.f1062id;
    }

    public int getTotalcoin() {
        return this.totalcoin;
    }

    public int getTouid() {
        return this.touid;
    }

    public String getType() {
        return this.type;
    }

    public int getUid() {
        return this.uid;
    }

    public UserBean getWith_user() {
        return this.with_user;
    }

    public void setAction(String str) {
        this.action = str;
    }

    public void setAdd_time_str(String str) {
        this.add_time_str = str;
    }

    public void setId(int i) {
        this.f1062id = i;
    }

    public void setTotalcoin(int i) {
        this.totalcoin = i;
    }

    public void setTouid(int i) {
        this.touid = i;
    }

    public void setType(String str) {
        this.type = str;
    }

    public void setUid(int i) {
        this.uid = i;
    }

    public void setWith_user(UserBean userBean) {
        this.with_user = userBean;
    }
}
