package com.niming.framework.base_app;

import android.app.Application;
import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.niming.framework.base_app.b */
/* loaded from: classes2.dex */
public class AppDelegate implements AppLifecycles {

    /* renamed from: a */
    private Application f26532a;

    /* renamed from: b */
    private List<ConfigModule> f26533b;

    /* renamed from: c */
    private List<AppLifecycles> f26534c = new ArrayList();

    /* renamed from: d */
    private List<Application.ActivityLifecycleCallbacks> f26535d = new ArrayList();

    public AppDelegate(Context context) {
        this.f26533b = new C4748g(context).m9705a();
        for (ConfigModule eVar : this.f26533b) {
            eVar.injectAppLifecycle(context, this.f26534c);
            eVar.injectActivityLifecycle(context, this.f26535d);
        }
    }

    @Override // com.niming.framework.base_app.AppLifecycles
    /* renamed from: a */
    public void mo9708a(Context context) {
        for (AppLifecycles cVar : this.f26534c) {
            cVar.mo9708a(context);
        }
    }

    @Override // com.niming.framework.base_app.AppLifecycles
    /* renamed from: a */
    public void mo9709a(Application application) {
        this.f26532a = application;
        this.f26532a.registerActivityLifecycleCallbacks(new ActivityLifecyclesImpl());
        for (AppLifecycles cVar : this.f26534c) {
            cVar.mo9709a(this.f26532a);
        }
        for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : this.f26535d) {
            this.f26532a.registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
        }
    }

    @Override // com.niming.framework.base_app.AppLifecycles
    /* renamed from: b */
    public void mo9707b(Application application) {
        List<AppLifecycles> list = this.f26534c;
        if (list != null && list.size() > 0) {
            for (AppLifecycles cVar : this.f26534c) {
                cVar.mo9707b(this.f26532a);
            }
        }
        List<Application.ActivityLifecycleCallbacks> list2 = this.f26535d;
        if (list2 != null && list2.size() > 0) {
            for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : this.f26535d) {
                this.f26532a.unregisterActivityLifecycleCallbacks(activityLifecycleCallbacks);
            }
        }
        this.f26535d = null;
        this.f26534c = null;
        this.f26532a = null;
    }
}
