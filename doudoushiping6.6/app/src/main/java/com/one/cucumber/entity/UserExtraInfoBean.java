package com.one.cucumber.entity;

/* loaded from: classes4.dex */
public class UserExtraInfoBean {
    private String birth;
    private int companion = -1;
    private String job;
    private String preferenceCustom;
    private String tagIds;
    private String tagNames;
    private String userDescs;

    public String getUserDescs() {
        return this.userDescs;
    }

    public void setUserDescs(String str) {
        this.userDescs = str;
    }

    public String getTagNames() {
        return this.tagNames;
    }

    public void setTagNames(String str) {
        this.tagNames = str;
    }

    public String getTagIds() {
        return this.tagIds;
    }

    public void setTagIds(String str) {
        this.tagIds = str;
    }

    public String getPreferenceCustom() {
        return this.preferenceCustom;
    }

    public void setPreferenceCustom(String str) {
        this.preferenceCustom = str;
    }

    public int getCompanion() {
        return this.companion;
    }

    public void setCompanion(int i) {
        this.companion = i;
    }

    public String getBirth() {
        return this.birth;
    }

    public void setBirth(String str) {
        this.birth = str;
    }

    public String getJob() {
        return this.job;
    }

    public void setJob(String str) {
        this.job = str;
    }
}
