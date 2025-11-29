package com.gen.mh.webapps;

/* loaded from: classes.dex */
public abstract class Plugin {
    WebViewFragment a;
    private String b;

    /* loaded from: classes.dex */
    public interface a {
        void a(Object obj);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Plugin(String str) {
        this.b = str;
    }

    public String getName() {
        return this.b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public WebViewFragment getWebViewFragment() {
        return this.a;
    }

    public abstract void process(String str, a aVar);

    public void ready() {
    }

    public void unload() {
    }
}
