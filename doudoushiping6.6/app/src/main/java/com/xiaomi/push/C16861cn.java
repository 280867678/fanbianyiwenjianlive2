package com.xiaomi.push;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.C16737c;

/* renamed from: com.xiaomi.push.cn */
/* loaded from: classes3.dex */
public class C16861cn implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    private String f52924a;

    /* renamed from: b */
    private String f52925b;

    /* renamed from: c */
    private Context f52926c;

    public C16861cn(Context context, String str) {
        this.f52924a = "";
        this.f52926c = context;
        this.f52924a = str;
    }

    /* renamed from: a */
    private void m21108a(String str) {
        C17030hn hnVar = new C17030hn();
        hnVar.m20251a(str);
        hnVar.m20255a(System.currentTimeMillis());
        hnVar.m20254a(EnumC17024hh.ActivityActiveTimeStamp);
        AbstractC16870cw.m21089a(this.f52926c, hnVar);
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
        if (!TextUtils.isEmpty(this.f52924a) && !TextUtils.isEmpty(localClassName)) {
            this.f52925b = "";
            if (TextUtils.isEmpty(this.f52925b) || TextUtils.equals(this.f52925b, localClassName)) {
                m21108a(this.f52926c.getPackageName() + "|" + localClassName + C16737c.f52579I + this.f52924a + C16737c.f52602r + String.valueOf(System.currentTimeMillis() / 1000));
                this.f52924a = "";
                this.f52925b = "";
                return;
            }
            this.f52924a = "";
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        if (TextUtils.isEmpty(this.f52925b)) {
            this.f52925b = activity.getLocalClassName();
        }
        this.f52924a = String.valueOf(System.currentTimeMillis() / 1000);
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
