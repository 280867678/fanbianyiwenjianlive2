package com.gen.mh.webapps;

import com.gen.mh.webapps.Plugin.PluginCallback;
import com.google.gson.Gson;

class WebViewFragment$JavascriptObject$1 implements PluginCallback {
    final /* synthetic */ WebViewFragment$JavascriptObject this$1;
    final /* synthetic */ String val$id;

    WebViewFragment$JavascriptObject$1(WebViewFragment$JavascriptObject webViewFragment$JavascriptObject, String str) {
        this.this$1 = webViewFragment$JavascriptObject;
        this.val$id = str;
    }

    public void response(Object obj) {
        this.this$1.this$0.handler.post(new WebViewFragment$JavascriptObject$1$1(this, new Gson().toJson(obj)));
    }
}
