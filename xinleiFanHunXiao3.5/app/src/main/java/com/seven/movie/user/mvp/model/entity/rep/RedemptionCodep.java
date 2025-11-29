package com.seven.movie.user.mvp.model.entity.rep;

import java.util.List;

/* loaded from: classes6.dex */
public class RedemptionCodep {
    private List<RedemptionAutoInfo> activityAuthVoList;
    private String activityAuthVoListStr;
    private String addMoney;
    private String channel;
    private String code;
    private String endTime;
    private int exchange;
    private String modifyTime;
    private String startTime;
    private int timeout;
    private String title;
    private int userId;

    public String getActivityAuthVoListStr() {
        return this.activityAuthVoListStr;
    }

    public void setActivityAuthVoListStr(String str) {
        this.activityAuthVoListStr = str;
    }

    public String getAddMoney() {
        return this.addMoney;
    }

    public void setAddMoney(String str) {
        this.addMoney = str;
    }

    public List<RedemptionAutoInfo> getActivityAuthVoList() {
        return this.activityAuthVoList;
    }

    public void setActivityAuthVoList(List<RedemptionAutoInfo> list) {
        this.activityAuthVoList = list;
    }

    public String getChannel() {
        return this.channel;
    }

    public void setChannel(String str) {
        this.channel = str;
    }

    public String getCode() {
        return this.code;
    }

    public void setCode(String str) {
        this.code = str;
    }

    public String getEndTime() {
        return this.endTime;
    }

    public void setEndTime(String str) {
        this.endTime = str;
    }

    public int getExchange() {
        return this.exchange;
    }

    public void setExchange(int i) {
        this.exchange = i;
    }

    public String getModifyTime() {
        return this.modifyTime;
    }

    public void setModifyTime(String str) {
        this.modifyTime = str;
    }

    public String getStartTime() {
        return this.startTime;
    }

    public void setStartTime(String str) {
        this.startTime = str;
    }

    public int getTimeout() {
        return this.timeout;
    }

    public void setTimeout(int i) {
        this.timeout = i;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public int getUserId() {
        return this.userId;
    }

    public void setUserId(int i) {
        this.userId = i;
    }
}
