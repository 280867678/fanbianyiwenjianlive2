package com.amap.api.p213a.p214a;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.tencent.qcloud.core.http.HttpConstants;

/* renamed from: com.amap.api.a.a.gg */
/* loaded from: classes.dex */
public class HttpsDecisionUtil {

    /* renamed from: a */
    private volatile C2102b f9924a = new C2102b();

    /* renamed from: b */
    private SPUtil f9925b = new SPUtil("HttpsDecisionUtil");

    /* compiled from: HttpsDecisionUtil.java */
    /* renamed from: com.amap.api.a.a.gg$a */
    /* loaded from: classes.dex */
    private static class C2101a {

        /* renamed from: a */
        static HttpsDecisionUtil f9926a = new HttpsDecisionUtil();
    }

    /* renamed from: a */
    public static HttpsDecisionUtil m14963a() {
        return C2101a.f9926a;
    }

    /* renamed from: a */
    public void m14962a(Context context) {
        if (this.f9924a == null) {
            this.f9924a = new C2102b();
        }
        this.f9924a.m14953a(m14957b(context));
        this.f9924a.m14954a(context);
    }

    /* renamed from: a */
    public void m14959a(boolean z) {
        if (this.f9924a == null) {
            this.f9924a = new C2102b();
        }
        this.f9924a.m14951b(z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m14961a(Context context, boolean z) {
        if (this.f9924a == null) {
            this.f9924a = new C2102b();
        }
        m14956b(context, z);
        this.f9924a.m14953a(z);
    }

    /* renamed from: b */
    public boolean m14958b() {
        if (this.f9924a == null) {
            this.f9924a = new C2102b();
        }
        this.f9924a.m14955a();
        return this.f9924a.m14955a();
    }

    /* renamed from: b */
    private void m14956b(Context context, boolean z) {
        this.f9925b.m14491a(context, "isTargetRequired", z);
    }

    /* renamed from: b */
    private boolean m14957b(Context context) {
        return this.f9925b.m14489b(context, "isTargetRequired", true);
    }

    /* compiled from: HttpsDecisionUtil.java */
    /* renamed from: com.amap.api.a.a.gg$b */
    /* loaded from: classes.dex */
    private static class C2102b {

        /* renamed from: a */
        protected boolean f9927a;

        /* renamed from: b */
        private int f9928b;

        /* renamed from: c */
        private final boolean f9929c;

        /* renamed from: d */
        private boolean f9930d;

        private C2102b() {
            this.f9928b = 0;
            this.f9927a = true;
            this.f9929c = true;
            this.f9930d = false;
        }

        /* renamed from: a */
        public void m14954a(Context context) {
            if (context != null && this.f9928b <= 0 && Build.VERSION.SDK_INT >= 4) {
                this.f9928b = context.getApplicationContext().getApplicationInfo().targetSdkVersion;
            }
        }

        /* renamed from: a */
        public void m14953a(boolean z) {
            this.f9927a = z;
        }

        /* renamed from: b */
        public void m14951b(boolean z) {
            this.f9930d = z;
        }

        /* renamed from: b */
        private int m14952b() {
            int i = this.f9928b;
            if (i <= 0) {
                return 28;
            }
            return i;
        }

        /* renamed from: c */
        private boolean m14950c() {
            return m14952b() >= 28;
        }

        /* renamed from: d */
        private boolean m14949d() {
            return Build.VERSION.SDK_INT >= 28;
        }

        /* renamed from: e */
        private boolean m14948e() {
            return m14949d() && (!this.f9927a || m14950c());
        }

        /* renamed from: a */
        public boolean m14955a() {
            return this.f9930d || m14948e();
        }
    }

    /* renamed from: a */
    public static String m14960a(String str) {
        if (TextUtils.isEmpty(str) || str.startsWith(HttpConstants.Scheme.HTTPS)) {
            return str;
        }
        try {
            Uri.Builder buildUpon = Uri.parse(str).buildUpon();
            buildUpon.scheme(HttpConstants.Scheme.HTTPS);
            return buildUpon.build().toString();
        } catch (Throwable unused) {
            return str;
        }
    }
}
