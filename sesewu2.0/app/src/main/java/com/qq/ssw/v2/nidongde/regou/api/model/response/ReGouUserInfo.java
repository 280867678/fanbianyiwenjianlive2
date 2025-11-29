package com.qq.ssw.v2.nidongde.regou.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: ReGouDSPVideo.kt */
/* renamed from: com.qq.ssw.v2.nidongde.regou.api.model.response.ReGouUserInfo */
/* loaded from: classes.dex */
public final class ReGouUserInfo {
    private final String avatar;
    private final String nickname;
    private final int userAccountId;

    public ReGouUserInfo(int i, String str, String str2) {
        C5964j.m2153e(str, "avatar");
        C5964j.m2153e(str2, "nickname");
        this.userAccountId = i;
        this.avatar = str;
        this.nickname = str2;
    }

    public static /* synthetic */ ReGouUserInfo copy$default(ReGouUserInfo reGouUserInfo, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = reGouUserInfo.userAccountId;
        }
        if ((i2 & 2) != 0) {
            str = reGouUserInfo.avatar;
        }
        if ((i2 & 4) != 0) {
            str2 = reGouUserInfo.nickname;
        }
        return reGouUserInfo.copy(i, str, str2);
    }

    public final int component1() {
        return this.userAccountId;
    }

    public final String component2() {
        return this.avatar;
    }

    public final String component3() {
        return this.nickname;
    }

    public final ReGouUserInfo copy(int i, String str, String str2) {
        C5964j.m2153e(str, "avatar");
        C5964j.m2153e(str2, "nickname");
        return new ReGouUserInfo(i, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReGouUserInfo)) {
            return false;
        }
        ReGouUserInfo reGouUserInfo = (ReGouUserInfo) obj;
        return this.userAccountId == reGouUserInfo.userAccountId && C5964j.m2157a(this.avatar, reGouUserInfo.avatar) && C5964j.m2157a(this.nickname, reGouUserInfo.nickname);
    }

    public final String getAvatar() {
        return this.avatar;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public final int getUserAccountId() {
        return this.userAccountId;
    }

    public int hashCode() {
        return this.nickname.hashCode() + outline.m3647S(this.avatar, Integer.hashCode(this.userAccountId) * 31, 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("ReGouUserInfo(userAccountId=");
        T.append(this.userAccountId);
        T.append(", avatar=");
        T.append(this.avatar);
        T.append(", nickname=");
        return outline.m3654L(T, this.nickname, ')');
    }
}
