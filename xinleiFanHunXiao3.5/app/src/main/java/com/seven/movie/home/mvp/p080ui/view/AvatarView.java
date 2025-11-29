package com.seven.movie.home.mvp.p080ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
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
import com.seven.movie.home.C4541R;
import de.hdodenhof.circleimageview.CircleImageView;

/* renamed from: com.seven.movie.home.mvp.ui.view.AvatarView */
/* loaded from: classes12.dex */
public class AvatarView extends FrameLayout {
    private boolean isAttention;
    private CircleImageView civActressAvatar = (CircleImageView) findViewById(C4541R.C4546id.civ_actress_avatar);
    private TextView tvActressName = (TextView) findViewById(C4541R.C4546id.tv_actress_name);
    private TextView tvActressNum = (TextView) findViewById(C4541R.C4546id.tv_actress_movie_num);
    private RoundLinearLayout rllActressAttention = (RoundLinearLayout) findViewById(C4541R.C4546id.rll_actress_attention);
    private ImageView ivActressAttention = (ImageView) findViewById(C4541R.C4546id.iv_actress_attention);
    private TextView tvActressAttention = (TextView) findViewById(C4541R.C4546id.tv_actress_attention);

    public AvatarView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        LayoutInflater.from(context).inflate(C4541R.C4548layout.item_avatar, (ViewGroup) this, true);
    }

    public void bindData(String str, String str2, int i, boolean z) {
        new HImageConfig(getContext()).loadImg((ImageView) this.civActressAvatar, str, C4541R.mipmap.air_img_avatar, true);
        if (StringUtils.isNotEmpty(str2)) {
            this.tvActressName.setText(str2);
        } else {
            this.tvActressName.setText("");
        }
        this.tvActressNum.setText(i + "部作品");
        this.isAttention = z;
        if (z) {
            showAttentionView();
        } else {
            showNoAttentionView();
        }
    }

    public void attentionActress() {
        this.isAttention = !this.isAttention;
        if (this.isAttention) {
            showAttentionView();
        } else {
            showNoAttentionView();
        }
    }

    private void showNoAttentionView() {
        this.rllActressAttention.getDelegate().setStrokeColor(ArmsUtils.getColor(getContext(), C4541R.C4544color.color_theme1));
        this.ivActressAttention.setImageResource(C4541R.mipmap.common_btn_ic_add);
        this.tvActressAttention.setText("关注");
        TextViewCompat.setTextAppearance(this.tvActressAttention, C4541R.C4549style.text_theme1_13_regular);
    }

    private void showAttentionView() {
        this.rllActressAttention.getDelegate().setStrokeColor(ArmsUtils.getColor(getContext(), C4541R.C4544color.color_ccc));
        this.ivActressAttention.setImageResource(C4541R.mipmap.common_btn_ic_hook);
        this.tvActressAttention.setText("已关注");
        TextViewCompat.setTextAppearance(this.tvActressAttention, C4541R.C4549style.text_cc_13_regular);
    }

    public void onAttentionClick(HOnClickListener hOnClickListener) {
        if (hOnClickListener != null) {
            this.rllActressAttention.setOnClickListener(hOnClickListener);
        }
    }
}
