package com.one.cucumber.p292ui.square.tab;

import android.content.Intent;
import android.support.p019v4.app.Fragment;
import android.support.p019v4.view.ViewPager;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.flyco.tablayout.p170a.AbstractC5152b;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.adapter.ListFragmentPagerAdapter;
import com.one.cucumber.base.BaseLazyFragment;
import com.one.cucumber.entity.event.NoticeFlagEvent;
import com.one.cucumber.main.SlidingTabLayout;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.airborne.AirborneActivity;
import com.one.cucumber.p292ui.usernotification.UserNotificationActivity;
import com.one.cucumber.p292ui.web.WebActivity;
import com.one.cucumber.utils.C10670b;
import com.one.cucumber.utils.C10680c;
import com.one.cucumber.utils.C10721u;
import com.success.wtsecret.wtsecret.C12047m;
import java.util.ArrayList;

/* renamed from: com.one.cucumber.ui.square.tab.SquareTabFragment */
/* loaded from: classes4.dex */
public class SquareTabFragment extends BaseLazyFragment implements AbstractC10163b {

    /* renamed from: a */
    private TextView f34205a;

    /* renamed from: b */
    private LinearLayout f34206b;

    /* renamed from: c */
    private ImageView f34207c;

    /* renamed from: d */
    private ImageView f34208d;

    /* renamed from: e */
    private SlidingTabLayout f34209e;

    /* renamed from: f */
    private ViewPager f34210f;

    /* renamed from: g */
    private ListFragmentPagerAdapter<Fragment> f34211g;

    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: f */
    protected int mo37950f() {
        return C8607R.C8611layout.fragment_square_tab;
    }

    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: g */
    protected void mo37949g() {
        this.f34205a = (TextView) m41497c(C8607R.C8610id.tv_marquee);
        this.f34206b = (LinearLayout) m41497c(C8607R.C8610id.layout_marquee);
        this.f34207c = (ImageView) m41497c(C8607R.C8610id.iv_post);
        this.f34208d = (ImageView) m41497c(C8607R.C8610id.iv_notice_flag);
        this.f34210f = (ViewPager) m41497c(C8607R.C8610id.view_pager);
        ArrayList arrayList = new ArrayList();
        arrayList.add(SquareRecommendFragment.m37981b(this));
        arrayList.add(SquareSecondaryFragment.m37960e(3));
        arrayList.add(SquareSecondaryFragment.m37960e(6));
        arrayList.add(SquareSecondaryFragment.m37960e(2));
        this.f34211g = new ListFragmentPagerAdapter<>(getChildFragmentManager());
        this.f34211g.m41858b(arrayList);
        this.f34210f.setAdapter(this.f34211g);
        this.f34210f.setOffscreenPageLimit(this.f34211g.getCount());
        this.f34209e = (SlidingTabLayout) m41497c(C8607R.C8610id.tab_layout);
        this.f34209e.setViewPager(this.f34210f, getResources().getStringArray(C8607R.array.square_tab_title));
        this.f34205a.setText(C8607R.string.square_marquee_text);
    }

    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: h */
    protected void mo37948h() {
        m41505a(C8607R.C8610id.layout_notice, C8607R.C8610id.btn_airborne, C8607R.C8610id.btn_lf, C8607R.C8610id.iv_close_marquee, C8607R.C8610id.iv_post);
        this.f34209e.setOnTabSelectListener(new AbstractC5152b() { // from class: com.one.cucumber.ui.square.tab.SquareTabFragment.1
            @Override // com.flyco.tablayout.p170a.AbstractC5152b
            /* renamed from: a */
            public void mo35517a(int i) {
            }

            @Override // com.flyco.tablayout.p170a.AbstractC5152b
            /* renamed from: b */
            public void mo35516b(int i) {
                SquareTabFragment.this.m37951e(i);
            }
        });
    }

    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: b */
    protected void mo37953b(View view) {
        int id = view.getId();
        if (id == C8607R.C8610id.layout_notice) {
            m41511a(UserNotificationActivity.class);
        } else if (id == C8607R.C8610id.btn_airborne) {
            AirborneActivity.m40272a(getContext());
        } else if (id == C8607R.C8610id.btn_lf) {
            WebActivity.start(getContext(), C12047m.m31553a().m31552a(1025));
        } else if (id == C8607R.C8610id.iv_close_marquee) {
            this.f34206b.setEnabled(false);
            this.f34206b.setVisibility(8);
        } else if (id == C8607R.C8610id.iv_post) {
            C8932e.m41311a("发现", C9025c.C9066f.C9068b.f29926a, C9025c.C9066f.C9068b.f29936k);
            C10680c.m36343a(getActivity(), this);
        }
    }

    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: k */
    public void mo37947k() {
        super.mo37947k();
        m37952b(true);
        m37945n();
        C10721u.m36066a(this);
    }

    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: l */
    public void mo37946l() {
        super.mo37946l();
        m37952b(false);
        C10721u.m36064c(this);
    }

    @Override // android.support.p019v4.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        C10680c.m36335a(getContext(), intent, i, i2);
    }

    public void onEventMainThread(NoticeFlagEvent noticeFlagEvent) {
        this.f34208d.setVisibility(noticeFlagEvent.haveUnreadNotice() ? 0 : 4);
    }

    /* renamed from: n */
    private void m37945n() {
        this.f34208d.setVisibility(C10670b.m36391a().m36383d() ? 0 : 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m37951e(int i) {
        try {
            ((AbstractC10162a) this.f34211g.instantiateItem((ViewGroup) this.f34210f, i)).mo37944B_();
        } catch (Exception unused) {
        }
    }

    /* renamed from: b */
    private void m37952b(boolean z) {
        if (this.f34206b.getVisibility() != 0) {
            return;
        }
        if (z) {
            this.f34205a.requestFocus();
        } else {
            this.f34205a.clearFocus();
        }
    }

    @Override // com.one.cucumber.p292ui.square.tab.AbstractC10163b
    /* renamed from: a_ */
    public void mo37942a_(boolean z) {
        int i = 8;
        if (this.f34206b.isEnabled()) {
            if (z) {
                this.f34206b.setVisibility(0);
                m37952b(true);
            } else {
                m37952b(false);
                this.f34206b.setVisibility(8);
            }
        }
        ImageView imageView = this.f34207c;
        if (z) {
            i = 0;
        }
        imageView.setVisibility(i);
    }
}
