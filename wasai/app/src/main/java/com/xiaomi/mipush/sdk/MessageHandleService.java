package com.xiaomi.mipush.sdk;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.PushMessageHandler;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.C6302ai;
import com.xiaomi.push.C6452el;
import com.xiaomi.push.EnumC6463ev;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class MessageHandleService extends BaseService {

    /* renamed from: a */
    private static ConcurrentLinkedQueue<C6214a> f23800a = new ConcurrentLinkedQueue<>();

    /* renamed from: b */
    private static ExecutorService f23801b = new ThreadPoolExecutor(1, 1, 15, TimeUnit.SECONDS, new LinkedBlockingQueue());

    /* renamed from: com.xiaomi.mipush.sdk.MessageHandleService$a */
    /* loaded from: classes2.dex */
    public static class C6214a {

        /* renamed from: a */
        private PushMessageReceiver f23802a;

        /* renamed from: b */
        private Intent f23803b;

        public C6214a(Intent intent, PushMessageReceiver pushMessageReceiver) {
            this.f23802a = pushMessageReceiver;
            this.f23803b = intent;
        }

        /* renamed from: a */
        public PushMessageReceiver m3067a() {
            return this.f23802a;
        }

        /* renamed from: b */
        public Intent m3066b() {
            return this.f23803b;
        }
    }

    /* renamed from: a */
    public static void m3074a(Context context) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, MessageHandleService.class));
        C6302ai.m2687a(context).m2678a(new RunnableC6259bk(context, intent));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static void m3073a(Context context, Intent intent) {
        if (intent != null) {
            m3069c(context);
        }
    }

    /* renamed from: a */
    public static void m3072a(Context context, C6214a aVar) {
        if (aVar != null) {
            f23800a.add(aVar);
            m3069c(context);
            m3074a(context);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static void m3070b(Context context, C6214a aVar) {
        String[] stringArrayExtra;
        if (aVar != null) {
            try {
                PushMessageReceiver a = aVar.m3067a();
                Intent b = aVar.m3066b();
                int intExtra = b.getIntExtra("message_type", 1);
                if (intExtra != 1) {
                    switch (intExtra) {
                        case 3:
                            C6278n nVar = (C6278n) b.getSerializableExtra("key_command");
                            AbstractC6188c.m3161f("(Local) begin execute onCommandResult, command=" + nVar.m2790a() + ", resultCode=" + nVar.m2784c() + ", reason=" + nVar.m2782d());
                            a.onCommandResult(context, nVar);
                            if (TextUtils.equals(nVar.m2790a(), EnumC6463ev.COMMAND_REGISTER.f24478a)) {
                                a.onReceiveRegisterResult(context, nVar);
                                PushMessageHandler.m3058a(context, nVar);
                                if (nVar.m2784c() != 0) {
                                    return;
                                }
                            } else {
                                return;
                            }
                            break;
                        case 4:
                            return;
                        case 5:
                            if ("error_lack_of_permission".equals(b.getStringExtra("error_type")) && (stringArrayExtra = b.getStringArrayExtra("error_message")) != null) {
                                AbstractC6188c.m3161f("begin execute onRequirePermissions, lack of necessary permissions");
                                a.onRequirePermissions(context, stringArrayExtra);
                                return;
                            }
                            return;
                        default:
                            return;
                    }
                } else {
                    PushMessageHandler.AbstractC6215a a2 = C6220ad.m3041a(context).m3038a(b);
                    int intExtra2 = b.getIntExtra("eventMessageType", -1);
                    if (a2 == null) {
                        return;
                    }
                    if (a2 instanceof C6279o) {
                        C6279o oVar = (C6279o) a2;
                        if (!oVar.m2775b()) {
                            a.onReceiveMessage(context, oVar);
                        }
                        if (oVar.m2757i() == 1) {
                            C6452el.m2038a(context.getApplicationContext()).m2035a(context.getPackageName(), b, 2004, (String) null);
                            AbstractC6188c.m3161f("begin execute onReceivePassThroughMessage from " + oVar.m2780a());
                            a.onReceivePassThroughMessage(context, oVar);
                            return;
                        } else if (oVar.m2761g()) {
                            if (intExtra2 == 1000) {
                                C6452el.m2038a(context.getApplicationContext()).m2035a(context.getPackageName(), b, 1007, (String) null);
                            } else {
                                C6452el.m2038a(context.getApplicationContext()).m2035a(context.getPackageName(), b, 3007, (String) null);
                            }
                            AbstractC6188c.m3161f("begin execute onNotificationMessageClicked from\u3000" + oVar.m2780a());
                            a.onNotificationMessageClicked(context, oVar);
                            return;
                        } else {
                            AbstractC6188c.m3161f("begin execute onNotificationMessageArrived from " + oVar.m2780a());
                            a.onNotificationMessageArrived(context, oVar);
                            return;
                        }
                    } else if (a2 instanceof C6278n) {
                        C6278n nVar2 = (C6278n) a2;
                        AbstractC6188c.m3161f("begin execute onCommandResult, command=" + nVar2.m2790a() + ", resultCode=" + nVar2.m2784c() + ", reason=" + nVar2.m2782d());
                        a.onCommandResult(context, nVar2);
                        if (TextUtils.equals(nVar2.m2790a(), EnumC6463ev.COMMAND_REGISTER.f24478a)) {
                            a.onReceiveRegisterResult(context, nVar2);
                            PushMessageHandler.m3058a(context, nVar2);
                            if (nVar2.m2784c() != 0) {
                                return;
                            }
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                C6240av.m2913b(context);
            } catch (RuntimeException e) {
                AbstractC6188c.m3170a(e);
            }
        }
    }

    /* renamed from: c */
    private static void m3069c(Context context) {
        if (!f23801b.isShutdown()) {
            f23801b.execute(new RunnableC6260bl(context));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static void m3068d(Context context) {
        try {
            m3070b(context, f23800a.poll());
        } catch (RuntimeException e) {
            AbstractC6188c.m3170a(e);
        }
    }

    @Override // com.xiaomi.mipush.sdk.BaseService
    /* renamed from: a */
    protected boolean mo3064a() {
        ConcurrentLinkedQueue<C6214a> concurrentLinkedQueue = f23800a;
        return concurrentLinkedQueue != null && concurrentLinkedQueue.size() > 0;
    }

    @Override // com.xiaomi.mipush.sdk.BaseService, android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // com.xiaomi.mipush.sdk.BaseService, android.app.Service
    public void onStart(Intent intent, int i) {
        super.onStart(intent, i);
    }
}
