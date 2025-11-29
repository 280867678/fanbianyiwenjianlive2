package com.seven.movie.user.widget;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.common.use.delayclick.HOnClickListener;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.PermissionUtil;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.common.data.PageNavigation;
import com.seven.movie.common.utils.ChatUitls;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.utils.WebViewUtils;
import com.seven.movie.commonres.value.Values;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.user.C5753R;
import org.simple.eventbus.EventBus;

/* loaded from: classes6.dex */
public class UseSettingView extends LinearLayout {
    LinearLayout llIdentifyCard;
    LinearLayout llUserAbout;
    LinearLayout llUserCheck;
    LinearLayout llUserCode;
    LinearLayout llUserFeedback;
    LinearLayout llUserFindAccount;
    LinearLayout llUserGroup;
    LinearLayout llUserLongCheck;
    LinearLayout llUserSet;
    private View.OnClickListener onClickListener;
    TextView tvAboutName;
    TextView tvFeedBackRedPoint;
    TextView tvUserAbout;
    TextView tvUserCheck;
    TextView tvUserCode;
    TextView tvUserFeedback;
    TextView tvUserGroup;
    View vSetRed;

    public UseSettingView(@NonNull Context context) {
        this(context, null);
    }

    public UseSettingView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public UseSettingView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initView();
    }

    public void initView() {
        int i = 0;
        View inflate = LayoutInflater.from(getContext()).inflate(C5753R.C5760layout.view_user_setting, (ViewGroup) null, false);
        inflate.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        addView(inflate);
        this.tvUserGroup = (TextView) inflate.findViewById(C5753R.C5758id.tv_user_group);
        this.llUserGroup = (LinearLayout) inflate.findViewById(C5753R.C5758id.ll_user_group);
        this.tvUserFeedback = (TextView) inflate.findViewById(C5753R.C5758id.tv_user_new_feedback);
        this.llUserFeedback = (LinearLayout) inflate.findViewById(C5753R.C5758id.ll_user_feedback);
        this.tvUserAbout = (TextView) inflate.findViewById(C5753R.C5758id.tv_user_about);
        this.llUserAbout = (LinearLayout) inflate.findViewById(C5753R.C5758id.ll_user_about);
        this.tvUserCode = (TextView) inflate.findViewById(C5753R.C5758id.tv_user_new_code);
        this.llUserCode = (LinearLayout) inflate.findViewById(C5753R.C5758id.ll_user_code);
        this.tvUserCheck = (TextView) inflate.findViewById(C5753R.C5758id.tv_user_check);
        this.llUserCheck = (LinearLayout) inflate.findViewById(C5753R.C5758id.ll_user_check);
        this.tvAboutName = (TextView) inflate.findViewById(C5753R.C5758id.tv_about_name);
        this.llUserLongCheck = (LinearLayout) inflate.findViewById(C5753R.C5758id.ll_user_long_check);
        this.llUserFindAccount = (LinearLayout) inflate.findViewById(C5753R.C5758id.ll_user_find_account);
        this.llIdentifyCard = (LinearLayout) inflate.findViewById(C5753R.C5758id.ll_identify_card);
        this.llUserSet = (LinearLayout) inflate.findViewById(C5753R.C5758id.ll_user_setting);
        this.vSetRed = inflate.findViewById(C5753R.C5758id.v_set_red_point);
        this.tvFeedBackRedPoint = (TextView) inflate.findViewById(C5753R.C5758id.tv_feedback_red_point);
        this.tvUserAbout.setText(SessionManager.getDefault().getSessionBrand().getH5Url());
        LinearLayout linearLayout = this.llUserCheck;
        if (!SessionManager.getDefault().getSessionUser().isReviewer()) {
            i = 8;
        }
        linearLayout.setVisibility(i);
        this.tvAboutName.setText("下载APP");
        initOnClick();
    }

    public void setUserInfo(SessionUser sessionUser) {
        int i = 0;
        this.llUserCheck.setVisibility(sessionUser.isReviewer() ? 0 : 8);
        this.llUserLongCheck.setVisibility((!sessionUser.isReviewer() || !Values.getInstance().isShowLongVideoCheck()) ? 8 : 0);
        LinearLayout linearLayout = this.llUserFindAccount;
        if (!sessionUser.isGlobalCanIdentifyCard()) {
            i = 8;
        }
        linearLayout.setVisibility(i);
    }

    public void initOnClick() {
        this.llUserGroup.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.user.widget.UseSettingView.1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                ChatUitls.setShowDialog(SessionManager.getDefault().getSessionBrand().getPtUrl());
            }
        });
        this.llUserFeedback.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.user.widget.UseSettingView.2
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                PageNavigation pageNavigation = ChannelInfoMgr.getInstance().getPageNavigation();
                if (pageNavigation.checkPageNavIndex(12) != -1) {
                    EventBus.getDefault().post(Integer.valueOf(pageNavigation.checkPageNavIndex(12)), EventBusHub.MAIN.PAGE_TO_INDEX_ID);
                } else {
                    StartActivityUtils.feedbackDetail();
                }
            }
        });
        this.llUserAbout.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.user.widget.UseSettingView.3
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                WebViewUtils.startWebViewActivity(AppManager.getAppManager().getTopActivity(), SessionManager.getDefault().getSessionBrand().getH5DownUrl(), "官网地址错误");
            }
        });
        this.llUserCode.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.user.widget.UseSettingView.4
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                StartActivityUtils.redemptionCode();
            }
        });
        this.llUserCheck.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.user.widget.UseSettingView.5
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.LVideo.LVIDEO_REVIEW_ACTIVITY);
            }
        });
        this.llUserLongCheck.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.user.widget.UseSettingView.6
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.LVideo.LVIDEO_LONG_REVIEW_ACTIVITY);
            }
        });
        this.llUserFindAccount.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.user.widget.UseSettingView.7
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.USER_SCAN_IDENTIFY_CARD, new Bundle(), PermissionUtil.CAMERA);
            }
        });
        this.llIdentifyCard.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.user.widget.UseSettingView.8
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                if (UseSettingView.this.onClickListener != null) {
                    UseSettingView.this.onClickListener.onClick(view);
                }
            }
        });
        this.llUserSet.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.user.widget.UseSettingView.9
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                StartActivityUtils.setting();
            }
        });
    }

    public void setOnIdentifyClick(View.OnClickListener onClickListener) {
        this.onClickListener = onClickListener;
    }

    public void showYellowState(boolean z) {
        if (z) {
            showYellowState();
        } else {
            hiddenYellowState();
        }
    }

    public void showYellowState() {
        SessionUser sessionUser = SessionManager.getDefault().getSessionUser();
        this.llUserCheck.setVisibility(sessionUser.isReviewer() ? 0 : 8);
        this.llUserLongCheck.setVisibility((!sessionUser.isReviewer() || !Values.getInstance().isShowLongVideoCheck()) ? 8 : 0);
        this.llIdentifyCard.setVisibility(8);
        this.llUserCode.setVisibility(0);
    }

    public void hiddenYellowState() {
        SessionUser sessionUser = SessionManager.getDefault().getSessionUser();
        this.llUserCheck.setVisibility(8);
        this.llUserLongCheck.setVisibility(8);
        this.llIdentifyCard.setVisibility(sessionUser.isCanIdentifyCardItem() ? 0 : 8);
        this.llUserCode.setVisibility(8);
    }

    public void showSetRed(boolean z) {
        this.vSetRed.setVisibility(z ? 0 : 8);
    }

    public LinearLayout getLlUserSet() {
        return this.llUserSet;
    }

    public void setTvFeedBackRedPoint(int i) {
        this.tvFeedBackRedPoint.setVisibility(i > 0 ? 0 : 8);
        if (i > 0 && i <= 99) {
            TextView textView = this.tvFeedBackRedPoint;
            textView.setText(i + "");
        } else if (i > 99) {
            this.tvFeedBackRedPoint.setText("99+");
        }
    }
}
