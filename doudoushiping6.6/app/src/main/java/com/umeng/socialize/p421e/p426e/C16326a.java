package com.umeng.socialize.p421e.p426e;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import com.umeng.socialize.net.C16392b;
import com.umeng.socialize.net.C16396c;
import com.umeng.socialize.net.base.C16394a;
import com.umeng.socialize.net.utils.URequest;
import com.umeng.socialize.p421e.p423b.C16316b;
import com.umeng.socialize.utils.C16504c;
import com.umeng.socialize.utils.C16508g;
import com.xiaomi.mipush.sdk.C16737c;
import io.fabric.sdk.android.services.p462b.AbstractC17582d;
import java.util.UUID;

/* renamed from: com.umeng.socialize.e.e.a */
/* loaded from: classes5.dex */
public class C16326a {

    /* renamed from: a */
    private static final String f50978a = "com.sina.weibo.action.sdkidentity";

    /* renamed from: b */
    private static final String f50979b = "UTF-8";

    /* renamed from: c */
    private static String f50980c = "";

    /* renamed from: a */
    public static String m23193a() {
        return UUID.randomUUID().toString().replace(C16737c.f52603s, "");
    }

    /* renamed from: a */
    public static String m23192a(Context context) {
        return Build.MANUFACTURER + C16737c.f52603s + Build.MODEL + AbstractC17582d.f55805a + Build.VERSION.RELEASE + AbstractC17582d.f55805a + "weibosdk" + AbstractC17582d.f55805a + "0031405000_android";
    }

    /* renamed from: a */
    public static String m23191a(Context context, String str) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, 64);
            for (int i = 0; i < packageInfo.signatures.length; i++) {
                byte[] byteArray = packageInfo.signatures[i].toByteArray();
                if (byteArray != null) {
                    return C16316b.m23249a(byteArray);
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return null;
    }

    /* renamed from: b */
    public static String m23190b(Context context, String str) {
        if (TextUtils.isEmpty(f50980c)) {
            C16396c cVar = (C16396c) new C16394a().m22962a((URequest) new C16392b(str));
            if (cVar == null || !TextUtils.isEmpty(cVar.f51266c)) {
                C16504c.m22575c(C16508g.f51743K);
            } else {
                f50980c = cVar.f51264a;
            }
        }
        return f50980c;
    }
}
