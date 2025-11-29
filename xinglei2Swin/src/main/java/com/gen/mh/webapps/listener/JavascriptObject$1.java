package com.gen.mh.webapps.listener;

import com.gen.mh.webapps.Plugin.PluginCallback;
import com.google.gson.Gson;

class JavascriptObject$1 implements PluginCallback {
    final /* synthetic */ JavascriptObject this$0;
    final /* synthetic */ String val$id;

    JavascriptObject$1(JavascriptObject javascriptObject, String str) {
        this.this$0 = javascriptObject;
        this.val$id = str;
    }

    public void response(Object obj) {
        this.this$0.webFragmentController.getHandler().post(new JavascriptObject$1$1(this, new Gson().toJson(obj)));
    }
}
