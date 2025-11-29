package com.one.cucumber.p292ui.square.tab;

import android.support.p019v4.app.Fragment;
import android.support.p019v4.view.ViewPager;
import android.view.ViewGroup;
import com.flyco.tablayout.p170a.AbstractC5152b;
import com.one.cucumber.C8607R;
import com.one.cucumber.adapter.ListFragmentPagerAdapter;
import com.one.cucumber.base.BaseLazyFragment;
import com.one.cucumber.main.SlidingTabLayout;
import java.util.ArrayList;

/* renamed from: com.one.cucumber.ui.square.tab.SquareQiuFanFragment */
/* loaded from: classes4.dex */
public class SquareQiuFanFragment extends BaseLazyFragment implements AbstractC10162a {

    /* renamed from: a */
    private SlidingTabLayout f34174a;

    /* renamed from: b */
    private ViewPager f34175b;

    /* renamed from: c */
    private ListFragmentPagerAdapter<Fragment> f34176c;

    @Override // com.one.cucumber.p292ui.square.tab.AbstractC10162a
    /* renamed from: B_ */
    public void mo37944B_() {
    }

    @Override // com.one.cucumber.p292ui.square.tab.AbstractC10162a
    /* renamed from: a */
    public void mo37943a(AbstractC10163b bVar) {
    }

    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: f */
    protected int mo37950f() {
        return C8607R.C8611layout.fragment_square_qiufan;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: g */
    public void mo37949g() {
        this.f34174a = (SlidingTabLayout) m41497c(C8607R.C8610id.tab_layout);
        this.f34175b = (ViewPager) m41497c(C8607R.C8610id.view_pager);
        ArrayList arrayList = new ArrayList();
        arrayList.add(SquareSecondaryFragment.m37958f(1));
        arrayList.add(SquareSecondaryFragment.m37958f(2));
        arrayList.add(SquareSecondaryFragment.m37958f(3));
        this.f34176c = new ListFragmentPagerAdapter<>(getChildFragmentManager());
        this.f34176c.m41858b(arrayList);
        this.f34175b.setAdapter(this.f34176c);
        this.f34175b.setOffscreenPageLimit(this.f34176c.getCount());
        this.f34174a.setViewPager(this.f34175b, getResources().getStringArray(C8607R.array.square_qiu_fan_tab_title));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: h */
    public void mo37948h() {
        this.f34174a.setOnTabSelectListener(new AbstractC5152b() { // from class: com.one.cucumber.ui.square.tab.SquareQiuFanFragment.1
            @Override // com.flyco.tablayout.p170a.AbstractC5152b
            /* renamed from: a */
            public void mo35517a(int i) {
            }

            @Override // com.flyco.tablayout.p170a.AbstractC5152b
            /* renamed from: b */
            public void mo35516b(int i) {
                SquareQiuFanFragment.this.m37989e(i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m37989e(int i) {
        try {
            ((AbstractC10162a) this.f34176c.instantiateItem((ViewGroup) this.f34175b, i)).mo37944B_();
        } catch (Exception unused) {
        }
    }
}
