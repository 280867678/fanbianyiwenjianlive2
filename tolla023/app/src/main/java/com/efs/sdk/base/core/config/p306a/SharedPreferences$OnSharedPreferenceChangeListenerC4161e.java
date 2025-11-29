package com.efs.sdk.base.core.config.p306a;

import android.content.SharedPreferences;
import com.efs.sdk.base.core.config.GlobalEnvStruct;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p305c.C4150f;
import com.efs.sdk.base.core.p305c.HandlerC4142b;
import com.efs.sdk.base.core.util.C4191a;
import com.efs.sdk.base.core.util.C4197b;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.p314c.C4205b;
import com.efs.sdk.base.newsharedpreferences.SharedPreferencesUtils;
import java.io.File;
import java.util.Map;

/* renamed from: com.efs.sdk.base.core.config.a.e */
/* loaded from: classes.dex */
public final class SharedPreferences$OnSharedPreferenceChangeListenerC4161e implements SharedPreferences.OnSharedPreferenceChangeListener {

    /* renamed from: a */
    volatile SharedPreferences f15407a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m13529a() {
        GlobalEnvStruct globalEnvStruct = ControllerCenter.getGlobalEnvStruct();
        File m13468b = C4191a.m13468b(globalEnvStruct.mAppContext, globalEnvStruct.getAppid());
        if (m13468b.exists()) {
            C4197b.m13451b(m13468b);
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static void m13527b() {
        File m13470a = C4191a.m13470a(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid());
        if (m13470a.exists()) {
            m13470a.delete();
        }
    }

    /* renamed from: d */
    private void m13525d() {
        if (this.f15407a == null) {
            synchronized (HandlerC4142b.class) {
                if (this.f15407a == null) {
                    String appid = ControllerCenter.getGlobalEnvStruct().getAppid();
                    this.f15407a = SharedPreferencesUtils.getSharedPreferences(ControllerCenter.getGlobalEnvStruct().mAppContext, C4205b.m13428a(("config_" + appid.toLowerCase()).getBytes()));
                    this.f15407a.registerOnSharedPreferenceChangeListener(this);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final boolean m13528a(C4156b c4156b) {
        m13526c();
        if (this.f15407a == null) {
            return false;
        }
        SharedPreferences.Editor edit = this.f15407a.edit();
        edit.clear();
        edit.putInt("cver", c4156b.f15389a);
        edit.putLong("last_refresh_time", System.currentTimeMillis());
        for (Map.Entry<String, String> entry : c4156b.f15394f.entrySet()) {
            edit.putString(entry.getKey(), entry.getValue());
        }
        edit.apply();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public final void m13526c() {
        try {
            m13525d();
        } catch (Throwable th) {
            Log.m13485e("efs.config", "init sharedpreferences error", th);
        }
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        C4150f c4150f;
        c4150f = C4150f.C4152a.f15371a;
        if (c4150f.m13558a()) {
            return;
        }
        C4157c.m13547a().m13541b();
    }
}
