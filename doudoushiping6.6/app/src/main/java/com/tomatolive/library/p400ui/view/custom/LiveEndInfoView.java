package com.tomatolive.library.p400ui.view.custom;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.content.ContextCompat;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.model.AnchorEntity;
import com.tomatolive.library.model.LiveEndEntity;
import com.tomatolive.library.utils.AppUtils;
import com.tomatolive.library.utils.DateUtils;
import com.tomatolive.library.utils.GlideUtils;
import com.tomatolive.library.utils.NumberUtils;
import com.tomatolive.library.utils.SysConfigInfoManager;
import com.tomatolive.library.utils.SystemUtils;

/* renamed from: com.tomatolive.library.ui.view.custom.LiveEndInfoView */
/* loaded from: classes5.dex */
public class LiveEndInfoView extends RelativeLayout implements View.OnClickListener {
    private AnchorEntity anchorEntity;
    private Context mContext;
    private ImageView mHeadImg;
    private LiveEndClickListener mLiveEndClickListener;
    private TextView mTvAttention;
    private TextView mTvId;
    private TextView mTvLastEndTime;
    private TextView mTvLiveTime;
    private TextView mTvWatchNum;
    private TextView tvHomepage;
    private TextView tvLivePre;
    private UserNickNameGradeView userNickNameGradeView;

    /* renamed from: com.tomatolive.library.ui.view.custom.LiveEndInfoView$LiveEndClickListener */
    /* loaded from: classes5.dex */
    public interface LiveEndClickListener {
        void onAttentionClick(View view);

        void onGoHomeClick();

        void onNavBackClick();
    }

    public LiveEndInfoView(Context context, @AbstractC0209ag AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mContext = context;
        initView();
    }

    private void initView() {
        int i = 0;
        setPadding(0, (int) SystemUtils.dp2px(26.0f), 0, 0);
        setBackground(new ColorDrawable(Color.parseColor("#B3000000")));
        inflate(this.mContext, C14375R.C14379layout.fq_live_end_cover, this);
        this.mHeadImg = (ImageView) findViewById(C14375R.C14378id.iv_anchor_head);
        this.userNickNameGradeView = (UserNickNameGradeView) findViewById(C14375R.C14378id.user_nickname);
        this.mTvId = (TextView) findViewById(C14375R.C14378id.tv_anchor_id);
        this.mTvAttention = (TextView) findViewById(C14375R.C14378id.tv_attention_anchor);
        this.mTvLastEndTime = (TextView) findViewById(C14375R.C14378id.tv_live_end_tips);
        this.mTvWatchNum = (TextView) findViewById(C14375R.C14378id.tv_personal);
        this.mTvLiveTime = (TextView) findViewById(C14375R.C14378id.tv_time);
        this.tvLivePre = (TextView) findViewById(C14375R.C14378id.tv_live_pre);
        this.tvHomepage = (TextView) findViewById(C14375R.C14378id.tv_homepage);
        this.mTvAttention.setOnClickListener(this);
        this.tvHomepage.setOnClickListener(this);
        findViewById(C14375R.C14378id.tv_home).setOnClickListener(this);
        findViewById(C14375R.C14378id.iv_end_back).setOnClickListener(this);
        TextView textView = this.tvHomepage;
        if (!SysConfigInfoManager.getInstance().isEnableAnchorHomepage()) {
            i = 8;
        }
        textView.setVisibility(i);
    }

    public void initData(LiveEndEntity liveEndEntity) {
        int i;
        Context context;
        if (liveEndEntity != null) {
            this.anchorEntity = new AnchorEntity();
            this.anchorEntity.userId = liveEndEntity.userId;
            this.anchorEntity.avatar = liveEndEntity.avatar;
            this.anchorEntity.nickname = liveEndEntity.nickname;
            this.anchorEntity.sex = liveEndEntity.sex;
            this.anchorEntity.expGrade = liveEndEntity.expGrade;
            this.anchorEntity.role = liveEndEntity.role;
            this.anchorEntity.guardType = liveEndEntity.guardType;
            this.anchorEntity.nobilityType = liveEndEntity.nobilityType;
            this.anchorEntity.openId = liveEndEntity.openId;
            this.anchorEntity.appId = liveEndEntity.appId;
            this.userNickNameGradeView.initAnchorData(liveEndEntity.nickname, C14375R.color.fq_colorWhite, liveEndEntity.sex, liveEndEntity.expGrade, liveEndEntity.nobilityType);
            setHeadImg(liveEndEntity.avatar);
            setTvLastEndTime(liveEndEntity.startTime);
            setTvWatchNum(TextUtils.isEmpty(liveEndEntity.maxPopularity) ? "0" : AppUtils.formatOnlineUserCount(liveEndEntity.maxPopularity));
            setTvLiveTime(liveEndEntity.startTime, liveEndEntity.endTime);
            setTvId(liveEndEntity.liveId);
            TextView textView = this.mTvAttention;
            if (liveEndEntity.isAttention()) {
                context = this.mContext;
                i = C14375R.string.fq_home_btn_attention_yes;
            } else {
                context = this.mContext;
                i = C14375R.string.fq_home_attention;
            }
            textView.setText(context.getString(i));
            this.mTvAttention.setSelected(liveEndEntity.isAttention());
            if (!TextUtils.isEmpty(liveEndEntity.herald)) {
                this.tvLivePre.setVisibility(0);
                this.tvLivePre.setText(this.mContext.getString(C14375R.string.fq_anchor_live_end_pre_notice_tips, DateUtils.getShortTime(NumberUtils.string2long(liveEndEntity.publishTime) * 1000), liveEndEntity.herald));
                return;
            }
            this.tvLivePre.setVisibility(8);
        }
    }

    private void setTvId(String str) {
        this.mTvId.setText(this.mContext.getString(C14375R.string.fq_live_room_id, str));
    }

    private void setTvLastEndTime(String str) {
        this.mTvLastEndTime.setText(this.mContext.getString(C14375R.string.fq_last_live_state_time, DateUtils.getStartLiveTime(str)));
    }

    private void setTvWatchNum(String str) {
        this.mTvWatchNum.setText(str);
    }

    private void setTvLiveTime(String str, String str2) {
        long string2long = NumberUtils.string2long(str2) - NumberUtils.string2long(str);
        String stringForTime = DateUtils.stringForTime(1000 * string2long);
        if (string2long < 0) {
            stringForTime = "00:00";
        }
        this.mTvLiveTime.setText(stringForTime);
    }

    public void setTvAttentionText(boolean z) {
        int i;
        Context context;
        TextView textView = this.mTvAttention;
        if (z) {
            context = this.mContext;
            i = C14375R.string.fq_home_btn_attention_yes;
        } else {
            context = this.mContext;
            i = C14375R.string.fq_home_attention;
        }
        textView.setText(context.getString(i));
        this.mTvAttention.setSelected(z);
    }

    private void setHeadImg(String str) {
        Context context = this.mContext;
        GlideUtils.loadAvatar(context, this.mHeadImg, str, 6, ContextCompat.getColor(context, C14375R.color.fq_colorWhite));
    }

    public void setLiveEndClickListener(LiveEndClickListener liveEndClickListener) {
        this.mLiveEndClickListener = liveEndClickListener;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        LiveEndClickListener liveEndClickListener;
        LiveEndClickListener liveEndClickListener2;
        LiveEndClickListener liveEndClickListener3;
        int id = view.getId();
        if (id == C14375R.C14378id.tv_home && (liveEndClickListener3 = this.mLiveEndClickListener) != null) {
            liveEndClickListener3.onNavBackClick();
        }
        if (id == C14375R.C14378id.iv_end_back && (liveEndClickListener2 = this.mLiveEndClickListener) != null) {
            liveEndClickListener2.onGoHomeClick();
        }
        if (id == C14375R.C14378id.tv_attention_anchor && (liveEndClickListener = this.mLiveEndClickListener) != null) {
            liveEndClickListener.onAttentionClick(view);
        }
        if (id == C14375R.C14378id.tv_homepage) {
            AppUtils.onUserHomepageListener(this.mContext, this.anchorEntity);
        }
    }
}
