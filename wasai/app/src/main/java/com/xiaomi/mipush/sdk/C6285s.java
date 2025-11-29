package com.xiaomi.mipush.sdk;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.xiaomi.push.C6450ek;
import com.xiaomi.push.C6452el;
import java.util.HashSet;
import java.util.Set;

@TargetApi(14)
/* renamed from: com.xiaomi.mipush.sdk.s */
/* loaded from: classes2.dex */
public class C6285s implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    private Set<String> f23960a = new HashSet();

    /* renamed from: a */
    private static void m2725a(Application application) {
        application.registerActivityLifecycleCallbacks(new C6285s());
    }

    /* renamed from: a */
    public static void m2724a(Context context) {
        m2725a((Application) context.getApplicationContext());
    }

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
    public void onActivityResumed(Activity activity) {
        C6452el a;
        String packageName;
        String a2;
        int i;
        Intent intent = activity.getIntent();
        if (intent != null) {
            String stringExtra = intent.getStringExtra("messageId");
            int intExtra = intent.getIntExtra("eventMessageType", -1);
            if (!TextUtils.isEmpty(stringExtra) && intExtra > 0 && !this.f23960a.contains(stringExtra)) {
                this.f23960a.add(stringExtra);
                if (intExtra == 3000) {
                    a = C6452el.m2038a(activity.getApplicationContext());
                    packageName = activity.getPackageName();
                    a2 = C6450ek.m2052a(intExtra);
                    i = 3008;
                } else if (intExtra == 1000) {
                    a = C6452el.m2038a(activity.getApplicationContext());
                    packageName = activity.getPackageName();
                    a2 = C6450ek.m2052a(intExtra);
                    i = 1008;
                } else {
                    return;
                }
                a.m2032a(packageName, a2, stringExtra, i, null);
            }
        }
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
