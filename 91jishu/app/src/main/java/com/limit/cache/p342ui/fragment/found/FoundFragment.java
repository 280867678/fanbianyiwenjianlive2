package com.limit.cache.p342ui.fragment.found;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.AbstractC0557j;
import androidx.viewpager.widget.ViewPager;
import com.basics.frame.base.BaseFragment;
import com.flyco.tablayout.SlidingTabLayout;
import com.limit.cache.R$id;
import com.limit.cache.adapter.C5323q;
import com.limit.cache.bean.ConfigEntity;
import com.limit.cache.p336d.C5377i;
import com.limit.cache.p336d.C5379k;
import com.limit.cache.p342ui.fragment.web.AppWebFragment;
import com.p481cw.p482x173d658.R;
import java.util.ArrayList;
import java.util.List;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.ui.fragment.found.FoundFragment */
/* loaded from: classes.dex */
public final class FoundFragment extends BaseFragment {

    /* renamed from: c */
    private boolean f23489c;

    /* renamed from: d */
    private View f23490d;

    /* renamed from: e */
    private int f23491e;

    /* renamed from: com.limit.cache.ui.fragment.found.FoundFragment$a */
    /* loaded from: classes.dex */
    public static final class C5641a implements ViewPager.AbstractC0828j {

        /* renamed from: a */
        final /* synthetic */ List<String> f23492a;

        /* renamed from: b */
        final /* synthetic */ FoundFragment f23493b;

        C5641a(List<String> list, FoundFragment foundFragment) {
            this.f23492a = list;
            this.f23493b = foundFragment;
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0828j
        /* renamed from: a */
        public void mo4875a(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0828j
        /* renamed from: c */
        public void mo4874c(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0828j
        /* renamed from: d */
        public void mo4873d(int i) {
            int size = this.f23492a.size() - 1;
            if (size >= 0) {
                int i2 = 0;
                while (true) {
                    int i3 = i2 + 1;
                    View view = this.f23493b.getView();
                    ((SlidingTabLayout) (view == null ? null : view.findViewById(R$id.mTabs))).m12411k(i2).setTextSize(i == i2 ? 16.0f : 14.0f);
                    if (i3 > size) {
                        break;
                    }
                    i2 = i3;
                }
            }
            if (this.f23493b.f23489c) {
                if (i != this.f23492a.size() - 1) {
                    this.f23493b.f23491e = i;
                } else {
                    this.f23493b.m6551N();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N */
    public final void m6551N() {
        C5377i.m7504j(this.f13549b);
    }

    /* renamed from: O */
    public final void m6550O() {
        ConfigEntity m7464f = C5379k.m7464f();
        if (m7464f != null) {
            m7464f.getDisk_show_status();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        String string = getString(R.string.main_tab_activity);
        C7261l.m1864d(string, "getString(R.string.main_tab_activity)");
        arrayList2.add(string);
        if (this.f23489c) {
            String string2 = getString(R.string.sport);
            C7261l.m1864d(string2, "getString(R.string.sport)");
            arrayList2.add(string2);
        }
        arrayList.add(new FoundActivityFragment());
        if (this.f23489c) {
            arrayList.add(new AppWebFragment("", false, false));
        }
        AbstractC0557j childFragmentManager = getChildFragmentManager();
        C7261l.m1864d(childFragmentManager, "childFragmentManager");
        C5323q c5323q = new C5323q(childFragmentManager, arrayList, arrayList2);
        View view = getView();
        View view2 = null;
        ((ViewPager) (view == null ? null : view.findViewById(R$id.viewPager))).setAdapter(c5323q);
        View view3 = getView();
        SlidingTabLayout slidingTabLayout = (SlidingTabLayout) (view3 == null ? null : view3.findViewById(R$id.mTabs));
        View view4 = getView();
        slidingTabLayout.setViewPager((ViewPager) (view4 == null ? null : view4.findViewById(R$id.viewPager)));
        View view5 = getView();
        ((ViewPager) (view5 == null ? null : view5.findViewById(R$id.viewPager))).setOffscreenPageLimit(arrayList.size());
        View view6 = getView();
        ((SlidingTabLayout) (view6 == null ? null : view6.findViewById(R$id.mTabs))).m12411k(0).setTextSize(16.0f);
        View view7 = getView();
        if (view7 != null) {
            view2 = view7.findViewById(R$id.viewPager);
        }
        ((ViewPager) view2).m22871c(new C5641a(arrayList2, this));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7261l.m1863e(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(R.layout.fragment_found, viewGroup, false);
        this.f23490d = inflate;
        return inflate;
    }

    @Override // com.basics.frame.base.BaseFragment, com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.f23489c) {
            View view = getView();
            ((ViewPager) (view == null ? null : view.findViewById(R$id.viewPager))).mo14580N(this.f23491e, false);
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C7261l.m1863e(view, "view");
        super.onViewCreated(view, bundle);
        View view2 = this.f23490d;
        m14610J(view2 == null ? null : view2.findViewById(R.id.mTabs));
        m6550O();
    }
}
