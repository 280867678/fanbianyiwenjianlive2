package com.seven.movie.home.mvp.ui.view;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.TextViewCompat;
import com.common.use.delayclick.HOnClickListener;
import com.common.use.util.StringUtils;
import com.flyco.roundview.RoundLinearLayout;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.commonres.widget.avatar.AvatarView;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.home.R;

public class UpItemView extends FrameLayout {
    private AvatarView civActressAvatar;
    private boolean isAttention;
    private ImageView ivActressAttention;
    private ImageView ivSign;
    private RoundLinearLayout rllActressAttention;
    private TextView tvActressAttention;
    private TextView tvActressName;
    private TextView tvActressNum;

    public UpItemView(@NonNull Context context) {
        super(context);
        initView();
    }

    public UpItemView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        initView();
    }

    private void initView() {
        LayoutInflater.from(getContext()).inflate(R.layout.item_up_view, this, true);
        this.civActressAvatar = (AvatarView) findViewById(R.id.civ_actress_avatar);
        this.tvActressName = (TextView) findViewById(R.id.tv_actress_name);
        this.tvActressNum = (TextView) findViewById(R.id.tv_actress_movie_num);
        this.rllActressAttention = (RoundLinearLayout) findViewById(R.id.rll_actress_attention);
        this.ivActressAttention = (ImageView) findViewById(R.id.iv_actress_attention);
        this.tvActressAttention = (TextView) findViewById(R.id.tv_actress_attention);
        this.ivSign = (ImageView) findViewById(R.id.iv_sign);
    }

    public void bindData(int i, int i2, String str, String str2, int i3, boolean z, boolean z2, boolean z3, Activity activity) {
        UpItemView upItemView = this;
        boolean z4 = z;
        int i4 = 8;
        if (SessionManager.getDefault().getUserId() == i) {
            upItemView.rllActressAttention.setVisibility(8);
        } else {
            upItemView.rllActressAttention.setVisibility(0);
        }
        upItemView.civActressAvatar.setAvatarUrl(StringUtils.emptyString(str));
        int i5 = i2;
        upItemView.civActressAvatar.setUserType(i2);
        String str3;
        if (StringUtils.isNotEmpty(str2)) {
            str3 = str2;
            upItemView.tvActressName.setText(str2);
        } else {
            str3 = str2;
            upItemView.tvActressName.setText("");
        }
        StringBuilder stringBuilder = new StringBuilder();
        int i6 = i3;
        stringBuilder.append(i3);
        stringBuilder.append("个粉丝");
        upItemView.tvActressNum.setText(stringBuilder.toString());
        ImageView imageView = upItemView.ivSign;
        if (z2) {
            i4 = 0;
        }
        imageView.setVisibility(i4);
        upItemView.isAttention = z4;
        if (z4) {
            showAttentionView();
        } else {
            showNoAttentionView();
        }
        upItemView.civActressAvatar.setOnClickListener(new UpItemView$1(this, str, i, str2, z3, activity));
    }

    public void attentionActress() {
        this.isAttention ^= 1;
        if (this.isAttention) {
            showAttentionView();
        } else {
            showNoAttentionView();
        }
    }

    private void showNoAttentionView() {
        this.rllActressAttention.getDelegate().setStrokeColor(ArmsUtils.getColor(getContext(), R.color.color_theme1));
        this.ivActressAttention.setImageResource(R.mipmap.common_btn_ic_add);
        this.tvActressAttention.setText("关注");
        TextViewCompat.setTextAppearance(this.tvActressAttention, R.style.text_theme1_13_regular);
    }

    private void showAttentionView() {
        this.rllActressAttention.getDelegate().setStrokeColor(ArmsUtils.getColor(getContext(), R.color.color_ccc));
        this.ivActressAttention.setImageResource(R.mipmap.common_btn_ic_hook);
        this.tvActressAttention.setText("已关注");
        TextViewCompat.setTextAppearance(this.tvActressAttention, R.style.text_cc_13_regular);
    }

    public void onAttentionClick(HOnClickListener hOnClickListener) {
        if (hOnClickListener != null) {
            this.rllActressAttention.setOnClickListener(hOnClickListener);
        }
    }

    public boolean isAttention() {
        return this.isAttention;
    }
}
