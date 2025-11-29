package org.apache.http.conn.util;

import java.util.Collections;
import java.util.List;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public final class PublicSuffixList {

    /* renamed from: a */
    public final DomainType f42917a;

    /* renamed from: b */
    public final List<String> f42918b;

    /* renamed from: c */
    public final List<String> f42919c;

    public PublicSuffixList(DomainType domainType, List<String> list, List<String> list2) {
        Args.m475a(domainType, "Domain type");
        this.f42917a = domainType;
        Args.m475a(list, "Domain suffix rules");
        this.f42918b = Collections.unmodifiableList(list);
        this.f42919c = Collections.unmodifiableList(list2 == null ? Collections.emptyList() : list2);
    }

    /* renamed from: a */
    public List<String> m1772a() {
        return this.f42919c;
    }

    /* renamed from: b */
    public List<String> m1771b() {
        return this.f42918b;
    }

    /* renamed from: c */
    public DomainType m1770c() {
        return this.f42917a;
    }
}
