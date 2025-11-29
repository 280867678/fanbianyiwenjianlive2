package com.google.android.ads.z__;

import android.content.Context;
import android.content.Intent;

/* renamed from: com.google.android.ads.z__.r */
/* loaded from: classes8.dex */
public class C1071r {
    /* renamed from: a */
    public static boolean m985a(Context context) {
        Intent intent = new Intent();
        String packageName = context.getPackageName();
        intent.setAction("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.LAUNCHER");
        intent.setPackage(packageName);
        return !context.getPackageManager().queryIntentActivities(intent, 64).isEmpty();
    }
}
