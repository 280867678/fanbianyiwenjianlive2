package com.qq.ssw.v2.nidongde.lsj.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: LSJTravelerResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJUserInfo */
/* loaded from: classes.dex */
public final class LSJUserInfo {
    private final String imgDomain;
    private final String token;

    public LSJUserInfo(String str, String str2) {
        C5964j.m2153e(str2, "imgDomain");
        this.token = str;
        this.imgDomain = str2;
    }

    public static /* synthetic */ LSJUserInfo copy$default(LSJUserInfo lSJUserInfo, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = lSJUserInfo.token;
        }
        if ((i & 2) != 0) {
            str2 = lSJUserInfo.imgDomain;
        }
        return lSJUserInfo.copy(str, str2);
    }

    public final String component1() {
        return this.token;
    }

    public final String component2() {
        return this.imgDomain;
    }

    public final LSJUserInfo copy(String str, String str2) {
        C5964j.m2153e(str2, "imgDomain");
        return new LSJUserInfo(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LSJUserInfo)) {
            return false;
        }
        LSJUserInfo lSJUserInfo = (LSJUserInfo) obj;
        return C5964j.m2157a(this.token, lSJUserInfo.token) && C5964j.m2157a(this.imgDomain, lSJUserInfo.imgDomain);
    }

    public final String getImgDomain() {
        return this.imgDomain;
    }

    public final String getToken() {
        return this.token;
    }

    public int hashCode() {
        String str = this.token;
        return this.imgDomain.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("LSJUserInfo(token=");
        T.append((Object) this.token);
        T.append(", imgDomain=");
        return outline.m3654L(T, this.imgDomain, ')');
    }
}
