package com.alipay.sdk.p117d;

import android.content.Context;
import android.os.SystemClock;
import com.alipay.sdk.app.p114a.C1648a;
import com.alipay.sdk.p121g.C1687b;
import com.alipay.sdk.util.C1699e;

/* renamed from: com.alipay.sdk.d.a */
/* loaded from: classes.dex */
public class C1669a {

    /* renamed from: a */
    private static long f11401a;

    /* renamed from: com.alipay.sdk.d.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC1670a {
        /* renamed from: a */
        void m32670a(String str);
    }

    /* renamed from: a */
    public static void m32671a(AbstractC1670a aVar) {
        C1699e.m32537a(aVar);
    }

    /* renamed from: a */
    public static boolean m32672a(Context context) {
        try {
            C1687b.m32612a().m32611a(context);
            long elapsedRealtime = SystemClock.elapsedRealtime() / 1000;
            if (elapsedRealtime - f11401a < 600) {
                return false;
            }
            f11401a = elapsedRealtime;
            C1648a.m32789a(context);
            return true;
        } catch (Exception e) {
            C1699e.m32533a(e);
            return false;
        }
    }
}
