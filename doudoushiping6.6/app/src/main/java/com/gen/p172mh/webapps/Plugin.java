package com.gen.p172mh.webapps;

import com.gen.p172mh.webapps.listener.IWebFragmentController;
import com.gen.p172mh.webapps.listener.JSResponseListener;

/* renamed from: com.gen.mh.webapps.Plugin */
/* loaded from: classes4.dex */
public abstract class Plugin {
    public AbstractC5680a executor;
    private String name;
    public IWebFragmentController webViewFragment;

    /* renamed from: com.gen.mh.webapps.Plugin$a */
    /* loaded from: classes4.dex */
    public interface AbstractC5680a {
        void executeEvent(String str, Object obj, JSResponseListener jSResponseListener);
    }

    /* renamed from: com.gen.mh.webapps.Plugin$b */
    /* loaded from: classes4.dex */
    public interface AbstractC5681b {
        void response(Object obj);
    }

    public void onHide() {
    }

    public void onShow() {
    }

    public abstract void process(String str, AbstractC5681b bVar);

    public void ready() {
    }

    public void unload() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Plugin(String str) {
        this.name = str;
    }

    public String getName() {
        return this.name;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public IWebFragmentController getWebViewFragment() {
        return this.webViewFragment;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC5680a getExecutor() {
        return this.executor;
    }
}
