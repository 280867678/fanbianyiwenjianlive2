package com.seven.movie.share.mvp.p103ui.fragment;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.seven.movie.share.C5497R;

/* renamed from: com.seven.movie.share.mvp.ui.fragment.ShareWebviewFragment_ViewBinding */
/* loaded from: classes3.dex */
public class ShareWebviewFragment_ViewBinding implements Unbinder {
    private ShareWebviewFragment target;
    private View view7f0b00f5;
    private View view7f0b02c1;

    @UiThread
    public ShareWebviewFragment_ViewBinding(final ShareWebviewFragment shareWebviewFragment, View view) {
        this.target = shareWebviewFragment;
        shareWebviewFragment.tvPromotion = (ImageView) Utils.findRequiredViewAsType(view, C5497R.C5502id.img_promotion, "field 'tvPromotion'", ImageView.class);
        View findRequiredView = Utils.findRequiredView(view, C5497R.C5502id.tv_download, "field 'tvDownload' and method 'onClick'");
        shareWebviewFragment.tvDownload = (TextView) Utils.castView(findRequiredView, C5497R.C5502id.tv_download, "field 'tvDownload'", TextView.class);
        this.view7f0b02c1 = findRequiredView;
        findRequiredView.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.share.mvp.ui.fragment.ShareWebviewFragment_ViewBinding.1
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                shareWebviewFragment.onClick(view2);
            }
        });
        shareWebviewFragment.rlPromotion = (RelativeLayout) Utils.findRequiredViewAsType(view, C5497R.C5502id.rl_promotion, "field 'rlPromotion'", RelativeLayout.class);
        View findRequiredView2 = Utils.findRequiredView(view, C5497R.C5502id.img_buy, "field 'imgBuy' and method 'onClick'");
        shareWebviewFragment.imgBuy = (ImageView) Utils.castView(findRequiredView2, C5497R.C5502id.img_buy, "field 'imgBuy'", ImageView.class);
        this.view7f0b00f5 = findRequiredView2;
        findRequiredView2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.share.mvp.ui.fragment.ShareWebviewFragment_ViewBinding.2
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                shareWebviewFragment.onClick(view2);
            }
        });
        shareWebviewFragment.mRlBottom = (RelativeLayout) Utils.findRequiredViewAsType(view, C5497R.C5502id.rl_bottom, "field 'mRlBottom'", RelativeLayout.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        ShareWebviewFragment shareWebviewFragment = this.target;
        if (shareWebviewFragment != null) {
            this.target = null;
            shareWebviewFragment.tvPromotion = null;
            shareWebviewFragment.tvDownload = null;
            shareWebviewFragment.rlPromotion = null;
            shareWebviewFragment.imgBuy = null;
            shareWebviewFragment.mRlBottom = null;
            this.view7f0b02c1.setOnClickListener(null);
            this.view7f0b02c1 = null;
            this.view7f0b00f5.setOnClickListener(null);
            this.view7f0b00f5 = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
