package com.tomatolive.library.p400ui.activity.home;

import android.os.Bundle;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.base.BaseActivity;
import com.tomatolive.library.base.BaseFragment;
import com.tomatolive.library.base.C14432a;
import com.tomatolive.library.p400ui.fragment.HomeAllFragment;
import com.tomatolive.library.p400ui.fragment.HomeAttentionFragment;
import com.tomatolive.library.p400ui.fragment.HomeHotFragment;
import com.tomatolive.library.p400ui.view.widget.titlebar.BGATitleBar;
import com.tomatolive.library.utils.ConstantUtils;

/* renamed from: com.tomatolive.library.ui.activity.home.TargetFragmentActivity */
/* loaded from: classes5.dex */
public class TargetFragmentActivity extends BaseActivity {
    private BGATitleBar bgaTitleBar;
    private FrameLayout flContentView;
    private LinearLayout llTitleTopBg;
    private String typeFlag;

    @Override // com.tomatolive.library.base.BaseActivity
    protected C14432a createPresenter() {
        return null;
    }

    @Override // com.tomatolive.library.base.BaseActivity
    protected int getLayoutId() {
        return C14375R.C14379layout.fq_activity_target_fragment;
    }

    @Override // com.tomatolive.library.base.BaseActivity
    public void initView(Bundle bundle) {
        this.typeFlag = getIntent().getStringExtra(ConstantUtils.RESULT_FLAG);
        this.llTitleTopBg = (LinearLayout) findViewById(C14375R.C14378id.ll_title_top_bg);
        this.bgaTitleBar = (BGATitleBar) findViewById(C14375R.C14378id.tb_prepare_title_bar);
        this.flContentView = (FrameLayout) findViewById(C14375R.C14378id.fl_content_view);
        initTitleBar();
        BaseFragment baseFragment = getBaseFragment(this.typeFlag);
        if (baseFragment != null) {
            getSupportFragmentManager().beginTransaction().replace(C14375R.C14378id.fl_content_view, baseFragment).commitAllowingStateLoss();
        }
    }

    private void initTitleBar() {
        this.bgaTitleBar.setLeftDrawable(C14375R.C14377drawable.fq_ic_title_back);
        this.bgaTitleBar.setTitleText(getTitleStr(this.typeFlag));
        this.bgaTitleBar.setDelegate(new BGATitleBar.Delegate() { // from class: com.tomatolive.library.ui.activity.home.TargetFragmentActivity.1
            @Override // com.tomatolive.library.p400ui.view.widget.titlebar.BGATitleBar.Delegate
            public void onClickRightCtv() {
            }

            @Override // com.tomatolive.library.p400ui.view.widget.titlebar.BGATitleBar.Delegate
            public void onClickRightSecondaryCtv() {
            }

            @Override // com.tomatolive.library.p400ui.view.widget.titlebar.BGATitleBar.Delegate
            public void onClickTitleCtv() {
            }

            @Override // com.tomatolive.library.p400ui.view.widget.titlebar.BGATitleBar.Delegate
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
        return HomeAllFragment.newInstance();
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
            return getString(C14375R.string.fq_home_attention);
        }
        if (c != 1) {
            return c != 2 ? "" : getString(C14375R.string.fq_home_all);
        }
        return getString(C14375R.string.fq_home_hot);
    }
}
