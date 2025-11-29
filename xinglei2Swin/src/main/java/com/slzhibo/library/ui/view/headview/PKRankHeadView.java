package com.slzhibo.library.ui.view.headview;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.ui.interfaces.OnUserCardCallback;
import com.slzhibo.library.ui.view.custom.UserGradeView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.StringUtils;
import com.slzhibo.library.utils.UserInfoManager;
import java.util.List;
import org.apache.commons.cli.HelpFormatter;

public class PKRankHeadView extends LinearLayout {
    private List<AnchorEntity> anchorList;
    private FrameLayout flSexGradeBg_1;
    private FrameLayout flSexGradeBg_2;
    private FrameLayout flSexGradeBg_3;
    private UserGradeView gradeView_1;
    private UserGradeView gradeView_2;
    private UserGradeView gradeView_3;
    private ImageView ivAvatar_1;
    private ImageView ivAvatar_2;
    private ImageView ivAvatar_3;
    private ImageView ivBadge_1;
    private ImageView ivBadge_2;
    private ImageView ivBadge_3;
    private ImageView ivGender_1;
    private ImageView ivGender_2;
    private ImageView ivGender_3;
    private ImageView iv_guard_1;
    private ImageView iv_guard_2;
    private ImageView iv_guard_3;
    private LinearLayout llGradeBg_1;
    private LinearLayout llGradeBg_2;
    private LinearLayout llGradeBg_3;
    private LinearLayout llMysteryBg_1;
    private LinearLayout llMysteryBg_2;
    private LinearLayout llMysteryBg_3;
    private OnUserCardCallback onUserCardCallback;
    private TextView tvContribution_1;
    private TextView tvContribution_2;
    private TextView tvContribution_3;
    private TextView tvMysteryMe_1;
    private TextView tvMysteryMe_2;
    private TextView tvMysteryMe_3;
    private TextView tvNickName_1;
    private TextView tvNickName_2;
    private TextView tvNickName_3;

    public PKRankHeadView(Context context) {
        super(context);
        initView(context);
    }

    public PKRankHeadView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        initView(context);
    }

    private void initView(Context context) {
        LinearLayout.inflate(context, R.layout.fq_layout_head_view_pk_rank, this);
        this.ivAvatar_1 = (ImageView) findViewById(R.id.iv_avatar_1);
        this.tvNickName_1 = (TextView) findViewById(R.id.tv_nick_name_1);
        this.llMysteryBg_1 = (LinearLayout) findViewById(R.id.ll_mystery_bg_1);
        this.tvMysteryMe_1 = (TextView) findViewById(R.id.tv_mystery_me_1);
        this.ivGender_1 = (ImageView) findViewById(R.id.iv_gender_1);
        this.gradeView_1 = (UserGradeView) findViewById(R.id.grade_view_1);
        this.ivBadge_1 = (ImageView) findViewById(R.id.iv_badge_1);
        this.iv_guard_1 = (ImageView) findViewById(R.id.iv_guard_1);
        this.flSexGradeBg_1 = (FrameLayout) findViewById(R.id.fl_sex_grade_bg_1);
        this.llGradeBg_1 = (LinearLayout) findViewById(R.id.ll_grade_bg_1);
        this.tvContribution_1 = (TextView) findViewById(R.id.tv_contribution_1);
        this.ivAvatar_2 = (ImageView) findViewById(R.id.iv_avatar_2);
        this.tvNickName_2 = (TextView) findViewById(R.id.tv_nick_name_2);
        this.llMysteryBg_2 = (LinearLayout) findViewById(R.id.ll_mystery_bg_2);
        this.tvMysteryMe_2 = (TextView) findViewById(R.id.tv_mystery_me_2);
        this.ivGender_2 = (ImageView) findViewById(R.id.iv_gender_2);
        this.gradeView_2 = (UserGradeView) findViewById(R.id.grade_view_2);
        this.ivBadge_2 = (ImageView) findViewById(R.id.iv_badge_2);
        this.iv_guard_2 = (ImageView) findViewById(R.id.iv_guard_2);
        this.flSexGradeBg_2 = (FrameLayout) findViewById(R.id.fl_sex_grade_bg_2);
        this.llGradeBg_2 = (LinearLayout) findViewById(R.id.ll_grade_bg_2);
        this.tvContribution_2 = (TextView) findViewById(R.id.tv_contribution_2);
        this.ivAvatar_3 = (ImageView) findViewById(R.id.iv_avatar_3);
        this.tvNickName_3 = (TextView) findViewById(R.id.tv_nick_name_3);
        this.llMysteryBg_3 = (LinearLayout) findViewById(R.id.ll_mystery_bg_3);
        this.tvMysteryMe_3 = (TextView) findViewById(R.id.tv_mystery_me_3);
        this.ivGender_3 = (ImageView) findViewById(R.id.iv_gender_3);
        this.gradeView_3 = (UserGradeView) findViewById(R.id.grade_view_3);
        this.ivBadge_3 = (ImageView) findViewById(R.id.iv_badge_3);
        this.iv_guard_3 = (ImageView) findViewById(R.id.iv_guard_3);
        this.flSexGradeBg_3 = (FrameLayout) findViewById(R.id.fl_sex_grade_bg_3);
        this.llGradeBg_3 = (LinearLayout) findViewById(R.id.ll_grade_bg_3);
        this.tvContribution_3 = (TextView) findViewById(R.id.tv_contribution_3);
        this.ivAvatar_1.setOnClickListener(new -$$Lambda$PKRankHeadView$0odk9gkQ0nSRWlGckMvPW2yOSGc());
        this.ivAvatar_2.setOnClickListener(new -$$Lambda$PKRankHeadView$KjunJbDx_RZEmUmf2N4xFWZ7Wnc());
        this.ivAvatar_3.setOnClickListener(new -$$Lambda$PKRankHeadView$KqhSnNllFF8OScFFlzM7whr9cvA());
    }

    public /* synthetic */ void lambda$initView$0$PKRankHeadView(View view) {
        view = this.anchorList;
        if (view != null && view.size() >= 1) {
            view = this.onUserCardCallback;
            if (view != null) {
                view.onAnchorItemClickListener((AnchorEntity) this.anchorList.get(0));
            }
        }
    }

    public /* synthetic */ void lambda$initView$1$PKRankHeadView(View view) {
        view = this.anchorList;
        if (view != null && view.size() >= 2) {
            view = this.onUserCardCallback;
            if (view != null) {
                view.onAnchorItemClickListener((AnchorEntity) this.anchorList.get(1));
            }
        }
    }

    public /* synthetic */ void lambda$initView$2$PKRankHeadView(View view) {
        view = this.anchorList;
        if (view != null && view.size() >= 3) {
            view = this.onUserCardCallback;
            if (view != null) {
                view.onAnchorItemClickListener((AnchorEntity) this.anchorList.get(2));
            }
        }
    }

    public void initData(List<AnchorEntity> list) {
        List<AnchorEntity> list2 = list;
        this.anchorList = list2;
        if (list2 != null) {
            if (!list.isEmpty()) {
                if (list.size() >= 3) {
                    updateItemData(r13.ivAvatar_1, r13.tvNickName_1, r13.llMysteryBg_1, r13.tvMysteryMe_1, r13.ivGender_1, r13.ivBadge_1, r13.gradeView_1, r13.flSexGradeBg_1, r13.llGradeBg_1, r13.tvContribution_1, r13.iv_guard_1, (AnchorEntity) list2.get(0));
                    updateItemData(r13.ivAvatar_2, r13.tvNickName_2, r13.llMysteryBg_2, r13.tvMysteryMe_2, r13.ivGender_2, r13.ivBadge_2, r13.gradeView_2, r13.flSexGradeBg_2, r13.llGradeBg_2, r13.tvContribution_2, r13.iv_guard_2, (AnchorEntity) list2.get(1));
                    updateItemData(r13.ivAvatar_3, r13.tvNickName_3, r13.llMysteryBg_3, r13.tvMysteryMe_3, r13.ivGender_3, r13.ivBadge_3, r13.gradeView_3, r13.flSexGradeBg_3, r13.llGradeBg_3, r13.tvContribution_3, r13.iv_guard_3, (AnchorEntity) list2.get(2));
                    return;
                } else if (list.size() >= 2) {
                    updateItemData(r13.ivAvatar_1, r13.tvNickName_1, r13.llMysteryBg_1, r13.tvMysteryMe_1, r13.ivGender_1, r13.ivBadge_1, r13.gradeView_1, r13.flSexGradeBg_1, r13.llGradeBg_1, r13.tvContribution_1, r13.iv_guard_1, (AnchorEntity) list2.get(0));
                    updateItemData(r13.ivAvatar_2, r13.tvNickName_2, r13.llMysteryBg_2, r13.tvMysteryMe_2, r13.ivGender_2, r13.ivBadge_2, r13.gradeView_2, r13.flSexGradeBg_2, r13.llGradeBg_2, r13.tvContribution_2, r13.iv_guard_2, (AnchorEntity) list2.get(1));
                    updateItemData(r13.ivAvatar_3, r13.tvNickName_3, r13.llMysteryBg_3, r13.tvMysteryMe_3, r13.ivGender_3, r13.ivBadge_3, r13.gradeView_3, r13.flSexGradeBg_3, r13.llGradeBg_3, r13.tvContribution_3, r13.iv_guard_3, null);
                    return;
                } else {
                    updateItemData(r13.ivAvatar_1, r13.tvNickName_1, r13.llMysteryBg_1, r13.tvMysteryMe_1, r13.ivGender_1, r13.ivBadge_1, r13.gradeView_1, r13.flSexGradeBg_1, r13.llGradeBg_1, r13.tvContribution_1, r13.iv_guard_1, (AnchorEntity) list2.get(0));
                    updateItemData(r13.ivAvatar_2, r13.tvNickName_2, r13.llMysteryBg_2, r13.tvMysteryMe_2, r13.ivGender_2, r13.ivBadge_2, r13.gradeView_2, r13.flSexGradeBg_2, r13.llGradeBg_2, r13.tvContribution_2, r13.iv_guard_2, null);
                    updateItemData(r13.ivAvatar_3, r13.tvNickName_3, r13.llMysteryBg_3, r13.tvMysteryMe_3, r13.ivGender_3, r13.ivBadge_3, r13.gradeView_3, r13.flSexGradeBg_3, r13.llGradeBg_3, r13.tvContribution_3, r13.iv_guard_3, null);
                    return;
                }
            }
        }
        updateItemData(r13.ivAvatar_1, r13.tvNickName_1, r13.llMysteryBg_1, r13.tvMysteryMe_1, r13.ivGender_1, r13.ivBadge_1, r13.gradeView_1, r13.flSexGradeBg_1, r13.llGradeBg_1, r13.tvContribution_1, r13.iv_guard_1, null);
        updateItemData(r13.ivAvatar_2, r13.tvNickName_2, r13.llMysteryBg_2, r13.tvMysteryMe_2, r13.ivGender_2, r13.ivBadge_2, r13.gradeView_2, r13.flSexGradeBg_2, r13.llGradeBg_2, r13.tvContribution_2, r13.iv_guard_2, null);
        updateItemData(r13.ivAvatar_3, r13.tvNickName_3, r13.llMysteryBg_3, r13.tvMysteryMe_3, r13.ivGender_3, r13.ivBadge_3, r13.gradeView_3, r13.flSexGradeBg_3, r13.llGradeBg_3, r13.tvContribution_3, r13.iv_guard_3, null);
    }

    public OnUserCardCallback getOnUserCardCallback() {
        return this.onUserCardCallback;
    }

    public void setOnUserCardCallback(OnUserCardCallback onUserCardCallback) {
        this.onUserCardCallback = onUserCardCallback;
    }

    private void updateItemData(ImageView imageView, TextView textView, LinearLayout linearLayout, TextView textView2, ImageView imageView2, ImageView imageView3, UserGradeView userGradeView, FrameLayout frameLayout, LinearLayout linearLayout2, TextView textView3, ImageView imageView4, AnchorEntity anchorEntity) {
        if (anchorEntity == null) {
            imageView.setImageResource(R.drawable.fq_ic_pk_rank_sofa);
            textView.setText(HelpFormatter.DEFAULT_OPT_PREFIX);
            frameLayout.setVisibility(4);
            textView3.setVisibility(4);
            return;
        }
        frameLayout.setVisibility(0);
        textView3.setVisibility(0);
        int i = 8;
        if (anchorEntity.isRankHideBoolean() != null) {
            linearLayout2.setVisibility(8);
            linearLayout.setVisibility(0);
            imageView.setImageResource(R.drawable.fq_ic_nobility_top_stealth);
            if (TextUtils.equals(anchorEntity.userId, UserInfoManager.getInstance().getUserId()) != null) {
                i = 0;
            }
            textView2.setVisibility(i);
            textView.setText(R.string.fq_mystery_man);
            textView3.setText(getContext().getString(R.string.fq_sl_money_reward, new Object[]{anchorEntity.fp}));
            return;
        }
        linearLayout2.setVisibility(0);
        linearLayout.setVisibility(8);
        textView.setText(StringUtils.formatStrLen(anchorEntity.name, 7));
        GlideUtils.loadAvatar(getContext(), imageView, anchorEntity.avatar);
        userGradeView.initUserGrade(anchorEntity.expGrade);
        imageView2.setImageResource(AppUtils.getGenderRes(anchorEntity.sex));
        imageView3.setVisibility(AppUtils.isNobilityUser(anchorEntity.nobilityType) != null ? null : 8);
        imageView3.setImageResource(AppUtils.getNobilityBadgeMsgDrawableRes(anchorEntity.nobilityType));
        if (AppUtils.isGuardUser(NumberUtils.string2int(anchorEntity.guardType)) != null) {
            i = 0;
        }
        imageView4.setVisibility(i);
        imageView4.setImageResource(AppUtils.isYearGuard(anchorEntity.guardType) != null ? R.drawable.fq_ic_live_msg_year_guard_big : R.drawable.fq_ic_live_msg_mouth_guard_big);
        textView3.setText(getContext().getString(R.string.fq_sl_money_reward, new Object[]{anchorEntity.fp}));
    }
}
