package com.qq.ssw.v2.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: MakeOrderResponse.kt */
/* renamed from: com.qq.ssw.v2.api.model.MakeOrderResponse */
/* loaded from: classes.dex */
public final class MakeOrderResponse {
    private final String chargeNo;
    private final int expired;
    private final String payUrl;
    private final int payWay;

    public MakeOrderResponse(String str, int i, int i2, String str2) {
        C5964j.m2153e(str, "chargeNo");
        C5964j.m2153e(str2, "payUrl");
        this.chargeNo = str;
        this.payWay = i;
        this.expired = i2;
        this.payUrl = str2;
    }

    public static /* synthetic */ MakeOrderResponse copy$default(MakeOrderResponse makeOrderResponse, String str, int i, int i2, String str2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = makeOrderResponse.chargeNo;
        }
        if ((i3 & 2) != 0) {
            i = makeOrderResponse.payWay;
        }
        if ((i3 & 4) != 0) {
            i2 = makeOrderResponse.expired;
        }
        if ((i3 & 8) != 0) {
            str2 = makeOrderResponse.payUrl;
        }
        return makeOrderResponse.copy(str, i, i2, str2);
    }

    public final String component1() {
        return this.chargeNo;
    }

    public final int component2() {
        return this.payWay;
    }

    public final int component3() {
        return this.expired;
    }

    public final String component4() {
        return this.payUrl;
    }

    public final MakeOrderResponse copy(String str, int i, int i2, String str2) {
        C5964j.m2153e(str, "chargeNo");
        C5964j.m2153e(str2, "payUrl");
        return new MakeOrderResponse(str, i, i2, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MakeOrderResponse)) {
            return false;
        }
        MakeOrderResponse makeOrderResponse = (MakeOrderResponse) obj;
        return C5964j.m2157a(this.chargeNo, makeOrderResponse.chargeNo) && this.payWay == makeOrderResponse.payWay && this.expired == makeOrderResponse.expired && C5964j.m2157a(this.payUrl, makeOrderResponse.payUrl);
    }

    public final String getChargeNo() {
        return this.chargeNo;
    }

    public final int getExpired() {
        return this.expired;
    }

    public final String getPayUrl() {
        return this.payUrl;
    }

    public final int getPayWay() {
        return this.payWay;
    }

    public int hashCode() {
        return this.payUrl.hashCode() + outline.m3637b(this.expired, outline.m3637b(this.payWay, this.chargeNo.hashCode() * 31, 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("MakeOrderResponse(chargeNo=");
        T.append(this.chargeNo);
        T.append(", payWay=");
        T.append(this.payWay);
        T.append(", expired=");
        T.append(this.expired);
        T.append(", payUrl=");
        return outline.m3654L(T, this.payUrl, ')');
    }
}
