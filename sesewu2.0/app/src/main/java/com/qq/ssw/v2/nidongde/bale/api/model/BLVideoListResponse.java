package com.qq.ssw.v2.nidongde.bale.api.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: BLVideoListResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.bale.api.model.BLVideoListResponse */
/* loaded from: classes.dex */
public final class BLVideoListResponse {
    private final int current_page;
    private final List<BLVideo> data;

    public BLVideoListResponse(int i, List<BLVideo> list) {
        C5964j.m2153e(list, "data");
        this.current_page = i;
        this.data = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BLVideoListResponse copy$default(BLVideoListResponse bLVideoListResponse, int i, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = bLVideoListResponse.current_page;
        }
        if ((i2 & 2) != 0) {
            list = bLVideoListResponse.data;
        }
        return bLVideoListResponse.copy(i, list);
    }

    public final int component1() {
        return this.current_page;
    }

    public final List<BLVideo> component2() {
        return this.data;
    }

    public final BLVideoListResponse copy(int i, List<BLVideo> list) {
        C5964j.m2153e(list, "data");
        return new BLVideoListResponse(i, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BLVideoListResponse)) {
            return false;
        }
        BLVideoListResponse bLVideoListResponse = (BLVideoListResponse) obj;
        return this.current_page == bLVideoListResponse.current_page && C5964j.m2157a(this.data, bLVideoListResponse.data);
    }

    public final int getCurrent_page() {
        return this.current_page;
    }

    public final List<BLVideo> getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode() + (Integer.hashCode(this.current_page) * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("BLVideoListResponse(current_page=");
        T.append(this.current_page);
        T.append(", data=");
        return outline.m3651O(T, this.data, ')');
    }
}
