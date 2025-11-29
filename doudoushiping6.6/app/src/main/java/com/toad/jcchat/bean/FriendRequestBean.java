package com.toad.jcchat.bean;

import java.io.Serializable;

/* loaded from: classes5.dex */
public class FriendRequestBean implements Serializable {
    String applicantEncodeId;
    long applicantId;
    String applicantName;
    String createTime;
    long groupsId;
    String groupsName;

    /* renamed from: id */
    long f47299id;
    String logo;
    long respondentId;
    String respondentName;
    int status;
    int type;

    public String getApplicantEncodeId() {
        return this.applicantEncodeId;
    }

    public long getApplicantId() {
        return this.applicantId;
    }

    public String getApplicantName() {
        return this.applicantName;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public long getGroupsId() {
        return this.groupsId;
    }

    public String getGroupsName() {
        return this.groupsName;
    }

    public long getId() {
        return this.f47299id;
    }

    public String getLogo() {
        return this.logo;
    }

    public long getRespondentId() {
        return this.respondentId;
    }

    public String getRespondentName() {
        return this.respondentName;
    }

    public int getStatus() {
        return this.status;
    }

    public int getType() {
        return this.type;
    }

    public void setApplicantEncodeId(String str) {
        this.applicantEncodeId = str;
    }

    public void setApplicantId(long j) {
        this.applicantId = j;
    }

    public void setApplicantName(String str) {
        this.applicantName = str;
    }

    public void setCreateTime(String str) {
        this.createTime = str;
    }

    public void setGroupsId(long j) {
        this.groupsId = j;
    }

    public void setGroupsName(String str) {
        this.groupsName = str;
    }

    public void setId(long j) {
        this.f47299id = j;
    }

    public void setLogo(String str) {
        this.logo = str;
    }

    public void setRespondentId(long j) {
        this.respondentId = j;
    }

    public void setRespondentName(String str) {
        this.respondentName = str;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public void setType(int i) {
        this.type = i;
    }
}
