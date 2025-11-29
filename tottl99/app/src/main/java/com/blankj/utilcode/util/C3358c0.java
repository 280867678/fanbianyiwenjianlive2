package com.blankj.utilcode.util;

import android.app.Activity;
import android.app.Application;
import android.app.Notification;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import androidx.core.app.C0438g;
import com.blankj.utilcode.util.C3347a0;
import com.blankj.utilcode.util.C3383o;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p063c.p118i.p187c.C2765f;

/* renamed from: com.blankj.utilcode.util.c0 */
/* loaded from: classes.dex */
public class C3358c0 {

    /* renamed from: com.blankj.utilcode.util.c0$a */
    /* loaded from: classes.dex */
    public static final class C3359a {

        /* renamed from: a */
        private String f13721a;

        /* renamed from: b */
        private LinkedHashMap<String, String> f13722b = new LinkedHashMap<>();

        /* renamed from: c */
        private LinkedHashMap<String, String> f13723c = new LinkedHashMap<>();

        public C3359a(String str) {
            this.f13721a = str;
        }

        /* renamed from: b */
        private void m15425b(Map<String, String> map, String str, String str2) {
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
        public void mo12651a(String str, String str2) {
            m15425b(this.f13722b, str, str2);
        }

        /* renamed from: c */
        public String mo12652c() {
            StringBuilder sb = new StringBuilder();
            for (Map.Entry<String, String> entry : this.f13723c.entrySet()) {
                sb.append(entry.getKey());
                sb.append(": ");
                sb.append(entry.getValue());
                sb.append("\n");
            }
            return sb.toString();
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            String str = "************* " + this.f13721a + " Head ****************\n";
            sb.append(str);
            for (Map.Entry<String, String> entry : this.f13722b.entrySet()) {
                sb.append(entry.getKey());
                sb.append(": ");
                sb.append(entry.getValue());
                sb.append("\n");
            }
            sb.append("Rom Info           : ");
            sb.append(C3400r.m15589c());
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
            sb.append(C3360d.m15430c());
            sb.append("\n");
            sb.append("App VersionCode    : ");
            sb.append(C3360d.m15428a());
            sb.append("\n");
            sb.append(mo12652c());
            sb.append(str);
            sb.append("\n");
            return sb.toString();
        }
    }

    /* renamed from: A */
    public static boolean m15389A(String str) {
        return C3406w.m15612d(str);
    }

    /* renamed from: B */
    public static View m15390B(int i) {
        return C3361d0.m15433b(i);
    }

    /* renamed from: C */
    public static void m15391C() {
        m15392D(C3351b.m15364f());
    }

    /* renamed from: D */
    private static void m15392D(Runnable... runnableArr) {
        for (Runnable runnable : runnableArr) {
            C3407x.m15614b().execute(runnable);
        }
    }

    /* renamed from: E */
    public static void m15393E(C3347a0.C3348a c3348a) {
        C3353b0.f13704a.mo12646s(c3348a);
    }

    /* renamed from: F */
    public static void m15394F(Runnable runnable) {
        C3407x.m15617e(runnable);
    }

    /* renamed from: G */
    public static void m15395G(Runnable runnable, long j) {
        C3407x.m15618f(runnable, j);
    }

    /* renamed from: H */
    public static void m15396H(Application application) {
        C3353b0.f13704a.mo12647w(application);
    }

    /* renamed from: I */
    public static Bitmap m15397I(View view) {
        return C3366i.m15445a(view);
    }

    /* renamed from: J */
    public static boolean m15398J(String str, String str2, boolean z) {
        return C3363f.m15438b(str, str2, z);
    }

    /* renamed from: a */
    public static void m15399a(C3347a0.C3348a c3348a) {
        C3353b0.f13704a.mo12619d(c3348a);
    }

    /* renamed from: b */
    public static boolean m15400b(File file) {
        return C3364g.m15439a(file);
    }

    /* renamed from: c */
    public static boolean m15401c(File file) {
        return C3364g.m15441c(file);
    }

    /* renamed from: d */
    public static int m15402d(float f) {
        return C3405v.m15608a(f);
    }

    /* renamed from: e */
    public static void m15403e(Activity activity) {
        C3369l.m15451a(activity);
    }

    /* renamed from: f */
    public static String m15404f(String str, Object... objArr) {
        return C3406w.m15609a(str, objArr);
    }

    /* renamed from: g */
    public static String m15405g(String str) {
        return C3368k.m15449a(str);
    }

    /* renamed from: h */
    public static List<Activity> m15406h() {
        return C3353b0.f13704a.mo12620i();
    }

    /* renamed from: i */
    public static int m15407i() {
        return C3404u.m15606a();
    }

    /* renamed from: j */
    public static Application m15408j() {
        return C3353b0.f13704a.mo12621m();
    }

    /* renamed from: k */
    public static String m15409k() {
        return C3399q.m15583a();
    }

    /* renamed from: l */
    public static File m15410l(String str) {
        return C3364g.m15442d(str);
    }

    /* renamed from: m */
    public static String m15411m(Throwable th) {
        return C3413y.m15623a(th);
    }

    /* renamed from: n */
    public static C2765f m15412n() {
        return C3365h.m15444a();
    }

    /* renamed from: o */
    public static Intent m15413o(String str, boolean z) {
        return C3367j.m15447b(str, z);
    }

    /* renamed from: p */
    public static int m15414p() {
        return C3362e.m15435a();
    }

    /* renamed from: q */
    public static Notification m15415q(C3383o.C3384a c3384a, C3347a0.AbstractC3349b<C0438g.C0441c> abstractC3349b) {
        return C3383o.m15531a(c3384a, abstractC3349b);
    }

    /* renamed from: r */
    public static C3403t m15416r() {
        return C3403t.m15599a("Utils");
    }

    /* renamed from: s */
    public static int m15417s() {
        return C3362e.m15436b();
    }

    /* renamed from: t */
    public static void m15418t(Application application) {
        C3353b0.f13704a.mo12622n(application);
    }

    /* renamed from: u */
    public static boolean m15419u(Activity activity) {
        return C3346a.m15346a(activity);
    }

    /* renamed from: v */
    public static boolean m15420v() {
        return C3353b0.f13704a.mo12623o();
    }

    /* renamed from: w */
    public static boolean m15421w() {
        return C3385p.m15557t();
    }

    /* renamed from: x */
    public static boolean m15422x(Intent intent) {
        return C3367j.m15448c(intent);
    }

    /* renamed from: y */
    public static boolean m15423y() {
        return C3361d0.m15432a();
    }

    /* renamed from: z */
    public static boolean m15424z() {
        return C3402s.m15598a();
    }
}
