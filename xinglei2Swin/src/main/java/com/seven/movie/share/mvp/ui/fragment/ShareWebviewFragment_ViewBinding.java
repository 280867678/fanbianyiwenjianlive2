package com.seven.movie.share.mvp.ui.fragment;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.seven.movie.share.R;

public class ShareWebviewFragment_ViewBinding implements Unbinder {
    private ShareWebviewFragment target;
    private View view7f0b00f4;
    private View view7f0b02bb;

    @UiThread
    public ShareWebviewFragment_ViewBinding(final ShareWebviewFragment shareWebviewFragment, View view) {
        this.target = shareWebviewFragment;
        shareWebviewFragment.tvPromotion = (ImageView) Utils.findRequiredViewAsType(view, R.id.img_promotion, "field 'tvPromotion'", ImageView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_download, "field 'tvDownload' and method 'onClick'");
        shareWebviewFragment.tvDownload = (TextView) Utils.castView(findRequiredView, R.id.tv_download, "field 'tvDownload'", TextView.class);
        this.view7f0b02bb = findRequiredView;
        findRequiredView.setOnClickListener(new DebouncingOnClickListener() {
            public void doClick(View view) {
                shareWebviewFragment.onClick(view);
            }
        });
        shareWebviewFragment.rlPromotion = (RelativeLayout) Utils.findRequiredViewAsType(view, R.id.rl_promotion, "field 'rlPromotion'", RelativeLayout.class);
        findRequiredView = Utils.findRequiredView(view, R.id.img_buy, "field 'imgBuy' and method 'onClick'");
        shareWebviewFragment.imgBuy = (ImageView) Utils.castView(findRequiredView, R.id.img_buy, "field 'imgBuy'", ImageView.class);
        this.view7f0b00f4 = findRequiredView;
        findRequiredView.setOnClickListener(new DebouncingOnClickListener() {
            public void doClick(View view) {
                shareWebviewFragment.onClick(view);
            }
        });
        shareWebviewFragment.mRlBottom = (RelativeLayout) Utils.findRequiredViewAsType(view, R.id.rl_bottom, "field 'mRlBottom'", RelativeLayout.class);
    }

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
            this.view7f0b02bb.setOnClickListener(null);
            this.view7f0b02bb = null;
            this.view7f0b00f4.setOnClickListener(null);
            this.view7f0b00f4 = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
