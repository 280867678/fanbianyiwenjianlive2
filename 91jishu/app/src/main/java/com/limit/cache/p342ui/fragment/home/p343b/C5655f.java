package com.limit.cache.p342ui.fragment.home.p343b;

import com.basics.frame.bean.Movies;
import java.util.List;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.ui.fragment.home.b.f */
/* loaded from: classes.dex */
public final class C5655f extends AbstractC5649a {

    /* renamed from: a */
    private List<? extends Movies> f23524a;

    /* renamed from: b */
    private int f23525b;

    /* renamed from: c */
    private String f23526c;

    /* renamed from: d */
    private int f23527d;

    /* renamed from: e */
    private int f23528e = 2;

    public C5655f(List<? extends Movies> list, int i, String str, int i2) {
        C7261l.m1863e(list, "moviesList");
        C7261l.m1863e(str, "title");
        this.f23524a = list;
        this.f23525b = i;
        this.f23526c = str;
        this.f23527d = i2;
    }

    @Override // com.limit.cache.p342ui.fragment.home.p343b.AbstractC5649a
    /* renamed from: a */
    public int mo6515a() {
        return EnumC5650b.VIEW_4.getCodeType();
    }

    /* renamed from: b */
    public final int m6525b() {
        return this.f23527d;
    }

    /* renamed from: c */
    public final List<Movies> m6524c() {
        return this.f23524a;
    }

    /* renamed from: d */
    public final int m6523d() {
        return this.f23528e;
    }

    /* renamed from: e */
    public final int m6522e() {
        return this.f23525b;
    }

    /* renamed from: f */
    public final String m6521f() {
        return this.f23526c;
    }

    /* renamed from: g */
    public final void m6520g(List<? extends Movies> list) {
        C7261l.m1863e(list, "<set-?>");
        this.f23524a = list;
    }

    /* renamed from: h */
    public final void m6519h(int i) {
        this.f23528e = i;
    }
}
