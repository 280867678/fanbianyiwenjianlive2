package com.tomatolive.library.model;

import android.support.annotation.NonNull;
import com.google.gson.annotations.SerializedName;
import com.tomatolive.library.utils.NumberUtils;
import java.io.Serializable;

/* loaded from: classes2.dex */
public class UserEntity implements Serializable, Comparable<UserEntity> {
    private String avatar;
    private String expGrade;
    private int guardType;
    private String id;
    @SerializedName("userName")
    private String name;
    private String number;
    private String phone;
    private String role;
    private String sex;
    private String status;
    private String token;
    private String totResult;
    private String type;
    private String userId;
    private String userSig;
    private String userType;
    private long balance = 0;
    private int follow = 0;
    private int fans = 0;

    public int getAttention() {
        return this.follow;
    }

    public String getAvatar() {
        return this.avatar;
    }

    public long getBalance() {
        return this.balance;
    }

    public String getExpGrade() {
        return this.expGrade;
    }

    public int getFans() {
        return this.fans;
    }

    public int getGuardType() {
        return this.guardType;
    }

    public String getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public String getNumber() {
        return this.number;
    }

    public String getPhone() {
        return this.phone;
    }

    public String getRole() {
        return this.role;
    }

    public String getSex() {
        return this.sex;
    }

    public String getStatus() {
        return this.status;
    }

    public String getToken() {
        return this.token;
    }

    public String getTotResult() {
        return this.totResult;
    }

    public String getType() {
        return this.type;
    }

    public String getUserId() {
        return this.userId;
    }

    public String getUserSig() {
        return this.userSig;
    }

    public String getUserType() {
        return this.userType;
    }

    public int getWeight() {
        return (this.guardType * 1000) + NumberUtils.string2int(this.expGrade);
    }

    public void setAttention(int i) {
        this.follow = i;
    }

    public void setAvatar(String str) {
        this.avatar = str;
    }

    public void setBalance(long j) {
        this.balance = j;
    }

    public void setExpGrade(String str) {
        this.expGrade = str;
    }

    public void setFans(int i) {
        this.fans = i;
    }

    public void setGuardType(int i) {
        this.guardType = i;
    }

    public void setId(String str) {
        this.id = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setNumber(String str) {
        this.number = str;
    }

    public void setPhone(String str) {
        this.phone = str;
    }

    public void setRole(String str) {
        this.role = str;
    }

    public void setSex(String str) {
        this.sex = str;
    }

    public void setStatus(String str) {
        this.status = str;
    }

    public void setToken(String str) {
        this.token = str;
    }

    public void setTotResult(String str) {
        this.totResult = str;
    }

    public void setType(String str) {
        this.type = str;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    public void setUserSig(String str) {
        this.userSig = str;
    }

    public void setUserType(String str) {
        this.userType = str;
    }

    public int compareTo(@NonNull UserEntity userEntity) {
        return getWeight() > userEntity.getWeight() ? -1 : 1;
    }
}
