package com.limit.cache.p342ui.fragment.home.p343b;

import com.limit.cache.bean.StarRecommend;
import java.util.List;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.ui.fragment.home.b.g */
/* loaded from: classes.dex */
public final class C5656g extends AbstractC5649a {

    /* renamed from: a */
    private String f23529a;

    /* renamed from: b */
    private final int f23530b;

    /* renamed from: c */
    private final List<StarRecommend> f23531c;

    public C5656g(String str, int i, List<StarRecommend> list) {
        C7261l.m1863e(str, "title");
        C7261l.m1863e(list, "gameData");
        this.f23529a = str;
        this.f23530b = i;
        this.f23531c = list;
    }

    @Override // com.limit.cache.p342ui.fragment.home.p343b.AbstractC5649a
    /* renamed from: a */
    public int mo6515a() {
        return EnumC5650b.VIEW_6.getCodeType();
    }

    /* renamed from: b */
    public final List<StarRecommend> m6518b() {
        return this.f23531c;
    }

    /* renamed from: c */
    public final int m6517c() {
        return this.f23530b;
    }

    /* renamed from: d */
    public final String m6516d() {
        return this.f23529a;
    }
}
