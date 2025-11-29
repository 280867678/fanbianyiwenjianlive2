package com.qq.ssw.v2.api.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: DomainResponse.kt */
/* renamed from: com.qq.ssw.v2.api.model.DomainResponse */
/* loaded from: classes.dex */
public final class DomainResponse {
    private final List<Domain> api;
    private final List<Domain> downPage;
    private final List<Domain> imgSvc;
    private final List<Domain> navigate;

    public DomainResponse(List<Domain> list, List<Domain> list2, List<Domain> list3, List<Domain> list4) {
        C5964j.m2153e(list, "downPage");
        C5964j.m2153e(list2, "navigate");
        C5964j.m2153e(list3, "api");
        this.downPage = list;
        this.navigate = list2;
        this.api = list3;
        this.imgSvc = list4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DomainResponse copy$default(DomainResponse domainResponse, List list, List list2, List list3, List list4, int i, Object obj) {
        if ((i & 1) != 0) {
            list = domainResponse.downPage;
        }
        if ((i & 2) != 0) {
            list2 = domainResponse.navigate;
        }
        if ((i & 4) != 0) {
            list3 = domainResponse.api;
        }
        if ((i & 8) != 0) {
            list4 = domainResponse.imgSvc;
        }
        return domainResponse.copy(list, list2, list3, list4);
    }

    public final List<Domain> component1() {
        return this.downPage;
    }

    public final List<Domain> component2() {
        return this.navigate;
    }

    public final List<Domain> component3() {
        return this.api;
    }

    public final List<Domain> component4() {
        return this.imgSvc;
    }

    public final DomainResponse copy(List<Domain> list, List<Domain> list2, List<Domain> list3, List<Domain> list4) {
        C5964j.m2153e(list, "downPage");
        C5964j.m2153e(list2, "navigate");
        C5964j.m2153e(list3, "api");
        return new DomainResponse(list, list2, list3, list4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DomainResponse)) {
            return false;
        }
        DomainResponse domainResponse = (DomainResponse) obj;
        return C5964j.m2157a(this.downPage, domainResponse.downPage) && C5964j.m2157a(this.navigate, domainResponse.navigate) && C5964j.m2157a(this.api, domainResponse.api) && C5964j.m2157a(this.imgSvc, domainResponse.imgSvc);
    }

    public final List<Domain> getApi() {
        return this.api;
    }

    public final List<Domain> getDownPage() {
        return this.downPage;
    }

    public final List<Domain> getImgSvc() {
        return this.imgSvc;
    }

    public final List<Domain> getNavigate() {
        return this.navigate;
    }

    public int hashCode() {
        int d0 = outline.m3632d0(this.api, outline.m3632d0(this.navigate, this.downPage.hashCode() * 31, 31), 31);
        List<Domain> list = this.imgSvc;
        return d0 + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        StringBuilder T = outline.m3646T("DomainResponse(downPage=");
        T.append(this.downPage);
        T.append(", navigate=");
        T.append(this.navigate);
        T.append(", api=");
        T.append(this.api);
        T.append(", imgSvc=");
        return outline.m3651O(T, this.imgSvc, ')');
    }
}
