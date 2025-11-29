package com.google.android.gms.common.api.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* loaded from: classes.dex */
public final class zabq extends BroadcastReceiver {

    /* renamed from: a */
    private Context f19250a;

    /* renamed from: b */
    private final AbstractC2632br f19251b;

    public zabq(AbstractC2632br brVar) {
        this.f19251b = brVar;
    }

    /* renamed from: a */
    public final void m19352a(Context context) {
        this.f19250a = context;
    }

    /* renamed from: a */
    public final synchronized void m19353a() {
        if (this.f19250a != null) {
            this.f19250a.unregisterReceiver(this);
        }
        this.f19250a = null;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Uri data = intent.getData();
        if ("com.google.android.gms".equals(data != null ? data.getSchemeSpecificPart() : null)) {
            this.f19251b.mo19571a();
            m19353a();
        }
    }
}
