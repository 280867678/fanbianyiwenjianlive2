package com.niming.weipa.model;

import java.io.Serializable;
import java.util.List;

/* loaded from: classes2.dex */
public class DateCenterModel implements Serializable {
    private String code;
    private String contact;
    private String created_at;
    private String deposit_money;

    /* renamed from: id */
    private int f29288id;
    private int like_count;
    private List<CityBean> mm_citydata;
    private int mm_count;
    private String serving_area;
    private String serving_intro;
    private int sort;
    private int status;
    private String top_mm_id;
    private int type;
    private String updated_at;
    private UserInfoBean user_info;

    public int getId() {
        return this.f29288id;
    }

    public void setId(int i) {
        this.f29288id = i;
    }

    public String getCode() {
        return this.code;
    }

    public void setCode(String str) {
        this.code = str;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public String getContact() {
        return this.contact;
    }

    public void setContact(String str) {
        this.contact = str;
    }

    public String getServing_intro() {
        return this.serving_intro;
    }

    public void setServing_intro(String str) {
        this.serving_intro = str;
    }

    public String getServing_area() {
        return this.serving_area;
    }

    public void setServing_area(String str) {
        this.serving_area = str;
    }

    public int getLike_count() {
        return this.like_count;
    }

    public void setLike_count(int i) {
        this.like_count = i;
    }

    public int getMm_count() {
        return this.mm_count;
    }

    public void setMm_count(int i) {
        this.mm_count = i;
    }

    public int getStatus() {
        return this.status;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public String getTop_mm_id() {
        return this.top_mm_id;
    }

    public void setTop_mm_id(String str) {
        this.top_mm_id = str;
    }

    public int getSort() {
        return this.sort;
    }

    public void setSort(int i) {
        this.sort = i;
    }

    public String getDeposit_money() {
        return this.deposit_money;
    }

    public void setDeposit_money(String str) {
        this.deposit_money = str;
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

    public UserInfoBean getUser_info() {
        return this.user_info;
    }

    public void setUser_info(UserInfoBean userInfoBean) {
        this.user_info = userInfoBean;
    }

    public List<CityBean> getMm_citydata() {
        return this.mm_citydata;
    }

    public void setMm_citydata(List<CityBean> list) {
        this.mm_citydata = list;
    }

    /* loaded from: classes2.dex */
    public static class UserInfoBean implements Serializable {
        private String avatar;
        private String code;
        private String nick;

        public String getCode() {
            return this.code;
        }

        public void setCode(String str) {
            this.code = str;
        }

        public String getNick() {
            return this.nick;
        }

        public void setNick(String str) {
            this.nick = str;
        }

        public String getAvatar() {
            return this.avatar;
        }

        public void setAvatar(String str) {
            this.avatar = str;
        }
    }
}
