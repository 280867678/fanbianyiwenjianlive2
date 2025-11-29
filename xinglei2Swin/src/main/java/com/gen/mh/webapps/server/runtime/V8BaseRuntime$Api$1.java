package com.gen.mh.webapps.server.runtime;

import com.gen.mh.webapps.Plugin.PluginCallback;
import com.google.gson.Gson;

class V8BaseRuntime$Api$1 implements PluginCallback {
    final /* synthetic */ V8BaseRuntime$Api this$1;
    final /* synthetic */ String val$id;

    V8BaseRuntime$Api$1(V8BaseRuntime$Api v8BaseRuntime$Api, String str) {
        this.this$1 = v8BaseRuntime$Api;
        this.val$id = str;
    }

    public void response(Object obj) {
        this.this$1.this$0.handler.post(new V8BaseRuntime$Api$1$1(this, new Gson().toJson(obj)));
    }
}
