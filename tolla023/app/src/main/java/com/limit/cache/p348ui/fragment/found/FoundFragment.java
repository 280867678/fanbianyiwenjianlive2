package com.limit.cache.p348ui.fragment.found;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.AbstractC0557j;
import androidx.viewpager.widget.ViewPager;
import com.basics.frame.base.BaseFragment;
import com.flyco.tablayout.SlidingTabLayout;
import com.limit.cache.R$id;
import com.limit.cache.adapter.C5415u;
import com.limit.cache.bean.ConfigEntity;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p341d.C5479l;
import com.limit.cache.p348ui.fragment.web.AppWebFragment;
import com.p490wr.p491xf0493707.R;
import java.util.ArrayList;
import java.util.List;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.fragment.found.FoundFragment */
/* loaded from: classes.dex */
public final class FoundFragment extends BaseFragment {

    /* renamed from: c */
    private boolean f23947c;

    /* renamed from: d */
    private View f23948d;

    /* renamed from: e */
    private int f23949e;

    /* renamed from: com.limit.cache.ui.fragment.found.FoundFragment$a */
    /* loaded from: classes.dex */
    public static final class C5828a implements ViewPager.AbstractC0835j {

        /* renamed from: a */
        final /* synthetic */ List<String> f23950a;

        /* renamed from: b */
        final /* synthetic */ FoundFragment f23951b;

        C5828a(List<String> list, FoundFragment foundFragment) {
            this.f23950a = list;
            this.f23951b = foundFragment;
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0835j
        /* renamed from: b */
        public void mo5002b(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0835j
        /* renamed from: c */
        public void mo5001c(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0835j
        /* renamed from: d */
        public void mo5000d(int i) {
            int size = this.f23950a.size() - 1;
            if (size >= 0) {
                int i2 = 0;
                while (true) {
                    int i3 = i2 + 1;
                    View view = this.f23951b.getView();
                    ((SlidingTabLayout) (view == null ? null : view.findViewById(R$id.mTabs))).m13322k(i2).setTextSize(i == i2 ? 16.0f : 14.0f);
                    if (i3 > size) {
                        break;
                    }
                    i2 = i3;
                }
            }
            if (this.f23951b.f23947c) {
                if (i != this.f23950a.size() - 1) {
                    this.f23951b.f23949e = i;
                } else {
                    this.f23951b.m7052S();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: S */
    public final void m7052S() {
        C5477j.m8299n(this.f13691b);
    }

    /* renamed from: T */
    public final void m7051T() {
        ConfigEntity m8256f = C5479l.m8256f();
        if (m8256f != null) {
            m8256f.getDisk_show_status();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        String string = getString(R.string.main_tab_activity);
        C7603l.m1981d(string, "getString(R.string.main_tab_activity)");
        arrayList2.add(string);
        if (this.f23947c) {
            String string2 = getString(R.string.sport);
            C7603l.m1981d(string2, "getString(R.string.sport)");
            arrayList2.add(string2);
        }
        arrayList.add(new FoundActivityFragment());
        if (this.f23947c) {
            arrayList.add(new AppWebFragment("", false, false));
        }
        AbstractC0557j childFragmentManager = getChildFragmentManager();
        C7603l.m1981d(childFragmentManager, "childFragmentManager");
        C5415u c5415u = new C5415u(childFragmentManager, arrayList, arrayList2);
        View view = getView();
        View view2 = null;
        ((ViewPager) (view == null ? null : view.findViewById(R$id.viewPager))).setAdapter(c5415u);
        View view3 = getView();
        SlidingTabLayout slidingTabLayout = (SlidingTabLayout) (view3 == null ? null : view3.findViewById(R$id.mTabs));
        View view4 = getView();
        slidingTabLayout.setViewPager((ViewPager) (view4 == null ? null : view4.findViewById(R$id.viewPager)));
        View view5 = getView();
        ((ViewPager) (view5 == null ? null : view5.findViewById(R$id.viewPager))).setOffscreenPageLimit(arrayList.size());
        View view6 = getView();
        ((SlidingTabLayout) (view6 == null ? null : view6.findViewById(R$id.mTabs))).m13322k(0).setTextSize(16.0f);
        View view7 = getView();
        if (view7 != null) {
            view2 = view7.findViewById(R$id.viewPager);
        }
        ((ViewPager) view2).addOnPageChangeListener(new C5828a(arrayList2, this));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7603l.m1980e(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(R.layout.fragment_found, viewGroup, false);
        this.f23948d = inflate;
        return inflate;
    }

    @Override // com.basics.frame.base.BaseFragment, com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.f23947c) {
            View view = getView();
            ((ViewPager) (view == null ? null : view.findViewById(R$id.viewPager))).setCurrentItem(this.f23949e, false);
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C7603l.m1980e(view, "view");
        super.onViewCreated(view, bundle);
        View view2 = this.f23948d;
        m15547M(view2 == null ? null : view2.findViewById(R.id.mTabs));
        m7051T();
    }
}
