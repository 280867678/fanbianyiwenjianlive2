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

/* renamed from: com.seven.movie.user.mvp.ui.activity.ShareAccessPrivilegeActivity_ViewBinding */
/* loaded from: classes6.dex */
public class ShareAccessPrivilegeActivity_ViewBinding implements Unbinder {
    private ShareAccessPrivilegeActivity target;
    private View view7f0b0227;
    private View view7f0b0229;
    private View view7f0b05da;

    @UiThread
    public ShareAccessPrivilegeActivity_ViewBinding(ShareAccessPrivilegeActivity shareAccessPrivilegeActivity) {
        this(shareAccessPrivilegeActivity, shareAccessPrivilegeActivity.getWindow().getDecorView());
    }

    @UiThread
    public ShareAccessPrivilegeActivity_ViewBinding(final ShareAccessPrivilegeActivity shareAccessPrivilegeActivity, View view) {
        this.target = shareAccessPrivilegeActivity;
        shareAccessPrivilegeActivity.sbUserTitle = (StatusBar) Utils.findRequiredViewAsType(view, C5749R.C5754id.sb_user_title, "field 'sbUserTitle'", StatusBar.class);
        shareAccessPrivilegeActivity.rivQr = (ImageView) Utils.findRequiredViewAsType(view, C5749R.C5754id.riv_qr, "field 'rivQr'", ImageView.class);
        shareAccessPrivilegeActivity.tvTipsInfo = (TextView) Utils.findRequiredViewAsType(view, C5749R.C5754id.tv_tips_info, "field 'tvTipsInfo'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, C5749R.C5754id.iv_user_save_qr, "field 'ivUserSaveQr' and method 'onClick'");
        shareAccessPrivilegeActivity.ivUserSaveQr = (ImageView) Utils.castView(findRequiredView, C5749R.C5754id.iv_user_save_qr, "field 'ivUserSaveQr'", ImageView.class);
        this.view7f0b0229 = findRequiredView;
        findRequiredView.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.ShareAccessPrivilegeActivity_ViewBinding.1
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                shareAccessPrivilegeActivity.onClick(view2);
            }
        });
        View findRequiredView2 = Utils.findRequiredView(view, C5749R.C5754id.iv_user_promotion_link, "field 'ivUserPromotionLink' and method 'onClick'");
        shareAccessPrivilegeActivity.ivUserPromotionLink = (ImageView) Utils.castView(findRequiredView2, C5749R.C5754id.iv_user_promotion_link, "field 'ivUserPromotionLink'", ImageView.class);
        this.view7f0b0227 = findRequiredView2;
        findRequiredView2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.ShareAccessPrivilegeActivity_ViewBinding.2
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                shareAccessPrivilegeActivity.onClick(view2);
            }
        });
        shareAccessPrivilegeActivity.llUserQr = (LinearLayout) Utils.findRequiredViewAsType(view, C5749R.C5754id.ll_user_qr, "field 'llUserQr'", LinearLayout.class);
        View findRequiredView3 = Utils.findRequiredView(view, C5749R.C5754id.tv_user_link, "field 'tvUserLink' and method 'onClick'");
        shareAccessPrivilegeActivity.tvUserLink = (TextView) Utils.castView(findRequiredView3, C5749R.C5754id.tv_user_link, "field 'tvUserLink'", TextView.class);
        this.view7f0b05da = findRequiredView3;
        findRequiredView3.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.ShareAccessPrivilegeActivity_ViewBinding.3
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                shareAccessPrivilegeActivity.onClick(view2);
            }
        });
        shareAccessPrivilegeActivity.tvTipsInfoThree = (TextView) Utils.findRequiredViewAsType(view, C5749R.C5754id.tv_tips_info_three, "field 'tvTipsInfoThree'", TextView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        ShareAccessPrivilegeActivity shareAccessPrivilegeActivity = this.target;
        if (shareAccessPrivilegeActivity != null) {
            this.target = null;
            shareAccessPrivilegeActivity.sbUserTitle = null;
            shareAccessPrivilegeActivity.rivQr = null;
            shareAccessPrivilegeActivity.tvTipsInfo = null;
            shareAccessPrivilegeActivity.ivUserSaveQr = null;
            shareAccessPrivilegeActivity.ivUserPromotionLink = null;
            shareAccessPrivilegeActivity.llUserQr = null;
            shareAccessPrivilegeActivity.tvUserLink = null;
            shareAccessPrivilegeActivity.tvTipsInfoThree = null;
            this.view7f0b0229.setOnClickListener(null);
            this.view7f0b0229 = null;
            this.view7f0b0227.setOnClickListener(null);
            this.view7f0b0227 = null;
            this.view7f0b05da.setOnClickListener(null);
            this.view7f0b05da = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
