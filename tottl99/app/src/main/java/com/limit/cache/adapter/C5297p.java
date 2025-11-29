package com.limit.cache.adapter;

import androidx.fragment.app.AbstractC0546j;
import androidx.fragment.app.AbstractC0566p;
import androidx.fragment.app.Fragment;
import java.util.List;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.adapter.p */
/* loaded from: classes.dex */
public final class C5297p extends AbstractC0566p {

    /* renamed from: j */
    private final List<Fragment> f20619j;

    /* renamed from: k */
    private final List<String> f20620k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C5297p(AbstractC0546j abstractC0546j, List<? extends Fragment> list, List<String> list2) {
        super(abstractC0546j);
        C7234l.m30617e(abstractC0546j, "fm");
        C7234l.m30617e(list, "fragmentList");
        C7234l.m30617e(list2, "titles");
        this.f20619j = list;
        this.f20620k = list2;
    }

    @Override // androidx.viewpager.widget.AbstractC0817a
    /* renamed from: e */
    public int mo4931e() {
        return this.f20619j.size();
    }

    @Override // androidx.viewpager.widget.AbstractC0817a
    /* renamed from: f */
    public int mo4932f(Object obj) {
        C7234l.m30617e(obj, "object");
        return -2;
    }

    @Override // androidx.viewpager.widget.AbstractC0817a
    /* renamed from: g */
    public CharSequence mo4933g(int i) {
        return this.f20620k.get(i);
    }

    @Override // androidx.fragment.app.AbstractC0566p
    /* renamed from: v */
    public Fragment mo3448v(int i) {
        return this.f20619j.get(i);
    }
}
