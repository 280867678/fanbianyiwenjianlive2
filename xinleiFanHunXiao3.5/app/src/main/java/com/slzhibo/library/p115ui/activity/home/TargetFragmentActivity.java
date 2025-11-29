package com.slzhibo.library.p115ui.activity.home;

import android.os.Bundle;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.slzhibo.library.C6134R;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.p115ui.fragment.HomeAttentionFragment;
import com.slzhibo.library.p115ui.fragment.HomeHotFragment;
import com.slzhibo.library.p115ui.fragment.LiveHomeFragment;
import com.slzhibo.library.p115ui.view.widget.titlebar.BGATitleBar;
import com.slzhibo.library.utils.ConstantUtils;

/* renamed from: com.slzhibo.library.ui.activity.home.TargetFragmentActivity */
/* loaded from: classes6.dex */
public class TargetFragmentActivity extends BaseActivity {
    private BGATitleBar bgaTitleBar;
    private FrameLayout flContentView;
    private LinearLayout llTitleTopBg;
    private String typeFlag;

    @Override // com.slzhibo.library.base.BaseActivity
    protected BasePresenter createPresenter() {
        return null;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    protected int getLayoutId() {
        return C6134R.C6141layout.fq_activity_target_fragment;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        this.typeFlag = getIntent().getStringExtra(ConstantUtils.RESULT_FLAG);
        this.llTitleTopBg = (LinearLayout) findViewById(C6134R.C6139id.ll_title_top_bg);
        this.bgaTitleBar = (BGATitleBar) findViewById(C6134R.C6139id.tb_prepare_title_bar);
        this.flContentView = (FrameLayout) findViewById(C6134R.C6139id.fl_content_view);
        initTitleBar();
        BaseFragment baseFragment = getBaseFragment(this.typeFlag);
        if (baseFragment != null) {
            getSupportFragmentManager().beginTransaction().replace(C6134R.C6139id.fl_content_view, baseFragment).commitAllowingStateLoss();
        }
    }

    private void initTitleBar() {
        this.bgaTitleBar.setLeftDrawable(C6134R.C6138drawable.fq_ic_title_back);
        this.bgaTitleBar.setTitleText(getTitleStr(this.typeFlag));
        this.bgaTitleBar.setDelegate(new BGATitleBar.Delegate() { // from class: com.slzhibo.library.ui.activity.home.TargetFragmentActivity.1
            @Override // com.slzhibo.library.p115ui.view.widget.titlebar.BGATitleBar.Delegate
            public void onClickRightCtv() {
            }

            @Override // com.slzhibo.library.p115ui.view.widget.titlebar.BGATitleBar.Delegate
            public void onClickRightSecondaryCtv() {
            }

            @Override // com.slzhibo.library.p115ui.view.widget.titlebar.BGATitleBar.Delegate
            public void onClickTitleCtv() {
            }

            @Override // com.slzhibo.library.p115ui.view.widget.titlebar.BGATitleBar.Delegate
            public void onClickLeftCtv() {
                TargetFragmentActivity.this.onBackPressed();
            }
        });
    }

    private BaseFragment getBaseFragment(String str) {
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

    private String getTitleStr(String str) {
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
            return getString(C6134R.string.fq_home_attention);
        }
        if (c != 1) {
            return c != 2 ? "" : getString(C6134R.string.fq_home_all);
        }
        return getString(C6134R.string.fq_home_hot);
    }
}
