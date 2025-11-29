package com.xiaomi.push.service.receivers;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.xiaomi.mipush.sdk.AbstractC16744j;
import com.xiaomi.mipush.sdk.C16693ac;
import com.xiaomi.mipush.sdk.C16702al;
import com.xiaomi.mipush.sdk.C16712au;
import com.xiaomi.mipush.sdk.C16719b;
import com.xiaomi.mipush.sdk.C16741g;
import com.xiaomi.mipush.sdk.C16742h;
import com.xiaomi.mipush.sdk.EnumC16711at;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.C16790am;
import com.xiaomi.push.C16974fx;
import com.xiaomi.push.service.C17119a;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public class NetworkStatusReceiver extends BroadcastReceiver {

    /* renamed from: g */
    private boolean f54805g;

    /* renamed from: d */
    private static BlockingQueue<Runnable> f54802d = new LinkedBlockingQueue();

    /* renamed from: a */
    private static int f54799a = 1;

    /* renamed from: b */
    private static int f54800b = 1;

    /* renamed from: c */
    private static int f54801c = 2;

    /* renamed from: e */
    private static ThreadPoolExecutor f54803e = new ThreadPoolExecutor(f54799a, f54800b, f54801c, TimeUnit.SECONDS, f54802d);

    /* renamed from: f */
    private static boolean f54804f = false;

    public NetworkStatusReceiver() {
        this.f54805g = false;
        this.f54805g = true;
    }

    public NetworkStatusReceiver(Object obj) {
        this.f54805g = false;
        f54804f = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m19105a(Context context) {
        if (!C16702al.m21843a(context).m21817c() && C16712au.m21784a(context).m21765j() && !C16712au.m21784a(context).m21760o()) {
            try {
                Intent intent = new Intent();
                intent.setComponent(new ComponentName(context, "com.xiaomi.push.service.XMPushService"));
                intent.setAction("com.xiaomi.push.network_status_changed");
                C17119a.m19513a(context).m19512a(intent);
            } catch (Exception e) {
                AbstractC16662c.m22020a(e);
            }
        }
        C16974fx.m20477a(context);
        if (C16790am.m21398c(context) && C16702al.m21843a(context).m21806g()) {
            C16702al.m21843a(context).m21813d();
        }
        if (C16790am.m21398c(context)) {
            if ("syncing".equals(C16693ac.m21879a(context).m21878a(EnumC16711at.DISABLE_PUSH))) {
                AbstractC16744j.m21593h(context);
            }
            if ("syncing".equals(C16693ac.m21879a(context).m21878a(EnumC16711at.ENABLE_PUSH))) {
                AbstractC16744j.m21590i(context);
            }
            if ("syncing".equals(C16693ac.m21879a(context).m21878a(EnumC16711at.UPLOAD_HUAWEI_TOKEN))) {
                AbstractC16744j.m21587j(context);
            }
            if ("syncing".equals(C16693ac.m21879a(context).m21878a(EnumC16711at.UPLOAD_FCM_TOKEN))) {
                AbstractC16744j.m21584k(context);
            }
            if ("syncing".equals(C16693ac.m21879a(context).m21878a(EnumC16711at.UPLOAD_COS_TOKEN))) {
                AbstractC16744j.m21582l(context);
            }
            if ("syncing".equals(C16693ac.m21879a(context).m21878a(EnumC16711at.UPLOAD_FTOS_TOKEN))) {
                AbstractC16744j.m21580m(context);
            }
            if (C16742h.m21673a() && C16742h.m21667b(context)) {
                C16742h.m21672a(context);
                C16742h.m21660g(context);
            }
            C16719b.m21724c(context);
            C16741g.m21675b(context);
        }
    }

    /* renamed from: a */
    public static boolean m19106a() {
        return f54804f;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (!this.f54805g) {
            f54803e.execute(new RunnableC17218a(this, context));
        }
    }
}
