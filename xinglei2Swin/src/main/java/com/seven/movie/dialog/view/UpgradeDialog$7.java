package com.seven.movie.dialog.view;

import android.net.http.SslError;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonres.utils.PayIsInstallUtils;
import com.seven.movie.commonres.utils.WebViewUtils;

class UpgradeDialog$7 extends WebViewClient {
    final /* synthetic */ UpgradeDialog this$0;

    UpgradeDialog$7(UpgradeDialog upgradeDialog) {
        this.this$0 = upgradeDialog;
    }

    public void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
        super.doUpdateVisitedHistory(webView, str, z);
    }

    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        sslErrorHandler.proceed();
    }

    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        if (str.startsWith("weixin://wap/pay?")) {
            if (PayIsInstallUtils.isWeixinAvilible(UpgradeDialog.access$100(this.this$0)) != null) {
                PayIsInstallUtils.weixinPay(AppManager.getAppManager().getTopActivity(), str);
            } else {
                ToastUtils.showShort("未安装微信客户端");
            }
            return true;
        } else if (str.startsWith("alipays://platformapi/startApp")) {
            if (PayIsInstallUtils.checkAliPayInstalled(UpgradeDialog.access$100(this.this$0)) != null) {
                PayIsInstallUtils.aliPay(AppManager.getAppManager().getTopActivity(), str);
            } else {
                ToastUtils.showShort("未安装支付宝客户端");
            }
            return true;
        } else {
            if (!str.startsWith("http")) {
                if (!str.startsWith("https")) {
                    return super.shouldOverrideUrlLoading(webView, str);
                }
            }
            WebViewUtils.startWebViewActivity(this.this$0.getContext(), StringUtils.emptyString(str), "链接地址错误");
            return true;
        }
    }
}
