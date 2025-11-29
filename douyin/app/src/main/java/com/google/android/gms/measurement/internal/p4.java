package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import androidx.annotation.MainThread;
import com.google.android.gms.internal.measurement.a2;
import com.google.android.gms.internal.measurement.x4;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class p4 implements ServiceConnection {
    private final String o0;
    final /* synthetic */ q4 p0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public p4(q4 q4Var, String str) {
        this.p0 = q4Var;
        this.o0 = str;
    }

    @Override // android.content.ServiceConnection
    @MainThread
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (iBinder == null) {
            this.p0.f6614a.b().x().a("Install Referrer connection returned with null binder");
            return;
        }
        try {
            a2 a2 = x4.a(iBinder);
            if (a2 == null) {
                this.p0.f6614a.b().x().a("Install Referrer Service implementation was not found");
                return;
            }
            this.p0.f6614a.b().A().a("Install Referrer Service connected");
            this.p0.f6614a.a().a(new s4(this, a2, this));
        } catch (Exception e) {
            this.p0.f6614a.b().x().a("Exception occurred while calling Install Referrer API", e);
        }
    }

    @Override // android.content.ServiceConnection
    @MainThread
    public final void onServiceDisconnected(ComponentName componentName) {
        this.p0.f6614a.b().A().a("Install Referrer Service disconnected");
    }
}
