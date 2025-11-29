package com.xiaomi.push.service.receivers;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.xiaomi.mipush.sdk.AbstractC6266g;
import com.xiaomi.mipush.sdk.C6222af;
import com.xiaomi.mipush.sdk.C6232ao;
import com.xiaomi.mipush.sdk.C6246b;
import com.xiaomi.mipush.sdk.C6263d;
import com.xiaomi.mipush.sdk.C6264e;
import com.xiaomi.mipush.sdk.C6290x;
import com.xiaomi.mipush.sdk.EnumC6229al;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.C6337bg;
import com.xiaomi.push.C6523gq;
import com.xiaomi.push.service.ServiceClient;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class NetworkStatusReceiver extends BroadcastReceiver {

    /* renamed from: b */
    private boolean f26090b;

    /* renamed from: a */
    private static BlockingQueue<Runnable> f26085a = new LinkedBlockingQueue();

    /* renamed from: a */
    private static int f26084a = 1;

    /* renamed from: b */
    private static int f26088b = 1;

    /* renamed from: c */
    private static int f26089c = 2;

    /* renamed from: a */
    private static ThreadPoolExecutor f26086a = new ThreadPoolExecutor(f26084a, f26088b, f26089c, TimeUnit.SECONDS, f26085a);

    /* renamed from: a */
    private static boolean f26087a = false;

    public NetworkStatusReceiver() {
        this.f26090b = false;
        this.f26090b = true;
    }

    public NetworkStatusReceiver(Object obj) {
        this.f26090b = false;
        f26087a = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m441a(Context context) {
        if (!C6222af.m3023a(context).m2997c() && C6232ao.m2965a(context).m2950i() && !C6232ao.m2965a(context).m2945n()) {
            try {
                Intent intent = new Intent();
                intent.setComponent(new ComponentName(context, "com.xiaomi.push.service.XMPushService"));
                intent.setAction("com.xiaomi.push.network_status_changed");
                ServiceClient.getInstance(context).startServiceSafely(intent);
            } catch (Exception e) {
                AbstractC6188c.m3170a(e);
            }
        }
        C6523gq.m1714a(context);
        if (C6337bg.m2563b(context) && C6222af.m3023a(context).m2987g()) {
            C6222af.m3023a(context).m2993d();
        }
        if (C6337bg.m2563b(context)) {
            if ("syncing".equals(C6290x.m2723a(context).m2722a(EnumC6229al.DISABLE_PUSH))) {
                AbstractC6266g.m2825h(context);
            }
            if ("syncing".equals(C6290x.m2723a(context).m2722a(EnumC6229al.ENABLE_PUSH))) {
                AbstractC6266g.m2823i(context);
            }
            if ("syncing".equals(C6290x.m2723a(context).m2722a(EnumC6229al.UPLOAD_HUAWEI_TOKEN))) {
                AbstractC6266g.m2821j(context);
            }
            if ("syncing".equals(C6290x.m2723a(context).m2722a(EnumC6229al.UPLOAD_FCM_TOKEN))) {
                AbstractC6266g.m2820k(context);
            }
            if ("syncing".equals(C6290x.m2723a(context).m2722a(EnumC6229al.UPLOAD_COS_TOKEN))) {
                AbstractC6266g.m2819l(context);
            }
            if ("syncing".equals(C6290x.m2723a(context).m2722a(EnumC6229al.UPLOAD_FTOS_TOKEN))) {
                AbstractC6266g.m2818m(context);
            }
            if (C6264e.m2874a() && C6264e.m2872b(context)) {
                C6264e.m2873a(context);
                C6264e.m2871c(context);
            }
            C6246b.m2902b(context);
            C6263d.m2876a(context);
        }
    }

    /* renamed from: a */
    public static boolean m442a() {
        return f26087a;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (!this.f26090b) {
            f26086a.execute(new RunnableC6740a(this, context));
        }
    }
}
