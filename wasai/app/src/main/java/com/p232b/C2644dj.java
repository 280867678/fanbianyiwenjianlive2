package com.p232b;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.tencent.qcloud.core.http.HttpConstants;

/* compiled from: HttpsDecisionUtil.java */
/* renamed from: com.b.dj */
/* loaded from: classes.dex */
public final class C2644dj {

    /* renamed from: a */
    private volatile C2646b f13222a = new C2646b((byte) 0);

    /* renamed from: b */
    private C2525ai f13223b = new C2525ai("HttpsDecisionUtil");

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: HttpsDecisionUtil.java */
    /* renamed from: com.b.dj$a */
    /* loaded from: classes.dex */
    public static class C2645a {

        /* renamed from: a */
        static C2644dj f13224a = new C2644dj();
    }

    /* compiled from: HttpsDecisionUtil.java */
    /* renamed from: com.b.dj$b */
    /* loaded from: classes.dex */
    private static class C2646b {

        /* renamed from: a */
        protected boolean f13225a;

        /* renamed from: b */
        private int f13226b;

        /* renamed from: c */
        private final boolean f13227c;

        /* renamed from: d */
        private boolean f13228d;

        private C2646b() {
            this.f13226b = 0;
            this.f13225a = true;
            this.f13227c = true;
            this.f13228d = false;
        }

        /* synthetic */ C2646b(byte b) {
            this();
        }

        /* renamed from: a */
        public final void m11774a(Context context) {
            if (context != null && this.f13226b <= 0 && Build.VERSION.SDK_INT >= 4) {
                this.f13226b = context.getApplicationContext().getApplicationInfo().targetSdkVersion;
            }
        }

        /* renamed from: a */
        public final void m11773a(boolean z) {
            this.f13225a = z;
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x002e A[RETURN] */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final boolean m11775a() {
            /*
                r5 = this;
                boolean r0 = r5.f13228d
                r1 = 1
                if (r0 != 0) goto L_0x002f
                int r0 = android.os.Build.VERSION.SDK_INT
                r2 = 28
                r3 = 0
                if (r0 < r2) goto L_0x000e
                r0 = 1
                goto L_0x000f
            L_0x000e:
                r0 = 0
            L_0x000f:
                boolean r4 = r5.f13225a
                if (r4 == 0) goto L_0x0023
                int r4 = r5.f13226b
                if (r4 > 0) goto L_0x0019
                r4 = 28
            L_0x0019:
                if (r4 < r2) goto L_0x001d
                r2 = 1
                goto L_0x001e
            L_0x001d:
                r2 = 0
            L_0x001e:
                if (r2 == 0) goto L_0x0021
                goto L_0x0023
            L_0x0021:
                r2 = 0
                goto L_0x0024
            L_0x0023:
                r2 = 1
            L_0x0024:
                if (r0 == 0) goto L_0x002a
                if (r2 == 0) goto L_0x002a
                r0 = 1
                goto L_0x002b
            L_0x002a:
                r0 = 0
            L_0x002b:
                if (r0 == 0) goto L_0x002e
                goto L_0x002f
            L_0x002e:
                return r3
            L_0x002f:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.p232b.C2644dj.C2646b.m11775a():boolean");
        }

        /* renamed from: b */
        public final void m11772b(boolean z) {
            this.f13228d = z;
        }
    }

    /* renamed from: a */
    public static C2644dj m11783a() {
        return C2645a.f13224a;
    }

    /* renamed from: a */
    public static String m11780a(String str) {
        Uri.Builder buildUpon;
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        if (!str.startsWith(HttpConstants.Scheme.HTTPS)) {
            try {
                buildUpon = Uri.parse(str).buildUpon();
                buildUpon.scheme(HttpConstants.Scheme.HTTPS);
            } catch (Throwable unused) {
                return str;
            }
        }
        return buildUpon.build().toString();
    }

    /* renamed from: b */
    public static boolean m11778b() {
        return Build.VERSION.SDK_INT == 19;
    }

    /* renamed from: a */
    public final void m11782a(Context context) {
        if (this.f13222a == null) {
            this.f13222a = new C2646b((byte) 0);
        }
        this.f13222a.m11773a(this.f13223b.m12528a(context, "isTargetRequired"));
        this.f13222a.m11774a(context);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m11781a(Context context, boolean z) {
        if (this.f13222a == null) {
            this.f13222a = new C2646b((byte) 0);
        }
        this.f13223b.m12527a(context, "isTargetRequired", z);
        this.f13222a.m11773a(z);
    }

    /* renamed from: a */
    public final void m11779a(boolean z) {
        if (this.f13222a == null) {
            this.f13222a = new C2646b((byte) 0);
        }
        this.f13222a.m11772b(z);
    }

    /* renamed from: b */
    public final void m11777b(Context context) {
        this.f13223b.m12527a(context, "isTargetRequired", true);
    }

    /* renamed from: b */
    public final boolean m11776b(boolean z) {
        if (m11778b()) {
            return false;
        }
        if (z) {
            return true;
        }
        if (this.f13222a == null) {
            this.f13222a = new C2646b((byte) 0);
        }
        return this.f13222a.m11775a();
    }
}
