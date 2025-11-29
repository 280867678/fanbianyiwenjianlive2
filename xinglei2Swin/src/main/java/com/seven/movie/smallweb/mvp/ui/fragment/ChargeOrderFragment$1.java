package com.seven.movie.smallweb.mvp.ui.fragment;

import android.view.View.OnClickListener;
import com.gen.mh.webapps.WebViewLaunchFragment;
import com.seven.movie.smallweb.mvp.model.entity.ApiCallBack;

class ChargeOrderFragment$1 implements ApiCallBack {
    final /* synthetic */ ChargeOrderFragment this$0;

    ChargeOrderFragment$1(ChargeOrderFragment chargeOrderFragment) {
        this.this$0 = chargeOrderFragment;
    }

    public void onClose() {
        this.this$0.close();
    }

    public void onExchange() {
        WebViewLaunchFragment webViewLaunchFragment = this.this$0;
        OnClickListener onClickListener = webViewLaunchFragment.onQuotaClickListener;
        if (onClickListener != null) {
            onClickListener.onClick(webViewLaunchFragment.getContentView());
        }
    }
}
