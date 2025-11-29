package com.flurry.sdk;

import android.content.Context;
import android.content.pm.PackageManager;
import android.text.TextUtils;

/* renamed from: com.flurry.sdk.ia */
/* loaded from: classes.dex */
public final class C1353ia extends AbstractC1394jn {
    public C1353ia(AbstractC1396jp jpVar) {
        super(jpVar);
    }

    /* renamed from: b */
    public static void m19347b() {
        String b = C1066bl.m19789a().m19787b();
        String str = C1066bl.m19789a().f2420a;
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        Context a = C1038b.m19815a();
        int i = 0;
        try {
            i = a.getPackageManager().getPackageInfo(a.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        }
        C1237fb.m19463a().m19462a(new C1353ia(new C1354ib(b, str, String.valueOf(i), C1197dx.m19522a(C1038b.m19815a()))));
    }

    @Override // com.flurry.sdk.AbstractC1397jq
    /* renamed from: a */
    public final EnumC1395jo mo19325a() {
        return EnumC1395jo.APP_INFO;
    }
}
