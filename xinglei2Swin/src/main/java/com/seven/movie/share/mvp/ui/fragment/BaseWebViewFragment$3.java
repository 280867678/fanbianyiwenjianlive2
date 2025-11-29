package com.seven.movie.share.mvp.ui.fragment;

import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.seven.movie.commonres.utils.PayIsInstallUtils;

class BaseWebViewFragment$3 extends WebViewClient {
    final /* synthetic */ BaseWebViewFragment this$0;

    BaseWebViewFragment$3(BaseWebViewFragment baseWebViewFragment) {
        this.this$0 = baseWebViewFragment;
    }

    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        if (str.startsWith("weixin://wap/pay?")) {
            if (PayIsInstallUtils.isWeixinAvilible(this.this$0.getActivity()) != null) {
                PayIsInstallUtils.weixinPay(this.this$0.getActivity(), str);
            } else {
                this.this$0.showMessage("未安装微信客户端");
            }
            return true;
        } else if (!str.startsWith("alipays://platformapi/startApp")) {
            return super.shouldOverrideUrlLoading(webView, str);
        } else {
            if (PayIsInstallUtils.checkAliPayInstalled(this.this$0.getActivity()) != null) {
                PayIsInstallUtils.aliPay(this.this$0.getActivity(), str);
            } else {
                this.this$0.showMessage("未安装支付宝客户端");
            }
            return true;
        }
    }
}
