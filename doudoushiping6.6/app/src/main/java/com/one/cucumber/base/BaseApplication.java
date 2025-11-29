package com.one.cucumber.base;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Process;
import android.support.multidex.C0524b;
import com.google.gson.Gson;
import com.one.cucumber.C8614a;
import com.one.cucumber.base.tinker.C8858a;
import com.one.cucumber.base.tinker.C8859b;
import com.one.cucumber.base.tinker.C8860c;
import com.one.cucumber.base.tinker.TinkerResultService;
import com.tencent.tinker.entry.ApplicationLike;
import com.tencent.tinker.lib.patch.UpgradePatch;
import com.tencent.tinker.lib.tinker.TinkerInstaller;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.util.List;

/* loaded from: classes3.dex */
public class BaseApplication extends ApplicationLike {
    public static BaseApplication baseApplication;
    private static Gson gson;
    public static Application instance;
    private boolean isUpdate;

    public BaseApplication(Application application, int i, boolean z, long j, long j2, Intent intent) {
        super(application, i, z, j, j2, intent);
    }

    @TargetApi(14)
    public void registerActivityLifecycleCallbacks(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        application().registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
    }

    public static Application application() {
        return instance;
    }

    public static BaseApplication getInstance() {
        return baseApplication;
    }

    @Override // com.tencent.tinker.entry.ApplicationLike, com.tencent.tinker.entry.ApplicationLifeCycle
    public void onCreate() {
        super.onCreate();
        instance = getApplication();
        baseApplication = this;
        if (shouldInit(application())) {
            C8614a.m42038a().m42037a(application());
        }
    }

    private boolean shouldInit(Application application) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) application.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getRunningAppProcesses();
        String packageName = application.getPackageName();
        int myPid = Process.myPid();
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.pid == myPid && packageName.equals(runningAppProcessInfo.processName)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.tencent.tinker.entry.ApplicationLike, com.tencent.tinker.entry.ApplicationLifeCycle
    public void onBaseContextAttached(Context context) {
        super.onBaseContextAttached(context);
        C0524b.m70903a(context);
        TinkerInstaller.install(this, new C8858a(getApplication()), new C8860c(getApplication()), new C8859b(getApplication()), TinkerResultService.class, new UpgradePatch());
    }

    public static Gson getGson() {
        if (gson == null) {
            gson = new Gson();
        }
        return gson;
    }

    public boolean isUpdate() {
        return this.isUpdate;
    }

    public void setUpdate(boolean z) {
        this.isUpdate = z;
    }

    public void setApplicationLanguage(Context context) {
        C8614a.m42038a().m42036a(context);
    }
}
