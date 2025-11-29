package com.gg.ssp.config;

import android.content.Context;
import android.content.IntentFilter;

/* compiled from: SspReceiver */
public class g {
    public static void a(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addDataScheme("package");
        intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
        intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
        intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
        context.registerReceiver(new SspPackageReceiver(), intentFilter);
    }
}
