package com.taobao.sophix.p375d.p376a;

import android.text.TextUtils;
import com.just.agentweb.DefaultWebClient;
import com.taobao.sophix.p379e.C6407e;

/* renamed from: com.taobao.sophix.d.a.a */
/* loaded from: classes.dex */
public class C6396a {

    /* renamed from: a */
    public static String f25706a;

    /* renamed from: d */
    private static final String[] f25709d = {"hotfix-api.aliyuncs.com", "pre-hotfix-api.aliyun.com", "10.101.84.136"};

    /* renamed from: b */
    public static String f25707b = DefaultWebClient.HTTPS_SCHEME;

    /* renamed from: c */
    public static boolean f25708c = true;

    /* renamed from: a */
    public static void m4666a(int i, boolean z) {
        if (!TextUtils.isEmpty(f25706a)) {
            C6407e.m4613d("ConnectConfig", "fail to set env because host is already set", new Object[0]);
        } else if (i < 0 || i > 2) {
        } else {
            f25706a = f25709d[i];
            m4664a(z);
        }
    }

    /* renamed from: a */
    public static void m4665a(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        f25706a = str;
        m4664a(z);
        f25708c = false;
        C6407e.m4615b("ConnectConfig", "setHost", "host", str, "https", Boolean.valueOf(z));
    }

    /* renamed from: a */
    private static void m4664a(boolean z) {
        f25707b = z ? DefaultWebClient.HTTPS_SCHEME : DefaultWebClient.HTTP_SCHEME;
    }
}
