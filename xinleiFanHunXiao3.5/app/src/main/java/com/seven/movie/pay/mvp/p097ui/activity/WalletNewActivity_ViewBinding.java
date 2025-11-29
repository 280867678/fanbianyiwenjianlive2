package com.seven.movie.pay.mvp.p097ui.activity;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.widget.NestedScrollView;
import androidx.viewpager.widget.ViewPager;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.google.android.material.appbar.AppBarLayout;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.pay.C5080R;

/* renamed from: com.seven.movie.pay.mvp.ui.activity.WalletNewActivity_ViewBinding */
/* loaded from: classes2.dex */
public class WalletNewActivity_ViewBinding implements Unbinder {
    private WalletNewActivity target;

    @UiThread
    public WalletNewActivity_ViewBinding(WalletNewActivity walletNewActivity) {
        this(walletNewActivity, walletNewActivity.getWindow().getDecorView());
    }

    @UiThread
    public WalletNewActivity_ViewBinding(WalletNewActivity walletNewActivity, View view) {
        this.target = walletNewActivity;
        walletNewActivity.tvBalanceMoney = (TextView) Utils.findRequiredViewAsType(view, C5080R.C5085id.tv_balance_money, "field 'tvBalanceMoney'", TextView.class);
        walletNewActivity.toolbarTitle = (Toolbar) Utils.findRequiredViewAsType(view, C5080R.C5085id.toolbar_title, "field 'toolbarTitle'", Toolbar.class);
        walletNewActivity.viewpagertab = (SmartTabLayout) Utils.findRequiredViewAsType(view, C5080R.C5085id.viewpagertab, "field 'viewpagertab'", SmartTabLayout.class);
        walletNewActivity.mBarLayout = (AppBarLayout) Utils.findRequiredViewAsType(view, C5080R.C5085id.abl_walltet, "field 'mBarLayout'", AppBarLayout.class);
        walletNewActivity.vpWallet = (ViewPager) Utils.findRequiredViewAsType(view, C5080R.C5085id.vp_wallet, "field 'vpWallet'", ViewPager.class);
        walletNewActivity.clWallet = (CoordinatorLayout) Utils.findRequiredViewAsType(view, C5080R.C5085id.cl_wallet, "field 'clWallet'", CoordinatorLayout.class);
        walletNewActivity.mNestedScrollView = (NestedScrollView) Utils.findRequiredViewAsType(view, C5080R.C5085id.nsv_scrollview, "field 'mNestedScrollView'", NestedScrollView.class);
        walletNewActivity.tvEmpty = (TextView) Utils.findRequiredViewAsType(view, C5080R.C5085id.tv_empty, "field 'tvEmpty'", TextView.class);
        walletNewActivity.tvBtnEmpty = (TextView) Utils.findRequiredViewAsType(view, C5080R.C5085id.tv_btn_empty, "field 'tvBtnEmpty'", TextView.class);
        walletNewActivity.tvCheckQuota = (TextView) Utils.findRequiredViewAsType(view, C5080R.C5085id.tv_check_quota, "field 'tvCheckQuota'", TextView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        WalletNewActivity walletNewActivity = this.target;
        if (walletNewActivity != null) {
            this.target = null;
            walletNewActivity.tvBalanceMoney = null;
            walletNewActivity.toolbarTitle = null;
            walletNewActivity.viewpagertab = null;
            walletNewActivity.mBarLayout = null;
            walletNewActivity.vpWallet = null;
            walletNewActivity.clWallet = null;
            walletNewActivity.mNestedScrollView = null;
            walletNewActivity.tvEmpty = null;
            walletNewActivity.tvBtnEmpty = null;
            walletNewActivity.tvCheckQuota = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
