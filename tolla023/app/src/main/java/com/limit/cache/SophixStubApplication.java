package com.limit.cache;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import androidx.annotation.Keep;
import com.taobao.sophix.SophixApplication;
import com.taobao.sophix.SophixEntry;
import com.taobao.sophix.SophixManager;
import com.taobao.sophix.listener.PatchLoadStatusListener;
import java.util.ArrayList;
import p006b.p056o.C1259a;

/* loaded from: classes.dex */
public class SophixStubApplication extends SophixApplication {

    /* renamed from: a */
    private final String f22880a = "SophixStubApplication";

    @SophixEntry(ApplicationC5437b.class)
    @Keep
    /* loaded from: classes.dex */
    static class RealApplicationStub {
        RealApplicationStub() {
        }
    }

    /* renamed from: a */
    private void m8772a() {
        String str = "0.0.0";
        try {
            str = getPackageManager().getPackageInfo(getPackageName(), 0).versionName;
            Log.i("SophixStubApplication", "热修复initSophix" + str);
        } catch (Exception e) {
            Log.i("SophixStubApplication", "热修复initSophix=" + str + "异常=" + e.toString());
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add("androidTest");
        SophixManager.getInstance().setContext(this).setAppVersion(str).setEnableDebug(true).setEnableFullLog().setTags(arrayList).setPatchLoadStatusStub(new PatchLoadStatusListener() { // from class: com.limit.cache.a
            @Override // com.taobao.sophix.listener.PatchLoadStatusListener
            public final void onLoad(int i, int i2, String str2, int i3) {
                SophixStubApplication.this.m8770c(i, i2, str2, i3);
            }
        }).initialize();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m8770c(int i, int i2, String str, int i3) {
        String str2;
        if (i2 == 1) {
            str2 = "热修复sophix load patch success!";
        } else if (i2 != 12) {
            Log.i("SophixStubApplication", "热修复其他" + i2);
            if (i2 != 100) {
                return;
            }
            m8769d();
            return;
        } else {
            str2 = "热修复sophix preload patch success. restart app to make effect.";
        }
        Log.i("SophixStubApplication", str2);
    }

    /* renamed from: d */
    private void m8769d() {
        sendBroadcast(new Intent("RestartAppBroadcast"));
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        C1259a.m22185l(this);
        m8772a();
    }

    @Override // com.taobao.sophix.SophixApplication, android.app.Application
    public void onCreate() {
        super.onCreate();
    }
}
