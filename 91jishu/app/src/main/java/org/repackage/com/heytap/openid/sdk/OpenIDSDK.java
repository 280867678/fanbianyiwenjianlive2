package org.repackage.com.heytap.openid.sdk;

import android.content.Context;
import org.repackage.p477a.p478a.p479a.p480a.C7822a;
import org.repackage.p477a.p478a.p479a.p480a.C7824c;

/* loaded from: classes2.dex */
public class OpenIDSDK {
    /* renamed from: a */
    public static void m99a(Context context) {
        C7822a.f30828b = C7824c.C7825a.f30835a.m103a(context.getApplicationContext());
        C7822a.f30827a = true;
    }

    /* renamed from: a */
    public static boolean m100a() {
        if (C7822a.f30827a) {
            return C7822a.f30828b;
        }
        throw new RuntimeException("SDK Need Init First!");
    }

    /* renamed from: b */
    public static String m98b(Context context) {
        if (C7822a.f30827a) {
            return C7824c.C7825a.f30835a.m102a(context.getApplicationContext(), "GUID");
        }
        throw new RuntimeException("SDK Need Init First!");
    }

    /* renamed from: c */
    public static String m97c(Context context) {
        if (C7822a.f30827a) {
            return C7824c.C7825a.f30835a.m102a(context.getApplicationContext(), "OUID");
        }
        throw new RuntimeException("SDK Need Init First!");
    }

    /* renamed from: d */
    public static String m96d(Context context) {
        if (C7822a.f30827a) {
            return C7824c.C7825a.f30835a.m102a(context.getApplicationContext(), "DUID");
        }
        throw new RuntimeException("SDK Need Init First!");
    }

    /* renamed from: e */
    public static String m95e(Context context) {
        if (C7822a.f30827a) {
            return C7824c.C7825a.f30835a.m102a(context.getApplicationContext(), "AUID");
        }
        throw new RuntimeException("SDK Need Init First!");
    }
}
