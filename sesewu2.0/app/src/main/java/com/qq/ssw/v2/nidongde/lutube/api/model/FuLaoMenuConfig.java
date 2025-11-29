package com.qq.ssw.v2.nidongde.lutube.api.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: FuLaoMenuResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.lutube.api.model.FuLaoMenuConfig */
/* loaded from: classes.dex */
public final class FuLaoMenuConfig {
    private final List<LTMenu> cover;
    private final List<LTMenu> uncover;

    public FuLaoMenuConfig(List<LTMenu> list, List<LTMenu> list2) {
        C5964j.m2153e(list, "cover");
        C5964j.m2153e(list2, "uncover");
        this.cover = list;
        this.uncover = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FuLaoMenuConfig copy$default(FuLaoMenuConfig fuLaoMenuConfig, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = fuLaoMenuConfig.cover;
        }
        if ((i & 2) != 0) {
            list2 = fuLaoMenuConfig.uncover;
        }
        return fuLaoMenuConfig.copy(list, list2);
    }

    public final List<LTMenu> component1() {
        return this.cover;
    }

    public final List<LTMenu> component2() {
        return this.uncover;
    }

    public final FuLaoMenuConfig copy(List<LTMenu> list, List<LTMenu> list2) {
        C5964j.m2153e(list, "cover");
        C5964j.m2153e(list2, "uncover");
        return new FuLaoMenuConfig(list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FuLaoMenuConfig)) {
            return false;
        }
        FuLaoMenuConfig fuLaoMenuConfig = (FuLaoMenuConfig) obj;
        return C5964j.m2157a(this.cover, fuLaoMenuConfig.cover) && C5964j.m2157a(this.uncover, fuLaoMenuConfig.uncover);
    }

    public final List<LTMenu> getCover() {
        return this.cover;
    }

    public final List<LTMenu> getUncover() {
        return this.uncover;
    }

    public int hashCode() {
        return this.uncover.hashCode() + (this.cover.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("FuLaoMenuConfig(cover=");
        T.append(this.cover);
        T.append(", uncover=");
        return outline.m3651O(T, this.uncover, ')');
    }
}
