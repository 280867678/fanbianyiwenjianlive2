package com.seven.movie.commonres.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;

/* loaded from: classes10.dex */
public class PromotionProgressView extends LinearLayout {
    private ProgressBar pbUser;
    private RelativeLayout rlMax;
    private RelativeLayout rlProgress;
    private RelativeLayout rlSeek;
    private TextView tvInvitationCount;
    private TextView tvMaxCount;
    private TextView tvMaxDesc;
    private TextView tvMoreAdd;
    private TextView tvVipDays;

    public PromotionProgressView(Context context) {
        this(context, null);
    }

    public PromotionProgressView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PromotionProgressView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater.from(context).inflate(C4053R.C4060layout.view_promotion_progress, this);
        initView();
    }

    private void initView() {
        this.rlProgress = (RelativeLayout) findViewById(C4053R.C4058id.rl_progress);
        this.pbUser = (ProgressBar) findViewById(C4053R.C4058id.pb_user);
        this.rlSeek = (RelativeLayout) findViewById(C4053R.C4058id.rl_seek);
        this.tvVipDays = (TextView) findViewById(C4053R.C4058id.tv_vip_days);
        this.tvInvitationCount = (TextView) findViewById(C4053R.C4058id.tv_invitation_count);
        this.rlMax = (RelativeLayout) findViewById(C4053R.C4058id.rl_max);
        this.tvMaxCount = (TextView) findViewById(C4053R.C4058id.tv_max_count);
        this.tvMoreAdd = (TextView) findViewById(C4053R.C4058id.tv_more_add);
        this.tvMaxDesc = (TextView) findViewById(C4053R.C4058id.tv_max_desc);
    }

    public void init() {
        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.seven.movie.commonres.view.PromotionProgressView.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                PromotionProgressView.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                PromotionProgressView.this.initData();
            }
        });
    }

    public void initData() {
        int width;
        SessionUser sessionUser = SessionManager.getDefault().getSessionUser();
        int carryOutPromoteNum = sessionUser.getCarryOutPromoteNum();
        int promoteNum1 = sessionUser.getPromoteNum1() * carryOutPromoteNum;
        if (carryOutPromoteNum >= sessionUser.getPromoteNum2()) {
            promoteNum1 += sessionUser.getPromoteNum3();
        }
        int promoteNum12 = (sessionUser.getPromoteNum1() * sessionUser.getPromoteNum2()) + sessionUser.getPromoteNum3();
        this.pbUser.setMax(sessionUser.getPromoteNum2());
        this.pbUser.setProgress(carryOutPromoteNum);
        String format = String.format(getContext().getString(C4053R.string.promotion_more_days), Integer.valueOf(promoteNum12));
        String format2 = String.format(getContext().getString(C4053R.string.promotion_max_desc), Integer.valueOf(promoteNum1));
        this.tvMoreAdd.setText(format);
        this.tvMaxDesc.setText(format2);
        this.tvMaxCount.setText(sessionUser.getPromoteNum2() + "人");
        this.tvInvitationCount.setText(carryOutPromoteNum + "人");
        this.tvVipDays.setText("已获得" + promoteNum1 + "天");
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.rlSeek.getLayoutParams();
        if (carryOutPromoteNum == 0) {
            this.tvMaxDesc.setVisibility(8);
            this.tvMoreAdd.setVisibility(0);
            this.rlMax.setVisibility(0);
            this.pbUser.setPadding(40, 0, 0, 0);
            layoutParams.removeRule(11);
            layoutParams.addRule(9, -1);
            layoutParams.leftMargin = 0;
            this.rlSeek.setLayoutParams(layoutParams);
        } else if (carryOutPromoteNum <= 0 || carryOutPromoteNum >= sessionUser.getPromoteNum2()) {
            this.tvMaxDesc.setVisibility(0);
            this.tvMoreAdd.setVisibility(8);
            this.rlMax.setVisibility(8);
            this.pbUser.setPadding(0, 0, 45, 0);
            layoutParams.removeRule(9);
            layoutParams.addRule(11, -1);
            this.rlSeek.setLayoutParams(layoutParams);
        } else {
            this.tvMaxDesc.setVisibility(8);
            this.tvMoreAdd.setVisibility(0);
            this.rlMax.setVisibility(0);
            this.pbUser.setPadding(0, 0, 0, 0);
            int width2 = this.pbUser.getWidth();
            float promoteNum2 = carryOutPromoteNum / sessionUser.getPromoteNum2();
            float f = width2;
            float width3 = (promoteNum2 * f) - (this.rlSeek.getWidth() * 0.5f);
            float width4 = ((this.rlMax.getWidth() * 2) + ((width - this.rlMax.getWidth()) * 0.5f)) - DeviceUtils.dpToPixel(getContext(), 4.0f);
            if (f - width3 < width4) {
                width3 = f - width4;
            }
            float f2 = 0.0f;
            if (width3 >= 0.0f) {
                f2 = width3;
            }
            layoutParams.leftMargin = (int) f2;
            this.rlSeek.setLayoutParams(layoutParams);
        }
    }
}
