package com.amap.api.p215b.p216a;

import android.content.Context;
import android.text.TextUtils;
import com.p416ut.device.AidConstants;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.Random;

/* compiled from: StatisticsManager.java */
/* renamed from: com.amap.api.b.a.bv */
/* loaded from: classes.dex */
public class C2301bv {

    /* renamed from: a */
    private static WeakReference<C2294bq> f11197a;

    /* renamed from: a */
    public static synchronized void m13357a(final C2300bu buVar, final Context context) {
        synchronized (C2301bv.class) {
            C2226ae.m13665c().submit(new Runnable() { // from class: com.amap.api.b.a.bv.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        synchronized (C2301bv.class) {
                            C2301bv.m13356b(context, buVar.m13364a());
                        }
                    } catch (Throwable th) {
                        C2226ae.m13664c(th, "stm", "as");
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m13356b(Context context, byte[] bArr) throws IOException {
        C2294bq a = C2304bw.m13350a(f11197a);
        C2304bw.m13354a(context, a, C2223ac.f10964h, (int) AidConstants.EVENT_REQUEST_STARTED, 307200, "2");
        if (a.f11179e == null) {
            a.f11179e = new C2374x();
        }
        Random random = new Random();
        try {
            C2295br.m13371a(Integer.toString(random.nextInt(100)) + Long.toString(System.nanoTime()), bArr, a);
        } catch (Throwable th) {
            C2226ae.m13664c(th, "stm", "wts");
        }
    }

    /* renamed from: a */
    public static void m13359a(final Context context) {
        C2226ae.m13665c().submit(new Runnable() { // from class: com.amap.api.b.a.bv.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    C2294bq a = C2304bw.m13350a(C2301bv.f11197a);
                    C2304bw.m13354a(context, a, C2223ac.f10964h, (int) AidConstants.EVENT_REQUEST_STARTED, 307200, "2");
                    if (a.f11181g == null) {
                        a.f11181g = new C2305bx(new C2310cb(context, new C2306by(new C2311cc(new C2313ce()))));
                    }
                    a.f11182h = 3600000;
                    if (TextUtils.isEmpty(a.f11183i)) {
                        a.f11183i = "cKey";
                    }
                    if (a.f11180f == null) {
                        a.f11180f = new C2317ci(context, a.f11182h, a.f11183i, new C2314cf(30, a.f11175a, new C2319ck(context, false)));
                    }
                    C2295br.m13373a(a);
                } catch (Throwable th) {
                    C2226ae.m13664c(th, "stm", "usd");
                }
            }
        });
    }
}
