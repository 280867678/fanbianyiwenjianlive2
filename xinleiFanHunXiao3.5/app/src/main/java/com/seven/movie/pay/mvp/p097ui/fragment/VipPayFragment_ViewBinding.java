package com.seven.movie.pay.mvp.p097ui.fragment;

import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.core.widget.NestedScrollView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.seven.movie.pay.C5080R;
import com.seven.movie.pay.mvp.p097ui.widget.SelectPayView;
import com.seven.movie.pay.mvp.p097ui.widget.VipModelView;

/* renamed from: com.seven.movie.pay.mvp.ui.fragment.VipPayFragment_ViewBinding */
/* loaded from: classes2.dex */
public class VipPayFragment_ViewBinding implements Unbinder {
    private VipPayFragment target;
    private View view7f0b00f2;
    private View view7f0b024f;

    @UiThread
    public VipPayFragment_ViewBinding(final VipPayFragment vipPayFragment, View view) {
        this.target = vipPayFragment;
        vipPayFragment.vmvVip = (VipModelView) Utils.findRequiredViewAsType(view, C5080R.C5085id.vmv_vip, "field 'vmvVip'", VipModelView.class);
        vipPayFragment.spvPay = (SelectPayView) Utils.findRequiredViewAsType(view, C5080R.C5085id.spv_pay, "field 'spvPay'", SelectPayView.class);
        vipPayFragment.rlQuestion = (RelativeLayout) Utils.findRequiredViewAsType(view, C5080R.C5085id.rl_question, "field 'rlQuestion'", RelativeLayout.class);
        vipPayFragment.tvMoney = (TextView) Utils.findRequiredViewAsType(view, C5080R.C5085id.tv_money, "field 'tvMoney'", TextView.class);
        vipPayFragment.mScrollView = (NestedScrollView) Utils.findRequiredViewAsType(view, C5080R.C5085id.nsv_scrollview, "field 'mScrollView'", NestedScrollView.class);
        vipPayFragment.tvFirstChargeMoney = (TextView) Utils.findRequiredViewAsType(view, C5080R.C5085id.tv_first_charge_money, "field 'tvFirstChargeMoney'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, C5080R.C5085id.rl_money, "field 'rlMoney' and method 'onClick'");
        vipPayFragment.rlMoney = (RelativeLayout) Utils.castView(findRequiredView, C5080R.C5085id.rl_money, "field 'rlMoney'", RelativeLayout.class);
        this.view7f0b024f = findRequiredView;
        findRequiredView.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.pay.mvp.ui.fragment.VipPayFragment_ViewBinding.1
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                vipPayFragment.onClick(view2);
            }
        });
        vipPayFragment.rlMarquee = (RelativeLayout) Utils.findRequiredViewAsType(view, C5080R.C5085id.rl_marquee, "field 'rlMarquee'", RelativeLayout.class);
        vipPayFragment.tvMarquee = (TextView) Utils.findRequiredViewAsType(view, C5080R.C5085id.tv_marquee, "field 'tvMarquee'", TextView.class);
        vipPayFragment.rlDedicatedService = (RelativeLayout) Utils.findRequiredViewAsType(view, C5080R.C5085id.rl_dedicated_service, "field 'rlDedicatedService'", RelativeLayout.class);
        View findRequiredView2 = Utils.findRequiredView(view, C5080R.C5085id.fl_service, "method 'onClick'");
        this.view7f0b00f2 = findRequiredView2;
        findRequiredView2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.pay.mvp.ui.fragment.VipPayFragment_ViewBinding.2
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                vipPayFragment.onClick(view2);
            }
        });
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        VipPayFragment vipPayFragment = this.target;
        if (vipPayFragment != null) {
            this.target = null;
            vipPayFragment.vmvVip = null;
            vipPayFragment.spvPay = null;
            vipPayFragment.rlQuestion = null;
            vipPayFragment.tvMoney = null;
            vipPayFragment.mScrollView = null;
            vipPayFragment.tvFirstChargeMoney = null;
            vipPayFragment.rlMoney = null;
            vipPayFragment.rlMarquee = null;
            vipPayFragment.tvMarquee = null;
            vipPayFragment.rlDedicatedService = null;
            this.view7f0b024f.setOnClickListener(null);
            this.view7f0b024f = null;
            this.view7f0b00f2.setOnClickListener(null);
            this.view7f0b00f2 = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
