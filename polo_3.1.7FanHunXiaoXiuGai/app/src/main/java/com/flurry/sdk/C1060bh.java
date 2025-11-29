package com.flurry.sdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import java.util.TimeZone;

/* renamed from: com.flurry.sdk.bh */
/* loaded from: classes.dex */
public final class C1060bh extends C1409m<String> {

    /* renamed from: a */
    public BroadcastReceiver f2410a = new BroadcastReceiver() { // from class: com.flurry.sdk.bh.1
        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            C1060bh.this.notifyObservers(TimeZone.getDefault().getID());
        }
    };

    public C1060bh() {
        super("TimeZoneProvider");
        Context a = C1038b.m19815a();
        IntentFilter intentFilter = new IntentFilter("android.intent.action.TIMEZONE_CHANGED");
        if (a != null) {
            a.registerReceiver(this.f2410a, intentFilter);
        } else {
            C1150cy.m19609a(6, "TimeZoneProvider", "Context is null when initializing.");
        }
    }

    @Override // com.flurry.sdk.C1409m
    public final void destroy() {
        super.destroy();
        C1038b.m19815a().unregisterReceiver(this.f2410a);
    }

    @Override // com.flurry.sdk.C1409m
    public final void subscribe(final AbstractC1416o<String> oVar) {
        super.subscribe(oVar);
        runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.bh.2
            @Override // com.flurry.sdk.AbstractRunnableC1204eb
            /* renamed from: a */
            public final void mo19295a() throws Exception {
                oVar.mo19294a(TimeZone.getDefault().getID());
            }
        });
    }
}
