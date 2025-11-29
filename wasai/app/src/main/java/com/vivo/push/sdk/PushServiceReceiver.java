package com.vivo.push.sdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.HandlerThread;
import com.vivo.push.C4580c;
import com.vivo.push.PushClientManager;
import com.vivo.push.p421d.ClientConfigManagerImpl;
import com.vivo.push.p424g.C4598s;
import com.vivo.push.p424g.ContextDelegate;
import com.vivo.push.p424g.NetUtils;

/* loaded from: classes2.dex */
public class PushServiceReceiver extends BroadcastReceiver {

    /* renamed from: a */
    private static HandlerThread f19312a;

    /* renamed from: b */
    private static Handler f19313b;

    /* renamed from: c */
    private static RunnableC4603a f19314c = new RunnableC4603a();

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Context a = ContextDelegate.m5205a(context);
        String action = intent.getAction();
        if ("android.net.conn.CONNECTIVITY_CHANGE".equals(action) || "android.intent.action.ACTION_POWER_CONNECTED".equals(action) || "android.intent.action.ACTION_POWER_DISCONNECTED".equals(action)) {
            if (f19312a == null) {
                HandlerThread handlerThread = new HandlerThread("PushServiceReceiver");
                f19312a = handlerThread;
                handlerThread.start();
                f19313b = new Handler(f19312a.getLooper());
            }
            C4598s.m5122d("PushServiceReceiver", a.getPackageName() + ": start PushSerevice for by " + action + "  ; handler : " + f19313b);
            RunnableC4603a.m5057a(f19314c, a, action);
            f19313b.removeCallbacks(f19314c);
            f19313b.postDelayed(f19314c, 2000L);
        }
    }

    /* renamed from: com.vivo.push.sdk.PushServiceReceiver$a */
    /* loaded from: classes2.dex */
    static class RunnableC4603a implements Runnable {

        /* renamed from: a */
        private Context f19315a;

        /* renamed from: b */
        private String f19316b;

        RunnableC4603a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            NetworkInfo a = NetUtils.m5118a(this.f19315a);
            if (!(a != null ? a.isConnectedOrConnecting() : false)) {
                C4598s.m5122d("PushServiceReceiver", this.f19315a.getPackageName() + ": 无网络  by " + this.f19316b);
                Context context = this.f19315a;
                C4598s.m5134a(context, "触发静态广播:无网络(" + this.f19316b + "," + this.f19315a.getPackageName() + ")");
                return;
            }
            C4598s.m5122d("PushServiceReceiver", this.f19315a.getPackageName() + ": 执行开始出发动作: " + this.f19316b);
            Context context2 = this.f19315a;
            C4598s.m5134a(context2, "触发静态广播(" + this.f19316b + "," + this.f19315a.getPackageName() + ")");
            PushClientManager.m5098a().m5097a(this.f19315a);
            if (!ClientConfigManagerImpl.m5316a(this.f19315a).m5313d()) {
                C4580c.m5362a(this.f19315a).m5363a();
            }
        }

        /* renamed from: a */
        static /* synthetic */ void m5057a(RunnableC4603a aVar, Context context, String str) {
            aVar.f19315a = ContextDelegate.m5205a(context);
            aVar.f19316b = str;
        }
    }
}
