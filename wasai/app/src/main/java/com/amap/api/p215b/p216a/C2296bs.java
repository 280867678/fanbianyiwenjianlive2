package com.amap.api.p215b.p216a;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.connect.common.Constants;
import java.lang.ref.WeakReference;

/* compiled from: MarkInfoManager.java */
/* renamed from: com.amap.api.b.a.bs */
/* loaded from: classes.dex */
public class C2296bs {

    /* renamed from: a */
    static WeakReference<C2294bq> f11184a;

    /* renamed from: a */
    public static void m13370a(final Context context) {
        C2226ae.m13665c().submit(new Runnable() { // from class: com.amap.api.b.a.bs.1
            @Override // java.lang.Runnable
            public void run() {
                synchronized (C2296bs.class) {
                    C2294bq a = C2304bw.m13350a(C2296bs.f11184a);
                    C2304bw.m13354a(context, a, C2223ac.f10966j, 50, 102400, Constants.VIA_REPORT_TYPE_SHARE_TO_QQ);
                    if (a.f11181g == null) {
                        a.f11181g = new C2309ca(new C2307bz(context, new C2313ce(), new C2371u(new C2375y(new C2373w())), "WImFwcG5hbWUiOiIlcyIsInBrZyI6IiVzIiwiZGl1IjoiJXMi", C2344j.m13233b(context), C2344j.m13232c(context), C2296bs.m13368c(context)));
                    }
                    a.f11182h = 14400000;
                    if (TextUtils.isEmpty(a.f11183i)) {
                        a.f11183i = "eKey";
                    }
                    if (a.f11180f == null) {
                        a.f11180f = new C2317ci(context, a.f11182h, a.f11183i, new C2314cf(5, a.f11175a, new C2319ck(context, false)));
                    }
                    C2295br.m13373a(a);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static String m13368c(Context context) {
        String v = C2357m.m13165v(context);
        if (!TextUtils.isEmpty(v)) {
            return v;
        }
        String h = C2357m.m13179h(context);
        if (!TextUtils.isEmpty(h)) {
            return h;
        }
        String m = C2357m.m13174m(context);
        return !TextUtils.isEmpty(m) ? m : C2357m.m13186b(context);
    }
}
