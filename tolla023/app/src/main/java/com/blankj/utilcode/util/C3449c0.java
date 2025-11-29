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
import com.blankj.utilcode.util.C3438a0;
import com.blankj.utilcode.util.C3474o;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p063c.p120j.p189c.C2807f;

/* renamed from: com.blankj.utilcode.util.c0 */
/* loaded from: classes.dex */
public class C3449c0 {

    /* renamed from: com.blankj.utilcode.util.c0$a */
    /* loaded from: classes.dex */
    public static final class C3450a {

        /* renamed from: a */
        private String f13900a;

        /* renamed from: b */
        private LinkedHashMap<String, String> f13901b = new LinkedHashMap<>();

        /* renamed from: c */
        private LinkedHashMap<String, String> f13902c = new LinkedHashMap<>();

        public C3450a(String str) {
            this.f13900a = str;
        }

        /* renamed from: b */
        private void m15307b(Map<String, String> map, String str, String str2) {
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
        public void m15308a(String str, String str2) {
            m15307b(this.f13901b, str, str2);
        }

        /* renamed from: c */
        public String m15306c() {
            StringBuilder sb = new StringBuilder();
            for (Map.Entry<String, String> entry : this.f13902c.entrySet()) {
                sb.append(entry.getKey());
                sb.append(": ");
                sb.append(entry.getValue());
                sb.append("\n");
            }
            return sb.toString();
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            String str = "************* " + this.f13900a + " Head ****************\n";
            sb.append(str);
            for (Map.Entry<String, String> entry : this.f13901b.entrySet()) {
                sb.append(entry.getKey());
                sb.append(": ");
                sb.append(entry.getValue());
                sb.append("\n");
            }
            sb.append("Rom Info           : ");
            sb.append(C3491r.m15148c());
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
            sb.append(C3451d.m15303c());
            sb.append("\n");
            sb.append("App VersionCode    : ");
            sb.append(C3451d.m15305a());
            sb.append("\n");
            sb.append(m15306c());
            sb.append(str);
            sb.append("\n");
            return sb.toString();
        }
    }

    /* renamed from: A */
    public static boolean m15345A() {
        return C3493s.m15139a();
    }

    /* renamed from: B */
    public static boolean m15344B(String str) {
        return C3497w.m15125d(str);
    }

    /* renamed from: C */
    public static View m15343C(int i) {
        return C3452d0.m15300b(i);
    }

    /* renamed from: D */
    public static void m15342D() {
        m15341E(C3442b.m15370f());
    }

    /* renamed from: E */
    private static void m15341E(Runnable... runnableArr) {
        for (Runnable runnable : runnableArr) {
            C3498x.m15123b().execute(runnable);
        }
    }

    /* renamed from: F */
    public static void m15340F(C3438a0.C3439a c3439a) {
        C3444b0.f13883a.m15350s(c3439a);
    }

    /* renamed from: G */
    public static void m15339G(Runnable runnable) {
        C3498x.m15120e(runnable);
    }

    /* renamed from: H */
    public static void m15338H(Runnable runnable, long j) {
        C3498x.m15119f(runnable, j);
    }

    /* renamed from: I */
    public static void m15337I(Application application) {
        C3444b0.f13883a.m15346w(application);
    }

    /* renamed from: J */
    public static Bitmap m15336J(View view) {
        return C3457i.m15290a(view);
    }

    /* renamed from: K */
    public static boolean m15335K(String str, String str2, boolean z) {
        return C3454f.m15295b(str, str2, z);
    }

    /* renamed from: a */
    public static void m15334a(C3438a0.C3439a c3439a) {
        C3444b0.f13883a.m15365d(c3439a);
    }

    /* renamed from: b */
    public static boolean m15333b(File file) {
        return C3455g.m15294a(file);
    }

    /* renamed from: c */
    public static boolean m15332c(File file) {
        return C3455g.m15293b(file);
    }

    /* renamed from: d */
    public static int m15331d(float f) {
        return C3496v.m15129a(f);
    }

    /* renamed from: e */
    public static void m15330e(Activity activity) {
        C3460l.m15284a(activity);
    }

    /* renamed from: f */
    public static String m15329f(String str, Object... objArr) {
        return C3497w.m15128a(str, objArr);
    }

    /* renamed from: g */
    public static String m15328g(String str) {
        return C3459k.m15286a(str);
    }

    /* renamed from: h */
    public static List<Activity> m15327h() {
        return C3444b0.f13883a.m15360i();
    }

    /* renamed from: i */
    public static int m15326i() {
        return C3495u.m15131a();
    }

    /* renamed from: j */
    public static Application m15325j() {
        return C3444b0.f13883a.m15356m();
    }

    /* renamed from: k */
    public static String m15324k() {
        return C3490q.m15154a();
    }

    /* renamed from: l */
    public static File m15323l(String str) {
        return C3455g.m15292c(str);
    }

    /* renamed from: m */
    public static String m15322m(Throwable th) {
        return C3504y.m15114a(th);
    }

    /* renamed from: n */
    public static C2807f m15321n() {
        return C3456h.m15291a();
    }

    /* renamed from: o */
    public static Intent m15320o(String str, boolean z) {
        return C3458j.m15288b(str, z);
    }

    /* renamed from: p */
    public static int m15319p() {
        return C3453e.m15298a();
    }

    /* renamed from: q */
    public static Notification m15318q(C3474o.C3475a c3475a, C3438a0.AbstractC3440b<C0449g.C0452c> abstractC3440b) {
        return C3474o.m15204a(c3475a, abstractC3440b);
    }

    /* renamed from: r */
    public static C3494t m15317r() {
        return C3494t.m15138a("Utils");
    }

    /* renamed from: s */
    public static int m15316s() {
        return C3453e.m15297b();
    }

    /* renamed from: t */
    public static String m15315t(int i) {
        return C3497w.m15127b(i);
    }

    /* renamed from: u */
    public static void m15314u(Application application) {
        C3444b0.f13883a.m15355n(application);
    }

    /* renamed from: v */
    public static boolean m15313v(Activity activity) {
        return C3437a.m15387a(activity);
    }

    /* renamed from: w */
    public static boolean m15312w() {
        return C3444b0.f13883a.m15354o();
    }

    /* renamed from: x */
    public static boolean m15311x() {
        return C3476p.m15177t();
    }

    /* renamed from: y */
    public static boolean m15310y(Intent intent) {
        return C3458j.m15287c(intent);
    }

    /* renamed from: z */
    public static boolean m15309z() {
        return C3452d0.m15301a();
    }
}
