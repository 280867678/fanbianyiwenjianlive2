package com.qq.ssw.v2.nidongde.smt.api.modle.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: SMTFeatureVideosResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.smt.api.modle.response.SMTFeatureVideosResponse */
/* loaded from: classes.dex */
public final class SMTFeatureVideosResponse {
    private final List<SMTCategory> items;
    private final SMTCategory tui;

    public SMTFeatureVideosResponse(SMTCategory sMTCategory, List<SMTCategory> list) {
        C5964j.m2153e(sMTCategory, "tui");
        C5964j.m2153e(list, "items");
        this.tui = sMTCategory;
        this.items = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SMTFeatureVideosResponse copy$default(SMTFeatureVideosResponse sMTFeatureVideosResponse, SMTCategory sMTCategory, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            sMTCategory = sMTFeatureVideosResponse.tui;
        }
        if ((i & 2) != 0) {
            list = sMTFeatureVideosResponse.items;
        }
        return sMTFeatureVideosResponse.copy(sMTCategory, list);
    }

    public final SMTCategory component1() {
        return this.tui;
    }

    public final List<SMTCategory> component2() {
        return this.items;
    }

    public final SMTFeatureVideosResponse copy(SMTCategory sMTCategory, List<SMTCategory> list) {
        C5964j.m2153e(sMTCategory, "tui");
        C5964j.m2153e(list, "items");
        return new SMTFeatureVideosResponse(sMTCategory, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SMTFeatureVideosResponse)) {
            return false;
        }
        SMTFeatureVideosResponse sMTFeatureVideosResponse = (SMTFeatureVideosResponse) obj;
        return C5964j.m2157a(this.tui, sMTFeatureVideosResponse.tui) && C5964j.m2157a(this.items, sMTFeatureVideosResponse.items);
    }

    public final List<SMTCategory> getItems() {
        return this.items;
    }

    public final SMTCategory getTui() {
        return this.tui;
    }

    public int hashCode() {
        return this.items.hashCode() + (this.tui.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("SMTFeatureVideosResponse(tui=");
        T.append(this.tui);
        T.append(", items=");
        return outline.m3651O(T, this.items, ')');
    }
}
