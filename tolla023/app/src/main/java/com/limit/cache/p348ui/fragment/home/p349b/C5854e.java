package com.limit.cache.p348ui.fragment.home.p349b;

import com.basics.frame.bean.Movies;
import java.util.ArrayList;
import java.util.List;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.fragment.home.b.e */
/* loaded from: classes.dex */
public final class C5854e extends AbstractC5849a {

    /* renamed from: a */
    private ArrayList<Movies> f23988a;

    /* renamed from: b */
    private List<? extends Movies> f23989b;

    /* renamed from: c */
    private int f23990c;

    /* renamed from: d */
    private String f23991d;

    /* renamed from: e */
    private int f23992e;

    /* renamed from: f */
    private int f23993f = 2;

    public C5854e(ArrayList<Movies> arrayList, List<? extends Movies> list, int i, String str, int i2) {
        C7603l.m1980e(arrayList, "topMovies");
        C7603l.m1980e(list, "moviesList");
        C7603l.m1980e(str, "title");
        this.f23988a = arrayList;
        this.f23989b = list;
        this.f23990c = i;
        this.f23991d = str;
        this.f23992e = i2;
    }

    @Override // com.limit.cache.p348ui.fragment.home.p349b.AbstractC5849a
    /* renamed from: a */
    public int mo7003a() {
        return EnumC5850b.VIEW_3.getCodeType();
    }

    /* renamed from: b */
    public final int m7023b() {
        return this.f23992e;
    }

    /* renamed from: c */
    public final List<Movies> m7022c() {
        return this.f23989b;
    }

    /* renamed from: d */
    public final int m7021d() {
        return this.f23993f;
    }

    /* renamed from: e */
    public final int m7020e() {
        return this.f23990c;
    }

    /* renamed from: f */
    public final String m7019f() {
        return this.f23991d;
    }

    /* renamed from: g */
    public final ArrayList<Movies> m7018g() {
        return this.f23988a;
    }

    /* renamed from: h */
    public final void m7017h(List<? extends Movies> list) {
        C7603l.m1980e(list, "<set-?>");
        this.f23989b = list;
    }

    /* renamed from: i */
    public final void m7016i(int i) {
        this.f23993f = i;
    }

    /* renamed from: j */
    public final void m7015j(ArrayList<Movies> arrayList) {
        C7603l.m1980e(arrayList, "<set-?>");
        this.f23988a = arrayList;
    }
}
