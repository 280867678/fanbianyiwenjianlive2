package com.efs.sdk.base.core.config.p301a;

import android.content.SharedPreferences;
import com.efs.sdk.base.core.config.GlobalEnvStruct;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p300c.C4077f;
import com.efs.sdk.base.core.p300c.HandlerC4069b;
import com.efs.sdk.base.core.util.C4118a;
import com.efs.sdk.base.core.util.C4124b;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.p309c.C4132b;
import com.efs.sdk.base.newsharedpreferences.SharedPreferencesUtils;
import java.io.File;
import java.util.Map;

/* renamed from: com.efs.sdk.base.core.config.a.e */
/* loaded from: classes.dex */
public final class SharedPreferences$OnSharedPreferenceChangeListenerC4088e implements SharedPreferences.OnSharedPreferenceChangeListener {

    /* renamed from: a */
    volatile SharedPreferences f15234a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m12618a() {
        GlobalEnvStruct globalEnvStruct = ControllerCenter.getGlobalEnvStruct();
        File m12557b = C4118a.m12557b(globalEnvStruct.mAppContext, globalEnvStruct.getAppid());
        if (m12557b.exists()) {
            C4124b.m12540b(m12557b);
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static void m12616b() {
        File m12559a = C4118a.m12559a(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid());
        if (m12559a.exists()) {
            m12559a.delete();
        }
    }

    /* renamed from: d */
    private void m12614d() {
        if (this.f15234a == null) {
            synchronized (HandlerC4069b.class) {
                if (this.f15234a == null) {
                    String appid = ControllerCenter.getGlobalEnvStruct().getAppid();
                    this.f15234a = SharedPreferencesUtils.getSharedPreferences(ControllerCenter.getGlobalEnvStruct().mAppContext, C4132b.m12517a(("config_" + appid.toLowerCase()).getBytes()));
                    this.f15234a.registerOnSharedPreferenceChangeListener(this);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final boolean m12617a(C4083b c4083b) {
        m12615c();
        if (this.f15234a == null) {
            return false;
        }
        SharedPreferences.Editor edit = this.f15234a.edit();
        edit.clear();
        edit.putInt("cver", c4083b.f15216a);
        edit.putLong("last_refresh_time", System.currentTimeMillis());
        for (Map.Entry<String, String> entry : c4083b.f15221f.entrySet()) {
            edit.putString(entry.getKey(), entry.getValue());
        }
        edit.apply();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public final void m12615c() {
        try {
            m12614d();
        } catch (Throwable th) {
            Log.m12574e("efs.config", "init sharedpreferences error", th);
        }
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        C4077f c4077f;
        c4077f = C4077f.C4079a.f15198a;
        if (c4077f.m12647a()) {
            return;
        }
        C4084c.m12636a().m12630b();
    }
}
