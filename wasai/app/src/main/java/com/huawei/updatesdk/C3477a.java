package com.huawei.updatesdk;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import com.huawei.updatesdk.p353a.p354a.p359c.p361b.C3498b;
import com.huawei.updatesdk.p353a.p363b.p364a.C3504a;
import com.huawei.updatesdk.service.otaupdate.AbstractC3579a;
import com.huawei.updatesdk.service.otaupdate.AsyncTaskC3589g;
import com.huawei.updatesdk.service.otaupdate.C3580b;
import java.util.concurrent.Executors;

/* renamed from: com.huawei.updatesdk.a */
/* loaded from: classes.dex */
public final class C3477a {
    /* renamed from: a */
    private static void m7802a(Context context) {
        C3504a.m7691a(context);
        Log.i("updatesdk", "UpdateSDK version is: 2.0.6.302 ,flavor: envrelease ,pkgName: " + context.getPackageName());
    }

    /* renamed from: a */
    public static void m7801a(Context context, String str, AbstractC3579a aVar) {
        if (context == null || TextUtils.isEmpty(str) || aVar == null) {
            if (aVar != null) {
                Intent intent = new Intent();
                intent.putExtra("status", 1);
                aVar.mo7397a(intent);
            }
        } else if (C3498b.m7718a(context)) {
            m7802a(context);
            new AsyncTaskC3589g(context, new C3580b.C3582a().m7385a(false).m7386a(str).m7388a(), aVar).executeOnExecutor(Executors.newSingleThreadExecutor(), new Void[0]);
        } else {
            Intent intent2 = new Intent();
            intent2.putExtra("status", 2);
            aVar.mo7397a(intent2);
        }
    }
}
