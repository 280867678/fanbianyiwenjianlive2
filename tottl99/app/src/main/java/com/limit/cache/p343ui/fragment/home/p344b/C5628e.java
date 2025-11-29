package com.limit.cache.p343ui.fragment.home.p344b;

import com.basics.frame.bean.Movies;
import java.util.ArrayList;
import java.util.List;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.ui.fragment.home.b.e */
/* loaded from: classes.dex */
public final class C5628e extends AbstractC5623a {

    /* renamed from: a */
    private ArrayList<Movies> f21366a;

    /* renamed from: b */
    private List<? extends Movies> f21367b;

    /* renamed from: c */
    private int f21368c;

    /* renamed from: d */
    private String f21369d;

    /* renamed from: e */
    private int f21370e;

    /* renamed from: f */
    private int f21371f = 2;

    public C5628e(ArrayList<Movies> arrayList, List<? extends Movies> list, int i, String str, int i2) {
        C7234l.m30617e(arrayList, "topMovies");
        C7234l.m30617e(list, "moviesList");
        C7234l.m30617e(str, "title");
        this.f21366a = arrayList;
        this.f21367b = list;
        this.f21368c = i;
        this.f21369d = str;
        this.f21370e = i2;
    }

    @Override // com.limit.cache.p343ui.fragment.home.p344b.AbstractC5623a
    /* renamed from: a */
    public int mo21315a() {
        return EnumC5624b.VIEW_3.getCodeType();
    }

    /* renamed from: b */
    public final int mo21321b() {
        return this.f21370e;
    }

    /* renamed from: c */
    public final List<Movies> mo21322c() {
        return this.f21367b;
    }

    /* renamed from: d */
    public final int mo21323d() {
        return this.f21371f;
    }

    /* renamed from: e */
    public final int mo21324e() {
        return this.f21368c;
    }

    /* renamed from: f */
    public final String mo21325f() {
        return this.f21369d;
    }

    /* renamed from: g */
    public final ArrayList<Movies> mo21326g() {
        return this.f21366a;
    }

    /* renamed from: h */
    public final void mo21327h(List<? extends Movies> list) {
        C7234l.m30617e(list, "<set-?>");
        this.f21367b = list;
    }

    /* renamed from: i */
    public final void mo21328i(int i) {
        this.f21371f = i;
    }

    /* renamed from: j */
    public final void mo21329j(ArrayList<Movies> arrayList) {
        C7234l.m30617e(arrayList, "<set-?>");
        this.f21366a = arrayList;
    }
}
