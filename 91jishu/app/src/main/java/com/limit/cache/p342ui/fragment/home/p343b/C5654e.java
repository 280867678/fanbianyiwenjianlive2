package com.limit.cache.p342ui.fragment.home.p343b;

import com.basics.frame.bean.Movies;
import java.util.ArrayList;
import java.util.List;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.ui.fragment.home.b.e */
/* loaded from: classes.dex */
public final class C5654e extends AbstractC5649a {

    /* renamed from: a */
    private ArrayList<Movies> f23518a;

    /* renamed from: b */
    private List<? extends Movies> f23519b;

    /* renamed from: c */
    private int f23520c;

    /* renamed from: d */
    private String f23521d;

    /* renamed from: e */
    private int f23522e;

    /* renamed from: f */
    private int f23523f = 2;

    public C5654e(ArrayList<Movies> arrayList, List<? extends Movies> list, int i, String str, int i2) {
        C7261l.m1863e(arrayList, "topMovies");
        C7261l.m1863e(list, "moviesList");
        C7261l.m1863e(str, "title");
        this.f23518a = arrayList;
        this.f23519b = list;
        this.f23520c = i;
        this.f23521d = str;
        this.f23522e = i2;
    }

    @Override // com.limit.cache.p342ui.fragment.home.p343b.AbstractC5649a
    /* renamed from: a */
    public int mo6515a() {
        return EnumC5650b.VIEW_3.getCodeType();
    }

    /* renamed from: b */
    public final int m6534b() {
        return this.f23522e;
    }

    /* renamed from: c */
    public final List<Movies> m6533c() {
        return this.f23519b;
    }

    /* renamed from: d */
    public final int m6532d() {
        return this.f23523f;
    }

    /* renamed from: e */
    public final int m6531e() {
        return this.f23520c;
    }

    /* renamed from: f */
    public final String m6530f() {
        return this.f23521d;
    }

    /* renamed from: g */
    public final ArrayList<Movies> m6529g() {
        return this.f23518a;
    }

    /* renamed from: h */
    public final void m6528h(List<? extends Movies> list) {
        C7261l.m1863e(list, "<set-?>");
        this.f23519b = list;
    }

    /* renamed from: i */
    public final void m6527i(int i) {
        this.f23523f = i;
    }

    /* renamed from: j */
    public final void m6526j(ArrayList<Movies> arrayList) {
        C7261l.m1863e(arrayList, "<set-?>");
        this.f23518a = arrayList;
    }
}
