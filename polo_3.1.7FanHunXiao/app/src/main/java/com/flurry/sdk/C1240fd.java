package com.flurry.sdk;

import android.content.Context;
import com.bumptech.glide.manager.DefaultConnectivityMonitorFactory;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.flurry.sdk.fd */
/* loaded from: classes.dex */
public final class C1240fd {

    /* renamed from: a */
    public static AtomicBoolean f2817a;

    /* renamed from: b */
    public static AtomicBoolean f2818b;

    /* renamed from: c */
    public static AtomicBoolean f2819c;

    /* renamed from: d */
    public static AtomicBoolean f2820d;

    /* renamed from: a */
    public static boolean m19460a() {
        AtomicBoolean atomicBoolean = f2817a;
        if (atomicBoolean != null) {
            return atomicBoolean.get();
        }
        AtomicBoolean atomicBoolean2 = new AtomicBoolean(m19459a("android.permission.ACCESS_FINE_LOCATION"));
        f2817a = atomicBoolean2;
        return atomicBoolean2.get();
    }

    /* renamed from: b */
    public static boolean m19458b() {
        AtomicBoolean atomicBoolean = f2818b;
        if (atomicBoolean != null) {
            return atomicBoolean.get();
        }
        AtomicBoolean atomicBoolean2 = new AtomicBoolean(m19459a("android.permission.ACCESS_COARSE_LOCATION"));
        f2818b = atomicBoolean2;
        return atomicBoolean2.get();
    }

    /* renamed from: c */
    public static boolean m19457c() {
        AtomicBoolean atomicBoolean = f2819c;
        if (atomicBoolean != null) {
            return atomicBoolean.get();
        }
        AtomicBoolean atomicBoolean2 = new AtomicBoolean(m19459a(DefaultConnectivityMonitorFactory.NETWORK_PERMISSION));
        f2819c = atomicBoolean2;
        return atomicBoolean2.get();
    }

    /* renamed from: d */
    public static boolean m19456d() {
        AtomicBoolean atomicBoolean = f2820d;
        if (atomicBoolean != null) {
            return atomicBoolean.get();
        }
        AtomicBoolean atomicBoolean2 = new AtomicBoolean(m19459a("android.permission.READ_PHONE_STATE"));
        f2820d = atomicBoolean2;
        return atomicBoolean2.get();
    }

    /* renamed from: a */
    public static boolean m19459a(String str) {
        Context a = C1038b.m19815a();
        if (a != null) {
            return a.checkCallingOrSelfPermission(str) == 0;
        }
        C1150cy.m19609a(6, "PermissionUtil", "Context is null when checking permission.");
        return false;
    }
}
