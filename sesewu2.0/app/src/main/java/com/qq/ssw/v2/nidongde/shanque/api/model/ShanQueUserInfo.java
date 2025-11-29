package com.qq.ssw.v2.nidongde.shanque.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: ShanQueVideoResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.shanque.api.model.ShanQueUserInfo */
/* loaded from: classes.dex */
public final class ShanQueUserInfo {
    private final String avatar;

    /* renamed from: id */
    private final String f2956id;
    private final String signature;
    private final String user_nicename;

    public ShanQueUserInfo(String str, String str2, String str3, String str4) {
        outline.m3608p0(str, "id", str2, "user_nicename", str3, "avatar", str4, "signature");
        this.f2956id = str;
        this.user_nicename = str2;
        this.avatar = str3;
        this.signature = str4;
    }

    public static /* synthetic */ ShanQueUserInfo copy$default(ShanQueUserInfo shanQueUserInfo, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = shanQueUserInfo.f2956id;
        }
        if ((i & 2) != 0) {
            str2 = shanQueUserInfo.user_nicename;
        }
        if ((i & 4) != 0) {
            str3 = shanQueUserInfo.avatar;
        }
        if ((i & 8) != 0) {
            str4 = shanQueUserInfo.signature;
        }
        return shanQueUserInfo.copy(str, str2, str3, str4);
    }

    public final String component1() {
        return this.f2956id;
    }

    public final String component2() {
        return this.user_nicename;
    }

    public final String component3() {
        return this.avatar;
    }

    public final String component4() {
        return this.signature;
    }

    public final ShanQueUserInfo copy(String str, String str2, String str3, String str4) {
        C5964j.m2153e(str, "id");
        C5964j.m2153e(str2, "user_nicename");
        C5964j.m2153e(str3, "avatar");
        C5964j.m2153e(str4, "signature");
        return new ShanQueUserInfo(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShanQueUserInfo)) {
            return false;
        }
        ShanQueUserInfo shanQueUserInfo = (ShanQueUserInfo) obj;
        return C5964j.m2157a(this.f2956id, shanQueUserInfo.f2956id) && C5964j.m2157a(this.user_nicename, shanQueUserInfo.user_nicename) && C5964j.m2157a(this.avatar, shanQueUserInfo.avatar) && C5964j.m2157a(this.signature, shanQueUserInfo.signature);
    }

    public final String getAvatar() {
        return this.avatar;
    }

    public final String getId() {
        return this.f2956id;
    }

    public final String getSignature() {
        return this.signature;
    }

    public final String getUser_nicename() {
        return this.user_nicename;
    }

    public int hashCode() {
        return this.signature.hashCode() + outline.m3647S(this.avatar, outline.m3647S(this.user_nicename, this.f2956id.hashCode() * 31, 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("ShanQueUserInfo(id=");
        T.append(this.f2956id);
        T.append(", user_nicename=");
        T.append(this.user_nicename);
        T.append(", avatar=");
        T.append(this.avatar);
        T.append(", signature=");
        return outline.m3654L(T, this.signature, ')');
    }
}
