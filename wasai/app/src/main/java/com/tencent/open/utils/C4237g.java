package com.tencent.open.utils;

import android.content.Context;
import android.content.SharedPreferences;
import com.tencent.open.p413a.C4195f;
import java.lang.ref.WeakReference;
import java.net.URL;

/* compiled from: ProGuard */
/* renamed from: com.tencent.open.utils.g */
/* loaded from: classes.dex */
public class C4237g {

    /* renamed from: a */
    private static C4237g f19004a;

    /* renamed from: b */
    private volatile WeakReference<SharedPreferences> f19005b = null;

    /* renamed from: a */
    public static synchronized C4237g m5486a() {
        C4237g gVar;
        synchronized (C4237g.class) {
            if (f19004a == null) {
                f19004a = new C4237g();
            }
            gVar = f19004a;
        }
        return gVar;
    }

    /* renamed from: a */
    public String m5485a(Context context, String str) {
        if (this.f19005b == null || this.f19005b.get() == null) {
            this.f19005b = new WeakReference<>(context.getSharedPreferences("ServerPrefs", 0));
        }
        try {
            String host = new URL(str).getHost();
            if (host == null) {
                C4195f.m5588e("openSDK_LOG.ServerSetting", "Get host error. url=" + str);
                return str;
            }
            String string = this.f19005b.get().getString(host, null);
            if (string != null && !host.equals(string)) {
                String replace = str.replace(host, string);
                C4195f.m5597a("openSDK_LOG.ServerSetting", "return environment url : " + replace);
                return replace;
            }
            C4195f.m5597a("openSDK_LOG.ServerSetting", "host=" + host + ", envHost=" + string);
            return str;
        } catch (Exception e) {
            C4195f.m5588e("openSDK_LOG.ServerSetting", "getEnvUrl url=" + str + "error.: " + e.getMessage());
            return str;
        }
    }
}
