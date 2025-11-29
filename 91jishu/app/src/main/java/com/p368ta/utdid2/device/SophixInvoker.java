package com.limit.cache.p340h;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.limit.cache.p336d.C5377i;
import com.umeng.analytics.pro.C6547d;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.h.v */
/* loaded from: classes.dex */
public final class C5548v extends BroadcastReceiver {

    /* renamed from: a */
    public static final C5549a f23215a = new C5549a(null);

    /* renamed from: b */
    private static String f23216b = "RestartAppBroadcast";

    /* renamed from: com.limit.cache.h.v$a */
    /* loaded from: classes.dex */
    public static final class C5549a {
        private C5549a() {
        }

        public /* synthetic */ C5549a(C7256g c7256g) {
            this();
        }

        /* renamed from: a */
        public final String m6940a() {
            return C5548v.f23216b;
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        C7261l.m1863e(context, C6547d.f26461R);
        C7261l.m1863e(intent, "intent");
        if (C7261l.m1867a(f23216b, intent.getAction())) {
            C5377i.m7509e();
        }
    }
}
