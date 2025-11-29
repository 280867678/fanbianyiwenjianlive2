package com.qq.ssw.v2.nidongde.fiftygrey.api.model.request;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;

/* compiled from: FGRequest.kt */
/* renamed from: com.qq.ssw.v2.nidongde.fiftygrey.api.model.request.FGRequest */
/* loaded from: classes.dex */
public final class FGRequest {
    private final String _ver;
    private final String data;
    private final String sign;
    private final String timestamp;

    public FGRequest(String str, String str2, String str3, String str4) {
        outline.m3608p0(str, "data", str2, "sign", str3, "timestamp", str4, "_ver");
        this.data = str;
        this.sign = str2;
        this.timestamp = str3;
        this._ver = str4;
    }

    public static /* synthetic */ FGRequest copy$default(FGRequest fGRequest, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = fGRequest.data;
        }
        if ((i & 2) != 0) {
            str2 = fGRequest.sign;
        }
        if ((i & 4) != 0) {
            str3 = fGRequest.timestamp;
        }
        if ((i & 8) != 0) {
            str4 = fGRequest._ver;
        }
        return fGRequest.copy(str, str2, str3, str4);
    }

    public final String component1() {
        return this.data;
    }

    public final String component2() {
        return this.sign;
    }

    public final String component3() {
        return this.timestamp;
    }

    public final String component4() {
        return this._ver;
    }

    public final FGRequest copy(String str, String str2, String str3, String str4) {
        C5964j.m2153e(str, "data");
        C5964j.m2153e(str2, "sign");
        C5964j.m2153e(str3, "timestamp");
        C5964j.m2153e(str4, "_ver");
        return new FGRequest(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FGRequest)) {
            return false;
        }
        FGRequest fGRequest = (FGRequest) obj;
        return C5964j.m2157a(this.data, fGRequest.data) && C5964j.m2157a(this.sign, fGRequest.sign) && C5964j.m2157a(this.timestamp, fGRequest.timestamp) && C5964j.m2157a(this._ver, fGRequest._ver);
    }

    public final String getData() {
        return this.data;
    }

    public final String getSign() {
        return this.sign;
    }

    public final String getTimestamp() {
        return this.timestamp;
    }

    public final String get_ver() {
        return this._ver;
    }

    public int hashCode() {
        return this._ver.hashCode() + outline.m3647S(this.timestamp, outline.m3647S(this.sign, this.data.hashCode() * 31, 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("FGRequest(data=");
        T.append(this.data);
        T.append(", sign=");
        T.append(this.sign);
        T.append(", timestamp=");
        T.append(this.timestamp);
        T.append(", _ver=");
        return outline.m3654L(T, this._ver, ')');
    }

    public /* synthetic */ FGRequest(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker fVar) {
        this(str, str2, str3, (i & 8) != 0 ? "v1" : str4);
    }
}
