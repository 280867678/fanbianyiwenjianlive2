package org.repackage.com.heytap.openid.sdk;

import android.content.Context;
import org.repackage.p481a.p482a.p483a.p484a.C7794a;
import org.repackage.p481a.p482a.p483a.p484a.C7796c;

/* loaded from: classes2.dex */
public class OpenIDSDK {
    /* renamed from: a */
    public static void m32795a(Context context) {
        C7794a.f27979b = C7796c.C7797a.f27986a.mo26490a(context.getApplicationContext());
        C7794a.f27978a = true;
    }

    /* renamed from: a */
    public static boolean m32796a() {
        if (C7794a.f27978a) {
            return C7794a.f27979b;
        }
        throw new RuntimeException("SDK Need Init First!");
    }

    /* renamed from: b */
    public static String m32797b(Context context) {
        if (C7794a.f27978a) {
            return C7796c.C7797a.f27986a.mo26489a(context.getApplicationContext(), "GUID");
        }
        throw new RuntimeException("SDK Need Init First!");
    }

    /* renamed from: c */
    public static String m32798c(Context context) {
        if (C7794a.f27978a) {
            return C7796c.C7797a.f27986a.mo26489a(context.getApplicationContext(), "OUID");
        }
        throw new RuntimeException("SDK Need Init First!");
    }

    /* renamed from: d */
    public static String m32799d(Context context) {
        if (C7794a.f27978a) {
            return C7796c.C7797a.f27986a.mo26489a(context.getApplicationContext(), "DUID");
        }
        throw new RuntimeException("SDK Need Init First!");
    }

    /* renamed from: e */
    public static String m32800e(Context context) {
        if (C7794a.f27978a) {
            return C7796c.C7797a.f27986a.mo26489a(context.getApplicationContext(), "AUID");
        }
        throw new RuntimeException("SDK Need Init First!");
    }
}
