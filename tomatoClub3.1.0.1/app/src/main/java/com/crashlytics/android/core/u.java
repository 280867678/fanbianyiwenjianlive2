package com.crashlytics.android.core;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.support.v4.app.NotificationCompat;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: DevicePowerStateListener.java */
/* loaded from: classes.dex */
class u {
    private static final IntentFilter f = new IntentFilter("android.intent.action.BATTERY_CHANGED");
    private static final IntentFilter g = new IntentFilter("android.intent.action.ACTION_POWER_CONNECTED");
    private static final IntentFilter h = new IntentFilter("android.intent.action.ACTION_POWER_DISCONNECTED");
    private final Context b;
    private boolean e;
    private final BroadcastReceiver d = new a();
    private final BroadcastReceiver c = new b();
    private final AtomicBoolean a = new AtomicBoolean(false);

    /* compiled from: DevicePowerStateListener.java */
    /* loaded from: classes.dex */
    class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            u.this.e = true;
        }
    }

    /* compiled from: DevicePowerStateListener.java */
    /* loaded from: classes.dex */
    class b extends BroadcastReceiver {
        b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            u.this.e = false;
        }
    }

    public u(Context context) {
        this.b = context;
    }

    public void b() {
        boolean z = true;
        if (!this.a.getAndSet(true)) {
            Intent registerReceiver = this.b.registerReceiver(null, f);
            int i = -1;
            if (registerReceiver != null) {
                i = registerReceiver.getIntExtra(NotificationCompat.CATEGORY_STATUS, -1);
            }
            if (!(i == 2 || i == 5)) {
                z = false;
            }
            this.e = z;
            this.b.registerReceiver(this.d, g);
            this.b.registerReceiver(this.c, h);
        }
    }

    public boolean c() {
        return this.e;
    }

    public void a() {
        if (this.a.getAndSet(false)) {
            this.b.unregisterReceiver(this.d);
            this.b.unregisterReceiver(this.c);
        }
    }
}
