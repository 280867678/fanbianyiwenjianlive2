package com.limit.cache.p348ui.fragment.home.p349b;

import com.basics.frame.bean.Movies;
import java.util.List;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.fragment.home.b.f */
/* loaded from: classes.dex */
public final class C5855f extends AbstractC5849a {

    /* renamed from: a */
    private List<? extends Movies> f23994a;

    /* renamed from: b */
    private int f23995b;

    /* renamed from: c */
    private String f23996c;

    /* renamed from: d */
    private int f23997d;

    /* renamed from: e */
    private int f23998e = 2;

    public C5855f(List<? extends Movies> list, int i, String str, int i2) {
        C7603l.m1980e(list, "moviesList");
        C7603l.m1980e(str, "title");
        this.f23994a = list;
        this.f23995b = i;
        this.f23996c = str;
        this.f23997d = i2;
    }

    @Override // com.limit.cache.p348ui.fragment.home.p349b.AbstractC5849a
    /* renamed from: a */
    public int mo7003a() {
        return EnumC5850b.VIEW_4.getCodeType();
    }

    /* renamed from: b */
    public final int m7014b() {
        return this.f23997d;
    }

    /* renamed from: c */
    public final List<Movies> m7013c() {
        return this.f23994a;
    }

    /* renamed from: d */
    public final int m7012d() {
        return this.f23998e;
    }

    /* renamed from: e */
    public final int m7011e() {
        return this.f23995b;
    }

    /* renamed from: f */
    public final String m7010f() {
        return this.f23996c;
    }

    /* renamed from: g */
    public final void m7009g(List<? extends Movies> list) {
        C7603l.m1980e(list, "<set-?>");
        this.f23994a = list;
    }

    /* renamed from: h */
    public final void m7008h(int i) {
        this.f23998e = i;
    }
}
