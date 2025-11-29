package com.niming.framework.base_app;

import android.app.Application;
import android.content.Context;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.Utils;

/* loaded from: classes2.dex */
public class BaseApplication extends Application {

    /* renamed from: b */
    private static Application f26530b;

    /* renamed from: a */
    private AppLifecycles f26531a;

    /* renamed from: a */
    public static Application m9711a() {
        return f26530b;
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        if (this.f26531a == null) {
            this.f26531a = new AppDelegate(context);
        }
        this.f26531a.mo9708a(context);
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        f26530b = this;
        Utils.m27423a((Application) this);
        ToastUtils.m26603a(17, 0, 0);
        AppLifecycles cVar = this.f26531a;
        if (cVar != null) {
            cVar.mo9709a((Application) this);
        }
    }

    @Override // android.app.Application
    public void onTerminate() {
        super.onTerminate();
        AppLifecycles cVar = this.f26531a;
        if (cVar != null) {
            cVar.mo9707b(this);
        }
    }
}
