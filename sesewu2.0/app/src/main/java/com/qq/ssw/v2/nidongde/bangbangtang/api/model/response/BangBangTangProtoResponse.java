package com.qq.ssw.v2.nidongde.bangbangtang.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: BangBangTangProtoResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.bangbangtang.api.model.response.BangBangTangProtoResponse */
/* loaded from: classes.dex */
public final class BangBangTangProtoResponse {
    private final BangBangTangServerConfig server_config;
    private final BangBangTangUserInfo user_info;

    public BangBangTangProtoResponse(BangBangTangServerConfig bangBangTangServerConfig, BangBangTangUserInfo bangBangTangUserInfo) {
        C5964j.m2153e(bangBangTangServerConfig, "server_config");
        C5964j.m2153e(bangBangTangUserInfo, "user_info");
        this.server_config = bangBangTangServerConfig;
        this.user_info = bangBangTangUserInfo;
    }

    public static /* synthetic */ BangBangTangProtoResponse copy$default(BangBangTangProtoResponse bangBangTangProtoResponse, BangBangTangServerConfig bangBangTangServerConfig, BangBangTangUserInfo bangBangTangUserInfo, int i, Object obj) {
        if ((i & 1) != 0) {
            bangBangTangServerConfig = bangBangTangProtoResponse.server_config;
        }
        if ((i & 2) != 0) {
            bangBangTangUserInfo = bangBangTangProtoResponse.user_info;
        }
        return bangBangTangProtoResponse.copy(bangBangTangServerConfig, bangBangTangUserInfo);
    }

    public final BangBangTangServerConfig component1() {
        return this.server_config;
    }

    public final BangBangTangUserInfo component2() {
        return this.user_info;
    }

    public final BangBangTangProtoResponse copy(BangBangTangServerConfig bangBangTangServerConfig, BangBangTangUserInfo bangBangTangUserInfo) {
        C5964j.m2153e(bangBangTangServerConfig, "server_config");
        C5964j.m2153e(bangBangTangUserInfo, "user_info");
        return new BangBangTangProtoResponse(bangBangTangServerConfig, bangBangTangUserInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BangBangTangProtoResponse)) {
            return false;
        }
        BangBangTangProtoResponse bangBangTangProtoResponse = (BangBangTangProtoResponse) obj;
        return C5964j.m2157a(this.server_config, bangBangTangProtoResponse.server_config) && C5964j.m2157a(this.user_info, bangBangTangProtoResponse.user_info);
    }

    public final BangBangTangServerConfig getServer_config() {
        return this.server_config;
    }

    public final BangBangTangUserInfo getUser_info() {
        return this.user_info;
    }

    public int hashCode() {
        return this.user_info.hashCode() + (this.server_config.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("BangBangTangProtoResponse(server_config=");
        T.append(this.server_config);
        T.append(", user_info=");
        T.append(this.user_info);
        T.append(')');
        return T.toString();
    }
}
