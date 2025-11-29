package com.seven.movie.agent.mvp.p063ui.fragment;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import cn.droidlover.xrichtext.XRichText;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.seven.movie.agent.C3715R;
import com.seven.movie.commonres.widget.AnnouncementNewView;

/* renamed from: com.seven.movie.agent.mvp.ui.fragment.UniversalPromotionMainFragment_ViewBinding */
/* loaded from: classes9.dex */
public class UniversalPromotionMainFragment_ViewBinding implements Unbinder {
    private UniversalPromotionMainFragment target;
    private View view7f0b0113;
    private View view7f0b0140;
    private View view7f0b0154;
    private View view7f0b0155;

    @UiThread
    public UniversalPromotionMainFragment_ViewBinding(final UniversalPromotionMainFragment universalPromotionMainFragment, View view) {
        this.target = universalPromotionMainFragment;
        universalPromotionMainFragment.ivMoneyTitle = (ImageView) Utils.findRequiredViewAsType(view, C3715R.C3720id.iv_money_title, "field 'ivMoneyTitle'", ImageView.class);
        universalPromotionMainFragment.tvDayMoney = (TextView) Utils.findRequiredViewAsType(view, C3715R.C3720id.tv_day_money, "field 'tvDayMoney'", TextView.class);
        universalPromotionMainFragment.tvTotalMoney = (TextView) Utils.findRequiredViewAsType(view, C3715R.C3720id.tv_total_money, "field 'tvTotalMoney'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, C3715R.C3720id.iv_withdraw, "field 'ivWithdraw' and method 'onClick'");
        universalPromotionMainFragment.ivWithdraw = (ImageView) Utils.castView(findRequiredView, C3715R.C3720id.iv_withdraw, "field 'ivWithdraw'", ImageView.class);
        this.view7f0b0155 = findRequiredView;
        findRequiredView.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.agent.mvp.ui.fragment.UniversalPromotionMainFragment_ViewBinding.1
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                universalPromotionMainFragment.onClick(view2);
            }
        });
        universalPromotionMainFragment.rvGame = (RecyclerView) Utils.findRequiredViewAsType(view, C3715R.C3720id.rv_game, "field 'rvGame'", RecyclerView.class);
        universalPromotionMainFragment.nsvScroll = (NestedScrollView) Utils.findRequiredViewAsType(view, C3715R.C3720id.nsv_scroll, "field 'nsvScroll'", NestedScrollView.class);
        universalPromotionMainFragment.mAnvText = (AnnouncementNewView) Utils.findRequiredViewAsType(view, C3715R.C3720id.anv_text, "field 'mAnvText'", AnnouncementNewView.class);
        universalPromotionMainFragment.mLlBottom = (LinearLayout) Utils.findRequiredViewAsType(view, C3715R.C3720id.ll_bottom, "field 'mLlBottom'", LinearLayout.class);
        universalPromotionMainFragment.nllNodata = (LinearLayout) Utils.findRequiredViewAsType(view, C3715R.C3720id.ll_nodata, "field 'nllNodata'", LinearLayout.class);
        universalPromotionMainFragment.tvTotalNum = (TextView) Utils.findRequiredViewAsType(view, C3715R.C3720id.tv_total_num, "field 'tvTotalNum'", TextView.class);
        universalPromotionMainFragment.tvTips = (XRichText) Utils.findRequiredViewAsType(view, C3715R.C3720id.tv_tips, "field 'tvTips'", XRichText.class);
        universalPromotionMainFragment.rlBack = (RelativeLayout) Utils.findRequiredViewAsType(view, C3715R.C3720id.rl_back, "field 'rlBack'", RelativeLayout.class);
        universalPromotionMainFragment.stRefresh = (SmartRefreshLayout) Utils.findRequiredViewAsType(view, C3715R.C3720id.st_refresh, "field 'stRefresh'", SmartRefreshLayout.class);
        View findRequiredView2 = Utils.findRequiredView(view, C3715R.C3720id.iv_wechat, "method 'onClick'");
        this.view7f0b0154 = findRequiredView2;
        findRequiredView2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.agent.mvp.ui.fragment.UniversalPromotionMainFragment_ViewBinding.2
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                universalPromotionMainFragment.onClick(view2);
            }
        });
        View findRequiredView3 = Utils.findRequiredView(view, C3715R.C3720id.iv_agent_service, "method 'onClick'");
        this.view7f0b0113 = findRequiredView3;
        findRequiredView3.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.agent.mvp.ui.fragment.UniversalPromotionMainFragment_ViewBinding.3
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                universalPromotionMainFragment.onClick(view2);
            }
        });
        View findRequiredView4 = Utils.findRequiredView(view, C3715R.C3720id.iv_pt, "method 'onClick'");
        this.view7f0b0140 = findRequiredView4;
        findRequiredView4.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.agent.mvp.ui.fragment.UniversalPromotionMainFragment_ViewBinding.4
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                universalPromotionMainFragment.onClick(view2);
            }
        });
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        UniversalPromotionMainFragment universalPromotionMainFragment = this.target;
        if (universalPromotionMainFragment != null) {
            this.target = null;
            universalPromotionMainFragment.ivMoneyTitle = null;
            universalPromotionMainFragment.tvDayMoney = null;
            universalPromotionMainFragment.tvTotalMoney = null;
            universalPromotionMainFragment.ivWithdraw = null;
            universalPromotionMainFragment.rvGame = null;
            universalPromotionMainFragment.nsvScroll = null;
            universalPromotionMainFragment.mAnvText = null;
            universalPromotionMainFragment.mLlBottom = null;
            universalPromotionMainFragment.nllNodata = null;
            universalPromotionMainFragment.tvTotalNum = null;
            universalPromotionMainFragment.tvTips = null;
            universalPromotionMainFragment.rlBack = null;
            universalPromotionMainFragment.stRefresh = null;
            this.view7f0b0155.setOnClickListener(null);
            this.view7f0b0155 = null;
            this.view7f0b0154.setOnClickListener(null);
            this.view7f0b0154 = null;
            this.view7f0b0113.setOnClickListener(null);
            this.view7f0b0113 = null;
            this.view7f0b0140.setOnClickListener(null);
            this.view7f0b0140 = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
