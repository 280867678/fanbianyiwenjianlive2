package com.limit.cache.p342ui.fragment.home.p343b;

import com.limit.cache.bean.Banner;
import java.util.List;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.ui.fragment.home.b.d */
/* loaded from: classes.dex */
public final class C5653d extends AbstractC5649a {

    /* renamed from: a */
    private final List<Banner> f23517a;

    /* JADX WARN: Multi-variable type inference failed */
    public C5653d(List<? extends Banner> list) {
        C7261l.m1863e(list, "adData");
        this.f23517a = list;
    }

    @Override // com.limit.cache.p342ui.fragment.home.p343b.AbstractC5649a
    /* renamed from: a */
    public int mo6515a() {
        return EnumC5650b.VIEW_2.getCodeType();
    }

    /* renamed from: b */
    public final List<Banner> m6535b() {
        return this.f23517a;
    }
}
