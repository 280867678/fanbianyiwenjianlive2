package com.gen.p060mh.webapps;

import com.gen.p060mh.webapps.listener.IWebFragmentController;
import com.gen.p060mh.webapps.listener.JSResponseListener;

/* renamed from: com.gen.mh.webapps.Plugin */
public abstract class Plugin {
    public Executor executor;
    private String name;
    public IWebFragmentController webViewFragment;

    /* renamed from: com.gen.mh.webapps.Plugin$Executor */
    public interface Executor {
        void executeEvent(String str, Object obj, JSResponseListener jSResponseListener);
    }

    /* renamed from: com.gen.mh.webapps.Plugin$PluginCallback */
    public interface PluginCallback {
        void response(Object obj);
    }

    public void onHide() {
    }

    public void onShow() {
    }

    public abstract void process(String str, PluginCallback pluginCallback);

    public void ready() {
    }

    public void unload() {
    }

    protected Plugin(String str) {
        this.name = str;
    }

    public String getName() {
        return this.name;
    }

    /* access modifiers changed from: protected */
    public IWebFragmentController getWebViewFragment() {
        return this.webViewFragment;
    }

    /* access modifiers changed from: protected */
    public Executor getExecutor() {
        return this.executor;
    }
}
