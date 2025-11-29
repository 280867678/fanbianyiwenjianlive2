package com.one.cucumber.entity;

import android.text.TextUtils;

/* loaded from: classes4.dex */
public class UserInfo {
    private int adultLookFlag;
    private String avatar;
    private BegTimeBean begTime;
    private int countryCode;
    private CountryNameBean countryName;
    private String createTime;
    private CreatorBean creator;
    private String currLoginIp;
    private long currLoginTime;
    private String deviceNo;
    private String email;
    private EndTimeBean endTime;

    /* renamed from: id */
    private int f29562id;
    private int isAdmin;
    private String lastLoginIp;
    private long lastLoginTime;
    private int loginCount;
    private String name;
    private String password;
    private String phone;
    private String regip;
    private RemarkBean remark;
    private String sex;
    private int status;
    private String updateTime;
    private String userId;
    private String userName;
    private int userType;

    /* loaded from: classes4.dex */
    public static class BegTimeBean {
    }

    /* loaded from: classes4.dex */
    public static class CountryNameBean {
    }

    /* loaded from: classes4.dex */
    public static class CreatorBean {
    }

    /* loaded from: classes4.dex */
    public static class EndTimeBean {
    }

    /* loaded from: classes4.dex */
    public static class RemarkBean {
    }

    public int getId() {
        return this.f29562id;
    }

    public void setId(int i) {
        this.f29562id = i;
    }

    public String getUserId() {
        return this.userId;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    public int getUserType() {
        return this.userType;
    }

    public void setUserType(int i) {
        this.userType = i;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String str) {
        this.email = str;
    }

    public String getPhone() {
        return this.phone;
    }

    public void setPhone(String str) {
        this.phone = str;
    }

    public String getPassword() {
        return this.password;
    }

    public void setPassword(String str) {
        this.password = str;
    }

    public String getSex() {
        if (TextUtils.isEmpty(this.sex)) {
            this.sex = "1";
        }
        return this.sex;
    }

    public String getSexDes() {
        return "1".equals(getSex()) ? "男" : "女";
    }

    public void setSex(String str) {
        this.sex = str;
    }

    public RemarkBean getRemark() {
        return this.remark;
    }

    public void setRemark(RemarkBean remarkBean) {
        this.remark = remarkBean;
    }

    public String getUserName() {
        return this.userName;
    }

    public void setUserName(String str) {
        this.userName = str;
    }

    public CountryNameBean getCountryName() {
        return this.countryName;
    }

    public void setCountryName(CountryNameBean countryNameBean) {
        this.countryName = countryNameBean;
    }

    public int getCountryCode() {
        return this.countryCode;
    }

    public void setCountryCode(int i) {
        this.countryCode = i;
    }

    public String getAvatar() {
        return this.avatar;
    }

    public void setAvatar(String str) {
        this.avatar = str;
    }

    public String getDeviceNo() {
        return this.deviceNo;
    }

    public void setDeviceNo(String str) {
        this.deviceNo = str;
    }

    public String getRegip() {
        return this.regip;
    }

    public void setRegip(String str) {
        this.regip = str;
    }

    public int getLoginCount() {
        return this.loginCount;
    }

    public void setLoginCount(int i) {
        this.loginCount = i;
    }

    public long getCurrLoginTime() {
        return this.currLoginTime;
    }

    public void setCurrLoginTime(long j) {
        this.currLoginTime = j;
    }

    public String getCurrLoginIp() {
        return this.currLoginIp;
    }

    public void setCurrLoginIp(String str) {
        this.currLoginIp = str;
    }

    public long getLastLoginTime() {
        return this.lastLoginTime;
    }

    public void setLastLoginTime(long j) {
        this.lastLoginTime = j;
    }

    public String getLastLoginIp() {
        return this.lastLoginIp;
    }

    public void setLastLoginIp(String str) {
        this.lastLoginIp = str;
    }

    public int getIsAdmin() {
        return this.isAdmin;
    }

    public void setIsAdmin(int i) {
        this.isAdmin = i;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public void setCreateTime(String str) {
        this.createTime = str;
    }

    public String getUpdateTime() {
        return this.updateTime;
    }

    public void setUpdateTime(String str) {
        this.updateTime = str;
    }

    public int getStatus() {
        return this.status;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public CreatorBean getCreator() {
        return this.creator;
    }

    public void setCreator(CreatorBean creatorBean) {
        this.creator = creatorBean;
    }

    public BegTimeBean getBegTime() {
        return this.begTime;
    }

    public void setBegTime(BegTimeBean begTimeBean) {
        this.begTime = begTimeBean;
    }

    public EndTimeBean getEndTime() {
        return this.endTime;
    }

    public void setEndTime(EndTimeBean endTimeBean) {
        this.endTime = endTimeBean;
    }

    public int getAdultLookFlag() {
        return this.adultLookFlag;
    }

    public void setAdultLookFlag(int i) {
        this.adultLookFlag = i;
    }
}
