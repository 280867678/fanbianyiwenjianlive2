package com.seven.movie.share.mvp.ui.fragment;

import android.graphics.Bitmap;
import android.net.Uri;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebChromeClient.FileChooserParams;
import android.webkit.WebView;
import androidx.annotation.RequiresApi;
import com.common.use.util.StringUtils;

class BaseWebViewFragment$1 extends WebChromeClient {
    final /* synthetic */ BaseWebViewFragment this$0;

    BaseWebViewFragment$1(BaseWebViewFragment baseWebViewFragment) {
        this.this$0 = baseWebViewFragment;
    }

    public void onReceivedTitle(WebView webView, String str) {
        super.onReceivedTitle(webView, str);
        if (this.this$0.isWebViewTitle() != null) {
            webView = this.this$0;
            if (webView.isShowTitleBar) {
                BaseWebViewFragment.access$000(webView).updateTitle(StringUtils.emptyString(str));
            }
        }
    }

    public void onReceivedIcon(WebView webView, Bitmap bitmap) {
        super.onReceivedIcon(webView, bitmap);
    }

    public void onProgressChanged(WebView webView, int i) {
        this.this$0.pbWebview.setVisibility(0);
        this.this$0.pbWebview.setProgress(i);
        if (i == 100) {
            this.this$0.pbWebview.setVisibility(8);
        }
    }

    public void openFileChooser(ValueCallback<Uri> valueCallback) {
        this.this$0.setUploadPic();
    }

    public void openFileChooser(ValueCallback valueCallback, String str) {
        this.this$0.setUploadPic();
    }

    public void openFileChooser(ValueCallback<Uri> valueCallback, String str, String str2) {
        this.this$0.setUploadPic();
    }

    @RequiresApi(api = 21)
    public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, FileChooserParams fileChooserParams) {
        BaseWebViewFragment.access$102(this.this$0, valueCallback);
        this.this$0.setUploadPic();
        return true;
    }
}
