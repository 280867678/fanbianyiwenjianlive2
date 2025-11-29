package com.xiaomi.mipush.sdk;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.IBinder;
import android.text.TextUtils;
import com.one.cucumber.constants.AbstractC8888a;
import com.xiaomi.mipush.sdk.AbstractC16744j;
import com.xiaomi.mipush.sdk.MessageHandleService;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.C16905dr;
import com.xiaomi.push.C17001gp;
import com.xiaomi.push.C17026hj;
import com.xiaomi.push.C17076je;
import com.xiaomi.push.EnumC16943ev;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public class PushMessageHandler extends BaseService {

    /* renamed from: a */
    private static List<AbstractC16744j.AbstractC16746b> f52471a = new ArrayList();

    /* renamed from: b */
    private static List<AbstractC16744j.AbstractC16747c> f52472b = new ArrayList();

    /* renamed from: c */
    private static ThreadPoolExecutor f52473c = new ThreadPoolExecutor(1, 1, 15, TimeUnit.SECONDS, new LinkedBlockingQueue());

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.xiaomi.mipush.sdk.PushMessageHandler$a */
    /* loaded from: classes3.dex */
    public interface AbstractC16689a extends Serializable {
    }

    /* renamed from: a */
    public static void m21905a(long j, String str, String str2) {
        synchronized (f52472b) {
            for (AbstractC16744j.AbstractC16747c cVar : f52472b) {
                cVar.m21562a(j, str, str2);
            }
        }
    }

    /* renamed from: a */
    public static void m21904a(Context context) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, PushMessageHandler.class));
        try {
            context.startService(intent);
        } catch (Exception e) {
            AbstractC16662c.m22023a(e.getMessage());
        }
    }

    /* renamed from: a */
    public static void m21903a(Context context, Intent intent) {
        AbstractC16662c.m22015c("addjob PushMessageHandler " + intent);
        if (intent != null) {
            m21888c(context, intent);
            m21904a(context);
        }
    }

    /* renamed from: a */
    private static void m21902a(Context context, Intent intent, ResolveInfo resolveInfo, boolean z) {
        try {
            MessageHandleService.C16688a aVar = new MessageHandleService.C16688a(intent, (PushMessageReceiver) C17076je.m19647a(context, resolveInfo.activityInfo.name).newInstance());
            if (z) {
                MessageHandleService.m21912b(context.getApplicationContext(), aVar);
            } else {
                MessageHandleService.m21914a(context.getApplicationContext(), aVar);
            }
            MessageHandleService.m21915a(context, new Intent(context.getApplicationContext(), MessageHandleService.class));
        } catch (Throwable th) {
            AbstractC16662c.m22020a(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static void m21901a(Context context, MiPushCommandMessage miPushCommandMessage) {
        synchronized (f52471a) {
            for (AbstractC16744j.AbstractC16746b bVar : f52471a) {
                if (bVar instanceof AbstractC16744j.AbstractC16749e) {
                    AbstractC16744j.C16748d dVar = new AbstractC16744j.C16748d();
                    if (!(miPushCommandMessage == null || miPushCommandMessage.getCommandArguments() == null || miPushCommandMessage.getCommandArguments().size() <= 0)) {
                        dVar.m21554a(miPushCommandMessage.getResultCode());
                        dVar.m21553a(miPushCommandMessage.getCommandArguments().get(0));
                    }
                    bVar.m21564a(dVar);
                }
            }
        }
    }

    /* renamed from: a */
    public static void m21900a(Context context, MiPushMessage miPushMessage) {
        synchronized (f52472b) {
            for (AbstractC16744j.AbstractC16747c cVar : f52472b) {
                if (m21894a(miPushMessage.getCategory(), cVar.m21563a())) {
                    cVar.m21558a(miPushMessage.getContent(), miPushMessage.getAlias(), miPushMessage.getTopic(), miPushMessage.isNotified());
                    cVar.m21561a(miPushMessage);
                }
            }
        }
    }

    /* renamed from: a */
    public static void m21899a(Context context, AbstractC16689a aVar) {
        if (aVar instanceof MiPushMessage) {
            m21900a(context, (MiPushMessage) aVar);
        } else if (aVar instanceof MiPushCommandMessage) {
            MiPushCommandMessage miPushCommandMessage = (MiPushCommandMessage) aVar;
            String command = miPushCommandMessage.getCommand();
            String str = null;
            if (EnumC16943ev.COMMAND_REGISTER.f53232a.equals(command)) {
                List<String> commandArguments = miPushCommandMessage.getCommandArguments();
                if (commandArguments != null && !commandArguments.isEmpty()) {
                    str = commandArguments.get(0);
                }
                m21905a(miPushCommandMessage.getResultCode(), miPushCommandMessage.getReason(), str);
            } else if (EnumC16943ev.COMMAND_SET_ALIAS.f53232a.equals(command) || EnumC16943ev.COMMAND_UNSET_ALIAS.f53232a.equals(command) || EnumC16943ev.COMMAND_SET_ACCEPT_TIME.f53232a.equals(command)) {
                m21897a(context, miPushCommandMessage.getCategory(), command, miPushCommandMessage.getResultCode(), miPushCommandMessage.getReason(), miPushCommandMessage.getCommandArguments());
            } else if (EnumC16943ev.COMMAND_SUBSCRIBE_TOPIC.f53232a.equals(command)) {
                List<String> commandArguments2 = miPushCommandMessage.getCommandArguments();
                if (commandArguments2 != null && !commandArguments2.isEmpty()) {
                    str = commandArguments2.get(0);
                }
                m21898a(context, miPushCommandMessage.getCategory(), miPushCommandMessage.getResultCode(), miPushCommandMessage.getReason(), str);
            } else if (EnumC16943ev.COMMAND_UNSUBSCRIBE_TOPIC.f53232a.equals(command)) {
                List<String> commandArguments3 = miPushCommandMessage.getCommandArguments();
                if (commandArguments3 != null && !commandArguments3.isEmpty()) {
                    str = commandArguments3.get(0);
                }
                m21890b(context, miPushCommandMessage.getCategory(), miPushCommandMessage.getResultCode(), miPushCommandMessage.getReason(), str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static void m21898a(Context context, String str, long j, String str2, String str3) {
        synchronized (f52472b) {
            for (AbstractC16744j.AbstractC16747c cVar : f52472b) {
                if (m21894a(str, cVar.m21563a())) {
                    cVar.m21557b(j, str2, str3);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static void m21897a(Context context, String str, String str2, long j, String str3, List<String> list) {
        synchronized (f52472b) {
            for (AbstractC16744j.AbstractC16747c cVar : f52472b) {
                if (m21894a(str, cVar.m21563a())) {
                    cVar.m21559a(str2, j, str3, list);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static void m21896a(AbstractC16744j.AbstractC16746b bVar) {
        synchronized (f52471a) {
            if (!f52471a.contains(bVar)) {
                f52471a.add(bVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static void m21895a(AbstractC16744j.AbstractC16747c cVar) {
        synchronized (f52472b) {
            if (!f52472b.contains(cVar)) {
                f52472b.add(cVar);
            }
        }
    }

    /* renamed from: a */
    protected static boolean m21894a(String str, String str2) {
        return (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) || TextUtils.equals(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public static void m21893b() {
        synchronized (f52472b) {
            f52472b.clear();
        }
    }

    /* renamed from: b */
    private static void m21892b(Context context) {
        try {
            Intent intent = new Intent();
            intent.setPackage(context.getPackageName());
            intent.setAction("action_clicked_activity_finish");
            context.sendBroadcast(intent, C16715aw.m21745a(context));
        } catch (Exception e) {
            AbstractC16662c.m22023a("callback sync error" + e);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public static void m21891b(Context context, Intent intent) {
        boolean z = false;
        if (intent != null && intent.getBooleanExtra("is_clicked_activity_call", false)) {
            z = true;
        }
        try {
            ResolveInfo resolveInfo = null;
            if ("com.xiaomi.mipush.sdk.WAKEUP".equals(intent.getAction())) {
                C16727bg.m21694a(context, intent, null);
            } else if ("com.xiaomi.mipush.SEND_TINYDATA".equals(intent.getAction())) {
                C17026hj hjVar = new C17026hj();
                C17001gp.m20340a(hjVar, intent.getByteArrayExtra("mipush_payload"));
                AbstractC16662c.m22015c("PushMessageHandler.onHandleIntent " + hjVar.m20276d());
                C16761s.m21534a(context, hjVar);
            } else if (1 == C16770w.m21478a(context)) {
                if (m21887d()) {
                    AbstractC16662c.m22013d("receive a message before application calling initialize");
                    if (!z) {
                        return;
                    }
                    return;
                }
                AbstractC16689a a = C16700aj.m21862a(context).m21859a(intent);
                if (a != null) {
                    m21899a(context, a);
                }
            } else if (!"com.xiaomi.mipush.sdk.SYNC_LOG".equals(intent.getAction())) {
                Intent intent2 = new Intent("com.xiaomi.mipush.RECEIVE_MESSAGE");
                intent2.setPackage(context.getPackageName());
                intent2.putExtras(intent);
                try {
                    List<ResolveInfo> queryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent2, 32);
                    if (queryBroadcastReceivers != null) {
                        Iterator<ResolveInfo> it2 = queryBroadcastReceivers.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            ResolveInfo next = it2.next();
                            if (next.activityInfo != null && next.activityInfo.packageName.equals(context.getPackageName()) && PushMessageReceiver.class.isAssignableFrom(C17076je.m19647a(context, next.activityInfo.name))) {
                                resolveInfo = next;
                                break;
                            }
                        }
                    }
                    if (resolveInfo != null) {
                        m21902a(context, intent2, resolveInfo, z);
                    } else {
                        AbstractC16662c.m22013d("cannot find the receiver to handler this message, check your manifest");
                        C16905dr.m20798a(context).m20794a(context.getPackageName(), intent, AbstractC8888a.f28881k);
                    }
                } catch (Exception e) {
                    AbstractC16662c.m22020a(e);
                    C16905dr.m20798a(context).m20794a(context.getPackageName(), intent, AbstractC8888a.f28879i);
                }
            }
            if (z) {
                m21892b(context);
            }
        } finally {
            if (z) {
                m21892b(context);
            }
        }
    }

    /* renamed from: b */
    protected static void m21890b(Context context, String str, long j, String str2, String str3) {
        synchronized (f52472b) {
            for (AbstractC16744j.AbstractC16747c cVar : f52472b) {
                if (m21894a(str, cVar.m21563a())) {
                    cVar.m21556c(j, str2, str3);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public static void m21889c() {
        synchronized (f52471a) {
            f52471a.clear();
        }
    }

    /* renamed from: c */
    private static void m21888c(Context context, Intent intent) {
        if (intent != null && !f52473c.isShutdown()) {
            f52473c.execute(new RunnableC16699ai(context, intent));
        }
    }

    /* renamed from: d */
    public static boolean m21887d() {
        return f52472b.isEmpty();
    }

    @Override // com.xiaomi.mipush.sdk.BaseService
    /* renamed from: a */
    protected boolean mo21906a() {
        ThreadPoolExecutor threadPoolExecutor = f52473c;
        return (threadPoolExecutor == null || threadPoolExecutor.getQueue() == null || f52473c.getQueue().size() <= 0) ? false : true;
    }

    @Override // com.xiaomi.mipush.sdk.BaseService, android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // com.xiaomi.mipush.sdk.BaseService, android.app.Service
    public void onStart(Intent intent, int i) {
        super.onStart(intent, i);
        m21888c(getApplicationContext(), intent);
    }
}
