package com.limit.cache.p342ui.fragment.p345t0;

import android.app.Activity;
import android.os.Handler;
import android.webkit.WebView;
import com.just.agentweb.AgentWebUIControllerImplBase;
import p063c.p089d.p090a.p093l.C1459g;

/* renamed from: com.limit.cache.ui.fragment.t0.d */
/* loaded from: classes.dex */
public class C5727d extends AgentWebUIControllerImplBase {

    /* renamed from: a */
    private Activity f23686a;

    public C5727d(Activity activity) {
        this.f23686a = activity;
    }

    @Override // com.just.agentweb.AgentWebUIControllerImplBase, com.just.agentweb.AbsAgentWebUIController
    public void onSelectItemsPrompt(WebView webView, String str, String[] strArr, Handler.Callback callback) {
        super.onSelectItemsPrompt(webView, str, strArr, callback);
    }

    @Override // com.just.agentweb.AgentWebUIControllerImplBase, com.just.agentweb.AbsAgentWebUIController
    public void onShowMessage(String str, String str2) {
        super.onShowMessage(str, str2);
        String str3 = this.TAG;
        C1459g.m20684d(str3, "message:" + str);
    }
}
