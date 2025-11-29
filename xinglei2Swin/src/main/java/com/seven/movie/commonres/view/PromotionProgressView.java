package com.seven.movie.commonres.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewTreeObserver.OnGlobalLayoutListener;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.RelativeLayout.LayoutParams;
import android.widget.TextView;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.R$layout;
import com.seven.movie.commonres.R$string;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;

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
        LayoutInflater.from(context).inflate(R$layout.view_promotion_progress, this);
        initView();
    }

    private void initView() {
        this.rlProgress = (RelativeLayout) findViewById(R$id.rl_progress);
        this.pbUser = (ProgressBar) findViewById(R$id.pb_user);
        this.rlSeek = (RelativeLayout) findViewById(R$id.rl_seek);
        this.tvVipDays = (TextView) findViewById(R$id.tv_vip_days);
        this.tvInvitationCount = (TextView) findViewById(R$id.tv_invitation_count);
        this.rlMax = (RelativeLayout) findViewById(R$id.rl_max);
        this.tvMaxCount = (TextView) findViewById(R$id.tv_max_count);
        this.tvMoreAdd = (TextView) findViewById(R$id.tv_more_add);
        this.tvMaxDesc = (TextView) findViewById(R$id.tv_max_desc);
    }

    public void init() {
        getViewTreeObserver().addOnGlobalLayoutListener(new OnGlobalLayoutListener() {
            public void onGlobalLayout() {
                PromotionProgressView.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                PromotionProgressView.this.initData();
            }
        });
    }

    public void initData() {
        SessionUser sessionUser = SessionManager.getDefault().getSessionUser();
        int carryOutPromoteNum = sessionUser.getCarryOutPromoteNum();
        int promoteNum1 = sessionUser.getPromoteNum1() * carryOutPromoteNum;
        if (carryOutPromoteNum >= sessionUser.getPromoteNum2()) {
            promoteNum1 += sessionUser.getPromoteNum3();
        }
        int promoteNum12 = (sessionUser.getPromoteNum1() * sessionUser.getPromoteNum2()) + sessionUser.getPromoteNum3();
        this.pbUser.setMax(sessionUser.getPromoteNum2());
        this.pbUser.setProgress(carryOutPromoteNum);
        CharSequence format = String.format(getContext().getString(R$string.promotion_more_days), new Object[]{Integer.valueOf(promoteNum12)});
        CharSequence format2 = String.format(getContext().getString(R$string.promotion_max_desc), new Object[]{Integer.valueOf(promoteNum1)});
        this.tvMoreAdd.setText(format);
        this.tvMaxDesc.setText(format2);
        TextView textView = this.tvMaxCount;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(sessionUser.getPromoteNum2());
        String str = "人";
        stringBuilder.append(str);
        textView.setText(stringBuilder.toString());
        textView = this.tvInvitationCount;
        stringBuilder = new StringBuilder();
        stringBuilder.append(carryOutPromoteNum);
        stringBuilder.append(str);
        textView.setText(stringBuilder.toString());
        textView = this.tvVipDays;
        stringBuilder = new StringBuilder();
        stringBuilder.append("已获得");
        stringBuilder.append(promoteNum1);
        stringBuilder.append("天");
        textView.setText(stringBuilder.toString());
        LayoutParams layoutParams = (LayoutParams) this.rlSeek.getLayoutParams();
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
            promoteNum12 = this.pbUser.getWidth();
            int width = this.rlSeek.getWidth();
            float promoteNum2 = ((float) carryOutPromoteNum) / ((float) sessionUser.getPromoteNum2());
            float f = (float) promoteNum12;
            promoteNum2 = (promoteNum2 * f) - (((float) width) * 0.5f);
            float width2 = (((float) (this.rlMax.getWidth() * 2)) + (((float) (width - this.rlMax.getWidth())) * 0.5f)) - DeviceUtils.dpToPixel(getContext(), 4.0f);
            if (f - promoteNum2 < width2) {
                promoteNum2 = f - width2;
            }
            f = 0.0f;
            if (promoteNum2 >= 0.0f) {
                f = promoteNum2;
            }
            layoutParams.leftMargin = (int) f;
            this.rlSeek.setLayoutParams(layoutParams);
        }
    }
}
