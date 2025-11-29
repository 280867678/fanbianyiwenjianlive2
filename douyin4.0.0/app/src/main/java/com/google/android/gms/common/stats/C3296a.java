package com.google.android.gms.common.stats;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.util.Log;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.util.C3318e;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.Collections;
import java.util.List;

@KeepForSdk
/* renamed from: com.google.android.gms.common.stats.a */
/* loaded from: classes.dex */
public class C3296a {

    /* renamed from: b */
    private static volatile C3296a f21746b;

    /* renamed from: d */
    private final List<String> f21748d = Collections.EMPTY_LIST;

    /* renamed from: e */
    private final List<String> f21749e = Collections.EMPTY_LIST;

    /* renamed from: f */
    private final List<String> f21750f = Collections.EMPTY_LIST;

    /* renamed from: g */
    private final List<String> f21751g = Collections.EMPTY_LIST;

    /* renamed from: a */
    private static final Object f21745a = new Object();
    @VisibleForTesting

    /* renamed from: c */
    private static boolean f21747c = false;

    @KeepForSdk
    /* renamed from: a */
    public static C3296a m21121a() {
        if (f21746b == null) {
            synchronized (f21745a) {
                if (f21746b == null) {
                    f21746b = new C3296a();
                }
            }
        }
        return f21746b;
    }

    private C3296a() {
    }

    /* renamed from: a */
    public final boolean m21118a(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i) {
        ComponentName component = intent.getComponent();
        if (!(component == null ? false : C3318e.m21050b(context, component.getPackageName()))) {
            return context.bindService(intent, serviceConnection, i);
        }
        Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
        return false;
    }

    @KeepForSdk
    /* renamed from: a */
    public boolean m21120a(Context context, Intent intent, ServiceConnection serviceConnection, int i) {
        return m21118a(context, context.getClass().getName(), intent, serviceConnection, i);
    }

    @KeepForSdk
    @SuppressLint({"UntrackedBindService"})
    /* renamed from: a */
    public void m21119a(Context context, ServiceConnection serviceConnection) {
        context.unbindService(serviceConnection);
    }
}
