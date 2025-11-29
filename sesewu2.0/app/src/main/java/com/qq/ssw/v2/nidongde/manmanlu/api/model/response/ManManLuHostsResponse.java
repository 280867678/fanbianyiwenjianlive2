package com.qq.ssw.v2.nidongde.manmanlu.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: ManManLuHostsResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuHostsResponse */
/* loaded from: classes.dex */
public final class ManManLuHostsResponse {
    private final List<ManManLuDomain> api;
    private final List<ManManLuDomain> comic;
    private final List<ManManLuDomain> fiction;
    private final List<ManManLuDomain> stream;

    public ManManLuHostsResponse(List<ManManLuDomain> list, List<ManManLuDomain> list2, List<ManManLuDomain> list3, List<ManManLuDomain> list4) {
        C5964j.m2153e(list, "api");
        C5964j.m2153e(list2, "comic");
        C5964j.m2153e(list3, "fiction");
        C5964j.m2153e(list4, "stream");
        this.api = list;
        this.comic = list2;
        this.fiction = list3;
        this.stream = list4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ManManLuHostsResponse copy$default(ManManLuHostsResponse manManLuHostsResponse, List list, List list2, List list3, List list4, int i, Object obj) {
        if ((i & 1) != 0) {
            list = manManLuHostsResponse.api;
        }
        if ((i & 2) != 0) {
            list2 = manManLuHostsResponse.comic;
        }
        if ((i & 4) != 0) {
            list3 = manManLuHostsResponse.fiction;
        }
        if ((i & 8) != 0) {
            list4 = manManLuHostsResponse.stream;
        }
        return manManLuHostsResponse.copy(list, list2, list3, list4);
    }

    public final List<ManManLuDomain> component1() {
        return this.api;
    }

    public final List<ManManLuDomain> component2() {
        return this.comic;
    }

    public final List<ManManLuDomain> component3() {
        return this.fiction;
    }

    public final List<ManManLuDomain> component4() {
        return this.stream;
    }

    public final ManManLuHostsResponse copy(List<ManManLuDomain> list, List<ManManLuDomain> list2, List<ManManLuDomain> list3, List<ManManLuDomain> list4) {
        C5964j.m2153e(list, "api");
        C5964j.m2153e(list2, "comic");
        C5964j.m2153e(list3, "fiction");
        C5964j.m2153e(list4, "stream");
        return new ManManLuHostsResponse(list, list2, list3, list4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ManManLuHostsResponse)) {
            return false;
        }
        ManManLuHostsResponse manManLuHostsResponse = (ManManLuHostsResponse) obj;
        return C5964j.m2157a(this.api, manManLuHostsResponse.api) && C5964j.m2157a(this.comic, manManLuHostsResponse.comic) && C5964j.m2157a(this.fiction, manManLuHostsResponse.fiction) && C5964j.m2157a(this.stream, manManLuHostsResponse.stream);
    }

    public final List<ManManLuDomain> getApi() {
        return this.api;
    }

    public final List<ManManLuDomain> getComic() {
        return this.comic;
    }

    public final List<ManManLuDomain> getFiction() {
        return this.fiction;
    }

    public final List<ManManLuDomain> getStream() {
        return this.stream;
    }

    public int hashCode() {
        return this.stream.hashCode() + outline.m3632d0(this.fiction, outline.m3632d0(this.comic, this.api.hashCode() * 31, 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("ManManLuHostsResponse(api=");
        T.append(this.api);
        T.append(", comic=");
        T.append(this.comic);
        T.append(", fiction=");
        T.append(this.fiction);
        T.append(", stream=");
        return outline.m3651O(T, this.stream, ')');
    }
}
