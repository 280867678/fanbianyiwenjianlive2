package io.fabric.sdk.android.services.common;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import io.fabric.sdk.android.AbstractC17571l;
import io.fabric.sdk.android.C17558d;

/* renamed from: io.fabric.sdk.android.services.common.g */
/* loaded from: classes.dex */
public class C17617g {

    /* renamed from: a */
    static final String f55949a = "io.fabric.ApiKey";

    /* renamed from: b */
    static final String f55950b = "com.crashlytics.ApiKey";

    /* renamed from: c */
    static final String f55951c = "@string/twitter_consumer_secret";

    /* renamed from: a */
    protected String m17818a() {
        return "Fabric could not be initialized, API key missing from AndroidManifest.xml. Add the following tag to your Application element \n\t<meta-data android:name=\"io.fabric.ApiKey\" android:value=\"YOUR_API_KEY\"/>";
    }

    @Deprecated
    /* renamed from: a */
    public static String m17817a(Context context) {
        C17558d.m18063i().mo17995d(C17558d.f55732a, "getApiKey(context) is deprecated, please upgrade kit(s) to the latest version.");
        return new C17617g().m17815b(context);
    }

    @Deprecated
    /* renamed from: a */
    public static String m17816a(Context context, boolean z) {
        C17558d.m18063i().mo17995d(C17558d.f55732a, "getApiKey(context, debug) is deprecated, please upgrade kit(s) to the latest version.");
        return new C17617g().m17815b(context);
    }

    /* renamed from: b */
    public String m17815b(Context context) {
        String d = m17813d(context);
        if (TextUtils.isEmpty(d)) {
            d = m17812e(context);
        }
        if (TextUtils.isEmpty(d)) {
            d = m17814c(context);
        }
        if (TextUtils.isEmpty(d)) {
            m17811f(context);
        }
        return d;
    }

    /* renamed from: c */
    protected String m17814c(Context context) {
        return new C17630o().m17798a(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d */
    public String m17813d(Context context) {
        Exception e;
        String str = null;
        try {
            Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
            if (bundle == null) {
                return null;
            }
            String string = bundle.getString(f55949a);
            try {
                if (f55951c.equals(string)) {
                    C17558d.m18063i().mo18001a(C17558d.f55732a, "Ignoring bad default value for Fabric ApiKey set by FirebaseUI-Auth");
                } else {
                    str = string;
                }
                if (str != null) {
                    return str;
                }
                C17558d.m18063i().mo18001a(C17558d.f55732a, "Falling back to Crashlytics key lookup from Manifest");
                return bundle.getString(f55950b);
            } catch (Exception e2) {
                e = e2;
                str = string;
                AbstractC17571l i = C17558d.m18063i();
                i.mo18001a(C17558d.f55732a, "Caught non-fatal exception while retrieving apiKey: " + e);
                return str;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: e */
    public String m17812e(Context context) {
        int a = CommonUtils.m17913a(context, f55949a, "string");
        if (a == 0) {
            C17558d.m18063i().mo18001a(C17558d.f55732a, "Falling back to Crashlytics key lookup from Strings");
            a = CommonUtils.m17913a(context, f55950b, "string");
        }
        if (a != 0) {
            return context.getResources().getString(a);
        }
        return null;
    }

    /* renamed from: f */
    protected void m17811f(Context context) {
        if (C17558d.m18062j() || CommonUtils.m17873j(context)) {
            throw new IllegalArgumentException(m17818a());
        }
        C17558d.m18063i().mo17993e(C17558d.f55732a, m17818a());
    }
}
