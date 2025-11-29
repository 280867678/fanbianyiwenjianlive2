package com.limit.cache.p343ui.fragment.found;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.AbstractC0546j;
import androidx.viewpager.widget.ViewPager;
import com.basics.frame.base.BaseFragment;
import com.flyco.tablayout.SlidingTabLayout;
import com.limit.cache.R$id;
import com.limit.cache.adapter.C5298q;
import com.limit.cache.bean.ConfigEntity;
import com.limit.cache.p337d.C5352i;
import com.limit.cache.p337d.C5354k;
import com.limit.cache.p343ui.fragment.web.AppWebFragment;
import com.p486fq.p000x2d5a7ca1.R;
import java.util.ArrayList;
import java.util.List;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.ui.fragment.found.FoundFragment */
/* loaded from: classes.dex */
public final class FoundFragment extends BaseFragment {

    /* renamed from: c */
    private boolean f21337c;

    /* renamed from: d */
    private View f21338d;

    /* renamed from: e */
    private int f21339e;

    /* renamed from: com.limit.cache.ui.fragment.found.FoundFragment$a */
    /* loaded from: classes.dex */
    public static final class C5615a implements ViewPager.AbstractC0811j {

        /* renamed from: a */
        final /* synthetic */ List<String> f21340a;

        /* renamed from: b */
        final /* synthetic */ FoundFragment f21341b;

        C5615a(List<String> list, FoundFragment foundFragment) {
            this.f21340a = list;
            this.f21341b = foundFragment;
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0811j
        /* renamed from: a */
        public void mo4844a(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0811j
        /* renamed from: c */
        public void mo4846c(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0811j
        /* renamed from: d */
        public void mo4847d(int i) {
            int size = this.f21340a.size() - 1;
            if (size >= 0) {
                int i2 = 0;
                while (true) {
                    int i3 = i2 + 1;
                    View view = this.f21341b.getView();
                    ((SlidingTabLayout) (view == null ? null : view.findViewById(R$id.mTabs))).mo14853k(i2).setTextSize(i == i2 ? 16.0f : 14.0f);
                    if (i3 > size) {
                        break;
                    }
                    i2 = i3;
                }
            }
            if (this.f21341b.f21337c) {
                if (i != this.f21340a.size() - 1) {
                    this.f21341b.f21339e = i;
                } else {
                    this.f21341b.m25043N();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N */
    public final void m25043N() {
        C5352i.m23832j(this.f13543b);
    }

    /* renamed from: O */
    public final void mo21309O() {
        ConfigEntity m23866f = C5354k.m23866f();
        if (m23866f != null) {
            m23866f.getDisk_show_status();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        String string = getString(R.string.main_tab_activity);
        C7234l.m30616d(string, "getString(R.string.main_tab_activity)");
        arrayList2.add(string);
        if (this.f21337c) {
            String string2 = getString(R.string.sport);
            C7234l.m30616d(string2, "getString(R.string.sport)");
            arrayList2.add(string2);
        }
        arrayList.add(new FoundActivityFragment());
        if (this.f21337c) {
            arrayList.add(new AppWebFragment("", false, false));
        }
        AbstractC0546j childFragmentManager = getChildFragmentManager();
        C7234l.m30616d(childFragmentManager, "childFragmentManager");
        C5298q c5298q = new C5298q(childFragmentManager, arrayList, arrayList2);
        View view = getView();
        View view2 = null;
        ((ViewPager) (view == null ? null : view.findViewById(R$id.viewPager))).setAdapter(c5298q);
        View view3 = getView();
        SlidingTabLayout slidingTabLayout = (SlidingTabLayout) (view3 == null ? null : view3.findViewById(R$id.mTabs));
        View view4 = getView();
        slidingTabLayout.setViewPager((ViewPager) (view4 == null ? null : view4.findViewById(R$id.viewPager)));
        View view5 = getView();
        ((ViewPager) (view5 == null ? null : view5.findViewById(R$id.viewPager))).setOffscreenPageLimit(arrayList.size());
        View view6 = getView();
        ((SlidingTabLayout) (view6 == null ? null : view6.findViewById(R$id.mTabs))).mo14853k(0).setTextSize(16.0f);
        View view7 = getView();
        if (view7 != null) {
            view2 = view7.findViewById(R$id.viewPager);
        }
        ((ViewPager) view2).mo4866c(new C5615a(arrayList2, this));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7234l.m30617e(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(R.layout.fragment_found, viewGroup, false);
        this.f21338d = inflate;
        return inflate;
    }

    @Override // com.basics.frame.base.BaseFragment, com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.f21337c) {
            View view = getView();
            ((ViewPager) (view == null ? null : view.findViewById(R$id.viewPager))).mo4856N(this.f21339e, false);
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C7234l.m30617e(view, "view");
        super.onViewCreated(view, bundle);
        View view2 = this.f21338d;
        mo12192J(view2 == null ? null : view2.findViewById(R.id.mTabs));
        mo21309O();
    }
}
