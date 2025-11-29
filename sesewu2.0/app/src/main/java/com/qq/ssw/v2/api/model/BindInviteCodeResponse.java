package com.qq.ssw.v2.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;

/* compiled from: BindInviteCodeResponse.kt */
/* renamed from: com.qq.ssw.v2.api.model.BindInviteCodeResponse */
/* loaded from: classes.dex */
public final class BindInviteCodeResponse {
    private final int expired;
    private String inviteDesc;

    public BindInviteCodeResponse(String str, int i) {
        C5964j.m2153e(str, "inviteDesc");
        this.inviteDesc = str;
        this.expired = i;
    }

    public static /* synthetic */ BindInviteCodeResponse copy$default(BindInviteCodeResponse bindInviteCodeResponse, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = bindInviteCodeResponse.inviteDesc;
        }
        if ((i2 & 2) != 0) {
            i = bindInviteCodeResponse.expired;
        }
        return bindInviteCodeResponse.copy(str, i);
    }

    public final String component1() {
        return this.inviteDesc;
    }

    public final int component2() {
        return this.expired;
    }

    public final BindInviteCodeResponse copy(String str, int i) {
        C5964j.m2153e(str, "inviteDesc");
        return new BindInviteCodeResponse(str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BindInviteCodeResponse)) {
            return false;
        }
        BindInviteCodeResponse bindInviteCodeResponse = (BindInviteCodeResponse) obj;
        return C5964j.m2157a(this.inviteDesc, bindInviteCodeResponse.inviteDesc) && this.expired == bindInviteCodeResponse.expired;
    }

    public final int getExpired() {
        return this.expired;
    }

    public final String getInviteDesc() {
        return this.inviteDesc;
    }

    public int hashCode() {
        return Integer.hashCode(this.expired) + (this.inviteDesc.hashCode() * 31);
    }

    public final void setInviteDesc(String str) {
        C5964j.m2153e(str, "<set-?>");
        this.inviteDesc = str;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("BindInviteCodeResponse(inviteDesc=");
        T.append(this.inviteDesc);
        T.append(", expired=");
        return outline.m3658H(T, this.expired, ')');
    }

    public /* synthetic */ BindInviteCodeResponse(String str, int i, int i2, DefaultConstructorMarker fVar) {
        this((i2 & 1) != 0 ? "" : str, i);
    }
}
