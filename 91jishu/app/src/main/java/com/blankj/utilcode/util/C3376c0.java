package com.blankj.utilcode.util;

import android.app.Activity;
import android.app.Application;
import android.app.Notification;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import androidx.core.app.C0449g;
import com.blankj.utilcode.util.C3365a0;
import com.blankj.utilcode.util.C3401o;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p063c.p118i.p187c.C2783f;

/* renamed from: com.blankj.utilcode.util.c0 */
/* loaded from: classes.dex */
public class C3376c0 {

    /* renamed from: com.blankj.utilcode.util.c0$a */
    /* loaded from: classes.dex */
    public static final class C3377a {

        /* renamed from: a */
        private String f13727a;

        /* renamed from: b */
        private LinkedHashMap<String, String> f13728b = new LinkedHashMap<>();

        /* renamed from: c */
        private LinkedHashMap<String, String> f13729c = new LinkedHashMap<>();

        public C3377a(String str) {
            this.f13727a = str;
        }

        /* renamed from: b */
        private void m14398b(Map<String, String> map, String str, String str2) {
            int length;
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                return;
            }
            if (19 - str.length() > 0) {
                str = str + "                   ".substring(0, length);
            }
            map.put(str, str2);
        }

        /* renamed from: a */
        public void m14399a(String str, String str2) {
            m14398b(this.f13728b, str, str2);
        }

        /* renamed from: c */
        public String m14397c() {
            StringBuilder sb = new StringBuilder();
            for (Map.Entry<String, String> entry : this.f13729c.entrySet()) {
                sb.append(entry.getKey());
                sb.append(": ");
                sb.append(entry.getValue());
                sb.append("\n");
            }
            return sb.toString();
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            String str = "************* " + this.f13727a + " Head ****************\n";
            sb.append(str);
            for (Map.Entry<String, String> entry : this.f13728b.entrySet()) {
                sb.append(entry.getKey());
                sb.append(": ");
                sb.append(entry.getValue());
                sb.append("\n");
            }
            sb.append("Rom Info           : ");
            sb.append(C3418r.m14237c());
            sb.append("\n");
            sb.append("Device Manufacturer: ");
            sb.append(Build.MANUFACTURER);
            sb.append("\n");
            sb.append("Device Model       : ");
            sb.append(Build.MODEL);
            sb.append("\n");
            sb.append("Android Version    : ");
            sb.append(Build.VERSION.RELEASE);
            sb.append("\n");
            sb.append("Android SDK        : ");
            sb.append(Build.VERSION.SDK_INT);
            sb.append("\n");
            sb.append("App VersionName    : ");
            sb.append(C3378d.m14394c());
            sb.append("\n");
            sb.append("App VersionCode    : ");
            sb.append(C3378d.m14396a());
            sb.append("\n");
            sb.append(m14397c());
            sb.append(str);
            sb.append("\n");
            return sb.toString();
        }
    }

    /* renamed from: A */
    public static boolean m14435A(String str) {
        return C3424w.m14214d(str);
    }

    /* renamed from: B */
    public static View m14434B(int i) {
        return C3379d0.m14391b(i);
    }

    /* renamed from: C */
    public static void m14433C() {
        m14432D(C3369b.m14460f());
    }

    /* renamed from: D */
    private static void m14432D(Runnable... runnableArr) {
        for (Runnable runnable : runnableArr) {
            C3425x.m14212b().execute(runnable);
        }
    }

    /* renamed from: E */
    public static void m14431E(C3365a0.C3366a c3366a) {
        C3371b0.f13710a.m14440s(c3366a);
    }

    /* renamed from: F */
    public static void m14430F(Runnable runnable) {
        C3425x.m14209e(runnable);
    }

    /* renamed from: G */
    public static void m14429G(Runnable runnable, long j) {
        C3425x.m14208f(runnable, j);
    }

    /* renamed from: H */
    public static void m14428H(Application application) {
        C3371b0.f13710a.m14436w(application);
    }

    /* renamed from: I */
    public static Bitmap m14427I(View view) {
        return C3384i.m14379a(view);
    }

    /* renamed from: J */
    public static boolean m14426J(String str, String str2, boolean z) {
        return C3381f.m14386b(str, str2, z);
    }

    /* renamed from: a */
    public static void m14425a(C3365a0.C3366a c3366a) {
        C3371b0.f13710a.m14455d(c3366a);
    }

    /* renamed from: b */
    public static boolean m14424b(File file) {
        return C3382g.m14385a(file);
    }

    /* renamed from: c */
    public static boolean m14423c(File file) {
        return C3382g.m14383c(file);
    }

    /* renamed from: d */
    public static int m14422d(float f) {
        return C3423v.m14218a(f);
    }

    /* renamed from: e */
    public static void m14421e(Activity activity) {
        C3387l.m14373a(activity);
    }

    /* renamed from: f */
    public static String m14420f(String str, Object... objArr) {
        return C3424w.m14217a(str, objArr);
    }

    /* renamed from: g */
    public static String m14419g(String str) {
        return C3386k.m14375a(str);
    }

    /* renamed from: h */
    public static List<Activity> m14418h() {
        return C3371b0.f13710a.m14450i();
    }

    /* renamed from: i */
    public static int m14417i() {
        return C3422u.m14220a();
    }

    /* renamed from: j */
    public static Application m14416j() {
        return C3371b0.f13710a.m14446m();
    }

    /* renamed from: k */
    public static String m14415k() {
        return C3417q.m14243a();
    }

    /* renamed from: l */
    public static File m14414l(String str) {
        return C3382g.m14382d(str);
    }

    /* renamed from: m */
    public static String m14413m(Throwable th) {
        return C3431y.m14203a(th);
    }

    /* renamed from: n */
    public static C2783f m14412n() {
        return C3383h.m14380a();
    }

    /* renamed from: o */
    public static Intent m14411o(String str, boolean z) {
        return C3385j.m14377b(str, z);
    }

    /* renamed from: p */
    public static int m14410p() {
        return C3380e.m14389a();
    }

    /* renamed from: q */
    public static Notification m14409q(C3401o.C3402a c3402a, C3365a0.AbstractC3367b<C0449g.C0452c> abstractC3367b) {
        return C3401o.m14293a(c3402a, abstractC3367b);
    }

    /* renamed from: r */
    public static C3421t m14408r() {
        return C3421t.m14227a("Utils");
    }

    /* renamed from: s */
    public static int m14407s() {
        return C3380e.m14388b();
    }

    /* renamed from: t */
    public static void m14406t(Application application) {
        C3371b0.f13710a.m14445n(application);
    }

    /* renamed from: u */
    public static boolean m14405u(Activity activity) {
        return C3364a.m14477a(activity);
    }

    /* renamed from: v */
    public static boolean m14404v() {
        return C3371b0.f13710a.m14444o();
    }

    /* renamed from: w */
    public static boolean m14403w() {
        return C3403p.m14266t();
    }

    /* renamed from: x */
    public static boolean m14402x(Intent intent) {
        return C3385j.m14376c(intent);
    }

    /* renamed from: y */
    public static boolean m14401y() {
        return C3379d0.m14392a();
    }

    /* renamed from: z */
    public static boolean m14400z() {
        return C3420s.m14228a();
    }
}
