package com.slzhibo.library.ui.view.custom;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.blankj.utilcode.util.NetworkUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.model.LiveEndEntity;
import com.slzhibo.library.ui.view.widget.rxbinding2.widget.RxTextView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.DateUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.SoftKeyBoardListener;

public class AnchorLiveEndView extends LinearLayout {
    private AnchorGradeView anchorGradeView;
    private EditText etProblemDesc;
    private ImageView ivAvatar;
    private ImageView ivBadge;
    private ImageView ivGender;
    private final Context mContext;
    private OnLiveEndClosedListener onLiveEndClosedListener;
    private RelativeLayout rl_top_title_bg;
    private long startLiveTimeMillis = 0;
    private TextView tvEndText;
    private TextView tvEndTips;
    private TextView tvGold;
    private TextView tvNickName;
    private TextView tvPersonal;
    private TextView tvSubmit;
    private TextView tvTime;

    public interface OnLiveEndClosedListener {
        void onClosedListener();

        void onFeedbackSubmitListener(String str);
    }

    public AnchorLiveEndView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mContext = context;
        initView();
    }

    private void initView() {
        setOrientation(1);
        setBackground(new ColorDrawable(Color.parseColor("#CC000000")));
        LinearLayout.inflate(this.mContext, R.layout.fq_layout_anchor_live_end_view, this);
        this.ivAvatar = (ImageView) findViewById(R.id.iv_anchor_head);
        this.tvEndText = (TextView) findViewById(R.id.tv_live_end_text);
        this.tvEndTips = (TextView) findViewById(R.id.tv_live_end_tips);
        this.tvGold = (TextView) findViewById(R.id.tv_gold);
        this.tvPersonal = (TextView) findViewById(R.id.tv_personal);
        this.tvTime = (TextView) findViewById(R.id.tv_time);
        this.tvNickName = (TextView) findViewById(R.id.tv_nick_name);
        this.tvSubmit = (TextView) findViewById(R.id.tv_submit);
        this.etProblemDesc = (EditText) findViewById(R.id.et_problem_desc);
        this.ivGender = (ImageView) findViewById(R.id.iv_gender);
        this.ivBadge = (ImageView) findViewById(R.id.iv_badge);
        this.anchorGradeView = (AnchorGradeView) findViewById(R.id.anchor_grade_view);
        this.rl_top_title_bg = (RelativeLayout) findViewById(R.id.rl_top_title_bg);
        findViewById(R.id.iv_end_back).setOnClickListener(new -$$Lambda$AnchorLiveEndView$pVF-U5lM-wXp2_GEMUvj4bCH37w());
        findViewById(R.id.tv_home).setOnClickListener(new -$$Lambda$AnchorLiveEndView$Cios9Ke5dHXin2ZzoqyD_bnlGok());
        this.tvSubmit.setOnClickListener(new -$$Lambda$AnchorLiveEndView$6GTubdaGx4itg9Wu0xxL8ZR0vSY());
        RxTextView.textChanges(this.etProblemDesc).map(new AnchorLiveEndView$2(this)).subscribe(new AnchorLiveEndView$1(this));
        Context context = this.mContext;
        if (context instanceof Activity) {
            SoftKeyBoardListener.setListener((Activity) context, new AnchorLiveEndView$3(this));
        }
    }

    public /* synthetic */ void lambda$initView$0$AnchorLiveEndView(View view) {
        view = this.onLiveEndClosedListener;
        if (view != null) {
            view.onClosedListener();
        }
    }

    public /* synthetic */ void lambda$initView$1$AnchorLiveEndView(View view) {
        view = this.onLiveEndClosedListener;
        if (view != null) {
            view.onClosedListener();
        }
    }

    public /* synthetic */ void lambda$initView$2$AnchorLiveEndView(View view) {
        view = this.onLiveEndClosedListener;
        if (view != null) {
            view.onFeedbackSubmitListener(this.etProblemDesc.getText().toString().trim());
        }
    }

    public void initData(int i, long j, LiveEndEntity liveEndEntity) {
        if (liveEndEntity != null) {
            long currentTimeMillis;
            Context context = this.mContext;
            GlideUtils.loadAvatar(context, this.ivAvatar, liveEndEntity.avatar, 6, ContextCompat.getColor(context, R.color.fq_colorWhite));
            this.tvNickName.setText(liveEndEntity.nickname);
            this.anchorGradeView.initUserGrade(liveEndEntity.expGrade);
            this.ivBadge.setVisibility(AppUtils.isNobilityUser(liveEndEntity.nobilityType) ? 0 : 8);
            this.ivBadge.setImageResource(AppUtils.getNobilityBadgeMsgDrawableRes(liveEndEntity.nobilityType));
            if (AppUtils.getGenderRes(liveEndEntity.sex) != -1) {
                this.ivGender.setImageResource(AppUtils.getGenderRes(liveEndEntity.sex));
            }
            this.tvEndText.setText(R.string.fq_live_end);
            CharSequence charSequence = "0";
            if (i == 3) {
                this.tvEndTips.setText(!NetworkUtils.isConnected() ? getErrorTips(0) : getErrorTips(1));
                currentTimeMillis = System.currentTimeMillis() - j;
            } else {
                long string2long;
                if (i == 2) {
                    this.tvEndTips.setText(getErrorTips(2));
                    currentTimeMillis = NumberUtils.string2long(liveEndEntity.endTime);
                    string2long = NumberUtils.string2long(liveEndEntity.startTime);
                } else {
                    if (liveEndEntity.liveCount.equals(charSequence) != 0) {
                        this.tvEndTips.setText("");
                    } else {
                        this.tvEndTips.setText(this.mContext.getString(R.string.fq_text_start_live_count_tips, new Object[]{liveEndEntity.liveCount}));
                    }
                    currentTimeMillis = NumberUtils.string2long(liveEndEntity.endTime);
                    string2long = NumberUtils.string2long(liveEndEntity.startTime);
                }
                currentTimeMillis = (currentTimeMillis - string2long) * 1000;
            }
            i = DateUtils.stringForTime(currentTimeMillis);
            if (currentTimeMillis < 0) {
                i = charSequence;
            }
            if (TextUtils.isEmpty(liveEndEntity.maxPopularity) == null) {
                charSequence = AppUtils.formatOnlineUserCount(liveEndEntity.maxPopularity);
            }
            this.tvGold.setText(getLiveEndGoldStr(liveEndEntity.getAnchorIncomePrice()));
            this.tvPersonal.setText(charSequence);
            this.tvTime.setText(i);
        }
    }

    public void setOnLiveEndClosedListener(OnLiveEndClosedListener onLiveEndClosedListener) {
        this.onLiveEndClosedListener = onLiveEndClosedListener;
    }

    private String getLiveEndGoldStr(String str) {
        return TextUtils.equals("-1", str) ? this.mContext.getString(R.string.fq_acquiring) : str;
    }

    private String getErrorTips(int i) {
        return this.mContext.getResources().getStringArray(R.array.fq_anchor_live_end_error_tips)[i];
    }

    public long getStartLiveTimeMillis() {
        return this.startLiveTimeMillis;
    }

    public void setStartLiveTimeMillis(long j) {
        this.startLiveTimeMillis = j;
    }
}
