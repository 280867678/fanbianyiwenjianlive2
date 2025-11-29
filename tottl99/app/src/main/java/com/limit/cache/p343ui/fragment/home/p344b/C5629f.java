package com.limit.cache.p343ui.fragment.home.p344b;

import com.basics.frame.bean.Movies;
import java.util.List;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.ui.fragment.home.b.f */
/* loaded from: classes.dex */
public final class C5629f extends AbstractC5623a {

    /* renamed from: a */
    private List<? extends Movies> f21372a;

    /* renamed from: b */
    private int f21373b;

    /* renamed from: c */
    private String f21374c;

    /* renamed from: d */
    private int f21375d;

    /* renamed from: e */
    private int f21376e = 2;

    public C5629f(List<? extends Movies> list, int i, String str, int i2) {
        C7234l.m30617e(list, "moviesList");
        C7234l.m30617e(str, "title");
        this.f21372a = list;
        this.f21373b = i;
        this.f21374c = str;
        this.f21375d = i2;
    }

    @Override // com.limit.cache.p343ui.fragment.home.p344b.AbstractC5623a
    /* renamed from: a */
    public int mo21315a() {
        return EnumC5624b.VIEW_4.getCodeType();
    }

    /* renamed from: b */
    public final int mo21330b() {
        return this.f21375d;
    }

    /* renamed from: c */
    public final List<Movies> mo21331c() {
        return this.f21372a;
    }

    /* renamed from: d */
    public final int mo21332d() {
        return this.f21376e;
    }

    /* renamed from: e */
    public final int mo21333e() {
        return this.f21373b;
    }

    /* renamed from: f */
    public final String mo21334f() {
        return this.f21374c;
    }

    /* renamed from: g */
    public final void mo21335g(List<? extends Movies> list) {
        C7234l.m30617e(list, "<set-?>");
        this.f21372a = list;
    }

    /* renamed from: h */
    public final void mo21336h(int i) {
        this.f21376e = i;
    }
}
