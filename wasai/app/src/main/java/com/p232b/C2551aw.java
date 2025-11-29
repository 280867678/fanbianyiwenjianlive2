package com.p232b;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.connect.common.Constants;
import java.lang.ref.WeakReference;

/* compiled from: MarkInfoManager.java */
/* renamed from: com.b.aw */
/* loaded from: classes.dex */
public class C2551aw {

    /* renamed from: a */
    static WeakReference<C2549au> f12527a;

    /* renamed from: a */
    public static void m12436a(final Context context) {
        C2664k.m11670d().submit(new Runnable() { // from class: com.b.aw.1
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (C2551aw.class) {
                    C2549au a = C2563bb.m12416a(C2551aw.f12527a);
                    C2563bb.m12419a(context, a, C2661i.f13281j, 50, 102400, Constants.VIA_REPORT_TYPE_SHARE_TO_QQ);
                    if (a.f12524g == null) {
                        a.f12524g = new C2567bg(new C2566bf(context, new C2571bk(), new C2656dr(new C2657e(new C2590c())), "WImFwcG5hbWUiOiIlcyIsInBrZyI6IiVzIiwiZGl1IjoiJXMi", C2627dd.m11857b(context), C2627dd.m11855c(context), C2551aw.m12435b(context)));
                    }
                    a.f12525h = 14400000;
                    if (TextUtils.isEmpty(a.f12526i)) {
                        a.f12526i = "eKey";
                    }
                    if (a.f12523f == null) {
                        a.f12523f = new C2575bo(context, a.f12525h, a.f12526i, new C2572bl(5, a.f12518a, new C2577bq(context)));
                    }
                    C2550av.m12439a(a);
                }
            }
        });
    }

    /* renamed from: b */
    static /* synthetic */ String m12435b(Context context) {
        String v = C2641dh.m11799v(context);
        if (!TextUtils.isEmpty(v)) {
            return v;
        }
        String h = C2641dh.m11813h(context);
        if (!TextUtils.isEmpty(h)) {
            return h;
        }
        String m = C2641dh.m11808m(context);
        return !TextUtils.isEmpty(m) ? m : C2641dh.m11820b(context);
    }
}
