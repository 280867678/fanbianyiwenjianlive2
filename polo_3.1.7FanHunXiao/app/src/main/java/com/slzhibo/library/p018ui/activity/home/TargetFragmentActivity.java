package com.slzhibo.library.p018ui.activity.home;

import android.os.Bundle;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.p018ui.fragment.HomeAttentionFragment;
import com.slzhibo.library.p018ui.fragment.HomeHotFragment;
import com.slzhibo.library.p018ui.fragment.LiveHomeFragment;
import com.slzhibo.library.p018ui.view.widget.titlebar.BGATitleBar;
import com.slzhibo.library.utils.ConstantUtils;
import p067e.p304t.p305a.p311e.BasePresenter;

/* renamed from: com.slzhibo.library.ui.activity.home.TargetFragmentActivity */
/* loaded from: classes2.dex */
public class TargetFragmentActivity extends BaseActivity {

    /* renamed from: n */
    public BGATitleBar f4755n;

    /* renamed from: o */
    public String f4756o;

    /* renamed from: com.slzhibo.library.ui.activity.home.TargetFragmentActivity$a */
    /* loaded from: classes2.dex */
    public class C1997a implements BGATitleBar.AbstractC3071e {
        public C1997a() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.titlebar.BGATitleBar.AbstractC3071e
        /* renamed from: a */
        public void mo13194a() {
            TargetFragmentActivity.this.onBackPressed();
        }

        @Override // com.slzhibo.library.p018ui.view.widget.titlebar.BGATitleBar.AbstractC3071e
        /* renamed from: b */
        public void mo13193b() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.titlebar.BGATitleBar.AbstractC3071e
        /* renamed from: c */
        public void mo13192c() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.titlebar.BGATitleBar.AbstractC3071e
        /* renamed from: d */
        public void mo13191d() {
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: B */
    public int mo17093B() {
        return R$layout.fq_activity_target_fragment;
    }

    /* renamed from: h0 */
    public final void m18266h0() {
        this.f4755n.m13209c(R$drawable.fq_ic_title_back);
        this.f4755n.m13203d(m18264k(this.f4756o));
        this.f4755n.m13219a(new C1997a());
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        this.f4756o = getIntent().getStringExtra(ConstantUtils.RESULT_FLAG);
        LinearLayout linearLayout = (LinearLayout) findViewById(R$id.ll_title_top_bg);
        this.f4755n = (BGATitleBar) findViewById(R$id.tb_prepare_title_bar);
        FrameLayout frameLayout = (FrameLayout) findViewById(R$id.fl_content_view);
        m18266h0();
        BaseFragment j = m18265j(this.f4756o);
        if (j != null) {
            getSupportFragmentManager().beginTransaction().replace(R$id.fl_content_view, j).commitAllowingStateLoss();
        }
    }

    /* renamed from: j */
    public final BaseFragment m18265j(String str) {
        char c;
        int hashCode = str.hashCode();
        if (hashCode == -353951458) {
            if (str.equals(ConstantUtils.ROUTER_TYPE_ATTENTION)) {
                c = 0;
            }
            c = 65535;
        } else if (hashCode != 96673) {
            if (hashCode == 989204668 && str.equals("recommend")) {
                c = 1;
            }
            c = 65535;
        } else {
            if (str.equals("all")) {
                c = 2;
            }
            c = 65535;
        }
        if (c == 0) {
            return HomeAttentionFragment.newInstance(true);
        }
        if (c == 1) {
            return HomeHotFragment.newInstance(true);
        }
        if (c != 2) {
            return null;
        }
        return LiveHomeFragment.newInstance();
    }

    /* renamed from: k */
    public final String m18264k(String str) {
        char c;
        int hashCode = str.hashCode();
        if (hashCode == -353951458) {
            if (str.equals(ConstantUtils.ROUTER_TYPE_ATTENTION)) {
                c = 0;
            }
            c = 65535;
        } else if (hashCode != 96673) {
            if (hashCode == 989204668 && str.equals("recommend")) {
                c = 1;
            }
            c = 65535;
        } else {
            if (str.equals("all")) {
                c = 2;
            }
            c = 65535;
        }
        if (c == 0) {
            return getString(R$string.fq_home_attention);
        }
        if (c != 1) {
            return c != 2 ? "" : getString(R$string.fq_home_all);
        }
        return getString(R$string.fq_home_hot);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: z */
    public BasePresenter mo17085z() {
        return null;
    }
}
