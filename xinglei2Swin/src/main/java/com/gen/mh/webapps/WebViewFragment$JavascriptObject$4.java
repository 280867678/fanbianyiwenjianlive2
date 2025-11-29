package com.gen.mh.webapps;

import android.util.Base64;
import com.gen.mh.webapps.Plugin.PluginCallback;
import com.google.gson.Gson;
import java.util.concurrent.atomic.AtomicBoolean;

class WebViewFragment$JavascriptObject$4 implements PluginCallback {
    boolean called = null;
    final /* synthetic */ WebViewFragment$JavascriptObject this$1;
    final /* synthetic */ AtomicBoolean val$complete;
    final /* synthetic */ StringBuilder val$sb;

    WebViewFragment$JavascriptObject$4(WebViewFragment$JavascriptObject webViewFragment$JavascriptObject, StringBuilder stringBuilder, AtomicBoolean atomicBoolean) {
        this.this$1 = webViewFragment$JavascriptObject;
        this.val$sb = stringBuilder;
        this.val$complete = atomicBoolean;
    }

    public void response(Object obj) {
        this.called = true;
        this.val$sb.append(Base64.encodeToString(new Gson().toJson(obj).getBytes(), 0));
        synchronized (this.val$complete) {
            this.val$complete.set(true);
            this.val$complete.notify();
        }
    }

    protected void finalize() throws Throwable {
        if (!this.called) {
            response(null);
        }
        super.finalize();
    }
}
