package com.amap.api.p215b.p216a;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.tencent.qcloud.core.http.HttpConstants;

/* compiled from: HttpsDecisionUtil.java */
/* renamed from: com.amap.api.b.a.o */
/* loaded from: classes.dex */
public class C2360o {

    /* renamed from: a */
    private volatile C2363b f11413a = new C2363b();

    /* renamed from: b */
    private C2264bb f11414b = new C2264bb("HttpsDecisionUtil");

    /* compiled from: HttpsDecisionUtil.java */
    /* renamed from: com.amap.api.b.a.o$a */
    /* loaded from: classes.dex */
    private static class C2362a {

        /* renamed from: a */
        static C2360o f11415a = new C2360o();
    }

    /* renamed from: a */
    public static C2360o m13147a() {
        return C2362a.f11415a;
    }

    /* renamed from: a */
    public void m13146a(Context context) {
        if (this.f11413a == null) {
            this.f11413a = new C2363b();
        }
        this.f11413a.m13138a(m13142b(context));
        this.f11413a.m13139a(context);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m13145a(Context context, boolean z) {
        if (this.f11413a == null) {
            this.f11413a = new C2363b();
        }
        m13141b(context, z);
        this.f11413a.m13138a(z);
    }

    /* renamed from: b */
    public boolean m13143b() {
        if (this.f11413a == null) {
            this.f11413a = new C2363b();
        }
        this.f11413a.m13140a();
        return this.f11413a.m13140a();
    }

    /* renamed from: b */
    private void m13141b(Context context, boolean z) {
        this.f11414b.m13491a(context, "isTargetRequired", z);
    }

    /* renamed from: b */
    private boolean m13142b(Context context) {
        return this.f11414b.m13489b(context, "isTargetRequired", true);
    }

    /* compiled from: HttpsDecisionUtil.java */
    /* renamed from: com.amap.api.b.a.o$b */
    /* loaded from: classes.dex */
    private static class C2363b {

        /* renamed from: a */
        protected boolean f11416a;

        /* renamed from: b */
        private int f11417b;

        /* renamed from: c */
        private final boolean f11418c;

        /* renamed from: d */
        private boolean f11419d;

        private C2363b() {
            this.f11417b = 0;
            this.f11416a = true;
            this.f11418c = true;
            this.f11419d = false;
        }

        /* renamed from: a */
        public void m13139a(Context context) {
            if (context != null && this.f11417b <= 0 && Build.VERSION.SDK_INT >= 4) {
                this.f11417b = context.getApplicationContext().getApplicationInfo().targetSdkVersion;
            }
        }

        /* renamed from: a */
        public void m13138a(boolean z) {
            this.f11416a = z;
        }

        /* renamed from: b */
        private int m13137b() {
            int i = this.f11417b;
            if (i <= 0) {
                return 28;
            }
            return i;
        }

        /* renamed from: c */
        private boolean m13136c() {
            return m13137b() >= 28;
        }

        /* renamed from: d */
        private boolean m13135d() {
            return Build.VERSION.SDK_INT >= 28;
        }

        /* renamed from: e */
        private boolean m13134e() {
            return m13135d() && (!this.f11416a || m13136c());
        }

        /* renamed from: a */
        public boolean m13140a() {
            return this.f11419d || m13134e();
        }
    }

    /* renamed from: a */
    public static String m13144a(String str) {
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
