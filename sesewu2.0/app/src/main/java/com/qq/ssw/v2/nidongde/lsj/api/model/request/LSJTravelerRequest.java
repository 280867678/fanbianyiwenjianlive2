package com.qq.ssw.v2.nidongde.lsj.api.model.request;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: LSJTravelerRequest.kt */
/* renamed from: com.qq.ssw.v2.nidongde.lsj.api.model.request.LSJTravelerRequest */
/* loaded from: classes.dex */
public final class LSJTravelerRequest {
    private final String dev;
    private final String deviceId;

    public LSJTravelerRequest(String str, String str2) {
        C5964j.m2153e(str, "deviceId");
        C5964j.m2153e(str2, "dev");
        this.deviceId = str;
        this.dev = str2;
    }

    public static /* synthetic */ LSJTravelerRequest copy$default(LSJTravelerRequest lSJTravelerRequest, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = lSJTravelerRequest.deviceId;
        }
        if ((i & 2) != 0) {
            str2 = lSJTravelerRequest.dev;
        }
        return lSJTravelerRequest.copy(str, str2);
    }

    public final String component1() {
        return this.deviceId;
    }

    public final String component2() {
        return this.dev;
    }

    public final LSJTravelerRequest copy(String str, String str2) {
        C5964j.m2153e(str, "deviceId");
        C5964j.m2153e(str2, "dev");
        return new LSJTravelerRequest(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LSJTravelerRequest)) {
            return false;
        }
        LSJTravelerRequest lSJTravelerRequest = (LSJTravelerRequest) obj;
        return C5964j.m2157a(this.deviceId, lSJTravelerRequest.deviceId) && C5964j.m2157a(this.dev, lSJTravelerRequest.dev);
    }

    public final String getDev() {
        return this.dev;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public int hashCode() {
        return this.dev.hashCode() + (this.deviceId.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("LSJTravelerRequest(deviceId=");
        T.append(this.deviceId);
        T.append(", dev=");
        return outline.m3654L(T, this.dev, ')');
    }
}
