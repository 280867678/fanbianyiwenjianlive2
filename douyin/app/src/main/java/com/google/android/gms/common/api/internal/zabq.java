package com.google.android.gms.common.api.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* loaded from: classes.dex */
public final class zabq extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    private Context f5920a;

    /* renamed from: b  reason: collision with root package name */
    private final r1 f5921b;

    public zabq(r1 r1Var) {
        this.f5921b = r1Var;
    }

    public final void a(Context context) {
        this.f5920a = context;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Uri data = intent.getData();
        if ("com.google.android.gms".equals(data != null ? data.getSchemeSpecificPart() : null)) {
            this.f5921b.a();
            a();
        }
    }

    public final synchronized void a() {
        if (this.f5920a != null) {
            this.f5920a.unregisterReceiver(this);
        }
        this.f5920a = null;
    }
}
