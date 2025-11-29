package com.seven.movie.home.mvp.ui.view;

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
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.home.R;
import de.hdodenhof.circleimageview.CircleImageView;

public class AvatarView extends FrameLayout {
    private CircleImageView civActressAvatar = ((CircleImageView) findViewById(R.id.civ_actress_avatar));
    private boolean isAttention;
    private ImageView ivActressAttention = ((ImageView) findViewById(R.id.iv_actress_attention));
    private RoundLinearLayout rllActressAttention = ((RoundLinearLayout) findViewById(R.id.rll_actress_attention));
    private TextView tvActressAttention = ((TextView) findViewById(R.id.tv_actress_attention));
    private TextView tvActressName = ((TextView) findViewById(R.id.tv_actress_name));
    private TextView tvActressNum = ((TextView) findViewById(R.id.tv_actress_movie_num));

    public AvatarView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        LayoutInflater.from(context).inflate(R.layout.item_avatar, this, true);
    }

    public void bindData(String str, String str2, int i, boolean z) {
        new HImageConfig(getContext()).loadImg(this.civActressAvatar, str, R.mipmap.air_img_avatar, true);
        if (StringUtils.isNotEmpty(str2) != null) {
            this.tvActressName.setText(str2);
        } else {
            this.tvActressName.setText("");
        }
        str = new StringBuilder();
        str.append(i);
        str.append("部作品");
        this.tvActressNum.setText(str.toString());
        this.isAttention = z;
        if (z) {
            showAttentionView();
        } else {
            showNoAttentionView();
        }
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
}
