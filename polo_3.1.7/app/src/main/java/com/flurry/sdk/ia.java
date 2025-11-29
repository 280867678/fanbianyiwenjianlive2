package com.flurry.sdk;

import android.content.Context;
import android.content.pm.PackageManager;
import android.text.TextUtils;

/* loaded from: classes.dex */
public final class ia extends jn {
    public ia(jp jpVar) {
        super(jpVar);
    }

    public static void b() {
        String b2 = bl.a().b();
        String str = bl.a().f1648a;
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        Context a2 = b.a();
        int i2 = 0;
        try {
            i2 = a2.getPackageManager().getPackageInfo(a2.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e2) {
            e2.printStackTrace();
        }
        fb.a().a(new ia(new ib(b2, str, String.valueOf(i2), dx.a(b.a()))));
    }

    @Override // com.flurry.sdk.jq
    public final jo a() {
        return jo.APP_INFO;
    }
}
