package com.taobao.sophix.p376d.p377a;

import android.text.TextUtils;
import com.just.agentweb.DefaultWebClient;
import com.taobao.sophix.p380e.C6380e;

/* renamed from: com.taobao.sophix.d.a.a */
/* loaded from: classes.dex */
public class C6369a {

    /* renamed from: a */
    public static String f23549a;

    /* renamed from: d */
    private static final String[] f23552d = {"hotfix-api.aliyuncs.com", "pre-hotfix-api.aliyun.com", "10.101.84.136"};

    /* renamed from: b */
    public static String f23550b = DefaultWebClient.HTTPS_SCHEME;

    /* renamed from: c */
    public static boolean f23551c = true;

    /* renamed from: a */
    public static void m27431a(int i, boolean z) {
        if (!TextUtils.isEmpty(f23549a)) {
            C6380e.m27491d("ConnectConfig", "fail to set env because host is already set", new Object[0]);
        } else if (i < 0 || i > 2) {
        } else {
            f23549a = f23552d[i];
            m27433a(z);
        }
    }

    /* renamed from: a */
    public static void m27432a(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        f23549a = str;
        m27433a(z);
        f23551c = false;
        C6380e.m27488b("ConnectConfig", "setHost", "host", str, "https", Boolean.valueOf(z));
    }

    /* renamed from: a */
    private static void m27433a(boolean z) {
        f23550b = z ? DefaultWebClient.HTTPS_SCHEME : DefaultWebClient.HTTP_SCHEME;
    }
}
