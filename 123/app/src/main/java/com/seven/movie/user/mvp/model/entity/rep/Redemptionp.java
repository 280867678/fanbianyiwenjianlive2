package com.seven.movie.user.mvp.model.entity.rep;

import java.util.List;

/* loaded from: classes5.dex */
public class Redemptionp {
    private List<RedemptionAutoInfo> activityAuthVoList;
    private String activityAuthVoListStr;
    private int activityId;
    private String authInfo;
    private int state;

    public List<RedemptionAutoInfo> getActivityAuthVoList() {
        return this.activityAuthVoList;
    }

    public void setActivityAuthVoList(List<RedemptionAutoInfo> list) {
        this.activityAuthVoList = list;
    }

    public String getActivityAuthVoListStr() {
        return this.activityAuthVoListStr;
    }

    public void setActivityAuthVoListStr(String str) {
        this.activityAuthVoListStr = str;
    }

    public int getActivityId() {
        return this.activityId;
    }

    public void setActivityId(int i) {
        this.activityId = i;
    }

    public String getAuthInfo() {
        return this.authInfo;
    }

    public void setAuthInfo(String str) {
        this.authInfo = str;
    }

    public int getState() {
        return this.state;
    }

    public void setState(int i) {
        this.state = i;
    }
}
