package com.limit.cache.adapter;

import androidx.fragment.app.AbstractC0546j;
import androidx.fragment.app.AbstractC0566p;
import androidx.fragment.app.Fragment;
import java.util.List;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.adapter.q */
/* loaded from: classes.dex */
public final class C5298q extends AbstractC0566p {

    /* renamed from: j */
    private final List<Fragment> f20621j;

    /* renamed from: k */
    private final List<String> f20622k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C5298q(AbstractC0546j abstractC0546j, List<? extends Fragment> list, List<String> list2) {
        super(abstractC0546j);
        C7234l.m30617e(abstractC0546j, "fm");
        C7234l.m30617e(list2, "titles");
        this.f20621j = list;
        this.f20622k = list2;
    }

    @Override // androidx.viewpager.widget.AbstractC0817a
    /* renamed from: e */
    public int mo4931e() {
        List<Fragment> list = this.f20621j;
        Integer valueOf = list == null ? null : Integer.valueOf(list.size());
        C7234l.m30615c(valueOf);
        return valueOf.intValue();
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
        return this.f20622k.get(i);
    }

    @Override // androidx.fragment.app.AbstractC0566p
    /* renamed from: v */
    public Fragment mo3448v(int i) {
        List<Fragment> list = this.f20621j;
        Fragment fragment = list == null ? null : list.get(i);
        C7234l.m30615c(fragment);
        return fragment;
    }
}
