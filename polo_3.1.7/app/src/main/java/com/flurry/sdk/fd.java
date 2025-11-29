package com.flurry.sdk;

import android.content.Context;
import com.bumptech.glide.manager.DefaultConnectivityMonitorFactory;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class fd {

    /* renamed from: a  reason: collision with root package name */
    public static AtomicBoolean f2015a;

    /* renamed from: b  reason: collision with root package name */
    public static AtomicBoolean f2016b;

    /* renamed from: c  reason: collision with root package name */
    public static AtomicBoolean f2017c;

    /* renamed from: d  reason: collision with root package name */
    public static AtomicBoolean f2018d;

    public static boolean a() {
        AtomicBoolean atomicBoolean = f2015a;
        if (atomicBoolean != null) {
            return atomicBoolean.get();
        }
        AtomicBoolean atomicBoolean2 = new AtomicBoolean(a("android.permission.ACCESS_FINE_LOCATION"));
        f2015a = atomicBoolean2;
        return atomicBoolean2.get();
    }

    public static boolean b() {
        AtomicBoolean atomicBoolean = f2016b;
        if (atomicBoolean != null) {
            return atomicBoolean.get();
        }
        AtomicBoolean atomicBoolean2 = new AtomicBoolean(a("android.permission.ACCESS_COARSE_LOCATION"));
        f2016b = atomicBoolean2;
        return atomicBoolean2.get();
    }

    public static boolean c() {
        AtomicBoolean atomicBoolean = f2017c;
        if (atomicBoolean != null) {
            return atomicBoolean.get();
        }
        AtomicBoolean atomicBoolean2 = new AtomicBoolean(a(DefaultConnectivityMonitorFactory.NETWORK_PERMISSION));
        f2017c = atomicBoolean2;
        return atomicBoolean2.get();
    }

    public static boolean d() {
        AtomicBoolean atomicBoolean = f2018d;
        if (atomicBoolean != null) {
            return atomicBoolean.get();
        }
        AtomicBoolean atomicBoolean2 = new AtomicBoolean(a("android.permission.READ_PHONE_STATE"));
        f2018d = atomicBoolean2;
        return atomicBoolean2.get();
    }

    public static boolean a(String str) {
        Context a2 = b.a();
        if (a2 != null) {
            return a2.checkCallingOrSelfPermission(str) == 0;
        }
        cy.a(6, "PermissionUtil", "Context is null when checking permission.");
        return false;
    }
}
