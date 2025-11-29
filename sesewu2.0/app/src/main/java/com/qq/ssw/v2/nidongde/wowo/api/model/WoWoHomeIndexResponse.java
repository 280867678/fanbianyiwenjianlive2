package com.qq.ssw.v2.nidongde.wowo.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: WoWoHomeIndexResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.wowo.api.model.WoWoHomeIndexResponse */
/* loaded from: classes.dex */
public final class WoWoHomeIndexResponse {
    private final WoWoIndexData data;

    public WoWoHomeIndexResponse(WoWoIndexData woWoIndexData) {
        C5964j.m2153e(woWoIndexData, "data");
        this.data = woWoIndexData;
    }

    public static /* synthetic */ WoWoHomeIndexResponse copy$default(WoWoHomeIndexResponse woWoHomeIndexResponse, WoWoIndexData woWoIndexData, int i, Object obj) {
        if ((i & 1) != 0) {
            woWoIndexData = woWoHomeIndexResponse.data;
        }
        return woWoHomeIndexResponse.copy(woWoIndexData);
    }

    public final WoWoIndexData component1() {
        return this.data;
    }

    public final WoWoHomeIndexResponse copy(WoWoIndexData woWoIndexData) {
        C5964j.m2153e(woWoIndexData, "data");
        return new WoWoHomeIndexResponse(woWoIndexData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof WoWoHomeIndexResponse) && C5964j.m2157a(this.data, ((WoWoHomeIndexResponse) obj).data);
    }

    public final WoWoIndexData getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    public String toString() {
        StringBuilder T = outline.m3646T("WoWoHomeIndexResponse(data=");
        T.append(this.data);
        T.append(')');
        return T.toString();
    }
}
