package com.qq.ssw.v2.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: DomainResponse.kt */
/* renamed from: com.qq.ssw.v2.api.model.Domain */
/* loaded from: classes.dex */
public final class Domain {
    private final String domain;

    public Domain(String str) {
        C5964j.m2153e(str, "domain");
        this.domain = str;
    }

    public static /* synthetic */ Domain copy$default(Domain domain, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = domain.domain;
        }
        return domain.copy(str);
    }

    public final String component1() {
        return this.domain;
    }

    public final Domain copy(String str) {
        C5964j.m2153e(str, "domain");
        return new Domain(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Domain) && C5964j.m2157a(this.domain, ((Domain) obj).domain);
    }

    public final String getDomain() {
        return this.domain;
    }

    public int hashCode() {
        return this.domain.hashCode();
    }

    public String toString() {
        return outline.m3654L(outline.m3646T("Domain(domain="), this.domain, ')');
    }
}
