package com.niming.framework.base_app;

import android.app.Application;
import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* compiled from: AppDelegate.java */
/* loaded from: classes2.dex */
public class b implements c {

    /* renamed from: a  reason: collision with root package name */
    private Application f8265a;

    /* renamed from: b  reason: collision with root package name */
    private List<e> f8266b;

    /* renamed from: c  reason: collision with root package name */
    private List<c> f8267c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    private List<Application.ActivityLifecycleCallbacks> f8268d = new ArrayList();

    public b(Context context) {
        this.f8266b = new g(context).a();
        for (e eVar : this.f8266b) {
            eVar.injectAppLifecycle(context, this.f8267c);
            eVar.injectActivityLifecycle(context, this.f8268d);
        }
    }

    @Override // com.niming.framework.base_app.c
    public void a(Context context) {
        for (c cVar : this.f8267c) {
            cVar.a(context);
        }
    }

    @Override // com.niming.framework.base_app.c
    public void b(Application application) {
        List<c> list = this.f8267c;
        if (list != null && list.size() > 0) {
            for (c cVar : this.f8267c) {
                cVar.b(this.f8265a);
            }
        }
        List<Application.ActivityLifecycleCallbacks> list2 = this.f8268d;
        if (list2 != null && list2.size() > 0) {
            for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : this.f8268d) {
                this.f8265a.unregisterActivityLifecycleCallbacks(activityLifecycleCallbacks);
            }
        }
        this.f8268d = null;
        this.f8267c = null;
        this.f8265a = null;
    }

    @Override // com.niming.framework.base_app.c
    public void a(Application application) {
        this.f8265a = application;
        this.f8265a.registerActivityLifecycleCallbacks(new a());
        for (c cVar : this.f8267c) {
            cVar.a(this.f8265a);
        }
        for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : this.f8268d) {
            this.f8265a.registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
        }
    }
}
