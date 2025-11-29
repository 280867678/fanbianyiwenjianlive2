package org.aspectj.p543b.p544a;

import io.fabric.sdk.android.services.common.IdManager;
import org.aspectj.p543b.p544a.p545a.AbstractC20268a;
import org.aspectj.p543b.p544a.p545a.AbstractC20272d;
import org.aspectj.p543b.p544a.p545a.C20273e;
import org.aspectj.p543b.p544a.p545a.C20278f;

/* renamed from: org.aspectj.b.a.b */
/* loaded from: classes.dex */
public class C20280b {

    /* renamed from: a */
    private static AbstractC20272d f62583a;

    /* renamed from: b */
    private AbstractC20268a f62584b = f62583a.mo7233b();

    static {
        m7223g();
    }

    /* renamed from: a */
    public void m7230a() {
        this.f62584b.mo7239a();
    }

    /* renamed from: b */
    public void m7228b() {
        this.f62584b.mo7238b();
        if (!this.f62584b.mo7237c()) {
            this.f62584b.mo7236d();
        }
    }

    /* renamed from: c */
    public boolean m7227c() {
        return this.f62584b.mo7237c();
    }

    /* renamed from: e */
    private static AbstractC20272d m7225e() {
        return new C20273e();
    }

    /* renamed from: f */
    private static AbstractC20272d m7224f() {
        return new C20278f();
    }

    /* renamed from: g */
    private static void m7223g() {
        String a = m7229a("aspectj.runtime.cflowstack.usethreadlocal", "unspecified");
        boolean z = false;
        if (!a.equals("unspecified") ? a.equals("yes") || a.equals("true") : System.getProperty("java.class.version", IdManager.f55882c).compareTo("46.0") >= 0) {
            z = true;
        }
        if (z) {
            f62583a = m7225e();
        } else {
            f62583a = m7224f();
        }
    }

    /* renamed from: a */
    private static String m7229a(String str, String str2) {
        try {
            return System.getProperty(str, str2);
        } catch (SecurityException unused) {
            return str2;
        }
    }

    /* renamed from: d */
    public static String m7226d() {
        return f62583a.getClass().getName();
    }
}
