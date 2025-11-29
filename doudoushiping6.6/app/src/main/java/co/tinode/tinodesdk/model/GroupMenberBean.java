package co.tinode.tinodesdk.model;

import java.io.Serializable;

/* loaded from: classes2.dex */
public class GroupMenberBean implements Serializable {
    String appUserId;
    String birthday;
    long groupsResId;

    /* renamed from: id */
    long f3965id;
    int isOld;
    int level;
    String logo;
    int membership;
    String name;
    String nickname;
    int onlineStatus;
    int sex;
    long tinodeIdDecode;
    String tinodeIdEncode;

    public long getId() {
        return this.f3965id;
    }

    public void setId(long j) {
        this.f3965id = j;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public String getNickname() {
        return this.nickname;
    }

    public void setNickname(String str) {
        this.nickname = str;
    }

    public int getLevel() {
        return this.level;
    }

    public void setLevel(int i) {
        this.level = i;
    }

    public String getLogo() {
        return this.logo;
    }

    public void setLogo(String str) {
        this.logo = str;
    }

    public long getTinodeIdDecode() {
        return this.tinodeIdDecode;
    }

    public void setTinodeIdDecode(long j) {
        this.tinodeIdDecode = j;
    }

    public String getTinodeIdEncode() {
        return this.tinodeIdEncode;
    }

    public void setTinodeIdEncode(String str) {
        this.tinodeIdEncode = str;
    }

    public String getAppUserId() {
        return this.appUserId;
    }

    public void setAppUserId(String str) {
        this.appUserId = str;
    }

    public int getIsOld() {
        return this.isOld;
    }

    public void setIsOld(int i) {
        this.isOld = i;
    }

    public int getSex() {
        return this.sex;
    }

    public void setSex(int i) {
        this.sex = i;
    }

    public String getBirthday() {
        return this.birthday;
    }

    public void setBirthday(String str) {
        this.birthday = str;
    }

    public long getGroupsResId() {
        return this.groupsResId;
    }

    public void setGroupsResId(long j) {
        this.groupsResId = j;
    }

    public int getMembership() {
        return this.membership;
    }

    public void setMembership(int i) {
        this.membership = i;
    }

    public int getOnlineStatus() {
        return this.onlineStatus;
    }

    public void setOnlineStatus(int i) {
        this.onlineStatus = i;
    }
}
