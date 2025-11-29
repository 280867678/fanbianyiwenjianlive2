package com.seven.movie.user.widget;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.common.use.delayclick.HOnClickListener;
import com.jess.arms.integration.AppManager;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.utils.NumberUtils;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.commonres.widget.dialog.ViewEquityDialog;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.lvideo.bean.UpUserStat;
import com.seven.movie.commonservice.utils.MoneyUtils;
import com.seven.movie.user.C5753R;

/* loaded from: classes6.dex */
public class VideoInfoView extends LinearLayout {
    LinearLayout llLong;
    LinearLayout llVideo;
    private ViewEquityDialog mViewEquityDialog;
    RelativeLayout rlAttention;
    RelativeLayout rlFans;
    RelativeLayout rlLong;
    RelativeLayout rlShortVideo;
    TextView tvAttentionNum;
    TextView tvFansCount;
    TextView tvLikeNum;
    TextView tvLongNum;
    TextView tvLongVideo;
    TextView tvShortNum;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$setShortVideoUserInfo$1(View view) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$setUserInfo$0(View view) {
    }

    public VideoInfoView(@NonNull Context context) {
        this(context, null);
    }

    public VideoInfoView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public VideoInfoView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initView();
    }

    public void initView() {
        View inflate = LayoutInflater.from(getContext()).inflate(C5753R.C5760layout.view_video_info, (ViewGroup) null, false);
        inflate.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        addView(inflate);
        this.tvLongNum = (TextView) inflate.findViewById(C5753R.C5758id.tv_long_num);
        this.tvLongVideo = (TextView) inflate.findViewById(C5753R.C5758id.tv_long_video);
        this.tvShortNum = (TextView) inflate.findViewById(C5753R.C5758id.tv_short_num);
        this.rlShortVideo = (RelativeLayout) inflate.findViewById(C5753R.C5758id.rl_short_video);
        this.tvLikeNum = (TextView) inflate.findViewById(C5753R.C5758id.tv_like_num);
        this.tvAttentionNum = (TextView) inflate.findViewById(C5753R.C5758id.tv_attention_num);
        this.tvFansCount = (TextView) inflate.findViewById(C5753R.C5758id.tv_fans_count);
        this.llLong = (LinearLayout) inflate.findViewById(C5753R.C5758id.ll_long);
        this.rlAttention = (RelativeLayout) inflate.findViewById(C5753R.C5758id.rl_attention);
        this.rlFans = (RelativeLayout) inflate.findViewById(C5753R.C5758id.rl_fans);
        this.rlLong = (RelativeLayout) inflate.findViewById(C5753R.C5758id.rl_long);
        this.llVideo = (LinearLayout) inflate.findViewById(C5753R.C5758id.ll_video);
        initOnClick();
    }

    public void initOnClick() {
        this.rlAttention.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.user.widget.VideoInfoView.1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                Bundle bundle = new Bundle();
                bundle.putInt("type", 0);
                bundle.putBoolean(ApiConstant.IS_ACTIVITY, true);
                StartActivityUtils.attentionAndFans(bundle);
            }
        });
        this.rlFans.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.user.widget.VideoInfoView.2
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                Bundle bundle = new Bundle();
                bundle.putInt("type", 1);
                bundle.putBoolean(ApiConstant.IS_ACTIVITY, true);
                StartActivityUtils.attentionAndFans(bundle);
            }
        });
    }

    public void setUserInfo(SessionUser sessionUser) {
        if (SessionManager.getDefault().isFreePlayPermissions() || (sessionUser.isViewNoLimit() && sessionUser.getShortLastPlaySize() == -1)) {
            this.tvLongVideo.setText("长/短视频");
            this.tvLongNum.setTypeface(Typeface.DEFAULT_BOLD);
            this.tvLongNum.setText("无限");
            this.tvLongNum.setTextSize(2, 15.0f);
            this.rlShortVideo.setVisibility(8);
            initLongVideoOnClick(sessionUser);
            return;
        }
        this.tvLongVideo.setText("长视频");
        this.tvLongNum.setTypeface(Typeface.DEFAULT);
        if (sessionUser.isViewNoLimit()) {
            this.tvLongNum.setTypeface(Typeface.DEFAULT_BOLD);
            this.tvLongNum.setTextSize(2, 15.0f);
            this.tvLongNum.setText("无限");
        } else {
            this.tvLongNum.setTypeface(Typeface.DEFAULT);
            this.tvLongNum.setText(TextStyleUtils.setStyleLevelCenterLikeNum(getContext(), sessionUser.getViewElse() + "次", sessionUser.getViewElse() + "", "次", C5753R.C5756color.white_transparent_90, C5753R.C5756color.white_transparent_70, 17, 10));
        }
        this.rlShortVideo.setVisibility(0);
        if (sessionUser.getShortLastPlaySize() == -1) {
            this.tvShortNum.setTypeface(Typeface.DEFAULT_BOLD);
            this.tvShortNum.setTextSize(2, 15.0f);
            this.tvShortNum.setText("无限");
        } else {
            this.tvShortNum.setTypeface(Typeface.DEFAULT);
            this.tvShortNum.setText(TextStyleUtils.setStyleLevelCenterLikeNum(getContext(), sessionUser.getShortLastPlaySize() + "次", sessionUser.getShortLastPlaySize() + "", "次", C5753R.C5756color.white_transparent_90, C5753R.C5756color.white_transparent_70, 17, 10));
        }
        this.llLong.setOnClickListener($$Lambda$VideoInfoView$RL179aawxu8VxMfqsngYSVEend8.INSTANCE);
    }

    public void setShortVideoUserInfo(SessionUser sessionUser) {
        if (SessionManager.getDefault().isFreePlayPermissions() || sessionUser.getShortLastPlaySize() == -1) {
            this.tvLongVideo.setText("观影次数");
            this.tvLongNum.setTypeface(Typeface.DEFAULT_BOLD);
            this.tvLongNum.setText("无限");
            this.tvLongNum.setTextSize(2, 15.0f);
            this.rlShortVideo.setVisibility(8);
            initLongVideoOnClick(sessionUser);
            this.rlLong.setVisibility(0);
            return;
        }
        this.rlLong.setVisibility(8);
        this.rlShortVideo.setVisibility(0);
        this.tvShortNum.setTypeface(Typeface.DEFAULT);
        this.tvShortNum.setText(TextStyleUtils.setStyleLevelCenterLikeNum(getContext(), sessionUser.getShortLastPlaySize() + "次", sessionUser.getShortLastPlaySize() + "", "次", C5753R.C5756color.white_transparent_90, C5753R.C5756color.white_transparent_70, 17, 10));
        this.llLong.setOnClickListener($$Lambda$VideoInfoView$VmSwZ6YXR45zwwIaYBSU0nslk0g.INSTANCE);
    }

    public void initLongVideoOnClick(final SessionUser sessionUser) {
        this.llLong.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.user.widget.VideoInfoView.3
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                if (SessionManager.getDefault().isPromotion()) {
                    if (SessionManager.getDefault().getSessionUser().isPromotionSwitch()) {
                        VideoInfoView.this.mViewEquityDialog = new ViewEquityDialog(AppManager.getAppManager().getTopActivity(), 2);
                        VideoInfoView.this.mViewEquityDialog.show();
                        VideoInfoView.this.mViewEquityDialog.setMoney(MoneyUtils.getRealMoney(SessionManager.getDefault().getSessionSysConfig().getLevelRateOne()));
                        return;
                    }
                    VideoInfoView.this.mViewEquityDialog = new ViewEquityDialog(AppManager.getAppManager().getTopActivity(), 3);
                    VideoInfoView.this.mViewEquityDialog.show();
                } else if (SessionManager.getDefault().isFreePlayPermissions()) {
                    VideoInfoView.this.mViewEquityDialog = new ViewEquityDialog(AppManager.getAppManager().getTopActivity(), 1);
                    VideoInfoView.this.mViewEquityDialog.show();
                } else {
                    sessionUser.isViewNoLimit();
                }
            }
        });
    }

    public void setVideoInfo(UpUserStat upUserStat) {
        if (upUserStat == null) {
            this.tvLikeNum.setText(NumberUtils.formatNumberToW(0));
            this.tvAttentionNum.setText(NumberUtils.formatNumberToW(0));
            this.tvFansCount.setText(NumberUtils.formatNumberToW(0));
            return;
        }
        this.tvLikeNum.setText(NumberUtils.formatNumberToW(upUserStat.getLongAndShortLikeCount()));
        this.tvAttentionNum.setText(NumberUtils.formatNumberToW(upUserStat.getFollowerCount()));
        this.tvFansCount.setText(NumberUtils.formatNumberToW(upUserStat.getFansCount()));
    }

    public void showYellowState(boolean z) {
        if (z) {
            this.llVideo.setVisibility(0);
        } else {
            this.llVideo.setVisibility(8);
        }
    }
}
