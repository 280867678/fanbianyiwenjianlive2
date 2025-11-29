package com.flurry.sdk;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.support.customtabs.CustomTabsIntent;
import com.alibaba.fastjson.asm.Label;

/* renamed from: com.flurry.sdk.ed */
/* loaded from: classes.dex */
public final class C1206ed {

    /* renamed from: a */
    public static Boolean f2761a;

    /* renamed from: com.flurry.sdk.ed$a */
    /* loaded from: classes.dex */
    public interface AbstractC1207a {
        /* renamed from: a */
        void mo19486a(Context context);
    }

    /* renamed from: a */
    public static void m19498a(Context context, CustomTabsIntent customTabsIntent, Uri uri, AbstractC1207a aVar) {
        if (!m19499a(context)) {
            aVar.mo19486a(context);
            return;
        }
        if (Build.VERSION.SDK_INT >= 22) {
            Intent intent = customTabsIntent.intent;
            intent.putExtra("android.intent.extra.REFERRER", Uri.parse("2//" + context.getPackageName()));
        }
        String a = C1208ee.m19497a(context);
        customTabsIntent.intent.setFlags(Label.FORWARD_REFERENCE_TYPE_SHORT);
        customTabsIntent.intent.setPackage(a);
        customTabsIntent.launchUrl(context, uri);
    }

    /* renamed from: a */
    public static boolean m19499a(Context context) {
        Boolean bool = f2761a;
        if (bool != null) {
            return bool.booleanValue();
        }
        f2761a = Boolean.TRUE;
        try {
            Class.forName("android.support.customtabs.CustomTabsClient");
        } catch (ClassNotFoundException unused) {
            C1150cy.m19594e("CustomTabsHelper", "Couldn't find Chrome Custom Tab dependency. For better user experience include Chrome Custom Tab dependency in gradle");
            f2761a = Boolean.FALSE;
        }
        Boolean valueOf = Boolean.valueOf(f2761a.booleanValue() && C1208ee.m19497a(context) != null);
        f2761a = valueOf;
        return valueOf.booleanValue();
    }
}
