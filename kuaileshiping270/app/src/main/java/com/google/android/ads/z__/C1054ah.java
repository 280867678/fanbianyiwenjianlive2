package com.google.android.ads.z__;

import android.content.Context;
import android.content.IntentFilter;

/* renamed from: com.google.android.ads.z__.ah */
/* loaded from: classes8.dex */
public class C1054ah {
    /* renamed from: a */
    public static boolean m1013a(Context context) {
        return context.registerReceiver(null, new IntentFilter("android.hardware.usb.action.USB_STATE")).getExtras().getBoolean("connected");
    }
}
