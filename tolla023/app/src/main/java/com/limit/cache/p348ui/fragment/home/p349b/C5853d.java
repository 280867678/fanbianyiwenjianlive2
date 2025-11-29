package com.limit.cache.p348ui.fragment.home.p349b;

import com.limit.cache.bean.Banner;
import java.util.List;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.fragment.home.b.d */
/* loaded from: classes.dex */
public final class C5853d extends AbstractC5849a {

    /* renamed from: a */
    private final List<Banner> f23987a;

    /* JADX WARN: Multi-variable type inference failed */
    public C5853d(List<? extends Banner> list) {
        C7603l.m1980e(list, "adData");
        this.f23987a = list;
    }

    @Override // com.limit.cache.p348ui.fragment.home.p349b.AbstractC5849a
    /* renamed from: a */
    public int mo7003a() {
        return EnumC5850b.VIEW_2.getCodeType();
    }

    /* renamed from: b */
    public final List<Banner> m7024b() {
        return this.f23987a;
    }
}
