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
import p006b.p056o.C1251a;

/* loaded from: classes.dex */
public class SophixStubApplication extends SophixApplication {

    /* renamed from: a */
    private final String f22689a = "SophixStubApplication";

    @SophixEntry(ApplicationC5344b.class)
    @Keep
    /* loaded from: classes.dex */
    static class RealApplicationStub {
        RealApplicationStub() {
        }
    }

    /* renamed from: a */
    private void m7862a() {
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
                SophixStubApplication.this.m7860c(i, i2, str2, i3);
            }
        }).initialize();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m7860c(int i, int i2, String str, int i3) {
        String str2;
        if (i2 == 1) {
            str2 = "热修复sophix load patch success!";
        } else if (i2 != 12) {
            Log.i("SophixStubApplication", "热修复其他" + i2);
            if (i2 != 100) {
                return;
            }
            m7859d();
            return;
        } else {
            str2 = "热修复sophix preload patch success. restart app to make effect.";
        }
        Log.i("SophixStubApplication", str2);
    }

    /* renamed from: d */
    private void m7859d() {
        sendBroadcast(new Intent("RestartAppBroadcast"));
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        C1251a.m21140l(this);
        m7862a();
    }

    @Override // com.taobao.sophix.SophixApplication, android.app.Application
    public void onCreate() {
        super.onCreate();
    }
}
