package com.qq.ssw.v2.nidongde.lutube.api.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: LTHostsResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.lutube.api.model.LTHostsResponse */
/* loaded from: classes.dex */
public final class LTHostsResponse {
    private final List<LTDomain> api;
    private final List<LTDomain> img;
    private final List<LTDomain> stream;

    public LTHostsResponse(List<LTDomain> list, List<LTDomain> list2, List<LTDomain> list3) {
        C5964j.m2153e(list, "api");
        C5964j.m2153e(list2, "img");
        C5964j.m2153e(list3, "stream");
        this.api = list;
        this.img = list2;
        this.stream = list3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LTHostsResponse copy$default(LTHostsResponse lTHostsResponse, List list, List list2, List list3, int i, Object obj) {
        if ((i & 1) != 0) {
            list = lTHostsResponse.api;
        }
        if ((i & 2) != 0) {
            list2 = lTHostsResponse.img;
        }
        if ((i & 4) != 0) {
            list3 = lTHostsResponse.stream;
        }
        return lTHostsResponse.copy(list, list2, list3);
    }

    public final List<LTDomain> component1() {
        return this.api;
    }

    public final List<LTDomain> component2() {
        return this.img;
    }

    public final List<LTDomain> component3() {
        return this.stream;
    }

    public final LTHostsResponse copy(List<LTDomain> list, List<LTDomain> list2, List<LTDomain> list3) {
        C5964j.m2153e(list, "api");
        C5964j.m2153e(list2, "img");
        C5964j.m2153e(list3, "stream");
        return new LTHostsResponse(list, list2, list3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LTHostsResponse)) {
            return false;
        }
        LTHostsResponse lTHostsResponse = (LTHostsResponse) obj;
        return C5964j.m2157a(this.api, lTHostsResponse.api) && C5964j.m2157a(this.img, lTHostsResponse.img) && C5964j.m2157a(this.stream, lTHostsResponse.stream);
    }

    public final List<LTDomain> getApi() {
        return this.api;
    }

    public final List<LTDomain> getImg() {
        return this.img;
    }

    public final List<LTDomain> getStream() {
        return this.stream;
    }

    public int hashCode() {
        return this.stream.hashCode() + outline.m3632d0(this.img, this.api.hashCode() * 31, 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("LTHostsResponse(api=");
        T.append(this.api);
        T.append(", img=");
        T.append(this.img);
        T.append(", stream=");
        return outline.m3651O(T, this.stream, ')');
    }
}
