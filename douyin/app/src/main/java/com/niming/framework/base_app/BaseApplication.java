package com.niming.framework.base_app;

import android.app.Application;
import android.content.Context;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.g1;
import com.github.anzewei.parallaxbacklayout.c;

/* loaded from: classes2.dex */
public class BaseApplication extends Application {
    private static Application p0;
    private c o0;

    public static Application a() {
        return p0;
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        if (this.o0 == null) {
            this.o0 = new b(context);
        }
        this.o0.a(context);
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        p0 = this;
        g1.a(this);
        ToastUtils.f().a(17, 0, 0);
        registerActivityLifecycleCallbacks(c.b());
        c cVar = this.o0;
        if (cVar != null) {
            cVar.a((Application) this);
        }
    }

    @Override // android.app.Application
    public void onTerminate() {
        super.onTerminate();
        c cVar = this.o0;
        if (cVar != null) {
            cVar.b(this);
        }
    }
}
