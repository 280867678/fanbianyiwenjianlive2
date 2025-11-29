package com.qq.ssw.v2.nidongde.p012ks.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: KSTabResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.ks.api.model.response.KSTabResponse */
/* loaded from: classes.dex */
public final class KSTabResponse {
    private final List<KSTab> tab;

    public KSTabResponse(List<KSTab> list) {
        C5964j.m2153e(list, "tab");
        this.tab = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ KSTabResponse copy$default(KSTabResponse kSTabResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = kSTabResponse.tab;
        }
        return kSTabResponse.copy(list);
    }

    public final List<KSTab> component1() {
        return this.tab;
    }

    public final KSTabResponse copy(List<KSTab> list) {
        C5964j.m2153e(list, "tab");
        return new KSTabResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof KSTabResponse) && C5964j.m2157a(this.tab, ((KSTabResponse) obj).tab);
    }

    public final List<KSTab> getTab() {
        return this.tab;
    }

    public int hashCode() {
        return this.tab.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("KSTabResponse(tab="), this.tab, ')');
    }
}
