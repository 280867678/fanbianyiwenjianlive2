package com.limit.cache.p342ui.fragment;

import android.os.Bundle;
import android.view.View;
import com.basics.frame.base.BaseFragment;
import com.limit.cache.bean.Category;
import com.limit.cache.p339g.C5487e;
import com.limit.cache.p341i.AbstractC5555a;
import java.util.List;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.ui.fragment.BaseHomeFragment */
/* loaded from: classes.dex */
public class BaseHomeFragment extends BaseFragment implements AbstractC5555a {

    /* renamed from: c */
    private C5487e f23225c;

    /* renamed from: L */
    private final void m6920L() {
        C5487e c5487e = this.f23225c;
        if (c5487e == null) {
            return;
        }
        c5487e.m7086l();
    }

    /* renamed from: K */
    public final C5487e m6921K() {
        return this.f23225c;
    }

    /* renamed from: M */
    public void mo6889M() {
    }

    /* renamed from: N */
    public void m6919N(C5487e c5487e) {
        C7261l.m1863e(c5487e, "presenter");
        this.f23225c = c5487e;
    }

    @Override // com.limit.cache.p341i.AbstractC5555a
    /* renamed from: a */
    public void mo6918a() {
    }

    @Override // com.limit.cache.p341i.AbstractC5555a
    /* renamed from: n */
    public void mo6880n(List<? extends Category> list) {
        C7261l.m1863e(list, "categories");
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C5487e c5487e = this.f23225c;
        C7261l.m1865c(c5487e);
        c5487e.m7093e();
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C7261l.m1863e(view, "view");
        super.onViewCreated(view, bundle);
        mo6889M();
        m6919N(new C5487e(this));
        m6920L();
    }
}
