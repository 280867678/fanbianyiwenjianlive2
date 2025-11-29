package com.google.android.gms.internal.consent_sdk;

import android.annotation.TargetApi;
import android.os.Build;
import android.webkit.WebView;
import androidx.annotation.GuardedBy;

/* loaded from: classes6.dex */
public class zzch {
    @GuardedBy("WebViewUtil.class")
    public static Boolean zza;

    @TargetApi(19)
    public static boolean zza(WebView webView) {
        boolean booleanValue;
        synchronized (zzch.class) {
            if (zza == null) {
                try {
                    webView.evaluateJavascript("(function(){})()", null);
                    zza = Boolean.TRUE;
                } catch (IllegalStateException unused) {
                    zza = Boolean.FALSE;
                }
            }
            booleanValue = zza.booleanValue();
        }
        return booleanValue;
    }

    @TargetApi(19)
    public static void zza(WebView webView, String str) {
        if (Build.VERSION.SDK_INT < 19 || !zza(webView)) {
            String valueOf = String.valueOf(str);
            webView.loadUrl(valueOf.length() != 0 ? "javascript:".concat(valueOf) : new String("javascript:"));
            return;
        }
        webView.evaluateJavascript(str, null);
    }
}
