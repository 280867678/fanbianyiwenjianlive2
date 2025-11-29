package com.alipay.sdk.p082d;

import android.content.Context;
import android.os.SystemClock;
import com.alipay.sdk.app.p079a.C2728a;
import com.alipay.sdk.p086g.C2775b;
import com.alipay.sdk.util.C2788e;

/* renamed from: com.alipay.sdk.d.a */
/* loaded from: classes2.dex */
public class C2757a {

    /* renamed from: a */
    private static long f5627a;

    /* renamed from: com.alipay.sdk.d.a$a */
    /* loaded from: classes2.dex */
    public interface AbstractC2758a {
        /* renamed from: a */
        void m66718a(String str);
    }

    /* renamed from: a */
    public static void m66719a(AbstractC2758a aVar) {
        C2788e.m66581a(aVar);
    }

    /* renamed from: a */
    public static boolean m66720a(Context context) {
        try {
            C2775b.m66662a().m66661a(context);
            long elapsedRealtime = SystemClock.elapsedRealtime() / 1000;
            if (elapsedRealtime - f5627a < 600) {
                return false;
            }
            f5627a = elapsedRealtime;
            C2728a.m66839a(context);
            return true;
        } catch (Exception e) {
            C2788e.m66577a(e);
            return false;
        }
    }
}
