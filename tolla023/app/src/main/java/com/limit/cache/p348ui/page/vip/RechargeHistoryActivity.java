package com.limit.cache.p348ui.page.vip;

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
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.R$id;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p348ui.fragment.RechargeHistoryFragment;
import com.p490wr.p491xf0493707.R;
import java.util.ArrayList;
import java.util.List;
import p426f.p440x.p442c.C7603l;

@Route(path = "/app/RechargeHistoryActivity")
/* renamed from: com.limit.cache.ui.page.vip.RechargeHistoryActivity */
/* loaded from: classes.dex */
public final class RechargeHistoryActivity extends BaseActivity {

    /* renamed from: com.limit.cache.ui.page.vip.RechargeHistoryActivity$a */
    /* loaded from: classes.dex */
    public static final class C6434a extends AbstractC0577p {

        /* renamed from: j */
        private final AbstractC0557j f25155j;

        /* renamed from: k */
        private final List<BaseFragment> f25156k;

        /* renamed from: l */
        private final String[] f25157l = {"充值记录", "消费记录"};

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6434a(AbstractC0557j abstractC0557j) {
            super(abstractC0557j);
            C7603l.m1980e(abstractC0557j, "fm");
            this.f25155j = abstractC0557j;
            ArrayList arrayList = new ArrayList();
            this.f25156k = arrayList;
            RechargeHistoryFragment.C5750a c5750a = RechargeHistoryFragment.f23735f;
            arrayList.add(c5750a.m7341a(1));
            arrayList.add(c5750a.m7341a(3));
        }

        @Override // androidx.fragment.app.AbstractC0577p, androidx.viewpager.widget.AbstractC0842a
        /* renamed from: b */
        public void mo4975b(ViewGroup viewGroup, int i, Object obj) {
            C7603l.m1980e(viewGroup, "container");
            C7603l.m1980e(obj, "object");
            this.f25155j.m25198i().mo25086o(this.f25156k.get(i)).mo25093h();
        }

        @Override // androidx.viewpager.widget.AbstractC0842a
        /* renamed from: e */
        public int mo4974e() {
            return this.f25157l.length;
        }

        @Override // androidx.viewpager.widget.AbstractC0842a
        /* renamed from: g */
        public CharSequence mo5493g(int i) {
            return this.f25157l[i];
        }

        @Override // androidx.fragment.app.AbstractC0577p
        /* renamed from: v */
        public Fragment mo5492v(int i) {
            return this.f25156k.get(i);
        }

        @Override // androidx.fragment.app.AbstractC0577p, androidx.viewpager.widget.AbstractC0842a
        /* renamed from: w */
        public Fragment mo4972j(ViewGroup viewGroup, int i) {
            C7603l.m1980e(viewGroup, "container");
            Fragment fragment = (Fragment) super.mo4972j(viewGroup, i);
            this.f25155j.m25198i().mo25080u(fragment).mo25093h();
            return fragment;
        }
    }

    /* renamed from: com.limit.cache.ui.page.vip.RechargeHistoryActivity$b */
    /* loaded from: classes.dex */
    public static final class C6435b implements ViewPager.AbstractC0835j {
        C6435b() {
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
            if (i == 1) {
                UserInfo m15538h = ApplicationC5437b.f23061h.m15538h();
                boolean z = false;
                if (m15538h != null && m15538h.getIs_visitor() == 2) {
                    z = true;
                }
                if (z) {
                    return;
                }
                C5477j.m8340C(RechargeHistoryActivity.this, 1);
            }
        }
    }

    @SuppressLint({"WrongViewCast"})
    /* renamed from: Q0 */
    private final void m5495Q0() {
        m15548P0(getString(R.string.transaction_record));
        m5494R0();
    }

    /* renamed from: R0 */
    private final void m5494R0() {
        AbstractC0557j m25370m0 = m25370m0();
        C7603l.m1981d(m25370m0, "supportFragmentManager");
        C6434a c6434a = new C6434a(m25370m0);
        int i = R$id.view_pager;
        ViewPager viewPager = (ViewPager) findViewById(i);
        if (viewPager != null) {
            viewPager.setAdapter(c6434a);
        }
        ((ViewPager) findViewById(i)).setOffscreenPageLimit(2);
        SlidingTabLayout slidingTabLayout = (SlidingTabLayout) findViewById(R$id.id_indication);
        if (slidingTabLayout != null) {
            slidingTabLayout.setViewPager((ViewPager) findViewById(i));
        }
        ViewPager viewPager2 = (ViewPager) findViewById(i);
        if (viewPager2 == null) {
            return;
        }
        viewPager2.addOnPageChangeListener(new C6435b());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_pay_histroy);
        m15552L0(findViewById(R.id.toolbar));
        m5495Q0();
    }
}
