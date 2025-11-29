package com.limit.cache.p348ui.fragment.home.p349b;

import com.limit.cache.bean.ObGameData;
import java.util.List;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.fragment.home.b.h */
/* loaded from: classes.dex */
public final class C5857h extends AbstractC5849a {

    /* renamed from: a */
    private final List<ObGameData> f24002a;

    public C5857h(List<ObGameData> list) {
        C7603l.m1980e(list, "gameData");
        this.f24002a = list;
    }

    @Override // com.limit.cache.p348ui.fragment.home.p349b.AbstractC5849a
    /* renamed from: a */
    public int mo7003a() {
        return EnumC5850b.VIEW_7.getCodeType();
    }

    /* renamed from: b */
    public final List<ObGameData> m7004b() {
        return this.f24002a;
    }
}
