package com.crashlytics.android.core;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.crashlytics.android.core.x */
/* loaded from: classes2.dex */
class C4307x {

    /* renamed from: a */
    private static final IntentFilter f12596a = new IntentFilter("android.intent.action.BATTERY_CHANGED");

    /* renamed from: b */
    private static final IntentFilter f12597b = new IntentFilter("android.intent.action.ACTION_POWER_CONNECTED");

    /* renamed from: c */
    private static final IntentFilter f12598c = new IntentFilter("android.intent.action.ACTION_POWER_DISCONNECTED");

    /* renamed from: e */
    private final Context f12600e;

    /* renamed from: h */
    private boolean f12603h;

    /* renamed from: g */
    private final BroadcastReceiver f12602g = new BroadcastReceiver() { // from class: com.crashlytics.android.core.x.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            C4307x.this.f12603h = true;
        }
    };

    /* renamed from: f */
    private final BroadcastReceiver f12601f = new BroadcastReceiver() { // from class: com.crashlytics.android.core.x.2
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            C4307x.this.f12603h = false;
        }
    };

    /* renamed from: d */
    private final AtomicBoolean f12599d = new AtomicBoolean(false);

    public C4307x(Context context) {
        this.f12600e = context;
    }

    /* renamed from: a */
    public void m56256a() {
        boolean z = true;
        if (!this.f12599d.getAndSet(true)) {
            Intent registerReceiver = this.f12600e.registerReceiver(null, f12596a);
            int i = -1;
            if (registerReceiver != null) {
                i = registerReceiver.getIntExtra("status", -1);
            }
            if (!(i == 2 || i == 5)) {
                z = false;
            }
            this.f12603h = z;
            this.f12600e.registerReceiver(this.f12602g, f12597b);
            this.f12600e.registerReceiver(this.f12601f, f12598c);
        }
    }

    /* renamed from: b */
    public boolean m56254b() {
        return this.f12603h;
    }

    /* renamed from: c */
    public void m56253c() {
        if (this.f12599d.getAndSet(false)) {
            this.f12600e.unregisterReceiver(this.f12602g);
            this.f12600e.unregisterReceiver(this.f12601f);
        }
    }
}
