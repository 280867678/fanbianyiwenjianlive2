package com.limit.cache.p343ui.fragment.home.p344b;

import com.limit.cache.bean.Banner;
import java.util.List;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.ui.fragment.home.b.d */
/* loaded from: classes.dex */
public final class C5627d extends AbstractC5623a {

    /* renamed from: a */
    private final List<Banner> f21365a;

    /* JADX WARN: Multi-variable type inference failed */
    public C5627d(List<? extends Banner> list) {
        C7234l.m30617e(list, "adData");
        this.f21365a = list;
    }

    @Override // com.limit.cache.p343ui.fragment.home.p344b.AbstractC5623a
    /* renamed from: a */
    public int mo21315a() {
        return EnumC5624b.VIEW_2.getCodeType();
    }

    /* renamed from: b */
    public final List<Banner> mo21320b() {
        return this.f21365a;
    }
}
