package com.just.agentweb;

import android.webkit.WebView;
import com.just.agentweb.AgentWeb;
import p006b.p020d.C0908a;

/* loaded from: classes.dex */
public interface WebSecurityCheckLogic {
    void dealHoneyComb(WebView webView);

    void dealJsInterface(C0908a<String, Object> c0908a, AgentWeb.SecurityType securityType);
}
