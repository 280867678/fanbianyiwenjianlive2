package com.xiaomi.mipush.sdk;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.xiaomi.push.C16903dq;
import com.xiaomi.push.C16905dr;
import java.util.HashSet;
import java.util.Set;

@TargetApi(14)
/* renamed from: com.xiaomi.mipush.sdk.x */
/* loaded from: classes3.dex */
public class C16771x implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    private Set<String> f52697a = new HashSet();

    /* renamed from: a */
    private static void m21470a(Application application) {
        application.registerActivityLifecycleCallbacks(new C16771x());
    }

    /* renamed from: a */
    public static void m21469a(Context context) {
        m21470a((Application) context.getApplicationContext());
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
        C16905dr a;
        String packageName;
        String a2;
        int i;
        Intent intent = activity.getIntent();
        if (intent != null) {
            String stringExtra = intent.getStringExtra("messageId");
            int intExtra = intent.getIntExtra("eventMessageType", -1);
            if (!TextUtils.isEmpty(stringExtra) && intExtra > 0 && !this.f52697a.contains(stringExtra)) {
                this.f52697a.add(stringExtra);
                if (intExtra == 3000) {
                    a = C16905dr.m20798a(activity.getApplicationContext());
                    packageName = activity.getPackageName();
                    a2 = C16903dq.m20814a(intExtra);
                    i = 3008;
                } else if (intExtra == 1000) {
                    a = C16905dr.m20798a(activity.getApplicationContext());
                    packageName = activity.getPackageName();
                    a2 = C16903dq.m20814a(intExtra);
                    i = 1008;
                } else {
                    return;
                }
                a.m20792a(packageName, a2, stringExtra, i, null);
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
