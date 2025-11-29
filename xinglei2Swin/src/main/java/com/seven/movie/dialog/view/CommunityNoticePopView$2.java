package com.seven.movie.dialog.view;

import android.net.http.SslError;
import android.os.Bundle;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.common.use.util.StringUtils;
import com.seven.movie.commonres.utils.HLWurlUtils;
import com.seven.movie.commonres.utils.WebViewUtils;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;

class CommunityNoticePopView$2 extends WebViewClient {
    final /* synthetic */ CommunityNoticePopView this$0;

    CommunityNoticePopView$2(CommunityNoticePopView communityNoticePopView) {
        this.this$0 = communityNoticePopView;
    }

    public void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
        super.doUpdateVisitedHistory(webView, str, z);
    }

    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        sslErrorHandler.proceed();
    }

    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        if (!str.startsWith("http")) {
            if (!str.startsWith("https")) {
                return super.shouldOverrideUrlLoading(webView, str);
            }
        }
        if (CommunityNoticePopView.access$000(this.this$0) != null) {
            String str2 = "链接地址错误";
            if (CommunityNoticePopView.access$100(this.this$0) != null) {
                WebViewUtils.startWebViewActivity(this.this$0.getContext(), StringUtils.emptyString(str), str2);
            } else {
                WebViewUtils.startNoParamsWebViewActivity(this.this$0.getContext(), StringUtils.emptyString(str), str2);
            }
        } else {
            webView = new Bundle();
            webView.putString(ApiConstant.WEB_URL, str);
            if (CommunityNoticePopView.access$100(this.this$0) != null) {
                webView.putSerializable(ApiConstant.PARAMETER_MAP, HLWurlUtils.getParameterMap());
            }
            Utils.navigation(CommunityNoticePopView.access$200(this.this$0), RouterHub.SHARE_NORMAL_ACTIVITY_WEB, webView);
        }
        this.this$0.dismiss();
        if (CommunityNoticePopView.access$300(this.this$0) != null) {
            CommunityNoticePopView.access$300(this.this$0).onClick();
        }
        return true;
    }
}
