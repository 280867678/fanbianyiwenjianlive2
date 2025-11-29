package com.limit.cache.p348ui.fragment.home.p349b;

import com.limit.cache.bean.Banner;
import java.util.List;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.fragment.home.b.c */
/* loaded from: classes.dex */
public final class C5852c extends AbstractC5849a {

    /* renamed from: a */
    private final List<Banner> f23986a;

    /* JADX WARN: Multi-variable type inference failed */
    public C5852c(List<? extends Banner> list) {
        C7603l.m1980e(list, "bannerData");
        this.f23986a = list;
    }

    @Override // com.limit.cache.p348ui.fragment.home.p349b.AbstractC5849a
    /* renamed from: a */
    public int mo7003a() {
        return EnumC5850b.VIEW_1.getCodeType();
    }

    /* renamed from: b */
    public final List<Banner> m7025b() {
        return this.f23986a;
    }
}
