package com.seven.movie.lvideo.mvp.p093ui.widget;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.flyco.roundview.RoundFrameLayout;
import com.seven.movie.commonres.widget.tag.TagView;
import com.seven.movie.lvideo.C4717R;
import de.hdodenhof.circleimageview.CircleImageView;

/* renamed from: com.seven.movie.lvideo.mvp.ui.widget.LVideoPageView_ViewBinding */
/* loaded from: classes14.dex */
public class LVideoPageView_ViewBinding implements Unbinder {
    private LVideoPageView target;
    private View view7f0b0149;
    private View view7f0b014e;
    private View view7f0b01ea;
    private View view7f0b01f3;
    private View view7f0b03dd;

    @UiThread
    public LVideoPageView_ViewBinding(LVideoPageView lVideoPageView) {
        this(lVideoPageView, lVideoPageView);
    }

    @UiThread
    public LVideoPageView_ViewBinding(final LVideoPageView lVideoPageView, View view) {
        this.target = lVideoPageView;
        lVideoPageView.flLvVideo = (FrameLayout) Utils.findRequiredViewAsType(view, C4717R.C4722id.fl_lv_video, "field 'flLvVideo'", FrameLayout.class);
        View findRequiredView = Utils.findRequiredView(view, C4717R.C4722id.img_head, "field 'imgHead' and method 'onClick'");
        lVideoPageView.imgHead = (CircleImageView) Utils.castView(findRequiredView, C4717R.C4722id.img_head, "field 'imgHead'", CircleImageView.class);
        this.view7f0b014e = findRequiredView;
        findRequiredView.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.widget.LVideoPageView_ViewBinding.1
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                lVideoPageView.onClick(view2);
            }
        });
        View findRequiredView2 = Utils.findRequiredView(view, C4717R.C4722id.layout_notice, "field 'layoutNotice' and method 'onClick'");
        lVideoPageView.layoutNotice = (LinearLayout) Utils.castView(findRequiredView2, C4717R.C4722id.layout_notice, "field 'layoutNotice'", LinearLayout.class);
        this.view7f0b01f3 = findRequiredView2;
        findRequiredView2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.widget.LVideoPageView_ViewBinding.2
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                lVideoPageView.onClick(view2);
            }
        });
        lVideoPageView.imgNotice = (ImageView) Utils.findRequiredViewAsType(view, C4717R.C4722id.img_notice, "field 'imgNotice'", ImageView.class);
        lVideoPageView.imgLike = (ImageView) Utils.findRequiredViewAsType(view, C4717R.C4722id.img_like, "field 'imgLike'", ImageView.class);
        lVideoPageView.textLike = (TextView) Utils.findRequiredViewAsType(view, C4717R.C4722id.text_like, "field 'textLike'", TextView.class);
        View findRequiredView3 = Utils.findRequiredView(view, C4717R.C4722id.img_comment, "field 'imgComment' and method 'onClick'");
        lVideoPageView.imgComment = (ImageView) Utils.castView(findRequiredView3, C4717R.C4722id.img_comment, "field 'imgComment'", ImageView.class);
        this.view7f0b0149 = findRequiredView3;
        findRequiredView3.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.widget.LVideoPageView_ViewBinding.3
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                lVideoPageView.onClick(view2);
            }
        });
        lVideoPageView.textCommnet = (TextView) Utils.findRequiredViewAsType(view, C4717R.C4722id.text_commnet, "field 'textCommnet'", TextView.class);
        lVideoPageView.imgShare = (ImageView) Utils.findRequiredViewAsType(view, C4717R.C4722id.img_share, "field 'imgShare'", ImageView.class);
        lVideoPageView.textShare = (TextView) Utils.findRequiredViewAsType(view, C4717R.C4722id.text_share, "field 'textShare'", TextView.class);
        lVideoPageView.ivLvReport = (ImageView) Utils.findRequiredViewAsType(view, C4717R.C4722id.iv_lv_report, "field 'ivLvReport'", ImageView.class);
        lVideoPageView.tvLvReport = (TextView) Utils.findRequiredViewAsType(view, C4717R.C4722id.tv_lv_report, "field 'tvLvReport'", TextView.class);
        lVideoPageView.layoutOperate = (RelativeLayout) Utils.findRequiredViewAsType(view, C4717R.C4722id.layout_operate, "field 'layoutOperate'", RelativeLayout.class);
        View findRequiredView4 = Utils.findRequiredView(view, C4717R.C4722id.text_name, "field 'textName' and method 'onClick'");
        lVideoPageView.textName = (TextView) Utils.castView(findRequiredView4, C4717R.C4722id.text_name, "field 'textName'", TextView.class);
        this.view7f0b03dd = findRequiredView4;
        findRequiredView4.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.widget.LVideoPageView_ViewBinding.4
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                lVideoPageView.onClick(view2);
            }
        });
        lVideoPageView.ivUserSign = (ImageView) Utils.findRequiredViewAsType(view, C4717R.C4722id.iv_lv_user_sign, "field 'ivUserSign'", ImageView.class);
        lVideoPageView.textDesc = (TextView) Utils.findRequiredViewAsType(view, C4717R.C4722id.text_desc, "field 'textDesc'", TextView.class);
        lVideoPageView.textFull = (TextView) Utils.findRequiredViewAsType(view, C4717R.C4722id.text_full, "field 'textFull'", TextView.class);
        lVideoPageView.layoutTextFull = (LinearLayout) Utils.findRequiredViewAsType(view, C4717R.C4722id.layout_text_full, "field 'layoutTextFull'", LinearLayout.class);
        lVideoPageView.textLen = (TextView) Utils.findRequiredViewAsType(view, C4717R.C4722id.text_len, "field 'textLen'", TextView.class);
        View findRequiredView5 = Utils.findRequiredView(view, C4717R.C4722id.layout_full, "field 'layoutFull' and method 'onClick'");
        lVideoPageView.layoutFull = (LinearLayout) Utils.castView(findRequiredView5, C4717R.C4722id.layout_full, "field 'layoutFull'", LinearLayout.class);
        this.view7f0b01ea = findRequiredView5;
        findRequiredView5.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.widget.LVideoPageView_ViewBinding.5
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                lVideoPageView.onClick(view2);
            }
        });
        lVideoPageView.viewTag = (TagView) Utils.findRequiredViewAsType(view, C4717R.C4722id.view_tag, "field 'viewTag'", TagView.class);
        lVideoPageView.layoutInfo = (LinearLayout) Utils.findRequiredViewAsType(view, C4717R.C4722id.layout_info, "field 'layoutInfo'", LinearLayout.class);
        lVideoPageView.rlVideo = (RelativeLayout) Utils.findRequiredViewAsType(view, C4717R.C4722id.rl_video, "field 'rlVideo'", RelativeLayout.class);
        lVideoPageView.viewLoading = Utils.findRequiredView(view, C4717R.C4722id.view_loading, "field 'viewLoading'");
        lVideoPageView.imgThumb = (ImageView) Utils.findRequiredViewAsType(view, C4717R.C4722id.img_thumb, "field 'imgThumb'", ImageView.class);
        lVideoPageView.layoutBottom = (RelativeLayout) Utils.findRequiredViewAsType(view, C4717R.C4722id.layout_bottom, "field 'layoutBottom'", RelativeLayout.class);
        lVideoPageView.layoutError = (RelativeLayout) Utils.findRequiredViewAsType(view, C4717R.C4722id.layout_error, "field 'layoutError'", RelativeLayout.class);
        lVideoPageView.mLlPayment = (LinearLayout) Utils.findRequiredViewAsType(view, C4717R.C4722id.ll_payment, "field 'mLlPayment'", LinearLayout.class);
        lVideoPageView.tvPayMent = (TextView) Utils.findRequiredViewAsType(view, C4717R.C4722id.tv_payment, "field 'tvPayMent'", TextView.class);
        lVideoPageView.ivSvip = (ImageView) Utils.findRequiredViewAsType(view, C4717R.C4722id.iv_svip, "field 'ivSvip'", ImageView.class);
        lVideoPageView.rflAd = (RoundFrameLayout) Utils.findRequiredViewAsType(view, C4717R.C4722id.rfl_ad, "field 'rflAd'", RoundFrameLayout.class);
        lVideoPageView.svaAd = (ShortVideoActivityView) Utils.findRequiredViewAsType(view, C4717R.C4722id.sva_ad, "field 'svaAd'", ShortVideoActivityView.class);
        lVideoPageView.topTipContainer = (LinearLayout) Utils.findRequiredViewAsType(view, C4717R.C4722id.layout_top_tip_container, "field 'topTipContainer'", LinearLayout.class);
        lVideoPageView.bottomTipContainer = (LinearLayout) Utils.findRequiredViewAsType(view, C4717R.C4722id.layout_above_bottom_container, "field 'bottomTipContainer'", LinearLayout.class);
        lVideoPageView.tvTitle = (TextView) Utils.findRequiredViewAsType(view, C4717R.C4722id.tv_title, "field 'tvTitle'", TextView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        LVideoPageView lVideoPageView = this.target;
        if (lVideoPageView != null) {
            this.target = null;
            lVideoPageView.flLvVideo = null;
            lVideoPageView.imgHead = null;
            lVideoPageView.layoutNotice = null;
            lVideoPageView.imgNotice = null;
            lVideoPageView.imgLike = null;
            lVideoPageView.textLike = null;
            lVideoPageView.imgComment = null;
            lVideoPageView.textCommnet = null;
            lVideoPageView.imgShare = null;
            lVideoPageView.textShare = null;
            lVideoPageView.ivLvReport = null;
            lVideoPageView.tvLvReport = null;
            lVideoPageView.layoutOperate = null;
            lVideoPageView.textName = null;
            lVideoPageView.ivUserSign = null;
            lVideoPageView.textDesc = null;
            lVideoPageView.textFull = null;
            lVideoPageView.layoutTextFull = null;
            lVideoPageView.textLen = null;
            lVideoPageView.layoutFull = null;
            lVideoPageView.viewTag = null;
            lVideoPageView.layoutInfo = null;
            lVideoPageView.rlVideo = null;
            lVideoPageView.viewLoading = null;
            lVideoPageView.imgThumb = null;
            lVideoPageView.layoutBottom = null;
            lVideoPageView.layoutError = null;
            lVideoPageView.mLlPayment = null;
            lVideoPageView.tvPayMent = null;
            lVideoPageView.ivSvip = null;
            lVideoPageView.rflAd = null;
            lVideoPageView.svaAd = null;
            lVideoPageView.topTipContainer = null;
            lVideoPageView.bottomTipContainer = null;
            lVideoPageView.tvTitle = null;
            this.view7f0b014e.setOnClickListener(null);
            this.view7f0b014e = null;
            this.view7f0b01f3.setOnClickListener(null);
            this.view7f0b01f3 = null;
            this.view7f0b0149.setOnClickListener(null);
            this.view7f0b0149 = null;
            this.view7f0b03dd.setOnClickListener(null);
            this.view7f0b03dd = null;
            this.view7f0b01ea.setOnClickListener(null);
            this.view7f0b01ea = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
