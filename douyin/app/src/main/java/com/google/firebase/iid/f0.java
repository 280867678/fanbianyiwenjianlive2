package com.google.firebase.iid;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.util.Log;
import com.google.android.gms.common.util.VisibleForTesting;
import javax.annotation.Nullable;

@VisibleForTesting
/* loaded from: classes.dex */
final class f0 extends BroadcastReceiver {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private b0 f7111a;

    public f0(b0 b0Var) {
        this.f7111a = b0Var;
    }

    public final void a() {
        if (FirebaseInstanceId.r()) {
            Log.d("FirebaseInstanceId", "Connectivity change received registered");
        }
        this.f7111a.a().registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        b0 b0Var = this.f7111a;
        if (b0Var != null && b0Var.b()) {
            if (FirebaseInstanceId.r()) {
                Log.d("FirebaseInstanceId", "Connectivity changed. Starting background sync.");
            }
            FirebaseInstanceId.a(this.f7111a, 0L);
            this.f7111a.a().unregisterReceiver(this);
            this.f7111a = null;
        }
    }
}
