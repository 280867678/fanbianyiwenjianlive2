package com.one.cucumber.entity;

/* loaded from: classes3.dex */
public class LiveLoginInfo {
    private boolean isLoginLive = false;
    private int memberid;
    private long reportTime;
    private String token;

    public int getMemberid() {
        return this.memberid;
    }

    public void setMemberid(int i) {
        this.memberid = i;
    }

    public long getReportTime() {
        return this.reportTime;
    }

    public void setReportTime(long j) {
        this.reportTime = j;
    }

    public boolean isLoginLive() {
        return this.isLoginLive;
    }

    public void setLoginLive(boolean z) {
        this.isLoginLive = z;
    }

    public String getToken() {
        return this.token;
    }

    public void setToken(String str) {
        this.token = str;
    }
}
