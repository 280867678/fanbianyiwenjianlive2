package com.qq.ssw.v2.nidongde.xiaohuangshu.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: XiaoHuangShuLoginResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiaohuangshu.api.model.response.XiaoHuangShuLoginResponse */
/* loaded from: classes.dex */
public final class XiaoHuangShuLoginResponse {
    private final String user_hash;
    private final String user_token;

    public XiaoHuangShuLoginResponse(String str, String str2) {
        C5964j.m2153e(str, "user_hash");
        C5964j.m2153e(str2, "user_token");
        this.user_hash = str;
        this.user_token = str2;
    }

    public static /* synthetic */ XiaoHuangShuLoginResponse copy$default(XiaoHuangShuLoginResponse xiaoHuangShuLoginResponse, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = xiaoHuangShuLoginResponse.user_hash;
        }
        if ((i & 2) != 0) {
            str2 = xiaoHuangShuLoginResponse.user_token;
        }
        return xiaoHuangShuLoginResponse.copy(str, str2);
    }

    public final String component1() {
        return this.user_hash;
    }

    public final String component2() {
        return this.user_token;
    }

    public final XiaoHuangShuLoginResponse copy(String str, String str2) {
        C5964j.m2153e(str, "user_hash");
        C5964j.m2153e(str2, "user_token");
        return new XiaoHuangShuLoginResponse(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XiaoHuangShuLoginResponse)) {
            return false;
        }
        XiaoHuangShuLoginResponse xiaoHuangShuLoginResponse = (XiaoHuangShuLoginResponse) obj;
        return C5964j.m2157a(this.user_hash, xiaoHuangShuLoginResponse.user_hash) && C5964j.m2157a(this.user_token, xiaoHuangShuLoginResponse.user_token);
    }

    public final String getUser_hash() {
        return this.user_hash;
    }

    public final String getUser_token() {
        return this.user_token;
    }

    public int hashCode() {
        return this.user_token.hashCode() + (this.user_hash.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("XiaoHuangShuLoginResponse(user_hash=");
        T.append(this.user_hash);
        T.append(", user_token=");
        return outline.m3654L(T, this.user_token, ')');
    }
}
