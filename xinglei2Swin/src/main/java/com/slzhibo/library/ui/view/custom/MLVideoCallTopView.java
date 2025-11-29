package com.slzhibo.library.ui.view.custom;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import com.slzhibo.library.R;
import com.slzhibo.library.model.MLInviteInfoEntity;
import com.slzhibo.library.ui.interfaces.MLCommonCallback;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.RxViewUtils;

public class MLVideoCallTopView extends RelativeLayout {
    private String anchorId;
    private MLCommonCallback commonCallback;
    private ImageView ivAddFollow;
    private AppCompatImageView ivAvatar;
    private final Context mContext;
    private TextView tvStatusTips;
    private TextView tvUserName;
    private View view_top_shadow_bg;

    public MLVideoCallTopView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mContext = context;
        initView();
    }

    private void initView() {
        RelativeLayout.inflate(this.mContext, R.layout.fq_ml_include_video_call_top, this);
        this.ivAvatar = (AppCompatImageView) findViewById(R.id.iv_avatar);
        this.tvUserName = (TextView) findViewById(R.id.tv_name);
        this.tvStatusTips = (TextView) findViewById(R.id.tv_status_tips);
        this.ivAddFollow = (ImageView) findViewById(R.id.iv_add_follow);
        this.view_top_shadow_bg = findViewById(R.id.view_top_shadow_bg);
        RxViewUtils.getInstance().throttleFirst(this.ivAddFollow, 500, new -$$Lambda$MLVideoCallTopView$-rMDzTBcJsNyaygJGIvTMXKLBns());
    }

    public /* synthetic */ void lambda$initView$0$MLVideoCallTopView(Object obj) {
        obj = this.commonCallback;
        if (obj != null) {
            obj.onAttentionAnchorCallback(this.anchorId, this.ivAddFollow);
        }
    }

    public void initData(MLInviteInfoEntity mLInviteInfoEntity, int i) {
        initData(mLInviteInfoEntity, i, false);
    }

    public void initData(MLInviteInfoEntity mLInviteInfoEntity, int i, boolean z) {
        if (mLInviteInfoEntity != null) {
            int i2 = 0;
            this.view_top_shadow_bg.setVisibility(0);
            String str = mLInviteInfoEntity.inviterAvatar;
            CharSequence charSequence = mLInviteInfoEntity.inviterNickname;
            if (i == 1) {
                this.tvStatusTips.setText(R.string.fq_ml_call_in_tips);
                this.ivAddFollow.setVisibility(4);
                str = mLInviteInfoEntity.inviterAvatar;
                charSequence = mLInviteInfoEntity.inviterNickname;
                this.anchorId = mLInviteInfoEntity.inviterId;
            } else if (i == 2) {
                this.tvStatusTips.setText(R.string.fq_ml_call_out_tips);
                this.ivAddFollow.setVisibility(4);
                str = mLInviteInfoEntity.inviteeAvatar;
                charSequence = mLInviteInfoEntity.inviteeNickname;
                this.anchorId = mLInviteInfoEntity.inviteeId;
            }
            if (z) {
                this.view_top_shadow_bg.setVisibility(4);
                this.tvStatusTips.setText(R.string.fq_ml_call_ing_tips);
                i = this.ivAddFollow;
                if (mLInviteInfoEntity.isFollowFlag() != null) {
                    i2 = 4;
                }
                i.setVisibility(i2);
            }
            GlideUtils.loadRoundCornersImage(this.mContext, this.ivAvatar, str, true, R.drawable.fq_ic_placeholder_corners);
            this.tvUserName.setText(charSequence);
        }
    }

    public void setCommonCallback(MLCommonCallback mLCommonCallback) {
        this.commonCallback = mLCommonCallback;
    }
}
