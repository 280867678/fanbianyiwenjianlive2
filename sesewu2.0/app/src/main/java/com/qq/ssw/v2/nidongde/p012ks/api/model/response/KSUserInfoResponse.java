package com.qq.ssw.v2.nidongde.p012ks.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: KSUserInfoResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.ks.api.model.response.KSUserInfoResponse */
/* loaded from: classes.dex */
public final class KSUserInfoResponse {
    private final int uid;
    private final String uuid;
    private final String zbToken;

    public KSUserInfoResponse(int i, String str, String str2) {
        C5964j.m2153e(str, "uuid");
        C5964j.m2153e(str2, "zbToken");
        this.uid = i;
        this.uuid = str;
        this.zbToken = str2;
    }

    public static /* synthetic */ KSUserInfoResponse copy$default(KSUserInfoResponse kSUserInfoResponse, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = kSUserInfoResponse.uid;
        }
        if ((i2 & 2) != 0) {
            str = kSUserInfoResponse.uuid;
        }
        if ((i2 & 4) != 0) {
            str2 = kSUserInfoResponse.zbToken;
        }
        return kSUserInfoResponse.copy(i, str, str2);
    }

    public final int component1() {
        return this.uid;
    }

    public final String component2() {
        return this.uuid;
    }

    public final String component3() {
        return this.zbToken;
    }

    public final KSUserInfoResponse copy(int i, String str, String str2) {
        C5964j.m2153e(str, "uuid");
        C5964j.m2153e(str2, "zbToken");
        return new KSUserInfoResponse(i, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KSUserInfoResponse)) {
            return false;
        }
        KSUserInfoResponse kSUserInfoResponse = (KSUserInfoResponse) obj;
        return this.uid == kSUserInfoResponse.uid && C5964j.m2157a(this.uuid, kSUserInfoResponse.uuid) && C5964j.m2157a(this.zbToken, kSUserInfoResponse.zbToken);
    }

    public final int getUid() {
        return this.uid;
    }

    public final String getUuid() {
        return this.uuid;
    }

    public final String getZbToken() {
        return this.zbToken;
    }

    public int hashCode() {
        return this.zbToken.hashCode() + outline.m3647S(this.uuid, Integer.hashCode(this.uid) * 31, 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("KSUserInfoResponse(uid=");
        T.append(this.uid);
        T.append(", uuid=");
        T.append(this.uuid);
        T.append(", zbToken=");
        return outline.m3654L(T, this.zbToken, ')');
    }
}
