package com.flurry.sdk;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.support.customtabs.CustomTabsIntent;
import com.alibaba.fastjson.asm.Label;

/* loaded from: classes.dex */
public final class ed {

    /* renamed from: a  reason: collision with root package name */
    public static Boolean f1959a;

    /* loaded from: classes.dex */
    public interface a {
        void a(Context context);
    }

    public static void a(Context context, CustomTabsIntent customTabsIntent, Uri uri, a aVar) {
        if (!a(context)) {
            aVar.a(context);
            return;
        }
        if (Build.VERSION.SDK_INT >= 22) {
            Intent intent = customTabsIntent.intent;
            intent.putExtra("android.intent.extra.REFERRER", Uri.parse("2//" + context.getPackageName()));
        }
        String a2 = ee.a(context);
        customTabsIntent.intent.setFlags(Label.FORWARD_REFERENCE_TYPE_SHORT);
        customTabsIntent.intent.setPackage(a2);
        customTabsIntent.launchUrl(context, uri);
    }

    public static boolean a(Context context) {
        Boolean bool = f1959a;
        if (bool != null) {
            return bool.booleanValue();
        }
        f1959a = Boolean.TRUE;
        try {
            Class.forName("android.support.customtabs.CustomTabsClient");
        } catch (ClassNotFoundException unused) {
            cy.e("CustomTabsHelper", "Couldn't find Chrome Custom Tab dependency. For better user experience include Chrome Custom Tab dependency in gradle");
            f1959a = Boolean.FALSE;
        }
        Boolean valueOf = Boolean.valueOf(f1959a.booleanValue() && ee.a(context) != null);
        f1959a = valueOf;
        return valueOf.booleanValue();
    }
}
