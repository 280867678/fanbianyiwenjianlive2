package org.repackage.com.heytap.openid.sdk;

import android.content.Context;
import org.repackage.p486a.p487a.p488a.p489a.C8198a;
import org.repackage.p486a.p487a.p488a.p489a.C8200c;

/* loaded from: classes2.dex */
public class OpenIDSDK {
    /* renamed from: a */
    public static void m99a(Context context) {
        C8198a.f31726b = C8200c.C8201a.f31733a.m103a(context.getApplicationContext());
        C8198a.f31725a = true;
    }

    /* renamed from: a */
    public static boolean m100a() {
        if (C8198a.f31725a) {
            return C8198a.f31726b;
        }
        throw new RuntimeException("SDK Need Init First!");
    }

    /* renamed from: b */
    public static String m98b(Context context) {
        if (C8198a.f31725a) {
            return C8200c.C8201a.f31733a.m102a(context.getApplicationContext(), "GUID");
        }
        throw new RuntimeException("SDK Need Init First!");
    }

    /* renamed from: c */
    public static String m97c(Context context) {
        if (C8198a.f31725a) {
            return C8200c.C8201a.f31733a.m102a(context.getApplicationContext(), "OUID");
        }
        throw new RuntimeException("SDK Need Init First!");
    }

    /* renamed from: d */
    public static String m96d(Context context) {
        if (C8198a.f31725a) {
            return C8200c.C8201a.f31733a.m102a(context.getApplicationContext(), "DUID");
        }
        throw new RuntimeException("SDK Need Init First!");
    }

    /* renamed from: e */
    public static String m95e(Context context) {
        if (C8198a.f31725a) {
            return C8200c.C8201a.f31733a.m102a(context.getApplicationContext(), "AUID");
        }
        throw new RuntimeException("SDK Need Init First!");
    }
}
