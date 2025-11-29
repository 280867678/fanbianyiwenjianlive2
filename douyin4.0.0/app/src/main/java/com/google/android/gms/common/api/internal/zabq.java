package com.google.android.gms.common.api.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* loaded from: classes.dex */
public final class zabq extends BroadcastReceiver {

    /* renamed from: a */
    private Context f21276a;

    /* renamed from: b */
    private final AbstractC2995br f21277b;

    public zabq(AbstractC2995br brVar) {
        this.f21277b = brVar;
    }

    /* renamed from: a */
    public final void m21937a(Context context) {
        this.f21276a = context;
    }

    /* renamed from: a */
    public final synchronized void m21938a() {
        if (this.f21276a != null) {
            this.f21276a.unregisterReceiver(this);
        }
        this.f21276a = null;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Uri data = intent.getData();
        if ("com.google.android.gms".equals(data != null ? data.getSchemeSpecificPart() : null)) {
            this.f21277b.mo22156a();
            m21938a();
        }
    }
}
