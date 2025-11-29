package com.limit.cache.p348ui.fragment;

import android.os.Bundle;
import android.view.View;
import com.basics.frame.base.BaseFragment;
import com.limit.cache.bean.Category;
import com.limit.cache.bean.Recommend;
import com.limit.cache.p345g.C5612g;
import com.limit.cache.p347i.AbstractC5693c;
import java.util.List;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.fragment.BaseHomeFragment */
/* loaded from: classes.dex */
public class BaseHomeFragment extends BaseFragment implements AbstractC5693c {

    /* renamed from: c */
    private C5612g f23560c;

    /* renamed from: P */
    private final void m7595P() {
        C5612g c5612g = this.f23560c;
        if (c5612g == null) {
            return;
        }
        c5612g.m7780n();
    }

    /* renamed from: O */
    public final C5612g m7596O() {
        return this.f23560c;
    }

    /* renamed from: Q */
    public void mo7495Q() {
    }

    /* renamed from: S */
    public void m7594S(C5612g c5612g) {
        C7603l.m1980e(c5612g, "presenter");
        this.f23560c = c5612g;
    }

    @Override // com.limit.cache.p347i.AbstractC5693c
    /* renamed from: c */
    public void mo7322c() {
    }

    @Override // com.limit.cache.p347i.AbstractC5693c
    /* renamed from: j */
    public void mo7486j(List<? extends Category> list) {
        C7603l.m1980e(list, "categories");
    }

    @Override // com.limit.cache.p347i.AbstractC5693c
    /* renamed from: o */
    public void mo7309o(Recommend.RecommendList recommendList) {
        C7603l.m1980e(recommendList, "recommend");
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C5612g c5612g = this.f23560c;
        C7603l.m1982c(c5612g);
        c5612g.m7788f();
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C7603l.m1980e(view, "view");
        super.onViewCreated(view, bundle);
        mo7495Q();
        m7594S(new C5612g(this));
        m7595P();
    }

    @Override // com.limit.cache.p347i.AbstractC5693c
    /* renamed from: w */
    public void mo7300w() {
    }
}
