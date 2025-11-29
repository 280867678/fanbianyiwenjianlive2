package com.tencent.beacon.base.net.p033c;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.support.annotation.RequiresPermission;
import com.bumptech.glide.manager.DefaultConnectivityMonitorFactory;
import com.tencent.beacon.p023a.p025b.AbsAsyncTask;
import com.tencent.beacon.p023a.p028e.ELog;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.tencent.beacon.base.net.c.e */
/* loaded from: classes2.dex */
public final class NetworkStateReceiver extends BroadcastReceiver implements Runnable {

    /* renamed from: a */
    public static final List<AbstractC3291a> f9963a = new ArrayList();

    /* renamed from: b */
    public static volatile boolean f9964b = false;

    /* renamed from: c */
    public boolean f9965c = true;

    /* renamed from: d */
    public volatile boolean f9966d = false;

    /* compiled from: NetworkStateReceiver.java */
    /* renamed from: com.tencent.beacon.base.net.c.e$a */
    /* loaded from: classes2.dex */
    public interface AbstractC3291a {
        /* renamed from: a */
        void mo12529a();

        /* renamed from: b */
        void mo12524b();
    }

    /* renamed from: a */
    private void m12771a() {
        synchronized (f9963a) {
            for (AbstractC3291a aVar : f9963a) {
                aVar.mo12529a();
            }
        }
    }

    /* renamed from: b */
    private void m12768b() {
        synchronized (f9963a) {
            for (AbstractC3291a aVar : f9963a) {
                aVar.mo12524b();
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (this.f9965c) {
            this.f9965c = false;
        } else if (!this.f9966d) {
            AbsAsyncTask.m13063a().mo13048a(this);
        }
    }

    @Override // java.lang.Runnable
    @RequiresPermission(DefaultConnectivityMonitorFactory.NETWORK_PERMISSION)
    public void run() {
        this.f9966d = true;
        if (NetUtils.m12772d()) {
            ELog.m12899d("[net] current network available!", new Object[0]);
            m12771a();
        } else {
            ELog.m12899d("[net] current network unavailable!", new Object[0]);
            m12768b();
        }
        this.f9966d = false;
    }

    /* renamed from: a */
    public static void m12770a(Context context, AbstractC3291a aVar) {
        if (context == null) {
            ELog.m12904b("[net] context == null!", new Object[0]);
            return;
        }
        synchronized (f9963a) {
            f9963a.add(aVar);
        }
        if (!f9964b) {
            context.registerReceiver(new NetworkStateReceiver(), new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            f9964b = true;
        }
    }

    /* renamed from: a */
    public static void m12769a(AbstractC3291a aVar) {
        synchronized (f9963a) {
            f9963a.remove(aVar);
        }
    }
}
