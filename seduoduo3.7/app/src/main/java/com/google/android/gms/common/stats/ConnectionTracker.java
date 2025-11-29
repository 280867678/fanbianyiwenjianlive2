package com.google.android.gms.common.stats;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.util.Log;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.util.ClientLibraryUtils;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.Collections;
import java.util.List;

@KeepForSdk
/* loaded from: classes.dex */
public class ConnectionTracker {

    /* renamed from: b */
    public static volatile ConnectionTracker f20041b;

    /* renamed from: d */
    public final List<String> f20043d;

    /* renamed from: e */
    public final List<String> f20044e;

    /* renamed from: f */
    public final List<String> f20045f;

    /* renamed from: g */
    public final List<String> f20046g;

    /* renamed from: a */
    public static final Object f20040a = new Object();
    @VisibleForTesting

    /* renamed from: c */
    public static boolean f20042c = false;

    public ConnectionTracker() {
        List<String> list = Collections.EMPTY_LIST;
        this.f20043d = list;
        this.f20044e = list;
        this.f20045f = list;
        this.f20046g = list;
    }

    @KeepForSdk
    /* renamed from: a */
    public static ConnectionTracker m24775a() {
        if (f20041b == null) {
            synchronized (f20040a) {
                if (f20041b == null) {
                    f20041b = new ConnectionTracker();
                }
            }
        }
        return f20041b;
    }

    /* renamed from: a */
    public final boolean m24772a(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i) {
        ComponentName component = intent.getComponent();
        if (!(component == null ? false : ClientLibraryUtils.m24763a(context, component.getPackageName()))) {
            return context.bindService(intent, serviceConnection, i);
        }
        Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
        return false;
    }

    @KeepForSdk
    /* renamed from: a */
    public boolean m24774a(Context context, Intent intent, ServiceConnection serviceConnection, int i) {
        return m24772a(context, context.getClass().getName(), intent, serviceConnection, i);
    }

    @KeepForSdk
    @SuppressLint({"UntrackedBindService"})
    /* renamed from: a */
    public void m24773a(Context context, ServiceConnection serviceConnection) {
        context.unbindService(serviceConnection);
    }
}
