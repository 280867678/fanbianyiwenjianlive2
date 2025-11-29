package com.qq.ssw.v2.nidongde.regou.api.model.request;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;

/* compiled from: ReGouActiveUserRequest.kt */
/* renamed from: com.qq.ssw.v2.nidongde.regou.api.model.request.ReGouActiveUserRequest */
/* loaded from: classes.dex */
public final class ReGouActiveUserRequest {
    private final String channel;

    public ReGouActiveUserRequest() {
        this(null, 1, null);
    }

    public ReGouActiveUserRequest(String str) {
        C5964j.m2153e(str, "channel");
        this.channel = str;
    }

    public static /* synthetic */ ReGouActiveUserRequest copy$default(ReGouActiveUserRequest reGouActiveUserRequest, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = reGouActiveUserRequest.channel;
        }
        return reGouActiveUserRequest.copy(str);
    }

    public final String component1() {
        return this.channel;
    }

    public final ReGouActiveUserRequest copy(String str) {
        C5964j.m2153e(str, "channel");
        return new ReGouActiveUserRequest(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ReGouActiveUserRequest) && C5964j.m2157a(this.channel, ((ReGouActiveUserRequest) obj).channel);
    }

    public final String getChannel() {
        return this.channel;
    }

    public int hashCode() {
        return this.channel.hashCode();
    }

    public String toString() {
        return outline.m3654L(outline.m3646T("ReGouActiveUserRequest(channel="), this.channel, ')');
    }

    public /* synthetic */ ReGouActiveUserRequest(String str, int i, DefaultConstructorMarker fVar) {
        this((i & 1) != 0 ? "ss1" : str);
    }
}
