package com.niming.framework.base_app;

import android.app.Application;
import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.niming.framework.base_app.b */
/* loaded from: classes2.dex */
public class AppDelegate implements AppLifecycles {

    /* renamed from: a */
    private Application f28742a;

    /* renamed from: b */
    private List<ConfigModule> f28743b;

    /* renamed from: c */
    private List<AppLifecycles> f28744c = new ArrayList();

    /* renamed from: d */
    private List<Application.ActivityLifecycleCallbacks> f28745d = new ArrayList();

    public AppDelegate(Context context) {
        this.f28743b = new C5146g(context).m12088a();
        for (ConfigModule eVar : this.f28743b) {
            eVar.injectAppLifecycle(context, this.f28744c);
            eVar.injectActivityLifecycle(context, this.f28745d);
        }
    }

    @Override // com.niming.framework.base_app.AppLifecycles
    /* renamed from: a */
    public void mo12091a(Context context) {
        for (AppLifecycles cVar : this.f28744c) {
            cVar.mo12091a(context);
        }
    }

    @Override // com.niming.framework.base_app.AppLifecycles
    /* renamed from: a */
    public void mo12092a(Application application) {
        this.f28742a = application;
        this.f28742a.registerActivityLifecycleCallbacks(new ActivityLifecyclesImpl());
        for (AppLifecycles cVar : this.f28744c) {
            cVar.mo12092a(this.f28742a);
        }
        for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : this.f28745d) {
            this.f28742a.registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
        }
    }

    @Override // com.niming.framework.base_app.AppLifecycles
    /* renamed from: b */
    public void mo12090b(Application application) {
        List<AppLifecycles> list = this.f28744c;
        if (list != null && list.size() > 0) {
            for (AppLifecycles cVar : this.f28744c) {
                cVar.mo12090b(this.f28742a);
            }
        }
        List<Application.ActivityLifecycleCallbacks> list2 = this.f28745d;
        if (list2 != null && list2.size() > 0) {
            for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : this.f28745d) {
                this.f28742a.unregisterActivityLifecycleCallbacks(activityLifecycleCallbacks);
            }
        }
        this.f28745d = null;
        this.f28744c = null;
        this.f28742a = null;
    }
}
