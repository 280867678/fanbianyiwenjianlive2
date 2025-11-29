package com.p232b;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.tencent.connect.common.Constants;
import java.lang.ref.WeakReference;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* compiled from: OfflineLocManager.java */
/* renamed from: com.b.ay */
/* loaded from: classes.dex */
public class C2554ay {

    /* renamed from: a */
    static int f12532a = 1000;

    /* renamed from: b */
    static boolean f12533b = false;

    /* renamed from: c */
    static int f12534c = 20;

    /* renamed from: d */
    private static WeakReference<C2549au> f12535d = null;

    /* renamed from: e */
    private static int f12536e = 10;

    /* renamed from: a */
    public static synchronized void m12431a(int i, boolean z, int i2) {
        synchronized (C2554ay.class) {
            f12532a = i;
            f12533b = z;
            if (i2 < 10 || i2 > 100) {
                i2 = 20;
            }
            f12534c = i2;
            if (i2 / 5 > f12536e) {
                f12536e = f12534c / 5;
            }
        }
    }

    /* renamed from: a */
    public static void m12430a(final Context context) {
        C2664k.m11670d().submit(new Runnable() { // from class: com.b.ay.2
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C2549au a = C2563bb.m12416a(C2554ay.f12535d);
                    C2563bb.m12419a(context, a, C2661i.f13280i, C2554ay.f12532a, NTLMConstants.FLAG_UNIDENTIFIED_5, Constants.VIA_SHARE_TYPE_INFO);
                    a.f12525h = 14400000;
                    if (a.f12524g == null) {
                        a.f12524g = new C2567bg(new C2566bf(context, new C2571bk(), new C2656dr(new C2590c(new C2657e())), new String(C2658f.m11698a(10)), C2627dd.m11852f(context), C2641dh.m11799v(context), C2641dh.m11808m(context), C2641dh.m11813h(context), C2641dh.m11826a(), Build.MANUFACTURER, Build.DEVICE, C2641dh.m11798w(context), C2627dd.m11855c(context), Build.MODEL, C2627dd.m11854d(context), C2627dd.m11857b(context)));
                    }
                    if (TextUtils.isEmpty(a.f12526i)) {
                        a.f12526i = "fKey";
                    }
                    a.f12523f = new C2575bo(context, a.f12525h, a.f12526i, new C2573bm(context, C2554ay.f12533b, C2554ay.f12536e * 1024, C2554ay.f12534c * 1024));
                    C2550av.m12439a(a);
                } catch (Throwable th) {
                    C2664k.m11672b(th, "ofm", "uold");
                }
            }
        });
    }

    /* renamed from: a */
    public static synchronized void m12429a(final C2553ax axVar, final Context context) {
        synchronized (C2554ay.class) {
            C2664k.m11670d().submit(new Runnable() { // from class: com.b.ay.1
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        synchronized (C2554ay.class) {
                            String l = Long.toString(System.currentTimeMillis());
                            C2549au a = C2563bb.m12416a(C2554ay.f12535d);
                            C2563bb.m12419a(context, a, C2661i.f13280i, C2554ay.f12532a, NTLMConstants.FLAG_UNIDENTIFIED_5, Constants.VIA_SHARE_TYPE_INFO);
                            if (a.f12522e == null) {
                                a.f12522e = new C2656dr(new C2590c(new C2657e(new C2590c())));
                            }
                            C2550av.m12437a(l, axVar.m12434a(), a);
                        }
                    } catch (Throwable th) {
                        C2664k.m11672b(th, "ofm", "aple");
                    }
                }
            });
        }
    }
}
