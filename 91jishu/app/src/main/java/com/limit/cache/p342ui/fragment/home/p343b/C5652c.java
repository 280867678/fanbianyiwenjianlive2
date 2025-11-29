package com.limit.cache.p342ui.fragment.home.p343b;

import com.limit.cache.bean.Banner;
import java.util.List;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.ui.fragment.home.b.c */
/* loaded from: classes.dex */
public final class C5652c extends AbstractC5649a {

    /* renamed from: a */
    private final List<Banner> f23516a;

    /* JADX WARN: Multi-variable type inference failed */
    public C5652c(List<? extends Banner> list) {
        C7261l.m1863e(list, "bannerData");
        this.f23516a = list;
    }

    @Override // com.limit.cache.p342ui.fragment.home.p343b.AbstractC5649a
    /* renamed from: a */
    public int mo6515a() {
        return EnumC5650b.VIEW_1.getCodeType();
    }

    /* renamed from: b */
    public final List<Banner> m6536b() {
        return this.f23516a;
    }
}
