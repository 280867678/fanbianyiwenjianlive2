package com.vivo.push;

import android.content.Context;
import com.vivo.push.p419b.DefaultCommand;

/* compiled from: PushClient.java */
/* renamed from: com.vivo.push.c */
/* loaded from: classes2.dex */
public class C4580c {

    /* renamed from: a */
    private static volatile C4580c f19089a;

    private C4580c(Context context) {
        PushClientManager.m5098a().m5097a(context);
    }

    /* renamed from: a */
    public static synchronized C4580c m5362a(Context context) {
        C4580c cVar;
        synchronized (C4580c.class) {
            if (f19089a == null) {
                f19089a = new C4580c(context.getApplicationContext());
            }
            cVar = f19089a;
        }
        return cVar;
    }

    /* renamed from: a */
    public void m5363a() {
        PushClientManager.m5098a().m5095a(new DefaultCommand());
    }
}
