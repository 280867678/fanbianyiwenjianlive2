package org.aspectj.p543b.p544a;

import io.fabric.sdk.android.services.common.IdManager;
import java.util.Stack;
import org.aspectj.lang.NoAspectBoundException;
import org.aspectj.p543b.C20266a;
import org.aspectj.p543b.p544a.p545a.AbstractC20271c;
import org.aspectj.p543b.p544a.p545a.AbstractC20272d;
import org.aspectj.p543b.p544a.p545a.C20273e;
import org.aspectj.p543b.p544a.p545a.C20278f;

/* renamed from: org.aspectj.b.a.d */
/* loaded from: classes.dex */
public class C20282d {

    /* renamed from: a */
    private static AbstractC20272d f62586a;

    /* renamed from: b */
    private AbstractC20271c f62587b = f62586a.mo7234a();

    static {
        m7206k();
    }

    /* renamed from: h */
    private Stack m7209h() {
        return this.f62587b.mo7232a();
    }

    /* renamed from: a */
    public void m7219a(Object obj) {
        m7209h().push(obj);
    }

    /* renamed from: b */
    public void m7215b(Object obj) {
        m7209h().push(new C20266a(obj));
    }

    /* renamed from: a */
    public void m7217a(Object[] objArr) {
        m7209h().push(new C20281c(objArr));
    }

    /* renamed from: a */
    public void m7221a() {
        Stack h = m7209h();
        h.pop();
        if (h.isEmpty()) {
            this.f62587b.mo7231b();
        }
    }

    /* renamed from: b */
    public Object m7216b() {
        Stack h = m7209h();
        if (!h.isEmpty()) {
            return h.peek();
        }
        throw new NoAspectBoundException();
    }

    /* renamed from: a */
    public Object m7220a(int i) {
        C20266a d = m7213d();
        if (d == null) {
            return null;
        }
        return d.mo7222a(i);
    }

    /* renamed from: c */
    public Object m7214c() {
        C20266a d = m7213d();
        if (d != null) {
            return d.m7248a();
        }
        throw new NoAspectBoundException();
    }

    /* renamed from: d */
    public C20266a m7213d() {
        Stack h = m7209h();
        if (h.isEmpty()) {
            return null;
        }
        return (C20266a) h.peek();
    }

    /* renamed from: e */
    public C20266a m7212e() {
        Stack h = m7209h();
        if (h.isEmpty()) {
            return null;
        }
        return (C20266a) h.elementAt(0);
    }

    /* renamed from: f */
    public boolean m7211f() {
        return !m7209h().isEmpty();
    }

    /* renamed from: i */
    private static AbstractC20272d m7208i() {
        return new C20273e();
    }

    /* renamed from: j */
    private static AbstractC20272d m7207j() {
        return new C20278f();
    }

    /* renamed from: k */
    private static void m7206k() {
        String a = m7218a("aspectj.runtime.cflowstack.usethreadlocal", "unspecified");
        boolean z = false;
        if (!a.equals("unspecified") ? a.equals("yes") || a.equals("true") : System.getProperty("java.class.version", IdManager.f55882c).compareTo("46.0") >= 0) {
            z = true;
        }
        if (z) {
            f62586a = m7208i();
        } else {
            f62586a = m7207j();
        }
    }

    /* renamed from: a */
    private static String m7218a(String str, String str2) {
        try {
            return System.getProperty(str, str2);
        } catch (SecurityException unused) {
            return str2;
        }
    }

    /* renamed from: g */
    public static String m7210g() {
        return f62586a.getClass().getName();
    }
}
