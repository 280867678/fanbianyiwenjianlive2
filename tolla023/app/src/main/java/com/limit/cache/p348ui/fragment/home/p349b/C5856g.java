package com.limit.cache.p348ui.fragment.home.p349b;

import com.limit.cache.bean.StarRecommend;
import java.util.List;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.fragment.home.b.g */
/* loaded from: classes.dex */
public final class C5856g extends AbstractC5849a {

    /* renamed from: a */
    private String f23999a;

    /* renamed from: b */
    private final int f24000b;

    /* renamed from: c */
    private final List<StarRecommend> f24001c;

    public C5856g(String str, int i, List<StarRecommend> list) {
        C7603l.m1980e(str, "title");
        C7603l.m1980e(list, "gameData");
        this.f23999a = str;
        this.f24000b = i;
        this.f24001c = list;
    }

    @Override // com.limit.cache.p348ui.fragment.home.p349b.AbstractC5849a
    /* renamed from: a */
    public int mo7003a() {
        return EnumC5850b.VIEW_6.getCodeType();
    }

    /* renamed from: b */
    public final List<StarRecommend> m7007b() {
        return this.f24001c;
    }

    /* renamed from: c */
    public final int m7006c() {
        return this.f24000b;
    }

    /* renamed from: d */
    public final String m7005d() {
        return this.f23999a;
    }
}
