package com.kuaishou.weapon.p0;

import android.os.Build;
import com.kuaishou.weapon.p0.jni.Engine;
import java.lang.reflect.Method;

/* renamed from: com.kuaishou.weapon.p0.ʼᵢ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0113 {

    /* renamed from: ʻ  reason: contains not printable characters */
    public static int f132;

    /* renamed from: ʼ  reason: contains not printable characters */
    public static boolean f133;

    public C0113() {
        m1608();
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    private int m1607(Method method) {
        try {
            int i = f132;
            if (i > 1 && method != null) {
                return Engine.mmo(method, i, method.getModifiers());
            }
            return 0;
        } catch (Exception unused) {
            return 0;
        }
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    private void m1608() {
        if (!Engine.loadSuccess || f133) {
            return;
        }
        boolean m1604 = C0111.m1604();
        int i = Build.VERSION.SDK_INT;
        if (m1604 && i < 29 && i > 22) {
            f132 = Engine.off();
        }
        f133 = true;
    }

    /* renamed from: ʽ  reason: contains not printable characters */
    private boolean m1609() {
        return f133 && f132 > 1;
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public int m1610() {
        if (m1609()) {
            long m1602 = C0109.f121.m1602();
            long m16022 = C0109.f120.m1602();
            if (f132 != m1602) {
                return -1;
            }
            return (int) m16022;
        }
        return -1;
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public int m1611(int i, Class cls, String str, Object... objArr) {
        Method m1747;
        try {
            if (m1609() && (m1747 = C0147.m1747(cls, str, objArr)) != null) {
                return Engine.mqc(m1747, i);
            }
            return 0;
        } catch (Exception unused) {
            return 0;
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public int m1612(Class cls, String str, Object... objArr) {
        try {
            if (!m1609()) {
                return 0;
            }
            return m1607(C0147.m1747(cls, str, objArr));
        } catch (Exception unused) {
            return 0;
        }
    }
}
