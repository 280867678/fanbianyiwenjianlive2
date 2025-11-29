package com.niming.framework.base_app;

import android.app.Application;
import android.content.Context;
import com.blankj.utilcode.util.C1973bg;
import com.blankj.utilcode.util.ToastUtils;
import com.github.anzewei.parallaxbacklayout.ParallaxHelper;

/* loaded from: classes2.dex */
public class BaseApplication extends Application {

    /* renamed from: b */
    private static Application f28740b;

    /* renamed from: a */
    private AppLifecycles f28741a;

    /* renamed from: a */
    public static Application m12094a() {
        return f28740b;
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        if (this.f28741a == null) {
            this.f28741a = new AppDelegate(context);
        }
        this.f28741a.mo12091a(context);
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        f28740b = this;
        C1973bg.m29991a(this);
        ToastUtils.m30062a(17, 0, 0);
        registerActivityLifecycleCallbacks(ParallaxHelper.m26509a());
        AppLifecycles cVar = this.f28741a;
        if (cVar != null) {
            cVar.mo12092a((Application) this);
        }
    }

    @Override // android.app.Application
    public void onTerminate() {
        super.onTerminate();
        AppLifecycles cVar = this.f28741a;
        if (cVar != null) {
            cVar.mo12090b(this);
        }
    }
}
