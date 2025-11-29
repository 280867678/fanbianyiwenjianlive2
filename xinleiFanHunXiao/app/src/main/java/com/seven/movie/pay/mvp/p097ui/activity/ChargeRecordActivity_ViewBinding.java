package com.seven.movie.pay.mvp.p097ui.activity;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.viewpager.widget.ViewPager;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.pay.C5080R;

/* renamed from: com.seven.movie.pay.mvp.ui.activity.ChargeRecordActivity_ViewBinding */
/* loaded from: classes2.dex */
public class ChargeRecordActivity_ViewBinding implements Unbinder {
    private ChargeRecordActivity target;
    private View view7f0b0377;
    private View view7f0b0378;
    private View view7f0b0379;
    private View view7f0b037c;
    private View view7f0b037d;

    @UiThread
    public ChargeRecordActivity_ViewBinding(ChargeRecordActivity chargeRecordActivity) {
        this(chargeRecordActivity, chargeRecordActivity.getWindow().getDecorView());
    }

    @UiThread
    public ChargeRecordActivity_ViewBinding(final ChargeRecordActivity chargeRecordActivity, View view) {
        this.target = chargeRecordActivity;
        View findRequiredView = Utils.findRequiredView(view, C5080R.C5085id.tv_order_all, "field 'tvOrderAll' and method 'onClick'");
        chargeRecordActivity.tvOrderAll = (TextView) Utils.castView(findRequiredView, C5080R.C5085id.tv_order_all, "field 'tvOrderAll'", TextView.class);
        this.view7f0b0377 = findRequiredView;
        findRequiredView.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.pay.mvp.ui.activity.ChargeRecordActivity_ViewBinding.1
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                chargeRecordActivity.onClick(view2);
            }
        });
        View findRequiredView2 = Utils.findRequiredView(view, C5080R.C5085id.tv_order_vip, "field 'tvOrderVip' and method 'onClick'");
        chargeRecordActivity.tvOrderVip = (TextView) Utils.castView(findRequiredView2, C5080R.C5085id.tv_order_vip, "field 'tvOrderVip'", TextView.class);
        this.view7f0b037c = findRequiredView2;
        findRequiredView2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.pay.mvp.ui.activity.ChargeRecordActivity_ViewBinding.2
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                chargeRecordActivity.onClick(view2);
            }
        });
        View findRequiredView3 = Utils.findRequiredView(view, C5080R.C5085id.tv_order_live, "field 'tvOrderLive' and method 'onClick'");
        chargeRecordActivity.tvOrderLive = (TextView) Utils.castView(findRequiredView3, C5080R.C5085id.tv_order_live, "field 'tvOrderLive'", TextView.class);
        this.view7f0b0379 = findRequiredView3;
        findRequiredView3.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.pay.mvp.ui.activity.ChargeRecordActivity_ViewBinding.3
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                chargeRecordActivity.onClick(view2);
            }
        });
        View findRequiredView4 = Utils.findRequiredView(view, C5080R.C5085id.tv_order_code, "field 'tvOrderCode' and method 'onClick'");
        chargeRecordActivity.tvOrderCode = (TextView) Utils.castView(findRequiredView4, C5080R.C5085id.tv_order_code, "field 'tvOrderCode'", TextView.class);
        this.view7f0b0378 = findRequiredView4;
        findRequiredView4.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.pay.mvp.ui.activity.ChargeRecordActivity_ViewBinding.4
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                chargeRecordActivity.onClick(view2);
            }
        });
        chargeRecordActivity.vLiveLine = Utils.findRequiredView(view, C5080R.C5085id.v_live_line, "field 'vLiveLine'");
        chargeRecordActivity.stOrderTable = (SmartTabLayout) Utils.findRequiredViewAsType(view, C5080R.C5085id.st_order_table, "field 'stOrderTable'", SmartTabLayout.class);
        View findRequiredView5 = Utils.findRequiredView(view, C5080R.C5085id.tv_order_wallet, "field 'tvOrderWallet' and method 'onClick'");
        chargeRecordActivity.tvOrderWallet = (TextView) Utils.castView(findRequiredView5, C5080R.C5085id.tv_order_wallet, "field 'tvOrderWallet'", TextView.class);
        this.view7f0b037d = findRequiredView5;
        findRequiredView5.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.pay.mvp.ui.activity.ChargeRecordActivity_ViewBinding.5
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                chargeRecordActivity.onClick(view2);
            }
        });
        chargeRecordActivity.vpOrderList = (ViewPager) Utils.findRequiredViewAsType(view, C5080R.C5085id.vp_order_list, "field 'vpOrderList'", ViewPager.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        ChargeRecordActivity chargeRecordActivity = this.target;
        if (chargeRecordActivity != null) {
            this.target = null;
            chargeRecordActivity.tvOrderAll = null;
            chargeRecordActivity.tvOrderVip = null;
            chargeRecordActivity.tvOrderLive = null;
            chargeRecordActivity.tvOrderCode = null;
            chargeRecordActivity.vLiveLine = null;
            chargeRecordActivity.stOrderTable = null;
            chargeRecordActivity.tvOrderWallet = null;
            chargeRecordActivity.vpOrderList = null;
            this.view7f0b0377.setOnClickListener(null);
            this.view7f0b0377 = null;
            this.view7f0b037c.setOnClickListener(null);
            this.view7f0b037c = null;
            this.view7f0b0379.setOnClickListener(null);
            this.view7f0b0379 = null;
            this.view7f0b0378.setOnClickListener(null);
            this.view7f0b0378 = null;
            this.view7f0b037d.setOnClickListener(null);
            this.view7f0b037d = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
