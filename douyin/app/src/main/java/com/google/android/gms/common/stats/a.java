package com.google.android.gms.common.stats;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.util.Log;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.common.util.e;
import java.util.Collections;
import java.util.List;

@KeepForSdk
/* loaded from: classes.dex */
public class a {
    private static final Object e = new Object();
    private static volatile a f;
    @VisibleForTesting
    private static boolean g;

    /* renamed from: a  reason: collision with root package name */
    private final List<String> f6070a;

    /* renamed from: b  reason: collision with root package name */
    private final List<String> f6071b;

    /* renamed from: c  reason: collision with root package name */
    private final List<String> f6072c;

    /* renamed from: d  reason: collision with root package name */
    private final List<String> f6073d;

    private a() {
        List<String> list = Collections.EMPTY_LIST;
        this.f6070a = list;
        this.f6071b = list;
        this.f6072c = list;
        this.f6073d = list;
    }

    @KeepForSdk
    public static a a() {
        if (f == null) {
            synchronized (e) {
                if (f == null) {
                    f = new a();
                }
            }
        }
        return f;
    }

    public final boolean a(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i) {
        ComponentName component = intent.getComponent();
        if (!(component == null ? false : e.c(context, component.getPackageName()))) {
            return context.bindService(intent, serviceConnection, i);
        }
        Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
        return false;
    }

    @KeepForSdk
    public boolean a(Context context, Intent intent, ServiceConnection serviceConnection, int i) {
        return a(context, context.getClass().getName(), intent, serviceConnection, i);
    }

    @KeepForSdk
    @SuppressLint({"UntrackedBindService"})
    public void a(Context context, ServiceConnection serviceConnection) {
        context.unbindService(serviceConnection);
    }
}
