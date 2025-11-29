package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.p442a.p443a.p444a.AbstractC16660a;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.C16858ck;
import com.xiaomi.push.C16859cl;
import java.io.File;

/* renamed from: com.xiaomi.mipush.sdk.i */
/* loaded from: classes3.dex */
public class C16743i {

    /* renamed from: a */
    private static boolean f52625a;

    /* renamed from: b */
    private static AbstractC16660a f52626b;

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static AbstractC16660a m21658a() {
        return f52626b;
    }

    @Deprecated
    /* renamed from: a */
    public static File m21654a(String str) {
        return null;
    }

    /* renamed from: a */
    public static void m21657a(Context context) {
        f52625a = true;
        m21652c(context);
    }

    /* renamed from: a */
    public static void m21656a(Context context, AbstractC16660a aVar) {
        f52626b = aVar;
        m21652c(context);
    }

    @Deprecated
    /* renamed from: a */
    public static void m21655a(Context context, boolean z) {
    }

    /* renamed from: b */
    public static void m21653b(Context context) {
        f52625a = false;
        m21652c(context);
    }

    /* renamed from: c */
    public static void m21652c(Context context) {
        boolean z = false;
        boolean z2 = f52626b != null;
        if (f52625a) {
            z2 = false;
        } else if (m21651d(context)) {
            z = true;
        }
        C16859cl clVar = null;
        AbstractC16660a aVar = z2 ? f52626b : null;
        if (z) {
            clVar = new C16859cl(context);
        }
        AbstractC16662c.m22025a(new C16858ck(aVar, clVar));
    }

    /* renamed from: d */
    private static boolean m21651d(Context context) {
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
