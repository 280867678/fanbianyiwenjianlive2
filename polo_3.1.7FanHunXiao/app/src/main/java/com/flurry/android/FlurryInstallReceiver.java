package com.flurry.android;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.flurry.sdk.C1100bu;
import com.flurry.sdk.C1150cy;
import com.flurry.sdk.C1200dz;

/* loaded from: classes.dex */
public final class FlurryInstallReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        C1150cy.m19609a(4, "FlurryInstallReceiver", "Received an Install notification of " + intent.getAction());
        String string = intent.getExtras().getString("referrer");
        C1150cy.m19609a(4, "FlurryInstallReceiver", "Received an Install referrer of ".concat(String.valueOf(string)));
        if (string == null || !"com.android.vending.INSTALL_REFERRER".equals(intent.getAction())) {
            C1150cy.m19609a(5, "FlurryInstallReceiver", "referrer is null");
            return;
        }
        if (!string.contains("=")) {
            C1150cy.m19609a(4, "FlurryInstallReceiver", "referrer is before decoding: ".concat(String.valueOf(string)));
            string = C1200dz.m19503d(string);
            C1150cy.m19609a(4, "FlurryInstallReceiver", "referrer is: ".concat(String.valueOf(string)));
        }
        new C1100bu(context).m19746a(string);
    }
}
