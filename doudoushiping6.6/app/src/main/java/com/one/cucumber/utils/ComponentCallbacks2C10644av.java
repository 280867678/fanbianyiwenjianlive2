package com.one.cucumber.utils;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import com.one.cucumber.base.BaseApplication;
import com.one.cucumber.constants.C8911g;
import com.one.cucumber.p292ui.p294ad.BackstageAdvertiSementActivity;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.disposables.C17788a;
import io.reactivex.observers.AbstractC18552d;
import io.reactivex.p464a.p466b.C17730a;
import io.reactivex.p471f.C17800b;
import java.util.concurrent.TimeUnit;

/* renamed from: com.one.cucumber.utils.av */
/* loaded from: classes4.dex */
public class ComponentCallbacks2C10644av implements Application.ActivityLifecycleCallbacks, ComponentCallbacks2 {

    /* renamed from: d */
    private static final int f36164d = 600;

    /* renamed from: a */
    private boolean f36165a;

    /* renamed from: b */
    private C17788a f36166b = new C17788a();

    /* renamed from: c */
    private int f36167c;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }

    /* renamed from: a */
    static /* synthetic */ int m36485a(ComponentCallbacks2C10644av avVar) {
        int i = avVar.f36167c;
        avVar.f36167c = i + 1;
        return i;
    }

    public ComponentCallbacks2C10644av(Application application) {
        if (Build.VERSION.SDK_INT >= 14) {
            application.registerActivityLifecycleCallbacks(this);
            application.registerComponentCallbacks(this);
        }
    }

    /* renamed from: a */
    public void m36486a(Application application) {
        m36484b();
        if (Build.VERSION.SDK_INT >= 14) {
            application.unregisterActivityLifecycleCallbacks(this);
            application.unregisterComponentCallbacks(this);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        if (this.f36165a) {
            this.f36165a = false;
            m36484b();
            C10624ag.m36660a("jinmu", "从广告页回到前台");
        }
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        if (i == 20) {
            this.f36165a = true;
            C10624ag.m36660a("jinmu", "应用退出到后台");
            m36487a();
        }
    }

    /* renamed from: a */
    private void m36487a() {
        this.f36166b.m17132a();
        this.f36167c = 0;
        this.f36166b.mo16997a((AbstractC17789b) AbstractC18590z.m15486a(0L, 1000L, TimeUnit.MILLISECONDS).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).m15176f((AbstractC18590z<Long>) new AbstractC18552d<Object>() { // from class: com.one.cucumber.utils.av.1
            @Override // io.reactivex.AbstractC17742ag
            public void onComplete() {
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onNext(Object obj) {
                ComponentCallbacks2C10644av.m36485a(ComponentCallbacks2C10644av.this);
                if (ComponentCallbacks2C10644av.this.f36167c >= 600 && !C10633an.m36595a().m36568e(C8911g.f29046ag)) {
                    C10633an.m36595a().m36580a(C8911g.f29046ag, true);
                    BackstageAdvertiSementActivity.m40281a(BaseApplication.application());
                    ComponentCallbacks2C10644av.this.m36484b();
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m36484b() {
        C17788a aVar = this.f36166b;
        if (aVar != null) {
            aVar.m17132a();
        }
    }
}
