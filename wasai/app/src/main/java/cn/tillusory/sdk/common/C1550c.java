package cn.tillusory.sdk.common;

import android.content.SharedPreferences;
import cn.tillusory.sdk.TiSDK;

/* renamed from: cn.tillusory.sdk.common.c */
/* loaded from: classes.dex */
public class C1550c {

    /* renamed from: a */
    private final SharedPreferences f7361a = TiSDK.getInstance().m17487b().getSharedPreferences("TI_SDK_SP", 0);

    /* renamed from: a */
    public String m17461a() {
        return this.f7361a.getString("deviceId", "");
    }

    /* renamed from: a */
    public void m17460a(String str) {
        this.f7361a.edit().putString("deviceId", str).apply();
    }
}
