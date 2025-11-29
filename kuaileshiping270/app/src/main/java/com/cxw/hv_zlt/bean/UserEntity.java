package com.cxw.hv_zlt.bean;

import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes6.dex */
public final class UserEntity {
    public final int gold_num;
    public final int isBuyShort;
    public final int is_exit;
    public final int is_vip;
    public final int level;
    public final String userToken;
    public final int user_id;
    public final String user_level;

    public UserEntity(int i, int i2, int i3, int i4, int i5, String str, int i6, String str2) {
        C1907tw.OooO0o0(str, "userToken");
        C1907tw.OooO0o0(str2, "user_level");
        this.gold_num = i;
        this.isBuyShort = i2;
        this.is_exit = i3;
        this.is_vip = i4;
        this.level = i5;
        this.userToken = str;
        this.user_id = i6;
        this.user_level = str2;
    }

    public final int component1() {
        return this.gold_num;
    }

    public final int component2() {
        return this.isBuyShort;
    }

    public final int component3() {
        return this.is_exit;
    }

    public final int component4() {
        return this.is_vip;
    }

    public final int component5() {
        return this.level;
    }

    public final String component6() {
        return this.userToken;
    }

    public final int component7() {
        return this.user_id;
    }

    public final String component8() {
        return this.user_level;
    }

    public final UserEntity copy(int i, int i2, int i3, int i4, int i5, String str, int i6, String str2) {
        C1907tw.OooO0o0(str, "userToken");
        C1907tw.OooO0o0(str2, "user_level");
        return new UserEntity(i, i2, i3, i4, i5, str, i6, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserEntity)) {
            return false;
        }
        UserEntity userEntity = (UserEntity) obj;
        return this.gold_num == userEntity.gold_num && this.isBuyShort == userEntity.isBuyShort && this.is_exit == userEntity.is_exit && this.is_vip == userEntity.is_vip && this.level == userEntity.level && C1907tw.OooO00o(this.userToken, userEntity.userToken) && this.user_id == userEntity.user_id && C1907tw.OooO00o(this.user_level, userEntity.user_level);
    }

    public final int getGold_num() {
        return this.gold_num;
    }

    public final int getLevel() {
        return this.level;
    }

    public final String getUserToken() {
        return this.userToken;
    }

    public final int getUser_id() {
        return this.user_id;
    }

    public final String getUser_level() {
        return this.user_level;
    }

    public int hashCode() {
        int i = ((((((((this.gold_num * 31) + this.isBuyShort) * 31) + this.is_exit) * 31) + this.is_vip) * 31) + this.level) * 31;
        String str = this.userToken;
        int i2 = 0;
        int hashCode = (((i + (str != null ? str.hashCode() : 0)) * 31) + this.user_id) * 31;
        String str2 = this.user_level;
        if (str2 != null) {
            i2 = str2.hashCode();
        }
        return hashCode + i2;
    }

    public final int isBuyShort() {
        return this.isBuyShort;
    }

    public final int is_exit() {
        return this.is_exit;
    }

    public final int is_vip() {
        return this.is_vip;
    }

    public String toString() {
        return "UserEntity(gold_num=" + this.gold_num + ", isBuyShort=" + this.isBuyShort + ", is_exit=" + this.is_exit + ", is_vip=" + this.is_vip + ", level=" + this.level + ", userToken=" + this.userToken + ", user_id=" + this.user_id + ", user_level=" + this.user_level + ")";
    }
}
