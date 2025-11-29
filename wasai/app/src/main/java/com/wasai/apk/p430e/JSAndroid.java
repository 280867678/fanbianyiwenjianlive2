package com.wasai.apk.p430e;

import android.app.Activity;
import android.webkit.JavascriptInterface;

/* renamed from: com.wasai.apk.e.b */
/* loaded from: classes2.dex */
public class JSAndroid {

    /* renamed from: a */
    private Activity f22320a;

    /* renamed from: b */
    private ConfigerManagner f22321b;

    public JSAndroid(Activity activity) {
        this.f22320a = activity;
    }

    @JavascriptInterface
    public void openAndroid(String str) {
        this.f22320a.finish();
    }

    @JavascriptInterface
    public void writeData(String str) {
        this.f22321b = ConfigerManagner.m4185a(this.f22320a);
        this.f22321b.m4183a("js", str);
    }

    @JavascriptInterface
    public String giveInformation(String str) {
        this.f22321b = ConfigerManagner.m4185a(this.f22320a);
        return this.f22321b.m4184a("js");
    }
}
