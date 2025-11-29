package com.alipay.sdk.p110d;

import android.content.Context;
import android.os.SystemClock;
import com.alipay.sdk.app.p107a.C1436a;
import com.alipay.sdk.p114g.C1475b;
import com.alipay.sdk.util.C1487e;

/* renamed from: com.alipay.sdk.d.a */
/* loaded from: classes.dex */
public class C1457a {

    /* renamed from: a */
    private static long f9871a;

    /* renamed from: com.alipay.sdk.d.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC1458a {
        /* renamed from: a */
        void m28826a(String str);
    }

    /* renamed from: a */
    public static void m28827a(AbstractC1458a aVar) {
        C1487e.m28693a(aVar);
    }

    /* renamed from: a */
    public static boolean m28828a(Context context) {
        try {
            C1475b.m28768a().m28767a(context);
            long elapsedRealtime = SystemClock.elapsedRealtime() / 1000;
            if (elapsedRealtime - f9871a < 600) {
                return false;
            }
            f9871a = elapsedRealtime;
            C1436a.m28945a(context);
            return true;
        } catch (Exception e) {
            C1487e.m28689a(e);
            return false;
        }
    }
}
