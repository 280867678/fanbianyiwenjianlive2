package com.seven.movie.user.mvp.p113ui.fragment;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.flyco.roundview.RoundTextView;
import com.seven.movie.commonres.view.PromotionProgressView;
import com.seven.movie.user.C5753R;

/* renamed from: com.seven.movie.user.mvp.ui.fragment.PromotionVipFragment_ViewBinding */
/* loaded from: classes6.dex */
public class PromotionVipFragment_ViewBinding implements Unbinder {
    private PromotionVipFragment target;
    private View view7f0b009a;
    private View view7f0b01c0;
    private View view7f0b020d;

    @UiThread
    public PromotionVipFragment_ViewBinding(final PromotionVipFragment promotionVipFragment, View view) {
        this.target = promotionVipFragment;
        promotionVipFragment.ivShareVipQrcode = (ImageView) Utils.findRequiredViewAsType(view, C5753R.C5758id.iv_share_vip_qrcode, "field 'ivShareVipQrcode'", ImageView.class);
        promotionVipFragment.tvShareVipCode = (TextView) Utils.findRequiredViewAsType(view, C5753R.C5758id.tv_share_vip_code, "field 'tvShareVipCode'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, C5753R.C5758id.btn_share_vip_copy, "field 'btnShareVipCopy' and method 'onViewClicked'");
        promotionVipFragment.btnShareVipCopy = (RoundTextView) Utils.castView(findRequiredView, C5753R.C5758id.btn_share_vip_copy, "field 'btnShareVipCopy'", RoundTextView.class);
        this.view7f0b009a = findRequiredView;
        findRequiredView.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.user.mvp.ui.fragment.PromotionVipFragment_ViewBinding.1
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                promotionVipFragment.onViewClicked(view2);
            }
        });
        promotionVipFragment.tvShareVipDesc1 = (TextView) Utils.findRequiredViewAsType(view, C5753R.C5758id.tv_share_vip_desc_1, "field 'tvShareVipDesc1'", TextView.class);
        promotionVipFragment.tvShareVipDesc2 = (TextView) Utils.findRequiredViewAsType(view, C5753R.C5758id.tv_share_vip_desc_2, "field 'tvShareVipDesc2'", TextView.class);
        promotionVipFragment.tvShareVipDesc = (TextView) Utils.findRequiredViewAsType(view, C5753R.C5758id.tv_share_vip_desc, "field 'tvShareVipDesc'", TextView.class);
        promotionVipFragment.progressView = (PromotionProgressView) Utils.findRequiredViewAsType(view, C5753R.C5758id.ppv_progress, "field 'progressView'", PromotionProgressView.class);
        View findRequiredView2 = Utils.findRequiredView(view, C5753R.C5758id.iv_copy_link, "field 'ivCopyLink' and method 'onViewClicked'");
        promotionVipFragment.ivCopyLink = (TextView) Utils.castView(findRequiredView2, C5753R.C5758id.iv_copy_link, "field 'ivCopyLink'", TextView.class);
        this.view7f0b01c0 = findRequiredView2;
        findRequiredView2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.user.mvp.ui.fragment.PromotionVipFragment_ViewBinding.2
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                promotionVipFragment.onViewClicked(view2);
            }
        });
        View findRequiredView3 = Utils.findRequiredView(view, C5753R.C5758id.iv_scan_code, "field 'ivScanCode' and method 'onViewClicked'");
        promotionVipFragment.ivScanCode = (TextView) Utils.castView(findRequiredView3, C5753R.C5758id.iv_scan_code, "field 'ivScanCode'", TextView.class);
        this.view7f0b020d = findRequiredView3;
        findRequiredView3.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.user.mvp.ui.fragment.PromotionVipFragment_ViewBinding.3
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                promotionVipFragment.onViewClicked(view2);
            }
        });
        promotionVipFragment.tvTodayInvitation = (TextView) Utils.findRequiredViewAsType(view, C5753R.C5758id.tv_today_invitation, "field 'tvTodayInvitation'", TextView.class);
        promotionVipFragment.tvGiveDays = (TextView) Utils.findRequiredViewAsType(view, C5753R.C5758id.tv_give_days, "field 'tvGiveDays'", TextView.class);
        promotionVipFragment.tvDesc4 = (TextView) Utils.findRequiredViewAsType(view, C5753R.C5758id.tv_desc_4, "field 'tvDesc4'", TextView.class);
        promotionVipFragment.tvDesc5 = (TextView) Utils.findRequiredViewAsType(view, C5753R.C5758id.tv_desc_5, "field 'tvDesc5'", TextView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        PromotionVipFragment promotionVipFragment = this.target;
        if (promotionVipFragment != null) {
            this.target = null;
            promotionVipFragment.ivShareVipQrcode = null;
            promotionVipFragment.tvShareVipCode = null;
            promotionVipFragment.btnShareVipCopy = null;
            promotionVipFragment.tvShareVipDesc1 = null;
            promotionVipFragment.tvShareVipDesc2 = null;
            promotionVipFragment.tvShareVipDesc = null;
            promotionVipFragment.progressView = null;
            promotionVipFragment.ivCopyLink = null;
            promotionVipFragment.ivScanCode = null;
            promotionVipFragment.tvTodayInvitation = null;
            promotionVipFragment.tvGiveDays = null;
            promotionVipFragment.tvDesc4 = null;
            promotionVipFragment.tvDesc5 = null;
            this.view7f0b009a.setOnClickListener(null);
            this.view7f0b009a = null;
            this.view7f0b01c0.setOnClickListener(null);
            this.view7f0b01c0 = null;
            this.view7f0b020d.setOnClickListener(null);
            this.view7f0b020d = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
