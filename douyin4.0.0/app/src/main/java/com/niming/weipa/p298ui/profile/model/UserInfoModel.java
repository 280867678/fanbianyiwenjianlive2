package com.niming.weipa.p298ui.profile.model;

import java.io.Serializable;

/* renamed from: com.niming.weipa.ui.profile.model.UserInfoModel */
/* loaded from: classes2.dex */
public class UserInfoModel implements Serializable {
    private String api_token;
    private String birth;
    private String code;
    private String cover_path;
    private String created_at;
    private int fans;
    private int flow;

    /* renamed from: id */
    private int f31396id;
    private String intro;
    private int invite_count;
    private String invite_me_code;
    private String last_login_at;
    private int like;
    private String mobile;
    private String name;
    private String nikename;
    private String remain_count;
    private String salt;
    private int sex;
    private int status;
    private int type;
    private int view_daily_count_total;
    private int view_daily_count_use;
    private String vip_expire;
    private int vip_id;
    private String vip_remain_day;
    private int wc_count;

    public String getVip_remain_day() {
        return this.vip_remain_day;
    }

    public void setVip_remain_day(String str) {
        this.vip_remain_day = str;
    }

    public String getApi_token() {
        return this.api_token;
    }

    public void setApi_token(String str) {
        this.api_token = str;
    }

    public int getId() {
        return this.f31396id;
    }

    public void setId(int i) {
        this.f31396id = i;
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

    public int getSex() {
        return this.sex;
    }

    public void setSex(int i) {
        this.sex = i;
    }

    public String getCover_path() {
        return this.cover_path;
    }

    public void setCover_path(String str) {
        this.cover_path = str;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public String getLast_login_at() {
        return this.last_login_at;
    }

    public void setLast_login_at(String str) {
        this.last_login_at = str;
    }

    public String getCreated_at() {
        return this.created_at;
    }

    public void setCreated_at(String str) {
        this.created_at = str;
    }

    public int getVip_id() {
        return this.vip_id;
    }

    public void setVip_id(int i) {
        this.vip_id = i;
    }

    public String getVip_expire() {
        return this.vip_expire;
    }

    public void setVip_expire(String str) {
        this.vip_expire = str;
    }

    public String getSalt() {
        return this.salt;
    }

    public void setSalt(String str) {
        this.salt = str;
    }

    public int getView_daily_count_total() {
        return this.view_daily_count_total;
    }

    public void setView_daily_count_total(int i) {
        this.view_daily_count_total = i;
    }

    public int getView_daily_count_use() {
        return this.view_daily_count_use;
    }

    public void setView_daily_count_use(int i) {
        this.view_daily_count_use = i;
    }

    public int getInvite_count() {
        return this.invite_count;
    }

    public void setInvite_count(int i) {
        this.invite_count = i;
    }

    public int getStatus() {
        return this.status;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public String getCode() {
        return this.code;
    }

    public void setCode(String str) {
        this.code = str;
    }

    public int getWc_count() {
        return this.wc_count;
    }

    public void setWc_count(int i) {
        this.wc_count = i;
    }

    public String getBirth() {
        return this.birth;
    }

    public void setBirth(String str) {
        this.birth = str;
    }

    public String getIntro() {
        return this.intro;
    }

    public void setIntro(String str) {
        this.intro = str;
    }

    public int getFlow() {
        return this.flow;
    }

    public void setFlow(int i) {
        this.flow = i;
    }

    public int getFans() {
        return this.fans;
    }

    public void setFans(int i) {
        this.fans = i;
    }

    public int getLike() {
        return this.like;
    }

    public void setLike(int i) {
        this.like = i;
    }

    public String getRemain_count() {
        return this.remain_count;
    }

    public void setRemain_count(String str) {
        this.remain_count = str;
    }

    public String getInvite_me_code() {
        return this.invite_me_code;
    }

    public void setInvite_me_code(String str) {
        this.invite_me_code = str;
    }
}
