package com;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;

/* compiled from: ۢۖۖۖۢۢۖۖۢۖۢۖۢۖۖۢۢۖۢۢۖۖۢۢۢۖۢۢۖۖ */
/* renamed from: com.rT */
/* loaded from: classes6.dex */
public class C11440rT extends BroadcastReceiver {

    /* renamed from: a */
    public final /* synthetic */ C11441rU f39163a;

    public C11440rT(C11441rU rUVar) {
        this.f39163a = rUVar;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        C11441rU rUVar = this.f39163a;
        boolean z = rUVar.f39166c;
        rUVar.f39166c = rUVar.m33553a(context);
        if (z != this.f39163a.f39166c) {
            if (Log.isLoggable("ConnectivityMonitor", 3)) {
                boolean z2 = this.f39163a.f39166c;
            }
            C11441rU rUVar2 = this.f39163a;
            ((C11271pn) rUVar2.f39165b).m34060a(rUVar2.f39166c);
        }
    }
}
