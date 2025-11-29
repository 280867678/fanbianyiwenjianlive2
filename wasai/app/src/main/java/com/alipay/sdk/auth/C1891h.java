package com.alipay.sdk.auth;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import com.alipay.sdk.p211k.C1934a;

/* renamed from: com.alipay.sdk.auth.h */
/* loaded from: classes.dex */
public final class C1891h {

    /* renamed from: a */
    private static C1934a f8248a;

    /* renamed from: b */
    private static String f8249b;

    /* renamed from: a */
    public static void m16458a(Activity activity, String str) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(str));
            activity.startActivity(intent);
        } catch (ActivityNotFoundException unused) {
        }
    }
}
