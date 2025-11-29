package com.umeng.p412qq.p413a;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import com.tencent.connect.common.AssistActivity;
import com.tencent.smtt.sdk.TbsConfig;
import com.umeng.socialize.net.dplus.C16398a;
import com.umeng.socialize.net.utils.C16443b;
import com.umeng.socialize.utils.C16502a;
import com.xiaomi.mipush.sdk.C16737c;

/* renamed from: com.umeng.qq.a.b */
/* loaded from: classes5.dex */
public class C16233b {

    /* renamed from: c */
    public static String f50524c;

    /* renamed from: d */
    public static String f50525d;

    /* renamed from: e */
    public static String f50526e;

    /* renamed from: f */
    public static boolean f50527f;

    /* renamed from: a */
    protected C16236e f50528a;

    /* renamed from: b */
    protected C16239h f50529b;

    public C16233b(C16236e eVar, C16239h hVar) {
        this.f50528a = eVar;
        this.f50529b = hVar;
    }

    public C16233b(C16239h hVar) {
        this(null, hVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public boolean m23521a(Intent intent) {
        if (intent != null) {
            return C16245m.m23471a(C16502a.m22599a(), intent);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m23522a(Activity activity, Intent intent, int i) {
        intent.putExtra("key_request_code", i);
        activity.startActivityForResult(m23523a(activity, intent), i);
    }

    /* renamed from: a */
    private Intent m23523a(Activity activity, Intent intent) {
        Intent intent2 = new Intent(activity.getApplicationContext(), AssistActivity.class);
        intent2.putExtra("is_login", true);
        intent2.putExtra(AssistActivity.EXTRA_INTENT, intent);
        return intent2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m23524a(Activity activity, int i, Intent intent, Boolean bool) {
        Intent intent2 = new Intent(activity.getApplicationContext(), AssistActivity.class);
        if (bool.booleanValue()) {
            intent2.putExtra("is_qq_mobile_share", true);
        }
        intent2.putExtra(AssistActivity.EXTRA_INTENT, intent);
        activity.startActivityForResult(intent2, i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public Intent m23520a(String str) {
        Intent intent = new Intent();
        if (C16237f.m23510c(C16502a.m22599a())) {
            intent.setClassName("com.tencent.minihd.qq", str);
            if (C16245m.m23471a(C16502a.m22599a(), intent)) {
                return intent;
            }
        }
        intent.setClassName(TbsConfig.APP_QQ, str);
        if (C16245m.m23471a(C16502a.m22599a(), intent)) {
            return intent;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public Bundle m23525a() {
        Bundle bundle = new Bundle();
        bundle.putString("format", "json");
        bundle.putString("status_os", Build.VERSION.RELEASE);
        bundle.putString("status_machine", Build.MODEL);
        bundle.putString("status_version", Build.VERSION.SDK);
        bundle.putString(C16443b.f51499k, "3.1.0.lite");
        bundle.putString("sdkp", "a");
        C16239h hVar = this.f50529b;
        if (hVar != null && hVar.m23503a()) {
            bundle.putString("access_token", this.f50529b.m23499c());
            bundle.putString("oauth_consumer_key", this.f50529b.m23500b());
            bundle.putString("openid", this.f50529b.m23498d());
            bundle.putString("appid_for_getting_config", this.f50529b.m23500b());
        }
        SharedPreferences sharedPreferences = C16502a.m22599a().getSharedPreferences("pfStore", 0);
        if (f50527f) {
            bundle.putString(C16398a.f51320o, "desktop_m_qq-" + f50525d + C16737c.f52603s + "android" + C16737c.f52603s + f50524c + C16737c.f52603s + f50526e);
        } else {
            bundle.putString(C16398a.f51320o, sharedPreferences.getString(C16398a.f51320o, "openmobile_android"));
        }
        return bundle;
    }
}
