package com.one.tomato.entity;

import kotlin.jvm.internal.h;

/* compiled from: RechargeOnLineBean.kt */
/* loaded from: classes.dex */
public final class RechargeOnLineBean {
    private String payName;
    private String type;

    public RechargeOnLineBean(String str, String str2) {
        h.b(str, "type");
        h.b(str2, "payName");
        this.type = str;
        this.payName = str2;
    }

    public static /* synthetic */ RechargeOnLineBean copy$default(RechargeOnLineBean rechargeOnLineBean, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = rechargeOnLineBean.type;
        }
        if ((i & 2) != 0) {
            str2 = rechargeOnLineBean.payName;
        }
        return rechargeOnLineBean.copy(str, str2);
    }

    public final String component1() {
        return this.type;
    }

    public final String component2() {
        return this.payName;
    }

    public final RechargeOnLineBean copy(String str, String str2) {
        h.b(str, "type");
        h.b(str2, "payName");
        return new RechargeOnLineBean(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RechargeOnLineBean)) {
            return false;
        }
        RechargeOnLineBean rechargeOnLineBean = (RechargeOnLineBean) obj;
        return h.a((Object) this.type, (Object) rechargeOnLineBean.type) && h.a((Object) this.payName, (Object) rechargeOnLineBean.payName);
    }

    public final String getPayName() {
        return this.payName;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.type;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.payName;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode + i;
    }

    public final void setPayName(String str) {
        h.b(str, "<set-?>");
        this.payName = str;
    }

    public final void setType(String str) {
        h.b(str, "<set-?>");
        this.type = str;
    }

    public String toString() {
        return "RechargeOnLineBean(type=" + this.type + ", payName=" + this.payName + ")";
    }
}
