package com.limit.cache.p343ui.fragment.home.p344b;

import com.limit.cache.bean.StarRecommend;
import java.util.List;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.ui.fragment.home.b.g */
/* loaded from: classes.dex */
public final class C5630g extends AbstractC5623a {

    /* renamed from: a */
    private String f21377a;

    /* renamed from: b */
    private final int f21378b;

    /* renamed from: c */
    private final List<StarRecommend> f21379c;

    public C5630g(String str, int i, List<StarRecommend> list) {
        C7234l.m30617e(str, "title");
        C7234l.m30617e(list, "gameData");
        this.f21377a = str;
        this.f21378b = i;
        this.f21379c = list;
    }

    @Override // com.limit.cache.p343ui.fragment.home.p344b.AbstractC5623a
    /* renamed from: a */
    public int mo21315a() {
        return EnumC5624b.VIEW_6.getCodeType();
    }

    /* renamed from: b */
    public final List<StarRecommend> mo21337b() {
        return this.f21379c;
    }

    /* renamed from: c */
    public final int mo21338c() {
        return this.f21378b;
    }

    /* renamed from: d */
    public final String mo21339d() {
        return this.f21377a;
    }
}
