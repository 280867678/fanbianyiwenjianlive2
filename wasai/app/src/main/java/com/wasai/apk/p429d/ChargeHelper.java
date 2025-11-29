package com.wasai.apk.p429d;

import android.app.Activity;
import android.content.Intent;
import com.wasai.apk.activity.GoldNotEnoughActivity;

/* renamed from: com.wasai.apk.d.c */
/* loaded from: classes2.dex */
public class ChargeHelper {
    /* renamed from: a */
    public static void m4438a(Activity activity) {
        if (activity != null) {
            activity.startActivity(new Intent(activity, GoldNotEnoughActivity.class));
        }
    }
}
