package com.efs.sdk.base.core.config.p302a;

import android.content.SharedPreferences;
import com.efs.sdk.base.core.config.GlobalEnvStruct;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p301c.C4056f;
import com.efs.sdk.base.core.p301c.HandlerC4048b;
import com.efs.sdk.base.core.util.C4097a;
import com.efs.sdk.base.core.util.C4103b;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.p310c.C4111b;
import com.efs.sdk.base.newsharedpreferences.SharedPreferencesUtils;
import java.io.File;
import java.util.Map;

/* renamed from: com.efs.sdk.base.core.config.a.e */
/* loaded from: classes.dex */
public final class SharedPreferences$OnSharedPreferenceChangeListenerC4067e implements SharedPreferences.OnSharedPreferenceChangeListener {

    /* renamed from: a */
    volatile SharedPreferences f15223a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m17809a() {
        GlobalEnvStruct globalEnvStruct = ControllerCenter.getGlobalEnvStruct();
        File m17878b = C4097a.m17878b(globalEnvStruct.mAppContext, globalEnvStruct.getAppid());
        if (m17878b.exists()) {
            C4103b.m17897b(m17878b);
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static void m17810b() {
        File m17876a = C4097a.m17876a(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid());
        if (m17876a.exists()) {
            m17876a.delete();
        }
    }

    /* renamed from: d */
    private void m17811d() {
        if (this.f15223a == null) {
            synchronized (HandlerC4048b.class) {
                if (this.f15223a == null) {
                    String appid = ControllerCenter.getGlobalEnvStruct().getAppid();
                    this.f15223a = SharedPreferencesUtils.getSharedPreferences(ControllerCenter.getGlobalEnvStruct().mAppContext, C4111b.m17919a(("config_" + appid.toLowerCase()).getBytes()));
                    this.f15223a.registerOnSharedPreferenceChangeListener(this);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final boolean mo14473a(C4062b c4062b) {
        mo14474c();
        if (this.f15223a == null) {
            return false;
        }
        SharedPreferences.Editor edit = this.f15223a.edit();
        edit.clear();
        edit.putInt("cver", c4062b.f15205a);
        edit.putLong("last_refresh_time", System.currentTimeMillis());
        for (Map.Entry<String, String> entry : c4062b.f15210f.entrySet()) {
            edit.putString(entry.getKey(), entry.getValue());
        }
        edit.apply();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public final void mo14474c() {
        try {
            m17811d();
        } catch (Throwable th) {
            Log.m17861e("efs.config", "init sharedpreferences error", th);
        }
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        C4056f c4056f;
        c4056f = C4056f.C4058a.f15187a;
        if (c4056f.mo14432a()) {
            return;
        }
        C4063c.m17791a().mo14468b();
    }
}
