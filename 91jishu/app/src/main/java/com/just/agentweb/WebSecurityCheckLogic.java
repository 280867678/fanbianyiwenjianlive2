package com.just.agentweb;

import android.webkit.WebView;
import com.just.agentweb.AgentWeb;
import p006b.p020d.C0926a;

/* loaded from: classes.dex */
public interface WebSecurityCheckLogic {
    void dealHoneyComb(WebView webView);

    void dealJsInterface(C0926a<String, Object> c0926a, AgentWeb.SecurityType securityType);
}
