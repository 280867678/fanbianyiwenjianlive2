package com.google.android.gms.common.stats;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.util.Log;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.util.C2955e;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.Collections;
import java.util.List;

@KeepForSdk
/* renamed from: com.google.android.gms.common.stats.a */
/* loaded from: classes.dex */
public class C2933a {

    /* renamed from: b */
    private static volatile C2933a f19720b;

    /* renamed from: d */
    private final List<String> f19722d = Collections.EMPTY_LIST;

    /* renamed from: e */
    private final List<String> f19723e = Collections.EMPTY_LIST;

    /* renamed from: f */
    private final List<String> f19724f = Collections.EMPTY_LIST;

    /* renamed from: g */
    private final List<String> f19725g = Collections.EMPTY_LIST;

    /* renamed from: a */
    private static final Object f19719a = new Object();
    @VisibleForTesting

    /* renamed from: c */
    private static boolean f19721c = false;

    @KeepForSdk
    /* renamed from: a */
    public static C2933a m18536a() {
        if (f19720b == null) {
            synchronized (f19719a) {
                if (f19720b == null) {
                    f19720b = new C2933a();
                }
            }
        }
        return f19720b;
    }

    private C2933a() {
    }

    /* renamed from: a */
    public final boolean m18533a(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i) {
        ComponentName component = intent.getComponent();
        if (!(component == null ? false : C2955e.m18465b(context, component.getPackageName()))) {
            return context.bindService(intent, serviceConnection, i);
        }
        Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
        return false;
    }

    @KeepForSdk
    /* renamed from: a */
    public boolean m18535a(Context context, Intent intent, ServiceConnection serviceConnection, int i) {
        return m18533a(context, context.getClass().getName(), intent, serviceConnection, i);
    }

    @KeepForSdk
    @SuppressLint({"UntrackedBindService"})
    /* renamed from: a */
    public void m18534a(Context context, ServiceConnection serviceConnection) {
        context.unbindService(serviceConnection);
    }
}
