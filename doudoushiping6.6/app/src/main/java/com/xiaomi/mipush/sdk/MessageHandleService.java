package com.xiaomi.mipush.sdk;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.text.TextUtils;
import com.tencent.rtmp.TXLiveConstants;
import com.xiaomi.mipush.sdk.PushMessageHandler;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.C16905dr;
import com.xiaomi.push.C17088m;
import com.xiaomi.push.EnumC16943ev;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public class MessageHandleService extends BaseService {

    /* renamed from: a */
    private static ConcurrentLinkedQueue<C16688a> f52446a = new ConcurrentLinkedQueue<>();

    /* renamed from: b */
    private static ExecutorService f52447b = new ThreadPoolExecutor(1, 1, 15, TimeUnit.SECONDS, new LinkedBlockingQueue());

    /* renamed from: com.xiaomi.mipush.sdk.MessageHandleService$a */
    /* loaded from: classes3.dex */
    public static class C16688a {

        /* renamed from: a */
        private PushMessageReceiver f52448a;

        /* renamed from: b */
        private Intent f52449b;

        public C16688a(Intent intent, PushMessageReceiver pushMessageReceiver) {
            this.f52448a = pushMessageReceiver;
            this.f52449b = intent;
        }

        /* renamed from: a */
        public PushMessageReceiver m21909a() {
            return this.f52448a;
        }

        /* renamed from: b */
        public Intent m21908b() {
            return this.f52449b;
        }
    }

    /* renamed from: a */
    public static void m21916a(Context context) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, MessageHandleService.class));
        C17088m.m19613a(context).m19607a(new RunnableC16734bn(context, intent));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static void m21915a(Context context, Intent intent) {
        if (intent != null) {
            m21911c(context);
        }
    }

    /* renamed from: a */
    public static void m21914a(Context context, C16688a aVar) {
        if (aVar != null) {
            f52446a.add(aVar);
            m21911c(context);
            m21916a(context);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static void m21912b(Context context, C16688a aVar) {
        String[] stringArrayExtra;
        if (aVar != null) {
            try {
                PushMessageReceiver a = aVar.m21909a();
                Intent b = aVar.m21908b();
                int intExtra = b.getIntExtra(C16770w.f52683a, 1);
                if (intExtra == 1) {
                    PushMessageHandler.AbstractC16689a a2 = C16700aj.m21862a(context).m21859a(b);
                    int intExtra2 = b.getIntExtra("eventMessageType", -1);
                    if (a2 == null) {
                        return;
                    }
                    if (a2 instanceof MiPushMessage) {
                        MiPushMessage miPushMessage = (MiPushMessage) a2;
                        if (!miPushMessage.isArrivedMessage()) {
                            a.m21880d(context, miPushMessage);
                        }
                        if (miPushMessage.getPassThrough() == 1) {
                            C16905dr.m20798a(context.getApplicationContext()).m20795a(context.getPackageName(), b, TXLiveConstants.PLAY_EVT_PLAY_BEGIN, (String) null);
                            AbstractC16662c.m22011f("begin execute onReceivePassThroughMessage from " + miPushMessage.getMessageId());
                            a.mo21885a(context, miPushMessage);
                            return;
                        } else if (miPushMessage.isNotified()) {
                            if (intExtra2 == 1000) {
                                C16905dr.m20798a(context.getApplicationContext()).m20795a(context.getPackageName(), b, 1007, (String) null);
                            } else {
                                C16905dr.m20798a(context.getApplicationContext()).m20795a(context.getPackageName(), b, 3007, (String) null);
                            }
                            AbstractC16662c.m22011f("begin execute onNotificationMessageClicked from\u3000" + miPushMessage.getMessageId());
                            a.mo21882b(context, miPushMessage);
                            return;
                        } else {
                            AbstractC16662c.m22011f("begin execute onNotificationMessageArrived from " + miPushMessage.getMessageId());
                            a.mo21881c(context, miPushMessage);
                            return;
                        }
                    } else if (a2 instanceof MiPushCommandMessage) {
                        MiPushCommandMessage miPushCommandMessage = (MiPushCommandMessage) a2;
                        AbstractC16662c.m22011f("begin execute onCommandResult, command=" + miPushCommandMessage.getCommand() + ", resultCode=" + miPushCommandMessage.getResultCode() + ", reason=" + miPushCommandMessage.getReason());
                        a.mo21886a(context, miPushCommandMessage);
                        if (TextUtils.equals(miPushCommandMessage.getCommand(), EnumC16943ev.COMMAND_REGISTER.f53232a)) {
                            a.mo21883b(context, miPushCommandMessage);
                            PushMessageHandler.m21901a(context, miPushCommandMessage);
                            if (miPushCommandMessage.getResultCode() != 0) {
                                return;
                            }
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                } else if (intExtra == 3) {
                    MiPushCommandMessage miPushCommandMessage2 = (MiPushCommandMessage) b.getSerializableExtra(C16770w.f52693k);
                    AbstractC16662c.m22011f("(Local) begin execute onCommandResult, command=" + miPushCommandMessage2.getCommand() + ", resultCode=" + miPushCommandMessage2.getResultCode() + ", reason=" + miPushCommandMessage2.getReason());
                    a.mo21886a(context, miPushCommandMessage2);
                    if (TextUtils.equals(miPushCommandMessage2.getCommand(), EnumC16943ev.COMMAND_REGISTER.f53232a)) {
                        a.mo21883b(context, miPushCommandMessage2);
                        PushMessageHandler.m21901a(context, miPushCommandMessage2);
                        if (miPushCommandMessage2.getResultCode() != 0) {
                            return;
                        }
                    } else {
                        return;
                    }
                } else if (intExtra != 4 && intExtra == 5 && C16770w.f52691i.equals(b.getStringExtra(C16770w.f52690h)) && (stringArrayExtra = b.getStringArrayExtra(C16770w.f52689g)) != null) {
                    AbstractC16662c.m22011f("begin execute onRequirePermissions, lack of necessary permissions");
                    a.m21884a(context, stringArrayExtra);
                    return;
                } else {
                    return;
                }
                C16720ba.m21706d(context);
            } catch (RuntimeException e) {
                AbstractC16662c.m22020a(e);
            }
        }
    }

    /* renamed from: c */
    private static void m21911c(Context context) {
        if (!f52447b.isShutdown()) {
            f52447b.execute(new RunnableC16735bo(context));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static void m21910d(Context context) {
        try {
            m21912b(context, f52446a.poll());
        } catch (RuntimeException e) {
            AbstractC16662c.m22020a(e);
        }
    }

    @Override // com.xiaomi.mipush.sdk.BaseService
    /* renamed from: a */
    protected boolean mo21906a() {
        ConcurrentLinkedQueue<C16688a> concurrentLinkedQueue = f52446a;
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
