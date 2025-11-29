package com.qq.ssw.v2.nidongde.lutube.api.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: LTMenuResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.lutube.api.model.LTMenuConfig */
/* loaded from: classes.dex */
public final class LTMenuConfig {

    /* renamed from: long  reason: not valid java name */
    private final List<LTMenu> f27669long;

    /* renamed from: short  reason: not valid java name */
    private final List<LTMenu> f27670short;

    public LTMenuConfig(List<LTMenu> list, List<LTMenu> list2) {
        C5964j.m2153e(list, "long");
        C5964j.m2153e(list2, "short");
        this.f27669long = list;
        this.f27670short = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LTMenuConfig copy$default(LTMenuConfig lTMenuConfig, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = lTMenuConfig.f27669long;
        }
        if ((i & 2) != 0) {
            list2 = lTMenuConfig.f27670short;
        }
        return lTMenuConfig.copy(list, list2);
    }

    public final List<LTMenu> component1() {
        return this.f27669long;
    }

    public final List<LTMenu> component2() {
        return this.f27670short;
    }

    public final LTMenuConfig copy(List<LTMenu> list, List<LTMenu> list2) {
        C5964j.m2153e(list, "long");
        C5964j.m2153e(list2, "short");
        return new LTMenuConfig(list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LTMenuConfig)) {
            return false;
        }
        LTMenuConfig lTMenuConfig = (LTMenuConfig) obj;
        return C5964j.m2157a(this.f27669long, lTMenuConfig.f27669long) && C5964j.m2157a(this.f27670short, lTMenuConfig.f27670short);
    }

    public final List<LTMenu> getLong() {
        return this.f27669long;
    }

    public final List<LTMenu> getShort() {
        return this.f27670short;
    }

    public int hashCode() {
        return this.f27670short.hashCode() + (this.f27669long.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("LTMenuConfig(long=");
        T.append(this.f27669long);
        T.append(", short=");
        return outline.m3651O(T, this.f27670short, ')');
    }
}
