package com.seven.movie.dialog.view;

import android.content.Context;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout.LayoutParams;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.common.use.util.StringUtils;
import com.flyco.roundview.RoundLinearLayout;
import com.jess.arms.utils.ArmsUtils;
import com.lxj.xpopup.impl.LoadingPopupView;
import com.seven.movie.commonres.R$anim;
import com.seven.movie.dialog.R;

public class LoadingView extends LoadingPopupView {
    private ImageView ivLoading;
    private String loadingTip;
    private RoundLinearLayout rllLoadingContainer;
    private TextView tvLoadingTip;

    public LoadingView(@NonNull Context context) {
        super(context);
    }

    public LoadingView(@NonNull Context context, @NonNull String str) {
        super(context);
        this.loadingTip = str;
    }

    protected int getImplLayoutId() {
        return R.layout.m_loading;
    }

    protected void init() {
        super.init();
        this.rllLoadingContainer = (RoundLinearLayout) findViewById(R.id.rll_loading_container);
        this.ivLoading = (ImageView) findViewById(R.id.iv_loading_img);
        this.tvLoadingTip = (TextView) findViewById(R.id.tv_loading_tip);
        LayoutParams layoutParams = (LayoutParams) this.rllLoadingContainer.getLayoutParams();
        if (StringUtils.isEmpty(this.loadingTip)) {
            layoutParams.height = ArmsUtils.dip2px(getContext(), 105.0f);
            layoutParams.width = ArmsUtils.dip2px(getContext(), 105.0f);
            this.tvLoadingTip.setVisibility(8);
        } else {
            layoutParams.height = ArmsUtils.dip2px(getContext(), 135.0f);
            layoutParams.width = ArmsUtils.dip2px(getContext(), 135.0f);
            this.tvLoadingTip.setVisibility(0);
            this.tvLoadingTip.setText(this.loadingTip);
        }
        this.rllLoadingContainer.setLayoutParams(layoutParams);
    }

    protected void onShow() {
        super.onShow();
        this.ivLoading.startAnimation(AnimationUtils.loadAnimation(getContext(), R$anim.dialog_rotate));
    }

    protected void onDismiss() {
        super.onDismiss();
        this.ivLoading.clearAnimation();
    }
}
