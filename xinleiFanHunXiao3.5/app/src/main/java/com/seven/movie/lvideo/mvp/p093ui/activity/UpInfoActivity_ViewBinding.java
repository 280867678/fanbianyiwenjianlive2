package com.seven.movie.lvideo.mvp.p093ui.activity;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.viewpager.widget.ViewPager;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.airbnb.lottie.LottieAnimationView;
import com.flyco.roundview.RoundTextView;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.imageview.ShapeableImageView;
import com.seven.movie.commonres.widget.StatusBar;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.lvideo.C4717R;
import de.hdodenhof.circleimageview.CircleImageView;

/* renamed from: com.seven.movie.lvideo.mvp.ui.activity.UpInfoActivity_ViewBinding */
/* loaded from: classes14.dex */
public class UpInfoActivity_ViewBinding implements Unbinder {
    private UpInfoActivity target;

    @UiThread
    public UpInfoActivity_ViewBinding(UpInfoActivity upInfoActivity) {
        this(upInfoActivity, upInfoActivity.getWindow().getDecorView());
    }

    @UiThread
    public UpInfoActivity_ViewBinding(UpInfoActivity upInfoActivity, View view) {
        this.target = upInfoActivity;
        upInfoActivity.civHead = (CircleImageView) Utils.findRequiredViewAsType(view, C4717R.C4722id.civ_head, "field 'civHead'", CircleImageView.class);
        upInfoActivity.tvName = (TextView) Utils.findRequiredViewAsType(view, C4717R.C4722id.tv_name, "field 'tvName'", TextView.class);
        upInfoActivity.tvRateNum = (TextView) Utils.findRequiredViewAsType(view, C4717R.C4722id.tv_rate_num, "field 'tvRateNum'", TextView.class);
        upInfoActivity.tvNoticeNum = (TextView) Utils.findRequiredViewAsType(view, C4717R.C4722id.tv_notice_num, "field 'tvNoticeNum'", TextView.class);
        upInfoActivity.tvLikeNum = (TextView) Utils.findRequiredViewAsType(view, C4717R.C4722id.tv_like_num, "field 'tvLikeNum'", TextView.class);
        upInfoActivity.smActress = (SmartTabLayout) Utils.findRequiredViewAsType(view, C4717R.C4722id.sm_actress, "field 'smActress'", SmartTabLayout.class);
        upInfoActivity.ablActress = (AppBarLayout) Utils.findRequiredViewAsType(view, C4717R.C4722id.abl_actress, "field 'ablActress'", AppBarLayout.class);
        upInfoActivity.vpActress = (ViewPager) Utils.findRequiredViewAsType(view, C4717R.C4722id.vp_actress, "field 'vpActress'", ViewPager.class);
        upInfoActivity.sbTitle = (StatusBar) Utils.findRequiredViewAsType(view, C4717R.C4722id.sb_title, "field 'sbTitle'", StatusBar.class);
        upInfoActivity.rlBg = (RelativeLayout) Utils.findRequiredViewAsType(view, C4717R.C4722id.fl_bg, "field 'rlBg'", RelativeLayout.class);
        upInfoActivity.ivSign = (ImageView) Utils.findRequiredViewAsType(view, C4717R.C4722id.iv_sign, "field 'ivSign'", ImageView.class);
        upInfoActivity.ivVip = (ImageView) Utils.findRequiredViewAsType(view, C4717R.C4722id.iv_vip, "field 'ivVip'", ImageView.class);
        upInfoActivity.tvEditor = (RoundTextView) Utils.findRequiredViewAsType(view, C4717R.C4722id.tv_editor, "field 'tvEditor'", RoundTextView.class);
        upInfoActivity.llUpInfo = (LinearLayout) Utils.findRequiredViewAsType(view, C4717R.C4722id.ll_up_info, "field 'llUpInfo'", LinearLayout.class);
        upInfoActivity.vVerifyLine = Utils.findRequiredView(view, C4717R.C4722id.v_verify_line, "field 'vVerifyLine'");
        upInfoActivity.llVerify = (LinearLayout) Utils.findRequiredViewAsType(view, C4717R.C4722id.ll_verify, "field 'llVerify'", LinearLayout.class);
        upInfoActivity.ivVerify = (ShapeableImageView) Utils.findRequiredViewAsType(view, C4717R.C4722id.iv_verify, "field 'ivVerify'", ShapeableImageView.class);
        upInfoActivity.tvSignature = (TextView) Utils.findRequiredViewAsType(view, C4717R.C4722id.tv_signature, "field 'tvSignature'", TextView.class);
        upInfoActivity.llBottomView = (LinearLayout) Utils.findRequiredViewAsType(view, C4717R.C4722id.ll_bottom_view, "field 'llBottomView'", LinearLayout.class);
        upInfoActivity.tvAttention = (TextView) Utils.findRequiredViewAsType(view, C4717R.C4722id.tv_attention, "field 'tvAttention'", TextView.class);
        upInfoActivity.rlReward = (RelativeLayout) Utils.findRequiredViewAsType(view, C4717R.C4722id.rl_reward, "field 'rlReward'", RelativeLayout.class);
        upInfoActivity.tvChat = (TextView) Utils.findRequiredViewAsType(view, C4717R.C4722id.tv_chat, "field 'tvChat'", TextView.class);
        upInfoActivity.lvAnimation = (LottieAnimationView) Utils.findRequiredViewAsType(view, C4717R.C4722id.lv_animaiton, "field 'lvAnimation'", LottieAnimationView.class);
        upInfoActivity.tvInvitation = (TextView) Utils.findRequiredViewAsType(view, C4717R.C4722id.tv_invitation, "field 'tvInvitation'", TextView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        UpInfoActivity upInfoActivity = this.target;
        if (upInfoActivity != null) {
            this.target = null;
            upInfoActivity.civHead = null;
            upInfoActivity.tvName = null;
            upInfoActivity.tvRateNum = null;
            upInfoActivity.tvNoticeNum = null;
            upInfoActivity.tvLikeNum = null;
            upInfoActivity.smActress = null;
            upInfoActivity.ablActress = null;
            upInfoActivity.vpActress = null;
            upInfoActivity.sbTitle = null;
            upInfoActivity.rlBg = null;
            upInfoActivity.ivSign = null;
            upInfoActivity.ivVip = null;
            upInfoActivity.tvEditor = null;
            upInfoActivity.llUpInfo = null;
            upInfoActivity.vVerifyLine = null;
            upInfoActivity.llVerify = null;
            upInfoActivity.ivVerify = null;
            upInfoActivity.tvSignature = null;
            upInfoActivity.llBottomView = null;
            upInfoActivity.tvAttention = null;
            upInfoActivity.rlReward = null;
            upInfoActivity.tvChat = null;
            upInfoActivity.lvAnimation = null;
            upInfoActivity.tvInvitation = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
