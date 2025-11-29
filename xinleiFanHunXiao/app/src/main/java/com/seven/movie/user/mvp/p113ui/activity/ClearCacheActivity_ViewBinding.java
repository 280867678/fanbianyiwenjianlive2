package com.seven.movie.user.mvp.p113ui.activity;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.seven.movie.commonres.widget.SwitchButton;
import com.seven.movie.user.C5749R;

/* renamed from: com.seven.movie.user.mvp.ui.activity.ClearCacheActivity_ViewBinding */
/* loaded from: classes6.dex */
public class ClearCacheActivity_ViewBinding implements Unbinder {
    private ClearCacheActivity target;
    private View view7f0b028b;
    private View view7f0b028e;
    private View view7f0b029f;
    private View view7f0b02b2;
    private View view7f0b02b5;
    private View view7f0b02ba;
    private View view7f0b02e5;
    private View view7f0b02e8;
    private View view7f0b0404;
    private View view7f0b050a;
    private View view7f0b05a2;
    private View view7f0b05c6;
    private View view7f0b05ed;
    private View view7f0b060f;

    @UiThread
    public ClearCacheActivity_ViewBinding(ClearCacheActivity clearCacheActivity) {
        this(clearCacheActivity, clearCacheActivity.getWindow().getDecorView());
    }

    @UiThread
    public ClearCacheActivity_ViewBinding(final ClearCacheActivity clearCacheActivity, View view) {
        this.target = clearCacheActivity;
        clearCacheActivity.tvUserVersion = (TextView) Utils.findRequiredViewAsType(view, C5749R.C5754id.tv_user_version, "field 'tvUserVersion'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, C5749R.C5754id.tv_user_setting_cache, "field 'tvUserSettingCache' and method 'onClick'");
        clearCacheActivity.tvUserSettingCache = (TextView) Utils.castView(findRequiredView, C5749R.C5754id.tv_user_setting_cache, "field 'tvUserSettingCache'", TextView.class);
        this.view7f0b05ed = findRequiredView;
        findRequiredView.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.ClearCacheActivity_ViewBinding.1
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                clearCacheActivity.onClick(view2);
            }
        });
        View findRequiredView2 = Utils.findRequiredView(view, C5749R.C5754id.sb_user_auto_clear, "field 'sbUserAutoClear' and method 'onClick'");
        clearCacheActivity.sbUserAutoClear = (SwitchButton) Utils.castView(findRequiredView2, C5749R.C5754id.sb_user_auto_clear, "field 'sbUserAutoClear'", SwitchButton.class);
        this.view7f0b0404 = findRequiredView2;
        findRequiredView2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.ClearCacheActivity_ViewBinding.2
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                clearCacheActivity.onClick(view2);
            }
        });
        View findRequiredView3 = Utils.findRequiredView(view, C5749R.C5754id.tv_submit, "field 'mTvSubmit' and method 'onClick'");
        clearCacheActivity.mTvSubmit = (TextView) Utils.castView(findRequiredView3, C5749R.C5754id.tv_submit, "field 'mTvSubmit'", TextView.class);
        this.view7f0b05a2 = findRequiredView3;
        findRequiredView3.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.ClearCacheActivity_ViewBinding.3
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                clearCacheActivity.onClick(view2);
            }
        });
        clearCacheActivity.mVRedPoint = Utils.findRequiredView(view, C5749R.C5754id.v_red_point, "field 'mVRedPoint'");
        clearCacheActivity.sbUserBuy = (SwitchButton) Utils.findRequiredViewAsType(view, C5749R.C5754id.sb_user_buy, "field 'sbUserBuy'", SwitchButton.class);
        View findRequiredView4 = Utils.findRequiredView(view, C5749R.C5754id.tv_user_buy, "field 'tvUserBuy' and method 'onClick'");
        clearCacheActivity.tvUserBuy = (TextView) Utils.castView(findRequiredView4, C5749R.C5754id.tv_user_buy, "field 'tvUserBuy'", TextView.class);
        this.view7f0b05c6 = findRequiredView4;
        findRequiredView4.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.ClearCacheActivity_ViewBinding.4
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                clearCacheActivity.onClick(view2);
            }
        });
        clearCacheActivity.mLlLoginInfo = (LinearLayout) Utils.findRequiredViewAsType(view, C5749R.C5754id.ll_login_info, "field 'mLlLoginInfo'", LinearLayout.class);
        clearCacheActivity.tvInvitationCode = (TextView) Utils.findRequiredViewAsType(view, C5749R.C5754id.tv_invitation_code, "field 'tvInvitationCode'", TextView.class);
        clearCacheActivity.tvUserId = (TextView) Utils.findRequiredViewAsType(view, C5749R.C5754id.tv_user_id, "field 'tvUserId'", TextView.class);
        clearCacheActivity.tvUserMobile = (TextView) Utils.findRequiredViewAsType(view, C5749R.C5754id.tv_user_mobile, "field 'tvUserMobile'", TextView.class);
        clearCacheActivity.sbWifi = (SwitchButton) Utils.findRequiredViewAsType(view, C5749R.C5754id.sb_wifi, "field 'sbWifi'", SwitchButton.class);
        clearCacheActivity.mLlWifiCover = (LinearLayout) Utils.findRequiredViewAsType(view, C5749R.C5754id.ll_wifi_cover, "field 'mLlWifiCover'", LinearLayout.class);
        clearCacheActivity.sbIdentifyCardLogin = (SwitchButton) Utils.findRequiredViewAsType(view, C5749R.C5754id.sb_identify_card_login, "field 'sbIdentifyCardLogin'", SwitchButton.class);
        clearCacheActivity.llIdentifyCardLogin = (LinearLayout) Utils.findRequiredViewAsType(view, C5749R.C5754id.ll_identify_card_login, "field 'llIdentifyCardLogin'", LinearLayout.class);
        clearCacheActivity.sbYellowState = (SwitchButton) Utils.findRequiredViewAsType(view, C5749R.C5754id.sb_yellow_state, "field 'sbYellowState'", SwitchButton.class);
        clearCacheActivity.tvResolution = (TextView) Utils.findRequiredViewAsType(view, C5749R.C5754id.tv_resolution, "field 'tvResolution'", TextView.class);
        View findRequiredView5 = Utils.findRequiredView(view, C5749R.C5754id.ll_quality, "field 'llQuality' and method 'onClick'");
        clearCacheActivity.llQuality = (LinearLayout) Utils.castView(findRequiredView5, C5749R.C5754id.ll_quality, "field 'llQuality'", LinearLayout.class);
        this.view7f0b02b2 = findRequiredView5;
        findRequiredView5.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.ClearCacheActivity_ViewBinding.5
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                clearCacheActivity.onClick(view2);
            }
        });
        clearCacheActivity.tvQuality = (TextView) Utils.findRequiredViewAsType(view, C5749R.C5754id.tv_quality, "field 'tvQuality'", TextView.class);
        View findRequiredView6 = Utils.findRequiredView(view, C5749R.C5754id.ll_line, "field 'llLine' and method 'onClick'");
        clearCacheActivity.llLine = (LinearLayout) Utils.castView(findRequiredView6, C5749R.C5754id.ll_line, "field 'llLine'", LinearLayout.class);
        this.view7f0b028b = findRequiredView6;
        findRequiredView6.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.ClearCacheActivity_ViewBinding.6
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                clearCacheActivity.onClick(view2);
            }
        });
        clearCacheActivity.tvLine = (TextView) Utils.findRequiredViewAsType(view, C5749R.C5754id.tv_line, "field 'tvLine'", TextView.class);
        View findRequiredView7 = Utils.findRequiredView(view, C5749R.C5754id.ll_logout_mobile, "field 'llLoutMobile' and method 'onClick'");
        clearCacheActivity.llLoutMobile = (LinearLayout) Utils.castView(findRequiredView7, C5749R.C5754id.ll_logout_mobile, "field 'llLoutMobile'", LinearLayout.class);
        this.view7f0b028e = findRequiredView7;
        findRequiredView7.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.ClearCacheActivity_ViewBinding.7
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                clearCacheActivity.onClick(view2);
            }
        });
        View findRequiredView8 = Utils.findRequiredView(view, C5749R.C5754id.ll_reset_identify_card, "field 'llResetIdentifyCard' and method 'onClick'");
        clearCacheActivity.llResetIdentifyCard = (LinearLayout) Utils.castView(findRequiredView8, C5749R.C5754id.ll_reset_identify_card, "field 'llResetIdentifyCard'", LinearLayout.class);
        this.view7f0b02b5 = findRequiredView8;
        findRequiredView8.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.ClearCacheActivity_ViewBinding.8
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                clearCacheActivity.onClick(view2);
            }
        });
        View findRequiredView9 = Utils.findRequiredView(view, C5749R.C5754id.ll_user_version, "method 'onClick'");
        this.view7f0b02e5 = findRequiredView9;
        findRequiredView9.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.ClearCacheActivity_ViewBinding.9
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                clearCacheActivity.onClick(view2);
            }
        });
        View findRequiredView10 = Utils.findRequiredView(view, C5749R.C5754id.ll_set_icon, "method 'onClick'");
        this.view7f0b02ba = findRequiredView10;
        findRequiredView10.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.ClearCacheActivity_ViewBinding.10
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                clearCacheActivity.onClick(view2);
            }
        });
        View findRequiredView11 = Utils.findRequiredView(view, C5749R.C5754id.ll_personal_info, "method 'onClick'");
        this.view7f0b029f = findRequiredView11;
        findRequiredView11.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.ClearCacheActivity_ViewBinding.11
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                clearCacheActivity.onClick(view2);
            }
        });
        View findRequiredView12 = Utils.findRequiredView(view, C5749R.C5754id.tv_identify_card_login, "method 'onClick'");
        this.view7f0b050a = findRequiredView12;
        findRequiredView12.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.ClearCacheActivity_ViewBinding.12
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                clearCacheActivity.onClick(view2);
            }
        });
        View findRequiredView13 = Utils.findRequiredView(view, C5749R.C5754id.tv_yellow_state, "method 'onClick'");
        this.view7f0b060f = findRequiredView13;
        findRequiredView13.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.ClearCacheActivity_ViewBinding.13
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                clearCacheActivity.onClick(view2);
            }
        });
        View findRequiredView14 = Utils.findRequiredView(view, C5749R.C5754id.ll_video_resolution, "method 'onClick'");
        this.view7f0b02e8 = findRequiredView14;
        findRequiredView14.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.ClearCacheActivity_ViewBinding.14
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                clearCacheActivity.onClick(view2);
            }
        });
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        ClearCacheActivity clearCacheActivity = this.target;
        if (clearCacheActivity != null) {
            this.target = null;
            clearCacheActivity.tvUserVersion = null;
            clearCacheActivity.tvUserSettingCache = null;
            clearCacheActivity.sbUserAutoClear = null;
            clearCacheActivity.mTvSubmit = null;
            clearCacheActivity.mVRedPoint = null;
            clearCacheActivity.sbUserBuy = null;
            clearCacheActivity.tvUserBuy = null;
            clearCacheActivity.mLlLoginInfo = null;
            clearCacheActivity.tvInvitationCode = null;
            clearCacheActivity.tvUserId = null;
            clearCacheActivity.tvUserMobile = null;
            clearCacheActivity.sbWifi = null;
            clearCacheActivity.mLlWifiCover = null;
            clearCacheActivity.sbIdentifyCardLogin = null;
            clearCacheActivity.llIdentifyCardLogin = null;
            clearCacheActivity.sbYellowState = null;
            clearCacheActivity.tvResolution = null;
            clearCacheActivity.llQuality = null;
            clearCacheActivity.tvQuality = null;
            clearCacheActivity.llLine = null;
            clearCacheActivity.tvLine = null;
            clearCacheActivity.llLoutMobile = null;
            clearCacheActivity.llResetIdentifyCard = null;
            this.view7f0b05ed.setOnClickListener(null);
            this.view7f0b05ed = null;
            this.view7f0b0404.setOnClickListener(null);
            this.view7f0b0404 = null;
            this.view7f0b05a2.setOnClickListener(null);
            this.view7f0b05a2 = null;
            this.view7f0b05c6.setOnClickListener(null);
            this.view7f0b05c6 = null;
            this.view7f0b02b2.setOnClickListener(null);
            this.view7f0b02b2 = null;
            this.view7f0b028b.setOnClickListener(null);
            this.view7f0b028b = null;
            this.view7f0b028e.setOnClickListener(null);
            this.view7f0b028e = null;
            this.view7f0b02b5.setOnClickListener(null);
            this.view7f0b02b5 = null;
            this.view7f0b02e5.setOnClickListener(null);
            this.view7f0b02e5 = null;
            this.view7f0b02ba.setOnClickListener(null);
            this.view7f0b02ba = null;
            this.view7f0b029f.setOnClickListener(null);
            this.view7f0b029f = null;
            this.view7f0b050a.setOnClickListener(null);
            this.view7f0b050a = null;
            this.view7f0b060f.setOnClickListener(null);
            this.view7f0b060f = null;
            this.view7f0b02e8.setOnClickListener(null);
            this.view7f0b02e8 = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
