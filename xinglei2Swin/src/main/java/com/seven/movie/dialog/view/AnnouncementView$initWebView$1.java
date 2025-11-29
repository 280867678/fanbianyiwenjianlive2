package com.seven.movie.dialog.view;

import android.net.http.SslError;
import android.os.Bundle;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.common.use.util.StringUtils;
import com.seven.movie.commonres.utils.WebViewUtils;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u001c\u0010\n\u001a\u00020\u000b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016¨\u0006\u000e"}, d2 = {"com/seven/movie/dialog/view/AnnouncementView$initWebView$1", "Landroid/webkit/WebViewClient;", "onReceivedSslError", "", "view", "Landroid/webkit/WebView;", "handler", "Landroid/webkit/SslErrorHandler;", "error", "Landroid/net/http/SslError;", "shouldOverrideUrlLoading", "", "url", "", "module_dialog_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class AnnouncementView$initWebView$1 extends WebViewClient {
    final /* synthetic */ AnnouncementView this$0;

    AnnouncementView$initWebView$1(AnnouncementView announcementView) {
        this.this$0 = announcementView;
    }

    public void onReceivedSslError(@Nullable WebView webView, @Nullable SslErrorHandler sslErrorHandler, @Nullable SslError sslError) {
        if (sslErrorHandler != null) {
            sslErrorHandler.proceed();
        }
    }

    public boolean shouldOverrideUrlLoading(@Nullable WebView webView, @Nullable String str) {
        Intrinsics.checkNotNull(str);
        if (!StringsKt.startsWith$default(str, "http", false, 2, null)) {
            if (!StringsKt.startsWith$default(str, "https", false, 2, null)) {
                return super.shouldOverrideUrlLoading(webView, str);
            }
        }
        if (this.this$0.isOutLink() != null) {
            WebViewUtils.startWebViewActivity(this.this$0.getContext(), StringUtils.emptyString(str), "链接地址错误");
            this.this$0.dismiss();
        } else {
            webView = new Bundle();
            webView.putString(ApiConstant.WEB_URL, str);
            webView.putSerializable(ApiConstant.PARAMETER_MAP, new HashMap());
            Utils.navigation(this.this$0.getContext(), RouterHub.SHARE_NORMAL_ACTIVITY_WEB, webView);
        }
        return true;
    }
}
