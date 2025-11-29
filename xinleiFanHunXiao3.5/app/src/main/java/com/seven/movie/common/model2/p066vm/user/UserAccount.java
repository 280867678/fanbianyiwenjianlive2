package com.seven.movie.common.model2.p066vm.user;

/* renamed from: com.seven.movie.common.model2.vm.user.UserAccount */
/* loaded from: classes10.dex */
public class UserAccount {
    private long avatarId;
    private String avatarPath;
    private String cellphone;
    private String countryCode;
    private String email;
    private int forbiddenState;
    private String gender;
    private String nickName;
    private int state;
    private int userId;
    private int userType;

    public int getUserId() {
        return this.userId;
    }

    public void setUserId(int i) {
        this.userId = i;
    }

    public String getCellphone() {
        return this.cellphone;
    }

    public void setCellphone(String str) {
        this.cellphone = str;
    }

    public String getCountryCode() {
        return this.countryCode;
    }

    public void setCountryCode(String str) {
        this.countryCode = str;
    }

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String str) {
        this.email = str;
    }

    public String getNickName() {
        return this.nickName;
    }

    public void setNickName(String str) {
        this.nickName = str;
    }

    public long getAvatarId() {
        return this.avatarId;
    }

    public void setAvatarId(long j) {
        this.avatarId = j;
    }

    public String getAvatarPath() {
        return this.avatarPath;
    }

    public void setAvatarPath(String str) {
        this.avatarPath = str;
    }

    public String getGender() {
        return this.gender;
    }

    public void setGender(String str) {
        this.gender = str;
    }

    public int getState() {
        return this.state;
    }

    public void setState(int i) {
        this.state = i;
    }

    public int getUserType() {
        return this.userType;
    }

    public void setUserType(int i) {
        this.userType = i;
    }

    public int getForbiddenState() {
        return this.forbiddenState;
    }

    public void setForbiddenState(int i) {
        this.forbiddenState = i;
    }
}
