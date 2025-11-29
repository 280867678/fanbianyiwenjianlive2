package d.l.c;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;

/* loaded from: classes.dex */
public class n2 implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a  reason: collision with root package name */
    private String f10657a;

    /* renamed from: b  reason: collision with root package name */
    private String f10658b;

    /* renamed from: c  reason: collision with root package name */
    private Context f10659c;

    public n2(Context context, String str) {
        this.f10657a = "";
        this.f10659c = context;
        this.f10657a = str;
    }

    private void a(String str) {
        w6 w6Var = new w6();
        w6Var.a(str);
        w6Var.a(System.currentTimeMillis());
        w6Var.a(q6.ActivityActiveTimeStamp);
        b3.a(this.f10659c, w6Var);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        String localClassName = activity.getLocalClassName();
        if (!TextUtils.isEmpty(this.f10657a) && !TextUtils.isEmpty(localClassName)) {
            this.f10658b = "";
            if (TextUtils.isEmpty(this.f10658b) || TextUtils.equals(this.f10658b, localClassName)) {
                a(this.f10659c.getPackageName() + "|" + localClassName + ":" + this.f10657a + "," + String.valueOf(System.currentTimeMillis() / 1000));
                this.f10657a = "";
                this.f10658b = "";
                return;
            }
            this.f10657a = "";
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        if (TextUtils.isEmpty(this.f10658b)) {
            this.f10658b = activity.getLocalClassName();
        }
        this.f10657a = String.valueOf(System.currentTimeMillis() / 1000);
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
}
