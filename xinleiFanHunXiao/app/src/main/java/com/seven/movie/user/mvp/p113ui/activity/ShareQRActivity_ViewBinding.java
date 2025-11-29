package com.seven.movie.user.mvp.p113ui.activity;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.seven.movie.commonres.widget.StatusBar;
import com.seven.movie.user.C5749R;

/* renamed from: com.seven.movie.user.mvp.ui.activity.ShareQRActivity_ViewBinding */
/* loaded from: classes6.dex */
public class ShareQRActivity_ViewBinding implements Unbinder {
    private ShareQRActivity target;
    private View view7f0b05e5;
    private View view7f0b05ec;

    @UiThread
    public ShareQRActivity_ViewBinding(ShareQRActivity shareQRActivity) {
        this(shareQRActivity, shareQRActivity.getWindow().getDecorView());
    }

    @UiThread
    public ShareQRActivity_ViewBinding(final ShareQRActivity shareQRActivity, View view) {
        this.target = shareQRActivity;
        shareQRActivity.ivUserQr = (ImageView) Utils.findRequiredViewAsType(view, C5749R.C5754id.iv_user_qr, "field 'ivUserQr'", ImageView.class);
        shareQRActivity.tvUserDownload = (TextView) Utils.findRequiredViewAsType(view, C5749R.C5754id.tv_user_download, "field 'tvUserDownload'", TextView.class);
        shareQRActivity.tvUserLink = (TextView) Utils.findRequiredViewAsType(view, C5749R.C5754id.tv_user_link, "field 'tvUserLink'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, C5749R.C5754id.tv_user_save_qr, "field 'tvUserSaveQr' and method 'onClick'");
        shareQRActivity.tvUserSaveQr = (TextView) Utils.castView(findRequiredView, C5749R.C5754id.tv_user_save_qr, "field 'tvUserSaveQr'", TextView.class);
        this.view7f0b05ec = findRequiredView;
        findRequiredView.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.ShareQRActivity_ViewBinding.1
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                shareQRActivity.onClick(view2);
            }
        });
        View findRequiredView2 = Utils.findRequiredView(view, C5749R.C5754id.tv_user_promotion_link, "field 'tvUserPromotionLink' and method 'onClick'");
        shareQRActivity.tvUserPromotionLink = (TextView) Utils.castView(findRequiredView2, C5749R.C5754id.tv_user_promotion_link, "field 'tvUserPromotionLink'", TextView.class);
        this.view7f0b05e5 = findRequiredView2;
        findRequiredView2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.ShareQRActivity_ViewBinding.2
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                shareQRActivity.onClick(view2);
            }
        });
        shareQRActivity.mLlUserQr = (LinearLayout) Utils.findRequiredViewAsType(view, C5749R.C5754id.ll_user_qr, "field 'mLlUserQr'", LinearLayout.class);
        shareQRActivity.mSbUserTitle = (StatusBar) Utils.findRequiredViewAsType(view, C5749R.C5754id.sb_user_title, "field 'mSbUserTitle'", StatusBar.class);
        shareQRActivity.mTvMoney = (TextView) Utils.findRequiredViewAsType(view, C5749R.C5754id.tv_money, "field 'mTvMoney'", TextView.class);
        shareQRActivity.mTvName = (TextView) Utils.findRequiredViewAsType(view, C5749R.C5754id.tv_name, "field 'mTvName'", TextView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        ShareQRActivity shareQRActivity = this.target;
        if (shareQRActivity != null) {
            this.target = null;
            shareQRActivity.ivUserQr = null;
            shareQRActivity.tvUserDownload = null;
            shareQRActivity.tvUserLink = null;
            shareQRActivity.tvUserSaveQr = null;
            shareQRActivity.tvUserPromotionLink = null;
            shareQRActivity.mLlUserQr = null;
            shareQRActivity.mSbUserTitle = null;
            shareQRActivity.mTvMoney = null;
            shareQRActivity.mTvName = null;
            this.view7f0b05ec.setOnClickListener(null);
            this.view7f0b05ec = null;
            this.view7f0b05e5.setOnClickListener(null);
            this.view7f0b05e5 = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
