package com.limit.cache.p348ui.fragment.game;

import android.app.Activity;
import android.os.Handler;
import android.webkit.WebView;
import com.just.agentweb.AgentWebUIControllerImplBase;
import p063c.p089d.p090a.p093l.C1474g;

/* renamed from: com.limit.cache.ui.fragment.game.d */
/* loaded from: classes.dex */
public class C5842d extends AgentWebUIControllerImplBase {

    /* renamed from: a */
    private Activity f23973a;

    public C5842d(Activity activity) {
        this.f23973a = activity;
    }

    @Override // com.just.agentweb.AgentWebUIControllerImplBase, com.just.agentweb.AbsAgentWebUIController
    public void onSelectItemsPrompt(WebView webView, String str, String[] strArr, Handler.Callback callback) {
        super.onSelectItemsPrompt(webView, str, strArr, callback);
    }

    @Override // com.just.agentweb.AgentWebUIControllerImplBase, com.just.agentweb.AbsAgentWebUIController
    public void onShowMessage(String str, String str2) {
        super.onShowMessage(str, str2);
        String str3 = this.TAG;
        C1474g.m21705d(str3, "message:" + str);
    }
}
