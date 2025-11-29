package com.qq.ssw.v2.nidongde.riye.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: RiYeUserInfo.kt */
/* renamed from: com.qq.ssw.v2.nidongde.riye.api.model.RiYeUserInfo */
/* loaded from: classes.dex */
public final class RiYeUserInfo {
    private final String token;
    private final String user_id;

    public RiYeUserInfo(String str, String str2) {
        this.user_id = str;
        this.token = str2;
    }

    public static /* synthetic */ RiYeUserInfo copy$default(RiYeUserInfo riYeUserInfo, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = riYeUserInfo.user_id;
        }
        if ((i & 2) != 0) {
            str2 = riYeUserInfo.token;
        }
        return riYeUserInfo.copy(str, str2);
    }

    public final String component1() {
        return this.user_id;
    }

    public final String component2() {
        return this.token;
    }

    public final RiYeUserInfo copy(String str, String str2) {
        return new RiYeUserInfo(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RiYeUserInfo)) {
            return false;
        }
        RiYeUserInfo riYeUserInfo = (RiYeUserInfo) obj;
        return C5964j.m2157a(this.user_id, riYeUserInfo.user_id) && C5964j.m2157a(this.token, riYeUserInfo.token);
    }

    public final String getToken() {
        return this.token;
    }

    public final String getUser_id() {
        return this.user_id;
    }

    public int hashCode() {
        String str = this.user_id;
        int i = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.token;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode + i;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("RiYeUserInfo(user_id=");
        T.append((Object) this.user_id);
        T.append(", token=");
        T.append((Object) this.token);
        T.append(')');
        return T.toString();
    }
}
