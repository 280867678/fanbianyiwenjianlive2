package com.qq.ssw.v2.api.model;

import java.util.List;
import java.util.ListIterator;
import tencent.p499pa.SerializedName;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: PayConfig.kt */
/* renamed from: com.qq.ssw.v2.api.model.PayConfig */
/* loaded from: classes.dex */
public final class PayConfig {
    private final PayWay aliPay;
    private final PayWay codePay;
    private final int defaultPayId;
    private final List<BillingWayConfig> thirdAli;
    private final List<BillingWayConfig> thirdWx;
    @SerializedName("payItems")
    private final List<VipType> vipTypes;
    private final PayWay wxPay;

    public PayConfig(PayWay payWay, PayWay payWay2, PayWay payWay3, int i, List<VipType> list, List<BillingWayConfig> list2, List<BillingWayConfig> list3) {
        C5964j.m2153e(payWay, "aliPay");
        C5964j.m2153e(payWay2, "codePay");
        C5964j.m2153e(payWay3, "wxPay");
        C5964j.m2153e(list, "vipTypes");
        this.aliPay = payWay;
        this.codePay = payWay2;
        this.wxPay = payWay3;
        this.defaultPayId = i;
        this.vipTypes = list;
        this.thirdAli = list2;
        this.thirdWx = list3;
    }

    public static /* synthetic */ PayConfig copy$default(PayConfig payConfig, PayWay payWay, PayWay payWay2, PayWay payWay3, int i, List list, List list2, List list3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            payWay = payConfig.aliPay;
        }
        if ((i2 & 2) != 0) {
            payWay2 = payConfig.codePay;
        }
        PayWay payWay4 = payWay2;
        if ((i2 & 4) != 0) {
            payWay3 = payConfig.wxPay;
        }
        PayWay payWay5 = payWay3;
        if ((i2 & 8) != 0) {
            i = payConfig.defaultPayId;
        }
        int i3 = i;
        List<VipType> list4 = list;
        if ((i2 & 16) != 0) {
            list4 = payConfig.vipTypes;
        }
        List list5 = list4;
        List<BillingWayConfig> list6 = list2;
        if ((i2 & 32) != 0) {
            list6 = payConfig.thirdAli;
        }
        List list7 = list6;
        List<BillingWayConfig> list8 = list3;
        if ((i2 & 64) != 0) {
            list8 = payConfig.thirdWx;
        }
        return payConfig.copy(payWay, payWay4, payWay5, i3, list5, list7, list8);
    }

    public final PayWay component1() {
        return this.aliPay;
    }

    public final PayWay component2() {
        return this.codePay;
    }

    public final PayWay component3() {
        return this.wxPay;
    }

    public final int component4() {
        return this.defaultPayId;
    }

    public final List<VipType> component5() {
        return this.vipTypes;
    }

    public final List<BillingWayConfig> component6() {
        return this.thirdAli;
    }

    public final List<BillingWayConfig> component7() {
        return this.thirdWx;
    }

    public final PayConfig copy(PayWay payWay, PayWay payWay2, PayWay payWay3, int i, List<VipType> list, List<BillingWayConfig> list2, List<BillingWayConfig> list3) {
        C5964j.m2153e(payWay, "aliPay");
        C5964j.m2153e(payWay2, "codePay");
        C5964j.m2153e(payWay3, "wxPay");
        C5964j.m2153e(list, "vipTypes");
        return new PayConfig(payWay, payWay2, payWay3, i, list, list2, list3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PayConfig)) {
            return false;
        }
        PayConfig payConfig = (PayConfig) obj;
        return C5964j.m2157a(this.aliPay, payConfig.aliPay) && C5964j.m2157a(this.codePay, payConfig.codePay) && C5964j.m2157a(this.wxPay, payConfig.wxPay) && this.defaultPayId == payConfig.defaultPayId && C5964j.m2157a(this.vipTypes, payConfig.vipTypes) && C5964j.m2157a(this.thirdAli, payConfig.thirdAli) && C5964j.m2157a(this.thirdWx, payConfig.thirdWx);
    }

    public final VipType fetchDefaultSelectedVipType() {
        VipType vipType;
        boolean z;
        List<VipType> list = this.vipTypes;
        ListIterator<VipType> listIterator = list.listIterator(list.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                vipType = null;
                break;
            }
            vipType = listIterator.previous();
            if (vipType.getPayId() == getDefaultPayId()) {
                z = true;
                continue;
            } else {
                z = false;
                continue;
            }
            if (z) {
                break;
            }
        }
        return vipType;
    }

    public final PayWay getAliPay() {
        return this.aliPay;
    }

    public final PayWay getCodePay() {
        return this.codePay;
    }

    public final int getDefaultPayId() {
        return this.defaultPayId;
    }

    public final List<BillingWayConfig> getThirdAli() {
        return this.thirdAli;
    }

    public final List<BillingWayConfig> getThirdWx() {
        return this.thirdWx;
    }

    public final List<VipType> getVipTypes() {
        return this.vipTypes;
    }

    public final PayWay getWxPay() {
        return this.wxPay;
    }

    public int hashCode() {
        int hashCode = this.codePay.hashCode();
        int d0 = outline.m3632d0(this.vipTypes, outline.m3637b(this.defaultPayId, (this.wxPay.hashCode() + ((hashCode + (this.aliPay.hashCode() * 31)) * 31)) * 31, 31), 31);
        List<BillingWayConfig> list = this.thirdAli;
        int i = 0;
        int hashCode2 = (d0 + (list == null ? 0 : list.hashCode())) * 31;
        List<BillingWayConfig> list2 = this.thirdWx;
        if (list2 != null) {
            i = list2.hashCode();
        }
        return hashCode2 + i;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("PayConfig(aliPay=");
        T.append(this.aliPay);
        T.append(", codePay=");
        T.append(this.codePay);
        T.append(", wxPay=");
        T.append(this.wxPay);
        T.append(", defaultPayId=");
        T.append(this.defaultPayId);
        T.append(", vipTypes=");
        T.append(this.vipTypes);
        T.append(", thirdAli=");
        T.append(this.thirdAli);
        T.append(", thirdWx=");
        return outline.m3651O(T, this.thirdWx, ')');
    }
}
