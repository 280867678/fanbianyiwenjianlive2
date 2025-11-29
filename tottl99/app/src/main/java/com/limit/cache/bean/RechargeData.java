package com.limit.cache.bean;

import java.util.List;
import p423f.p437x.p439c.C7234l;

/* loaded from: classes.dex */
public final class RechargeData {
    private final List<RechargeListData> list;
    private final String payqq;

    public RechargeData(List<RechargeListData> list, String str) {
        C7234l.m30617e(list, "list");
        C7234l.m30617e(str, "payqq");
        this.list = list;
        this.payqq = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RechargeData copy$default(RechargeData rechargeData, List list, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            list = rechargeData.list;
        }
        if ((i & 2) != 0) {
            str = rechargeData.payqq;
        }
        return rechargeData.copy(list, str);
    }

    public final List<RechargeListData> component1() {
        return this.list;
    }

    public final String component2() {
        return this.payqq;
    }

    public final RechargeData copy(List<RechargeListData> list, String str) {
        C7234l.m30617e(list, "list");
        C7234l.m30617e(str, "payqq");
        return new RechargeData(list, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RechargeData)) {
            return false;
        }
        RechargeData rechargeData = (RechargeData) obj;
        return C7234l.m30613a(this.list, rechargeData.list) && C7234l.m30613a(this.payqq, rechargeData.payqq);
    }

    public final List<RechargeListData> getList() {
        return this.list;
    }

    public final String getPayqq() {
        return this.payqq;
    }

    public int hashCode() {
        return (this.list.hashCode() * 31) + this.payqq.hashCode();
    }

    public String toString() {
        return "RechargeData(list=" + this.list + ", payqq=" + this.payqq + ')';
    }
}
