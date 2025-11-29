package com.seven.movie.home.mvp.p080ui.view;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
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
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.commonres.widget.avatar.AvatarView;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.home.C4540R;

/* renamed from: com.seven.movie.home.mvp.ui.view.UpItemView */
/* loaded from: classes11.dex */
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
        LayoutInflater.from(getContext()).inflate(C4540R.C4547layout.item_up_view, (ViewGroup) this, true);
        this.civActressAvatar = (AvatarView) findViewById(C4540R.C4545id.civ_actress_avatar);
        this.tvActressName = (TextView) findViewById(C4540R.C4545id.tv_actress_name);
        this.tvActressNum = (TextView) findViewById(C4540R.C4545id.tv_actress_movie_num);
        this.rllActressAttention = (RoundLinearLayout) findViewById(C4540R.C4545id.rll_actress_attention);
        this.ivActressAttention = (ImageView) findViewById(C4540R.C4545id.iv_actress_attention);
        this.tvActressAttention = (TextView) findViewById(C4540R.C4545id.tv_actress_attention);
        this.ivSign = (ImageView) findViewById(C4540R.C4545id.iv_sign);
    }

    public void bindData(final int i, int i2, final String str, final String str2, int i3, boolean z, boolean z2, final boolean z3, final Activity activity) {
        int i4 = 8;
        if (SessionManager.getDefault().getUserId() == i) {
            this.rllActressAttention.setVisibility(8);
        } else {
            this.rllActressAttention.setVisibility(0);
        }
        this.civActressAvatar.setAvatarUrl(StringUtils.emptyString(str));
        this.civActressAvatar.setUserType(i2);
        if (StringUtils.isNotEmpty(str2)) {
            this.tvActressName.setText(str2);
        } else {
            this.tvActressName.setText("");
        }
        this.tvActressNum.setText(i3 + "个粉丝");
        ImageView imageView = this.ivSign;
        if (z2) {
            i4 = 0;
        }
        imageView.setVisibility(i4);
        this.isAttention = z;
        if (z) {
            showAttentionView();
        } else {
            showNoAttentionView();
        }
        this.civActressAvatar.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.home.mvp.ui.view.UpItemView.1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                ShortAuthorRep shortAuthorRep = new ShortAuthorRep(str, i, str2);
                Bundle bundle = new Bundle();
                bundle.putParcelable(ApiConstant.DATA, shortAuthorRep);
                Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.LVideo.LVIDEO_UPINFO_ACTIVITY, bundle);
                if (z3) {
                    activity.finish();
                }
            }
        });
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
        this.rllActressAttention.getDelegate().setStrokeColor(ArmsUtils.getColor(getContext(), C4540R.C4543color.color_theme1));
        this.ivActressAttention.setImageResource(C4540R.mipmap.common_btn_ic_add);
        this.tvActressAttention.setText("关注");
        TextViewCompat.setTextAppearance(this.tvActressAttention, C4540R.C4548style.text_theme1_13_regular);
    }

    private void showAttentionView() {
        this.rllActressAttention.getDelegate().setStrokeColor(ArmsUtils.getColor(getContext(), C4540R.C4543color.color_ccc));
        this.ivActressAttention.setImageResource(C4540R.mipmap.common_btn_ic_hook);
        this.tvActressAttention.setText("已关注");
        TextViewCompat.setTextAppearance(this.tvActressAttention, C4540R.C4548style.text_cc_13_regular);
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
