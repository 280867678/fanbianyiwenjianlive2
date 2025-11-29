package com.seven.movie.pay.mvp.p097ui.fragment;

import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.seven.movie.commonres.widget.StatusBar;
import com.seven.movie.commonres.widget.TabLayotViewpagerView;
import com.seven.movie.pay.C5080R;

/* renamed from: com.seven.movie.pay.mvp.ui.fragment.VipBuyFragment_ViewBinding */
/* loaded from: classes2.dex */
public class VipBuyFragment_ViewBinding implements Unbinder {
    private VipBuyFragment target;

    @UiThread
    public VipBuyFragment_ViewBinding(VipBuyFragment vipBuyFragment, View view) {
        this.target = vipBuyFragment;
        vipBuyFragment.tvvTab = (TabLayotViewpagerView) Utils.findRequiredViewAsType(view, C5080R.C5085id.tvv_tab, "field 'tvvTab'", TabLayotViewpagerView.class);
        vipBuyFragment.sbTitle = (StatusBar) Utils.findRequiredViewAsType(view, C5080R.C5085id.sb_title, "field 'sbTitle'", StatusBar.class);
        vipBuyFragment.rlEmpty = (RelativeLayout) Utils.findRequiredViewAsType(view, C5080R.C5085id.rl_empty, "field 'rlEmpty'", RelativeLayout.class);
        vipBuyFragment.mTvBtnEmpty = (TextView) Utils.findRequiredViewAsType(view, C5080R.C5085id.tv_btn_empty, "field 'mTvBtnEmpty'", TextView.class);
        vipBuyFragment.rlBg = (RelativeLayout) Utils.findRequiredViewAsType(view, C5080R.C5085id.rl_bg, "field 'rlBg'", RelativeLayout.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        VipBuyFragment vipBuyFragment = this.target;
        if (vipBuyFragment != null) {
            this.target = null;
            vipBuyFragment.tvvTab = null;
            vipBuyFragment.sbTitle = null;
            vipBuyFragment.rlEmpty = null;
            vipBuyFragment.mTvBtnEmpty = null;
            vipBuyFragment.rlBg = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
