package com.one.tomato.entity.db;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.one.fq.ad.R;
import com.one.tomato.utils.d;
import com.tomatolive.library.utils.ConstantUtils;
import java.util.ArrayList;
import org.litepal.crud.LitePalSupport;

/* loaded from: classes.dex */
public class UserInfo extends LitePalSupport {
    private String account;
    private ArrayList<String> accountStatus;
    private int adultLookFlag;
    private String avatar;
    private String backgroundPicUrl;
    private int balance;
    private String birth;
    private String city;
    private String country;
    private String countryCodeStr;
    private String createTime;
    private int currentLevelIndex;
    private int currentLevelValue;
    private String email;
    private int favorCount;
    private int followFlag;
    private String friendshipIntention;
    private String inviteCode;
    private int localVersion;
    private String marriage;
    private int maxLevelIndex;
    @SerializedName("id")
    private int memberId;
    private int messageCount;
    private String name;
    private int nextLevelValue;
    private String password;
    private String phone;
    private String province;
    private int publishCount;
    private String sex;
    private String sexualOrientation;
    private int shieldFlag;
    private String signature;
    private int status;
    private int tomatoCoinBalance;
    private int tomatoMoneyBalance;
    private String updateTime;
    private int userFansCount;
    private int userFollowCount;
    private String userId;
    private int userType;

    private boolean isCityProvince(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        for (String str2 : new String[]{"北京市", "天津市", "上海市", "重慶市"}) {
            if (str.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    public String getAccount() {
        return this.account;
    }

    public ArrayList<String> getAccountStatus() {
        return this.accountStatus;
    }

    public int getAdultLookFlag() {
        return this.adultLookFlag;
    }

    public String getAvatar() {
        return this.avatar;
    }

    public String getBackgroundPicUrl() {
        return this.backgroundPicUrl;
    }

    public int getBalance() {
        if (this.balance <= 0) {
            this.balance = 0;
        }
        return this.balance;
    }

    public String getBirth() {
        return this.birth;
    }

    public String getBirthDesc() {
        if (TextUtils.isEmpty(this.birth)) {
            this.birth = "1990.01.01";
        }
        return this.birth;
    }

    public String getCity() {
        return this.city;
    }

    public String getCountry() {
        if (TextUtils.isEmpty(this.country)) {
            this.country = "中國";
        }
        return this.country;
    }

    public String getCountryCodeStr() {
        if (TextUtils.isEmpty(this.countryCodeStr)) {
            this.countryCodeStr = "+86";
        }
        return this.countryCodeStr;
    }

    public String getCreateTime() {
        if (TextUtils.isEmpty(this.createTime)) {
            this.createTime = "2018.05.01";
        }
        return this.createTime;
    }

    public int getCurrentLevelIndex() {
        if (this.currentLevelIndex == 0) {
            this.currentLevelIndex = 1;
        }
        return this.currentLevelIndex;
    }

    public int getCurrentLevelValue() {
        return this.currentLevelValue;
    }

    public String getEmail() {
        return this.email;
    }

    public int getFavorCount() {
        if (this.favorCount <= 0) {
            this.favorCount = 0;
        }
        return this.favorCount;
    }

    public int getFollowFlag() {
        return this.followFlag;
    }

    public String getFriendshipIntention() {
        return this.friendshipIntention;
    }

    public String getFriendshipIntentionDesc() {
        return "1".equals(this.friendshipIntention) ? "勿扰" : "2".equals(this.friendshipIntention) ? "求撩" : "3".equals(this.friendshipIntention) ? "走心" : "4".equals(this.friendshipIntention) ? "走肾" : "求撩";
    }

    public String getInviteCode() {
        return this.inviteCode;
    }

    public int getLocalVersion() {
        return this.localVersion;
    }

    public String getLocation() {
        String str = "";
        if (TextUtils.isEmpty(this.country)) {
            return str;
        }
        String str2 = "中國";
        if (!str2.equals(this.country)) {
            return this.country;
        }
        String str3 = this.province;
        if (TextUtils.isEmpty(str3) || isCityProvince(str3)) {
            if (!TextUtils.isEmpty(str3)) {
                str2 = str + str3;
            }
            return str2;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str3);
        if (!TextUtils.isEmpty(this.city)) {
            str = this.city;
        }
        sb.append(str);
        return sb.toString();
    }

    public String getMarriage() {
        if ("0".equals(this.marriage)) {
            this.marriage = "";
        }
        return this.marriage;
    }

    public String getMarriageDesc() {
        return "1".equals(this.marriage) ? "单身" : "2".equals(this.marriage) ? "恋爱中" : "3".equals(this.marriage) ? "已婚" : "4".equals(this.marriage) ? "离异" : ConstantUtils.ROLE_SUPER_MANAGER.equals(this.marriage) ? "丧偶" : "单身";
    }

    public int getMaxLevelIndex() {
        return this.maxLevelIndex;
    }

    public int getMemberId() {
        return this.memberId;
    }

    public int getMessageCount() {
        if (this.messageCount <= 0) {
            this.messageCount = 0;
        }
        return this.messageCount;
    }

    public String getName() {
        return TextUtils.isEmpty(this.name) ? "" : this.name;
    }

    public int getNextLevelValue() {
        return this.nextLevelValue;
    }

    public String getPassword() {
        return this.password;
    }

    public String getPhone() {
        return this.phone;
    }

    public String getProvince() {
        return this.province;
    }

    public int getPublishCount() {
        if (this.publishCount <= 0) {
            this.publishCount = 0;
        }
        return this.publishCount;
    }

    public String getSex() {
        if (TextUtils.isEmpty(this.sex)) {
            this.sex = "2";
        }
        return this.sex;
    }

    public String getSexDes() {
        return "1".equals(getSex()) ? "男" : "女";
    }

    public String getSexualOrientation() {
        return this.sexualOrientation;
    }

    public String getSexualOrientationDesc() {
        if (TextUtils.isEmpty(this.sex)) {
            this.sex = "2";
        }
        if (TextUtils.isEmpty(this.sexualOrientation)) {
            this.sexualOrientation = "1".equals(this.sex) ? "2" : "1";
        }
        if (!"1".equals(this.sexualOrientation)) {
            if ("2".equals(this.sexualOrientation)) {
                return "女";
            }
            if ("3".equals(this.sexualOrientation)) {
                return "双性恋";
            }
            if ("1".equals(this.sex)) {
                return "女";
            }
        }
        return "男";
    }

    public int getShieldFlag() {
        return this.shieldFlag;
    }

    public String getSignature() {
        return this.signature;
    }

    public String getSignatureHint() {
        if (TextUtils.isEmpty(this.signature)) {
            this.signature = d.a((int) R.string.user_no_signature);
        }
        return this.signature;
    }

    public int getStatus() {
        return this.status;
    }

    public int getTomatoCoinBalance() {
        return this.tomatoCoinBalance;
    }

    public int getTomatoMoneyBalance() {
        return this.tomatoMoneyBalance;
    }

    public String getUpdateTime() {
        return this.updateTime;
    }

    public int getUserFansCount() {
        if (this.userFansCount <= 0) {
            this.userFansCount = 0;
        }
        return this.userFansCount;
    }

    public int getUserFollowCount() {
        if (this.userFollowCount <= 0) {
            this.userFollowCount = 0;
        }
        return this.userFollowCount;
    }

    public String getUserId() {
        return TextUtils.isEmpty(this.name) ? "载入中" : this.userId;
    }

    public int getUserType() {
        if (this.userType == 0) {
            this.userType = 1;
        }
        return this.userType;
    }

    public void setAccount(String str) {
        this.account = str;
    }

    public void setAccountStatus(ArrayList<String> arrayList) {
        this.accountStatus = arrayList;
    }

    public void setAdultLookFlag(int i) {
        this.adultLookFlag = i;
    }

    public void setAvatar(String str) {
        this.avatar = str;
    }

    public void setBackgroundPicUrl(String str) {
        this.backgroundPicUrl = str;
    }

    public void setBalance(int i) {
        this.balance = i;
    }

    public void setBirth(String str) {
        this.birth = str;
    }

    public void setCity(String str) {
        this.city = str;
    }

    public void setCountry(String str) {
        this.country = str;
    }

    public void setCountryCodeStr(String str) {
        this.countryCodeStr = str;
    }

    public void setCreateTime(String str) {
        this.createTime = str;
    }

    public void setCurrentLevelIndex(int i) {
        this.currentLevelIndex = i;
    }

    public void setCurrentLevelValue(int i) {
        this.currentLevelValue = i;
    }

    public void setEmail(String str) {
        this.email = str;
    }

    public void setFavorCount(int i) {
        this.favorCount = i;
    }

    public void setFollowFlag(int i) {
        this.followFlag = i;
    }

    public void setFriendshipIntention(String str) {
        this.friendshipIntention = str;
    }

    public void setInviteCode(String str) {
        this.inviteCode = str;
    }

    public void setLocalVersion(int i) {
        this.localVersion = i;
    }

    public void setMarriage(String str) {
        this.marriage = str;
    }

    public void setMaxLevelIndex(int i) {
        this.maxLevelIndex = i;
    }

    public void setMemberId(int i) {
        this.memberId = i;
    }

    public void setMessageCount(int i) {
        this.messageCount = i;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setNextLevelValue(int i) {
        this.nextLevelValue = i;
    }

    public void setPassword(String str) {
        this.password = str;
    }

    public void setPhone(String str) {
        this.phone = str;
    }

    public void setProvince(String str) {
        this.province = str;
    }

    public void setPublishCount(int i) {
        this.publishCount = i;
    }

    public void setSex(String str) {
        this.sex = str;
    }

    public void setSexualOrientation(String str) {
        this.sexualOrientation = str;
    }

    public void setShieldFlag(int i) {
        this.shieldFlag = i;
    }

    public void setSignature(String str) {
        this.signature = str;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public void setTomatoCoinBalance(int i) {
        this.tomatoCoinBalance = i;
    }

    public void setTomatoMoneyBalance(int i) {
        this.tomatoMoneyBalance = i;
    }

    public void setUpdateTime(String str) {
        this.updateTime = str;
    }

    public void setUserFansCount(int i) {
        this.userFansCount = i;
    }

    public void setUserFollowCount(int i) {
        this.userFollowCount = i;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    public void setUserType(int i) {
        this.userType = i;
    }
}
