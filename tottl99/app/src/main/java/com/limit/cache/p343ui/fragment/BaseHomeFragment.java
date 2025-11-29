package com.limit.cache.p343ui.fragment;

import android.os.Bundle;
import android.view.View;
import com.basics.frame.base.BaseFragment;
import com.limit.cache.bean.Category;
import com.limit.cache.p340g.C5461e;
import com.limit.cache.p342i.AbstractC5529a;
import java.util.List;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.ui.fragment.BaseHomeFragment */
/* loaded from: classes.dex */
public class BaseHomeFragment extends BaseFragment implements AbstractC5529a {

    /* renamed from: c */
    private C5461e f21073c;

    /* renamed from: L */
    private final void m24538L() {
        C5461e c5461e = this.f21073c;
        if (c5461e == null) {
            return;
        }
        c5461e.mo21097l();
    }

    /* renamed from: K */
    public final C5461e mo21199K() {
        return this.f21073c;
    }

    /* renamed from: M */
    public void mo21200M() {
    }

    /* renamed from: N */
    public void mo21201N(C5461e c5461e) {
        C7234l.m30617e(c5461e, "presenter");
        this.f21073c = c5461e;
    }

    @Override // com.limit.cache.p342i.AbstractC5529a
    /* renamed from: a */
    public void mo21184a() {
    }

    @Override // com.limit.cache.p342i.AbstractC5529a
    /* renamed from: n */
    public void mo21185n(List<? extends Category> list) {
        C7234l.m30617e(list, "categories");
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C5461e c5461e = this.f21073c;
        C7234l.m30615c(c5461e);
        c5461e.mo21091e();
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C7234l.m30617e(view, "view");
        super.onViewCreated(view, bundle);
        mo21200M();
        mo21201N(new C5461e(this));
        m24538L();
    }
}
