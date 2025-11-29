package com.gg.ssp.ui.widget.browse;

import android.webkit.DownloadListener;
import android.webkit.URLUtil;

/* compiled from: BridgeWebView */
class c implements DownloadListener {
    final /* synthetic */ BridgeWebView a;

    c(BridgeWebView bridgeWebView) {
        this.a = bridgeWebView;
    }

    public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
        String guessFileName = URLUtil.guessFileName(str, str3, str4);
        if (BridgeWebView.a(this.a) != null) {
            BridgeWebView.a(this.a).a(str, guessFileName, str4, j, str3, str2);
        }
    }
}
