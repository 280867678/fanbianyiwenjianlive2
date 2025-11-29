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
/* loaded from: classes.dex */
final class C4095ae extends BroadcastReceiver {
    @Nullable

    /* renamed from: a */
    private RunnableC4091aa f23147a;

    public C4095ae(RunnableC4091aa aaVar) {
        this.f23147a = aaVar;
    }

    /* renamed from: a */
    public final void m14009a() {
        if (FirebaseInstanceId.m14041j()) {
            Log.d("FirebaseInstanceId", "Connectivity change received registered");
        }
        this.f23147a.m14022a().registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        RunnableC4091aa aaVar = this.f23147a;
        if (aaVar != null && aaVar.m14021b()) {
            if (FirebaseInstanceId.m14041j()) {
                Log.d("FirebaseInstanceId", "Connectivity changed. Starting background sync.");
            }
            FirebaseInstanceId.m14064a(this.f23147a, 0L);
            this.f23147a.m14022a().unregisterReceiver(this);
            this.f23147a = null;
        }
    }
}
