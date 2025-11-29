package com.limit.cache.p343ui.page.vip;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.ViewGroup;
import androidx.fragment.app.AbstractC0546j;
import androidx.fragment.app.AbstractC0566p;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.basics.frame.base.BaseActivity;
import com.basics.frame.base.BaseFragment;
import com.basics.frame.bean.UserInfo;
import com.flyco.tablayout.SlidingTabLayout;
import com.limit.cache.ApplicationC5319b;
import com.limit.cache.R$id;
import com.limit.cache.p337d.C5352i;
import com.limit.cache.p343ui.fragment.RechargeHistoryFragment;
import com.p486fq.p000x2d5a7ca1.R;
import java.util.ArrayList;
import java.util.List;
import p423f.p437x.p439c.C7234l;

@Route(path = "/app/RechargeHistoryActivity")
/* renamed from: com.limit.cache.ui.page.vip.RechargeHistoryActivity */
/* loaded from: classes.dex */
public final class RechargeHistoryActivity extends BaseActivity {

    /* renamed from: com.limit.cache.ui.page.vip.RechargeHistoryActivity$a */
    /* loaded from: classes.dex */
    public static final class C6067a extends AbstractC0566p {

        /* renamed from: j */
        private final AbstractC0546j f22258j;

        /* renamed from: k */
        private final List<BaseFragment> f22259k;

        /* renamed from: l */
        private final String[] f22260l = {"充值记录", "消费记录"};

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6067a(AbstractC0546j abstractC0546j) {
            super(abstractC0546j);
            C7234l.m30617e(abstractC0546j, "fm");
            this.f22258j = abstractC0546j;
            ArrayList arrayList = new ArrayList();
            this.f22259k = arrayList;
            RechargeHistoryFragment.C5562a c5562a = RechargeHistoryFragment.f21190f;
            arrayList.add(c5562a.mo21250a(1));
            arrayList.add(c5562a.mo21250a(3));
        }

        @Override // androidx.fragment.app.AbstractC0566p, androidx.viewpager.widget.AbstractC0817a
        /* renamed from: b */
        public void mo3440b(ViewGroup viewGroup, int i, Object obj) {
            C7234l.m30617e(viewGroup, "container");
            C7234l.m30617e(obj, "object");
            this.f22258j.mo3359i().mo3239o(this.f22259k.get(i)).mo3233h();
        }

        @Override // androidx.viewpager.widget.AbstractC0817a
        /* renamed from: e */
        public int mo4931e() {
            return this.f22260l.length;
        }

        @Override // androidx.viewpager.widget.AbstractC0817a
        /* renamed from: g */
        public CharSequence mo4933g(int i) {
            return this.f22260l[i];
        }

        @Override // androidx.fragment.app.AbstractC0566p
        /* renamed from: v */
        public Fragment mo3448v(int i) {
            return this.f22259k.get(i);
        }

        @Override // androidx.fragment.app.AbstractC0566p, androidx.viewpager.widget.AbstractC0817a
        /* renamed from: w */
        public Fragment mo3442j(ViewGroup viewGroup, int i) {
            C7234l.m30617e(viewGroup, "container");
            Fragment fragment = (Fragment) super.mo3442j(viewGroup, i);
            this.f22258j.mo3359i().mo3243u(fragment).mo3233h();
            return fragment;
        }
    }

    /* renamed from: com.limit.cache.ui.page.vip.RechargeHistoryActivity$b */
    /* loaded from: classes.dex */
    public static final class C6068b implements ViewPager.AbstractC0811j {
        C6068b() {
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
            if (i == 1) {
                UserInfo mo12205h = ApplicationC5319b.f20658h.mo12205h();
                boolean z = false;
                if (mo12205h != null && mo12205h.getIs_visitor() == 2) {
                    z = true;
                }
                if (z) {
                    return;
                }
                C5352i.m23846x(RechargeHistoryActivity.this, 1);
            }
        }
    }

    @SuppressLint({"WrongViewCast"})
    /* renamed from: G0 */
    private final void m26564G0() {
        mo12190F0(getString(R.string.transaction_record));
        m26565H0();
    }

    /* renamed from: H0 */
    private final void m26565H0() {
        AbstractC0546j mo3155c0 = mo3155c0();
        C7234l.m30616d(mo3155c0, "supportFragmentManager");
        C6067a c6067a = new C6067a(mo3155c0);
        int i = R$id.view_pager;
        ViewPager viewPager = (ViewPager) findViewById(i);
        if (viewPager != null) {
            viewPager.setAdapter(c6067a);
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
        viewPager2.mo4866c(new C6068b());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_pay_histroy);
        mo12187B0(findViewById(R.id.toolbar));
        m26564G0();
    }
}
