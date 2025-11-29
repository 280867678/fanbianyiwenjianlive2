package tencent.p465o7;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;

/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@20.1.2 */
/* renamed from: tencent.o7.n2 */
/* loaded from: classes.dex */
public final class C3864n2 implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    public final /* synthetic */ C3879o2 f15946a;

    public C3864n2(C3879o2 o2Var) {
        this.f15946a = o2Var;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        C3879o2 o2Var = this.f15946a;
        o2Var.f15972c.execute(new C3744f2(this, bundle, activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        C3879o2 o2Var = this.f15946a;
        o2Var.f15972c.execute(new C3849m2(this, activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        C3879o2 o2Var = this.f15946a;
        o2Var.f15972c.execute(new C3789i2(this, activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        C3879o2 o2Var = this.f15946a;
        o2Var.f15972c.execute(new C3774h2(this, activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        BinderC3982v0 v0Var = new BinderC3982v0();
        C3879o2 o2Var = this.f15946a;
        o2Var.f15972c.execute(new C3834l2(this, activity, v0Var));
        Bundle B = v0Var.m5656B(50L);
        if (B != null) {
            bundle.putAll(B);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        C3879o2 o2Var = this.f15946a;
        o2Var.f15972c.execute(new C3759g2(this, activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        C3879o2 o2Var = this.f15946a;
        o2Var.f15972c.execute(new C3819k2(this, activity));
    }
}
