package com.tencent.beacon.base.net.c;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.support.annotation.RequiresPermission;
import com.bumptech.glide.manager.DefaultConnectivityMonitorFactory;
import com.tencent.beacon.a.e.c;
import java.util.ArrayList;
import java.util.List;

/* compiled from: NetworkStateReceiver.java */
/* loaded from: classes2.dex */
public final class e extends BroadcastReceiver implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public static final List<a> f6053a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    public static volatile boolean f6054b = false;

    /* renamed from: c  reason: collision with root package name */
    public boolean f6055c = true;

    /* renamed from: d  reason: collision with root package name */
    public volatile boolean f6056d = false;

    /* compiled from: NetworkStateReceiver.java */
    /* loaded from: classes2.dex */
    public interface a {
        void a();

        void b();
    }

    private void a() {
        synchronized (f6053a) {
            for (a aVar : f6053a) {
                aVar.a();
            }
        }
    }

    private void b() {
        synchronized (f6053a) {
            for (a aVar : f6053a) {
                aVar.b();
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (this.f6055c) {
            this.f6055c = false;
        } else if (!this.f6056d) {
            com.tencent.beacon.a.b.a.a().a(this);
        }
    }

    @Override // java.lang.Runnable
    @RequiresPermission(DefaultConnectivityMonitorFactory.NETWORK_PERMISSION)
    public void run() {
        this.f6056d = true;
        if (d.d()) {
            c.d("[net] current network available!", new Object[0]);
            a();
        } else {
            c.d("[net] current network unavailable!", new Object[0]);
            b();
        }
        this.f6056d = false;
    }

    public static void a(Context context, a aVar) {
        if (context == null) {
            c.b("[net] context == null!", new Object[0]);
            return;
        }
        synchronized (f6053a) {
            f6053a.add(aVar);
        }
        if (!f6054b) {
            context.registerReceiver(new e(), new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            f6054b = true;
        }
    }

    public static void a(a aVar) {
        synchronized (f6053a) {
            f6053a.remove(aVar);
        }
    }
}
