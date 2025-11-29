package com.qq.ssw.v2.nidongde.xiongmao.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: XiongMaoUser.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiongmao.api.model.response.XiongMaoUser */
/* loaded from: classes.dex */
public final class XiongMaoUser {
    private final String small_avatar;
    private final String username;

    public XiongMaoUser(String str, String str2) {
        C5964j.m2153e(str, "username");
        C5964j.m2153e(str2, "small_avatar");
        this.username = str;
        this.small_avatar = str2;
    }

    public static /* synthetic */ XiongMaoUser copy$default(XiongMaoUser xiongMaoUser, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = xiongMaoUser.username;
        }
        if ((i & 2) != 0) {
            str2 = xiongMaoUser.small_avatar;
        }
        return xiongMaoUser.copy(str, str2);
    }

    public final String component1() {
        return this.username;
    }

    public final String component2() {
        return this.small_avatar;
    }

    public final XiongMaoUser copy(String str, String str2) {
        C5964j.m2153e(str, "username");
        C5964j.m2153e(str2, "small_avatar");
        return new XiongMaoUser(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XiongMaoUser)) {
            return false;
        }
        XiongMaoUser xiongMaoUser = (XiongMaoUser) obj;
        return C5964j.m2157a(this.username, xiongMaoUser.username) && C5964j.m2157a(this.small_avatar, xiongMaoUser.small_avatar);
    }

    public final String getSmall_avatar() {
        return this.small_avatar;
    }

    public final String getUsername() {
        return this.username;
    }

    public int hashCode() {
        return this.small_avatar.hashCode() + (this.username.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("XiongMaoUser(username=");
        T.append(this.username);
        T.append(", small_avatar=");
        return outline.m3654L(T, this.small_avatar, ')');
    }
}
