package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.p446a.p447a.p448a.AbstractC6186a;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.C6405de;
import com.xiaomi.push.C6406df;

/* renamed from: com.xiaomi.mipush.sdk.f */
/* loaded from: classes2.dex */
public class C6265f {

    /* renamed from: a */
    private static boolean f23908a = false;

    /* renamed from: b */
    private static AbstractC6186a f23909b;

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static AbstractC6186a m2870a() {
        return f23909b;
    }

    /* renamed from: a */
    public static void m2869a(Context context) {
        boolean z = false;
        boolean z2 = f23909b != null;
        if (f23908a) {
            z2 = false;
        } else if (m2867b(context)) {
            z = true;
        }
        C6406df dfVar = null;
        AbstractC6186a aVar = z2 ? f23909b : null;
        if (z) {
            dfVar = new C6406df(context);
        }
        AbstractC6188c.m3175a(new C6405de(aVar, dfVar));
    }

    /* renamed from: a */
    public static void m2868a(Context context, AbstractC6186a aVar) {
        f23909b = aVar;
        m2869a(context);
    }

    /* renamed from: b */
    private static boolean m2867b(Context context) {
        try {
            String[] strArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 4096).requestedPermissions;
            if (strArr != null) {
                for (String str : strArr) {
                    if ("android.permission.WRITE_EXTERNAL_STORAGE".equals(str)) {
                        return true;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }
}
