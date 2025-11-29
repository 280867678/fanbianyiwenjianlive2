package com.flurry.sdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import java.util.TimeZone;

/* loaded from: classes.dex */
public final class bh extends m<String> {

    /* renamed from: a  reason: collision with root package name */
    public BroadcastReceiver f1638a = new BroadcastReceiver() { // from class: com.flurry.sdk.bh.1
        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            bh.this.notifyObservers(TimeZone.getDefault().getID());
        }
    };

    public bh() {
        super("TimeZoneProvider");
        Context a2 = b.a();
        IntentFilter intentFilter = new IntentFilter("android.intent.action.TIMEZONE_CHANGED");
        if (a2 != null) {
            a2.registerReceiver(this.f1638a, intentFilter);
        } else {
            cy.a(6, "TimeZoneProvider", "Context is null when initializing.");
        }
    }

    @Override // com.flurry.sdk.m
    public final void destroy() {
        super.destroy();
        b.a().unregisterReceiver(this.f1638a);
    }

    @Override // com.flurry.sdk.m
    public final void subscribe(final o<String> oVar) {
        super.subscribe(oVar);
        runAsync(new eb() { // from class: com.flurry.sdk.bh.2
            @Override // com.flurry.sdk.eb
            public final void a() throws Exception {
                oVar.a(TimeZone.getDefault().getID());
            }
        });
    }
}
