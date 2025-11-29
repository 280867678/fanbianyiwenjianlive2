package com.amap.api.p215b.p216a;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.tencent.connect.common.Constants;
import java.lang.ref.WeakReference;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* compiled from: OfflineLocManager.java */
/* renamed from: com.amap.api.b.a.bt */
/* loaded from: classes.dex */
public class C2298bt {

    /* renamed from: a */
    static int f11186a = 1000;

    /* renamed from: b */
    static boolean f11187b = false;

    /* renamed from: c */
    static int f11188c = 20;

    /* renamed from: d */
    private static WeakReference<C2294bq> f11189d = null;

    /* renamed from: e */
    private static int f11190e = 10;

    /* renamed from: a */
    public static void m13366a(final Context context) {
        C2226ae.m13665c().submit(new Runnable() { // from class: com.amap.api.b.a.bt.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    C2294bq a = C2304bw.m13350a(C2298bt.f11189d);
                    C2304bw.m13354a(context, a, C2223ac.f10965i, C2298bt.f11186a, (int) NTLMConstants.FLAG_UNIDENTIFIED_5, Constants.VIA_SHARE_TYPE_INFO);
                    a.f11182h = 14400000;
                    if (a.f11181g == null) {
                        a.f11181g = new C2309ca(new C2307bz(context, new C2313ce(), new C2371u(new C2373w(new C2375y())), new String(C2376z.m13060a(10)), C2344j.m13229f(context), C2357m.m13165v(context), C2357m.m13174m(context), C2357m.m13179h(context), C2357m.m13191a(), Build.MANUFACTURER, Build.DEVICE, C2357m.m13164w(context), C2344j.m13232c(context), Build.MODEL, C2344j.m13231d(context), C2344j.m13233b(context)));
                    }
                    if (TextUtils.isEmpty(a.f11183i)) {
                        a.f11183i = "fKey";
                    }
                    a.f11180f = new C2317ci(context, a.f11182h, a.f11183i, new C2315cg(context, C2298bt.f11187b, C2298bt.f11190e * 1024, C2298bt.f11188c * 1024));
                    C2295br.m13373a(a);
                } catch (Throwable th) {
                    C2226ae.m13664c(th, "ofm", "uold");
                }
            }
        });
    }
}
