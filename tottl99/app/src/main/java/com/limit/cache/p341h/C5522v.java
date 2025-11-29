package com.limit.cache.p341h;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.limit.cache.p337d.C5352i;
import com.umeng.analytics.pro.C6520d;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.h.v */
/* loaded from: classes.dex */
public final class C5522v extends BroadcastReceiver {

    /* renamed from: a */
    public static final C5523a f21063a = new C5523a(null);

    /* renamed from: b */
    private static String f21064b = "RestartAppBroadcast";

    /* renamed from: com.limit.cache.h.v$a */
    /* loaded from: classes.dex */
    public static final class C5523a {
        private C5523a() {
        }

        public /* synthetic */ C5523a(C7229g c7229g) {
            this();
        }

        /* renamed from: a */
        public final String mo21171a() {
            return C5522v.f21064b;
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        C7234l.m30617e(context, C6520d.f24300R);
        C7234l.m30617e(intent, "intent");
        if (C7234l.m30613a(f21064b, intent.getAction())) {
            C5352i.m23827e();
        }
    }
}
