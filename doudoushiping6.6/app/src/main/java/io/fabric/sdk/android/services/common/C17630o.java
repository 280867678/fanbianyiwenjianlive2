package io.fabric.sdk.android.services.common;

import android.content.Context;
import android.text.TextUtils;
import io.fabric.sdk.android.C17558d;

/* renamed from: io.fabric.sdk.android.services.common.o */
/* loaded from: classes.dex */
public class C17630o {

    /* renamed from: a */
    static final String f55969a = "google_app_id";

    /* renamed from: b */
    static final String f55970b = "com.crashlytics.useFirebaseAppId";

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public String m17798a(Context context) {
        int a = CommonUtils.m17913a(context, f55969a, "string");
        if (a == 0) {
            return null;
        }
        C17558d.m18063i().mo18001a(C17558d.f55732a, "Generating Crashlytics ApiKey from google_app_id in Strings");
        return m17797a(context.getResources().getString(a));
    }

    /* renamed from: a */
    protected String m17797a(String str) {
        return CommonUtils.m17889b(str).substring(0, 40);
    }

    /* renamed from: b */
    public boolean m17796b(Context context) {
        if (CommonUtils.m17911a(context, f55970b, false)) {
            return true;
        }
        return (CommonUtils.m17913a(context, f55969a, "string") != 0) && !(!TextUtils.isEmpty(new C17617g().m17813d(context)) || !TextUtils.isEmpty(new C17617g().m17812e(context)));
    }

    /* renamed from: c */
    public boolean m17795c(Context context) {
        AbstractC17628m a = C17629n.m17799a(context);
        if (a == null) {
            return true;
        }
        return a.mo17800a();
    }
}
