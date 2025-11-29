package com.xiaomi.mipush.sdk;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.IBinder;
import android.text.TextUtils;
import com.tencent.connect.common.Constants;
import com.xiaomi.mipush.sdk.AbstractC6266g;
import com.xiaomi.mipush.sdk.MessageHandleService;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.C6452el;
import com.xiaomi.push.C6548hj;
import com.xiaomi.push.C6581ip;
import com.xiaomi.push.C6749t;
import com.xiaomi.push.EnumC6463ev;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class PushMessageHandler extends BaseService {

    /* renamed from: a */
    private static List<AbstractC6266g.AbstractC6267a> f23806a = new ArrayList();

    /* renamed from: b */
    private static List<AbstractC6266g.AbstractC6268b> f23807b = new ArrayList();

    /* renamed from: c */
    private static ThreadPoolExecutor f23808c = new ThreadPoolExecutor(1, 1, 15, TimeUnit.SECONDS, new LinkedBlockingQueue());

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.xiaomi.mipush.sdk.PushMessageHandler$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6215a extends Serializable {
    }

    /* renamed from: a */
    public static void m3063a(long j, String str, String str2) {
        synchronized (f23807b) {
            for (AbstractC6266g.AbstractC6268b bVar : f23807b) {
                bVar.m2802a(j, str, str2);
            }
        }
    }

    /* renamed from: a */
    public static void m3062a(Context context) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, PushMessageHandler.class));
        try {
            context.startService(intent);
        } catch (Exception e) {
            AbstractC6188c.m3173a(e.getMessage());
        }
    }

    /* renamed from: a */
    public static void m3061a(Context context, Intent intent) {
        AbstractC6188c.m3165c("addjob PushMessageHandler " + intent);
        if (intent != null) {
            m3046c(context, intent);
            m3062a(context);
        }
    }

    /* renamed from: a */
    private static void m3060a(Context context, Intent intent, ResolveInfo resolveInfo, boolean z) {
        try {
            MessageHandleService.C6214a aVar = new MessageHandleService.C6214a(intent, (PushMessageReceiver) C6749t.m417a(context, resolveInfo.activityInfo.name).newInstance());
            if (z) {
                MessageHandleService.m3070b(context.getApplicationContext(), aVar);
            } else {
                MessageHandleService.m3072a(context.getApplicationContext(), aVar);
            }
            MessageHandleService.m3073a(context, new Intent(context.getApplicationContext(), MessageHandleService.class));
        } catch (Throwable th) {
            AbstractC6188c.m3170a(th);
        }
    }

    /* renamed from: a */
    public static void m3059a(Context context, AbstractC6215a aVar) {
        if (aVar instanceof C6279o) {
            m3057a(context, (C6279o) aVar);
        } else if (aVar instanceof C6278n) {
            C6278n nVar = (C6278n) aVar;
            String a = nVar.m2790a();
            String str = null;
            if (EnumC6463ev.COMMAND_REGISTER.f24478a.equals(a)) {
                List<String> b = nVar.m2786b();
                if (b != null && !b.isEmpty()) {
                    str = b.get(0);
                }
                m3063a(nVar.m2784c(), nVar.m2782d(), str);
            } else if (EnumC6463ev.COMMAND_SET_ALIAS.f24478a.equals(a) || EnumC6463ev.COMMAND_UNSET_ALIAS.f24478a.equals(a) || EnumC6463ev.COMMAND_SET_ACCEPT_TIME.f24478a.equals(a)) {
                m3055a(context, nVar.m2781e(), a, nVar.m2784c(), nVar.m2782d(), nVar.m2786b());
            } else if (EnumC6463ev.COMMAND_SUBSCRIBE_TOPIC.f24478a.equals(a)) {
                List<String> b2 = nVar.m2786b();
                if (b2 != null && !b2.isEmpty()) {
                    str = b2.get(0);
                }
                m3056a(context, nVar.m2781e(), nVar.m2784c(), nVar.m2782d(), str);
            } else if (EnumC6463ev.COMMAND_UNSUBSCRIBE_TOPIC.f24478a.equals(a)) {
                List<String> b3 = nVar.m2786b();
                if (b3 != null && !b3.isEmpty()) {
                    str = b3.get(0);
                }
                m3048b(context, nVar.m2781e(), nVar.m2784c(), nVar.m2782d(), str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static void m3058a(Context context, C6278n nVar) {
        synchronized (f23806a) {
            for (AbstractC6266g.AbstractC6267a aVar : f23806a) {
                if (aVar instanceof AbstractC6266g.AbstractC6270d) {
                    AbstractC6266g.C6269c cVar = new AbstractC6266g.C6269c();
                    if (!(nVar == null || nVar.m2786b() == null || nVar.m2786b().size() <= 0)) {
                        cVar.m2796a(nVar.m2784c());
                        cVar.m2795a(nVar.m2786b().get(0));
                    }
                    aVar.m2804a(cVar);
                }
            }
        }
    }

    /* renamed from: a */
    public static void m3057a(Context context, C6279o oVar) {
        synchronized (f23807b) {
            for (AbstractC6266g.AbstractC6268b bVar : f23807b) {
                if (m3052a(oVar.m2759h(), bVar.m2803a())) {
                    bVar.m2799a(oVar.m2771c(), oVar.m2768d(), oVar.m2765e(), oVar.m2761g());
                    bVar.m2801a(oVar);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static void m3056a(Context context, String str, long j, String str2, String str3) {
        synchronized (f23807b) {
            for (AbstractC6266g.AbstractC6268b bVar : f23807b) {
                if (m3052a(str, bVar.m2803a())) {
                    bVar.m2798b(j, str2, str3);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static void m3055a(Context context, String str, String str2, long j, String str3, List<String> list) {
        synchronized (f23807b) {
            for (AbstractC6266g.AbstractC6268b bVar : f23807b) {
                if (m3052a(str, bVar.m2803a())) {
                    bVar.m2800a(str2, j, str3, list);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static void m3054a(AbstractC6266g.AbstractC6267a aVar) {
        synchronized (f23806a) {
            if (!f23806a.contains(aVar)) {
                f23806a.add(aVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static void m3053a(AbstractC6266g.AbstractC6268b bVar) {
        synchronized (f23807b) {
            if (!f23807b.contains(bVar)) {
                f23807b.add(bVar);
            }
        }
    }

    /* renamed from: a */
    protected static boolean m3052a(String str, String str2) {
        return (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) || TextUtils.equals(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public static void m3051b() {
        synchronized (f23807b) {
            f23807b.clear();
        }
    }

    /* renamed from: b */
    private static void m3050b(Context context) {
        try {
            Intent intent = new Intent();
            intent.setPackage(context.getPackageName());
            intent.setAction("action_clicked_activity_finish");
            context.sendBroadcast(intent, C6235aq.m2932a(context));
        } catch (Exception e) {
            AbstractC6188c.m3173a("callback sync error" + e);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public static void m3049b(Context context, Intent intent) {
        boolean z = false;
        if (intent != null && intent.getBooleanExtra("is_clicked_activity_call", false)) {
            z = true;
        }
        try {
            ResolveInfo resolveInfo = null;
            if ("com.xiaomi.mipush.sdk.WAKEUP".equals(intent.getAction())) {
                C6248bb.m2896a(context, intent, null);
            } else if ("com.xiaomi.mipush.SEND_TINYDATA".equals(intent.getAction())) {
                C6548hj hjVar = new C6548hj();
                C6581ip.m1016a(hjVar, intent.getByteArrayExtra("mipush_payload"));
                AbstractC6188c.m3165c("PushMessageHandler.onHandleIntent " + hjVar.m1610d());
                C6280p.m2755a(context, hjVar);
            } else if (1 == C6284r.m2731a(context)) {
                if (m3045d()) {
                    AbstractC6188c.m3163d("receive a message before application calling initialize");
                    if (!z) {
                        return;
                    }
                    return;
                }
                AbstractC6215a a = C6220ad.m3041a(context).m3038a(intent);
                if (a != null) {
                    m3059a(context, a);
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
                            if (next.activityInfo != null && next.activityInfo.packageName.equals(context.getPackageName()) && PushMessageReceiver.class.isAssignableFrom(C6749t.m417a(context, next.activityInfo.name))) {
                                resolveInfo = next;
                                break;
                            }
                        }
                    }
                    if (resolveInfo != null) {
                        m3060a(context, intent2, resolveInfo, z);
                    } else {
                        AbstractC6188c.m3163d("cannot find the receiver to handler this message, check your manifest");
                        C6452el.m2038a(context).m2034a(context.getPackageName(), intent, Constants.VIA_REPORT_TYPE_SHARE_TO_QZONE);
                    }
                } catch (Exception e) {
                    AbstractC6188c.m3170a(e);
                    C6452el.m2038a(context).m2034a(context.getPackageName(), intent, "9");
                }
            }
            if (z) {
                m3050b(context);
            }
        } finally {
            if (z) {
                m3050b(context);
            }
        }
    }

    /* renamed from: b */
    protected static void m3048b(Context context, String str, long j, String str2, String str3) {
        synchronized (f23807b) {
            for (AbstractC6266g.AbstractC6268b bVar : f23807b) {
                if (m3052a(str, bVar.m2803a())) {
                    bVar.m2797c(j, str2, str3);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public static void m3047c() {
        synchronized (f23806a) {
            f23806a.clear();
        }
    }

    /* renamed from: c */
    private static void m3046c(Context context, Intent intent) {
        if (intent != null && !f23808c.isShutdown()) {
            f23808c.execute(new RunnableC6219ac(context, intent));
        }
    }

    /* renamed from: d */
    public static boolean m3045d() {
        return f23807b.isEmpty();
    }

    @Override // com.xiaomi.mipush.sdk.BaseService
    /* renamed from: a */
    protected boolean mo3064a() {
        ThreadPoolExecutor threadPoolExecutor = f23808c;
        return (threadPoolExecutor == null || threadPoolExecutor.getQueue() == null || f23808c.getQueue().size() <= 0) ? false : true;
    }

    @Override // com.xiaomi.mipush.sdk.BaseService, android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // com.xiaomi.mipush.sdk.BaseService, android.app.Service
    public void onStart(Intent intent, int i) {
        super.onStart(intent, i);
        m3046c(getApplicationContext(), intent);
    }
}
