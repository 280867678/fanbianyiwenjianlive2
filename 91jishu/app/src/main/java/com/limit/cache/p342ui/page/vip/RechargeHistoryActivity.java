package com.limit.cache.p342ui.page.vip;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.ViewGroup;
import androidx.fragment.app.AbstractC0557j;
import androidx.fragment.app.AbstractC0577p;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.basics.frame.base.BaseActivity;
import com.basics.frame.base.BaseFragment;
import com.basics.frame.bean.UserInfo;
import com.flyco.tablayout.SlidingTabLayout;
import com.limit.cache.ApplicationC5344b;
import com.limit.cache.R$id;
import com.limit.cache.p336d.C5377i;
import com.limit.cache.p342ui.fragment.RechargeHistoryFragment;
import com.p481cw.p482x173d658.R;
import java.util.ArrayList;
import java.util.List;
import p421f.p435x.p437c.C7261l;

@Route(path = "/app/RechargeHistoryActivity")
/* renamed from: com.limit.cache.ui.page.vip.RechargeHistoryActivity */
/* loaded from: classes.dex */
public final class RechargeHistoryActivity extends BaseActivity {

    /* renamed from: com.limit.cache.ui.page.vip.RechargeHistoryActivity$a */
    /* loaded from: classes.dex */
    public static final class C6094a extends AbstractC0577p {

        /* renamed from: j */
        private final AbstractC0557j f24410j;

        /* renamed from: k */
        private final List<BaseFragment> f24411k;

        /* renamed from: l */
        private final String[] f24412l = {"充值记录", "消费记录"};

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6094a(AbstractC0557j abstractC0557j) {
            super(abstractC0557j);
            C7261l.m1863e(abstractC0557j, "fm");
            this.f24410j = abstractC0557j;
            ArrayList arrayList = new ArrayList();
            this.f24411k = arrayList;
            RechargeHistoryFragment.C5588a c5588a = RechargeHistoryFragment.f23342f;
            arrayList.add(c5588a.m6743a(1));
            arrayList.add(c5588a.m6743a(3));
        }

        @Override // androidx.fragment.app.AbstractC0577p, androidx.viewpager.widget.AbstractC0834a
        /* renamed from: b */
        public void mo4848b(ViewGroup viewGroup, int i, Object obj) {
            C7261l.m1863e(viewGroup, "container");
            C7261l.m1863e(obj, "object");
            this.f24410j.m24163i().mo24051o(this.f24411k.get(i)).mo24058h();
        }

        @Override // androidx.viewpager.widget.AbstractC0834a
        /* renamed from: e */
        public int mo4847e() {
            return this.f24412l.length;
        }

        @Override // androidx.viewpager.widget.AbstractC0834a
        /* renamed from: g */
        public CharSequence mo5362g(int i) {
            return this.f24412l[i];
        }

        @Override // androidx.fragment.app.AbstractC0577p
        /* renamed from: v */
        public Fragment mo5361v(int i) {
            return this.f24411k.get(i);
        }

        @Override // androidx.fragment.app.AbstractC0577p, androidx.viewpager.widget.AbstractC0834a
        /* renamed from: w */
        public Fragment mo4845j(ViewGroup viewGroup, int i) {
            C7261l.m1863e(viewGroup, "container");
            Fragment fragment = (Fragment) super.mo4845j(viewGroup, i);
            this.f24410j.m24163i().mo24045u(fragment).mo24058h();
            return fragment;
        }
    }

    /* renamed from: com.limit.cache.ui.page.vip.RechargeHistoryActivity$b */
    /* loaded from: classes.dex */
    public static final class C6095b implements ViewPager.AbstractC0828j {
        C6095b() {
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
            if (i == 1) {
                UserInfo m14601h = ApplicationC5344b.f22811h.m14601h();
                boolean z = false;
                if (m14601h != null && m14601h.getIs_visitor() == 2) {
                    z = true;
                }
                if (z) {
                    return;
                }
                C5377i.m7490x(RechargeHistoryActivity.this, 1);
            }
        }
    }

    @SuppressLint({"WrongViewCast"})
    /* renamed from: G0 */
    private final void m5364G0() {
        m14612F0(getString(R.string.transaction_record));
        m5363H0();
    }

    /* renamed from: H0 */
    private final void m5363H0() {
        AbstractC0557j m24335c0 = m24335c0();
        C7261l.m1864d(m24335c0, "supportFragmentManager");
        C6094a c6094a = new C6094a(m24335c0);
        int i = R$id.view_pager;
        ViewPager viewPager = (ViewPager) findViewById(i);
        if (viewPager != null) {
            viewPager.setAdapter(c6094a);
        }
        ((ViewPager) findViewById(i)).setOffscreenPageLimit(3);
        SlidingTabLayout slidingTabLayout = (SlidingTabLayout) findViewById(R$id.id_indication);
        if (slidingTabLayout != null) {
            slidingTabLayout.setViewPager((ViewPager) findViewById(i));
        }
        ViewPager viewPager2 = (ViewPager) findViewById(i);
        if (viewPager2 == null) {
            return;
        }
        viewPager2.m22871c(new C6095b());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_pay_histroy);
        m14616B0(findViewById(R.id.toolbar));
        m5364G0();
    }
}
