package com.qq.ssw.v2.api.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: NiDongDeAppListResponse.kt */
/* renamed from: com.qq.ssw.v2.api.model.NiDongDeAppListResponse */
/* loaded from: classes.dex */
public final class NiDongDeAppListResponse {
    private final List<NiDongDeADResponse> adverts;
    private final List<NiDongDeAppResponse> apps;

    public NiDongDeAppListResponse(List<NiDongDeADResponse> list, List<NiDongDeAppResponse> list2) {
        C5964j.m2153e(list, "adverts");
        C5964j.m2153e(list2, "apps");
        this.adverts = list;
        this.apps = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NiDongDeAppListResponse copy$default(NiDongDeAppListResponse niDongDeAppListResponse, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = niDongDeAppListResponse.adverts;
        }
        if ((i & 2) != 0) {
            list2 = niDongDeAppListResponse.apps;
        }
        return niDongDeAppListResponse.copy(list, list2);
    }

    public final List<NiDongDeADResponse> component1() {
        return this.adverts;
    }

    public final List<NiDongDeAppResponse> component2() {
        return this.apps;
    }

    public final NiDongDeAppListResponse copy(List<NiDongDeADResponse> list, List<NiDongDeAppResponse> list2) {
        C5964j.m2153e(list, "adverts");
        C5964j.m2153e(list2, "apps");
        return new NiDongDeAppListResponse(list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NiDongDeAppListResponse)) {
            return false;
        }
        NiDongDeAppListResponse niDongDeAppListResponse = (NiDongDeAppListResponse) obj;
        return C5964j.m2157a(this.adverts, niDongDeAppListResponse.adverts) && C5964j.m2157a(this.apps, niDongDeAppListResponse.apps);
    }

    public final List<NiDongDeADResponse> getAdverts() {
        return this.adverts;
    }

    public final List<NiDongDeAppResponse> getApps() {
        return this.apps;
    }

    public int hashCode() {
        return this.apps.hashCode() + (this.adverts.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("NiDongDeAppListResponse(adverts=");
        T.append(this.adverts);
        T.append(", apps=");
        return outline.m3651O(T, this.apps, ')');
    }
}
