package com.cxw.hv_hjt.bean;

import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes4.dex */
public final class UserEntity {
    public final boolean attentionHe;
    public final String chCode;
    public final String domain;
    public final boolean forbiddenWord;
    public final int freeWatches;
    public final int gender;
    public final String imgDomain;
    public final String inviteCode;
    public final int level;
    public final String nickName;
    public final boolean recharge;
    public final boolean specialAuth;
    public final boolean svip;
    public final String token;
    public final int updateNum;
    public final int userId;
    public final int vipStatus;

    public UserEntity(boolean z, String str, boolean z2, int i, int i2, String str2, String str3, String str4, int i3, String str5, boolean z3, boolean z4, boolean z5, String str6, int i4, int i5, int i6) {
        C1907tw.OooO0o0(str, "chCode");
        C1907tw.OooO0o0(str2, "domain");
        C1907tw.OooO0o0(str3, "imgDomain");
        C1907tw.OooO0o0(str4, "inviteCode");
        C1907tw.OooO0o0(str5, "nickName");
        C1907tw.OooO0o0(str6, "token");
        this.attentionHe = z;
        this.chCode = str;
        this.forbiddenWord = z2;
        this.freeWatches = i;
        this.gender = i2;
        this.domain = str2;
        this.imgDomain = str3;
        this.inviteCode = str4;
        this.level = i3;
        this.nickName = str5;
        this.recharge = z3;
        this.specialAuth = z4;
        this.svip = z5;
        this.token = str6;
        this.updateNum = i4;
        this.userId = i5;
        this.vipStatus = i6;
    }

    public final boolean component1() {
        return this.attentionHe;
    }

    public final String component10() {
        return this.nickName;
    }

    public final boolean component11() {
        return this.recharge;
    }

    public final boolean component12() {
        return this.specialAuth;
    }

    public final boolean component13() {
        return this.svip;
    }

    public final String component14() {
        return this.token;
    }

    public final int component15() {
        return this.updateNum;
    }

    public final int component16() {
        return this.userId;
    }

    public final int component17() {
        return this.vipStatus;
    }

    public final String component2() {
        return this.chCode;
    }

    public final boolean component3() {
        return this.forbiddenWord;
    }

    public final int component4() {
        return this.freeWatches;
    }

    public final int component5() {
        return this.gender;
    }

    public final String component6() {
        return this.domain;
    }

    public final String component7() {
        return this.imgDomain;
    }

    public final String component8() {
        return this.inviteCode;
    }

    public final int component9() {
        return this.level;
    }

    public final UserEntity copy(boolean z, String str, boolean z2, int i, int i2, String str2, String str3, String str4, int i3, String str5, boolean z3, boolean z4, boolean z5, String str6, int i4, int i5, int i6) {
        C1907tw.OooO0o0(str, "chCode");
        C1907tw.OooO0o0(str2, "domain");
        C1907tw.OooO0o0(str3, "imgDomain");
        C1907tw.OooO0o0(str4, "inviteCode");
        C1907tw.OooO0o0(str5, "nickName");
        C1907tw.OooO0o0(str6, "token");
        return new UserEntity(z, str, z2, i, i2, str2, str3, str4, i3, str5, z3, z4, z5, str6, i4, i5, i6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserEntity)) {
            return false;
        }
        UserEntity userEntity = (UserEntity) obj;
        return this.attentionHe == userEntity.attentionHe && C1907tw.OooO00o(this.chCode, userEntity.chCode) && this.forbiddenWord == userEntity.forbiddenWord && this.freeWatches == userEntity.freeWatches && this.gender == userEntity.gender && C1907tw.OooO00o(this.domain, userEntity.domain) && C1907tw.OooO00o(this.imgDomain, userEntity.imgDomain) && C1907tw.OooO00o(this.inviteCode, userEntity.inviteCode) && this.level == userEntity.level && C1907tw.OooO00o(this.nickName, userEntity.nickName) && this.recharge == userEntity.recharge && this.specialAuth == userEntity.specialAuth && this.svip == userEntity.svip && C1907tw.OooO00o(this.token, userEntity.token) && this.updateNum == userEntity.updateNum && this.userId == userEntity.userId && this.vipStatus == userEntity.vipStatus;
    }

    public final boolean getAttentionHe() {
        return this.attentionHe;
    }

    public final String getChCode() {
        return this.chCode;
    }

    public final String getDomain() {
        return this.domain;
    }

    public final boolean getForbiddenWord() {
        return this.forbiddenWord;
    }

    public final int getFreeWatches() {
        return this.freeWatches;
    }

    public final int getGender() {
        return this.gender;
    }

    public final String getImgDomain() {
        return this.imgDomain;
    }

    public final String getInviteCode() {
        return this.inviteCode;
    }

    public final int getLevel() {
        return this.level;
    }

    public final String getNickName() {
        return this.nickName;
    }

    public final boolean getRecharge() {
        return this.recharge;
    }

    public final boolean getSpecialAuth() {
        return this.specialAuth;
    }

    public final boolean getSvip() {
        return this.svip;
    }

    public final String getToken() {
        return this.token;
    }

    public final int getUpdateNum() {
        return this.updateNum;
    }

    public final int getUserId() {
        return this.userId;
    }

    public final int getVipStatus() {
        return this.vipStatus;
    }

    public int hashCode() {
        boolean z = this.attentionHe;
        int i = 1;
        if (z) {
            z = true;
        }
        int i2 = z ? 1 : 0;
        int i3 = z ? 1 : 0;
        int i4 = i2 * 31;
        String str = this.chCode;
        int i5 = 0;
        int hashCode = (i4 + (str != null ? str.hashCode() : 0)) * 31;
        boolean z2 = this.forbiddenWord;
        if (z2) {
            z2 = true;
        }
        int i6 = z2 ? 1 : 0;
        int i7 = z2 ? 1 : 0;
        int i8 = (((((hashCode + i6) * 31) + this.freeWatches) * 31) + this.gender) * 31;
        String str2 = this.domain;
        int hashCode2 = (i8 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.imgDomain;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.inviteCode;
        int hashCode4 = (((hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.level) * 31;
        String str5 = this.nickName;
        int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        boolean z3 = this.recharge;
        if (z3) {
            z3 = true;
        }
        int i9 = z3 ? 1 : 0;
        int i10 = z3 ? 1 : 0;
        int i11 = (hashCode5 + i9) * 31;
        boolean z4 = this.specialAuth;
        if (z4) {
            z4 = true;
        }
        int i12 = z4 ? 1 : 0;
        int i13 = z4 ? 1 : 0;
        int i14 = (i11 + i12) * 31;
        boolean z5 = this.svip;
        if (!z5) {
            i = z5 ? 1 : 0;
        }
        int i15 = (i14 + i) * 31;
        String str6 = this.token;
        if (str6 != null) {
            i5 = str6.hashCode();
        }
        return ((((((i15 + i5) * 31) + this.updateNum) * 31) + this.userId) * 31) + this.vipStatus;
    }

    public String toString() {
        return "UserEntity(attentionHe=" + this.attentionHe + ", chCode=" + this.chCode + ", forbiddenWord=" + this.forbiddenWord + ", freeWatches=" + this.freeWatches + ", gender=" + this.gender + ", domain=" + this.domain + ", imgDomain=" + this.imgDomain + ", inviteCode=" + this.inviteCode + ", level=" + this.level + ", nickName=" + this.nickName + ", recharge=" + this.recharge + ", specialAuth=" + this.specialAuth + ", svip=" + this.svip + ", token=" + this.token + ", updateNum=" + this.updateNum + ", userId=" + this.userId + ", vipStatus=" + this.vipStatus + ")";
    }
}
