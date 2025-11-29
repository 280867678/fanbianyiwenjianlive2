package cd;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Process;
import com.cloudinject.feature.App;
import com.cloudinject.feature.ann.Dex2C;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̖̗̙̙̖̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22535 implements Application.ActivityLifecycleCallbacks {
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

    @Override // android.app.Application.ActivityLifecycleCallbacks
    @Dex2C
    public void onActivityCreated(Activity activity, Bundle bundle) {
        App.f69798.add(0, activity);
        if (!C22357.m72639(m72918(App.APP_ID + App.f69799 + App.getContext().getPackageName())).equals(App.f69805) && !App.f69797.equals(CryptoBox.decrypt("3F7658826AD1154C"))) {
            Process.killProcess(Process.myPid());
        }
        C22400.reload();
        if (App.f69799.length() == 0) {
            App.m73471().m57178(activity);
        } else if (activity.getClass().getName().equals(App.f69799)) {
            App.m73471().m57178(activity);
        }
        C22498.m69372(activity).init();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    @Dex2C
    public void onActivityResumed(Activity activity) {
        App.f69798.add(0, activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    @Dex2C
    public void onActivityDestroyed(Activity activity) {
        App.f69798.remove(activity);
    }

    /* renamed from: ̗̗̖  reason: not valid java name and contains not printable characters */
    private static String m72918(String str) {
        return new StringBuilder(str).reverse().toString();
    }
}
