package com.taobao.sophix.p380d.p381a;

import android.text.TextUtils;
import com.just.agentweb.DefaultWebClient;
import com.taobao.sophix.p384e.C6749e;

/* renamed from: com.taobao.sophix.d.a.a */
/* loaded from: classes.dex */
public class C6738a {

    /* renamed from: a */
    public static String f26464a;

    /* renamed from: d */
    private static final String[] f26467d = {"hotfix-api.aliyuncs.com", "pre-hotfix-api.aliyun.com", "10.101.84.136"};

    /* renamed from: b */
    public static String f26465b = DefaultWebClient.HTTPS_SCHEME;

    /* renamed from: c */
    public static boolean f26466c = true;

    /* renamed from: a */
    public static void m4795a(int i, boolean z) {
        if (!TextUtils.isEmpty(f26464a)) {
            C6749e.m4742d("ConnectConfig", "fail to set env because host is already set", new Object[0]);
        } else if (i < 0 || i > 2) {
        } else {
            f26464a = f26467d[i];
            m4793a(z);
        }
    }

    /* renamed from: a */
    public static void m4794a(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        f26464a = str;
        m4793a(z);
        f26466c = false;
        C6749e.m4744b("ConnectConfig", "setHost", "host", str, "https", Boolean.valueOf(z));
    }

    /* renamed from: a */
    private static void m4793a(boolean z) {
        f26465b = z ? DefaultWebClient.HTTPS_SCHEME : DefaultWebClient.HTTP_SCHEME;
    }
}
