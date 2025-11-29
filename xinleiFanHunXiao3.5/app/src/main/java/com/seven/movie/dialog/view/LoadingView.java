package com.seven.movie.dialog.view;

import android.content.Context;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.common.use.util.StringUtils;
import com.flyco.roundview.RoundLinearLayout;
import com.jess.arms.utils.ArmsUtils;
import com.lxj.xpopup.impl.LoadingPopupView;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.dialog.C4417R;

/* loaded from: classes11.dex */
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

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.impl.LoadingPopupView, com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return C4417R.C4424layout.m_loading;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void init() {
        super.init();
        this.rllLoadingContainer = (RoundLinearLayout) findViewById(C4417R.C4422id.rll_loading_container);
        this.ivLoading = (ImageView) findViewById(C4417R.C4422id.iv_loading_img);
        this.tvLoadingTip = (TextView) findViewById(C4417R.C4422id.tv_loading_tip);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.rllLoadingContainer.getLayoutParams();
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

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void onShow() {
        super.onShow();
        this.ivLoading.startAnimation(AnimationUtils.loadAnimation(getContext(), C4053R.C4054anim.dialog_rotate));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void onDismiss() {
        super.onDismiss();
        this.ivLoading.clearAnimation();
    }
}
