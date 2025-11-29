package com.google.firebase.iid;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.util.Log;
import com.google.android.gms.common.util.VisibleForTesting;
import javax.annotation.Nullable;

@VisibleForTesting
/* renamed from: com.google.firebase.iid.ae */
/* loaded from: classes2.dex */
final class C4458ae extends BroadcastReceiver {
    @Nullable

    /* renamed from: a */
    private RunnableC4454aa f25173a;

    public C4458ae(RunnableC4454aa aaVar) {
        this.f25173a = aaVar;
    }

    /* renamed from: a */
    public final void m16594a() {
        if (FirebaseInstanceId.m16626j()) {
            Log.d("FirebaseInstanceId", "Connectivity change received registered");
        }
        this.f25173a.m16607a().registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        RunnableC4454aa aaVar = this.f25173a;
        if (aaVar != null && aaVar.m16606b()) {
            if (FirebaseInstanceId.m16626j()) {
                Log.d("FirebaseInstanceId", "Connectivity changed. Starting background sync.");
            }
            FirebaseInstanceId.m16649a(this.f25173a, 0L);
            this.f25173a.m16607a().unregisterReceiver(this);
            this.f25173a = null;
        }
    }
}
