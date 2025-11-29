package cn.jiguang.p067a;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.text.TextUtils;
import cn.jiguang.android.IDataShare;
import cn.jiguang.api.JCoreManager;
import cn.jiguang.internal.JConstants;
import cn.jiguang.internal.JCoreInternalHelper;
import cn.jiguang.p094b.C1009d;
import cn.jiguang.p096bb.C1026a;
import cn.jiguang.p096bb.C1029c;
import cn.jiguang.p096bb.C1030d;
import cn.jiguang.p096bb.C1032f;
import cn.jiguang.p097bc.C1037c;
import cn.jiguang.p103bi.C1099b;
import cn.jiguang.p103bi.C1100c;
import cn.jiguang.p103bi.C1102e;
import cn.jiguang.p104bj.C1115a;
import cn.jiguang.p110bp.AbstractRunnableC1142b;
import cn.jiguang.p110bp.C1146d;
import cn.jiguang.p113d.C1170a;
import cn.jiguang.p116f.C1180a;
import cn.jiguang.p117g.C1192a;
import cn.jiguang.p117g.C1193b;
import cn.jpush.android.service.DataShare;
import cn.jpush.android.service.JCommonService;
import cn.jpush.android.service.PushReceiver;

/* renamed from: cn.jiguang.a.a */
/* loaded from: classes.dex */
public class C0909a {

    /* renamed from: a */
    public static String f5191a = ".permission.JPUSH_MESSAGE";

    /* renamed from: b */
    public static String f5192b = "2.7.8";

    /* renamed from: c */
    public static int f5193c = 278;

    /* renamed from: d */
    public static String f5194d = "";

    /* renamed from: e */
    public static Boolean f5195e;

    /* renamed from: f */
    public static Boolean f5196f;

    /* renamed from: g */
    private static ServiceConnection f5197g = new ServiceConnection() { // from class: cn.jiguang.a.a.1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            C1037c.m20344c("JCoreGobal", "action - onServiceConnected, ComponentName:" + componentName);
            C1037c.m20340e("JCoreGobal", "Remote Service bind success.");
            try {
                DataShare.init(IDataShare.Stub.asInterface(iBinder), C1030d.m20378a(JConstants.getAppContext(null)));
                if (JConstants.mApplicationContext != null) {
                    JCoreManager.init(JConstants.mApplicationContext);
                }
            } catch (Throwable th) {
                C1037c.m20335i("JCoreGobal", "onServiceConnected e:" + th);
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            C1037c.m20344c("JCoreGobal", "action - onServiceDisconnected, ComponentName:" + componentName);
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: cn.jiguang.a.a$a */
    /* loaded from: classes.dex */
    public static class C0911a extends AbstractRunnableC1142b {

        /* renamed from: a */
        Context f5198a;

        /* renamed from: b */
        boolean f5199b;

        /* renamed from: c */
        String f5200c;

        /* renamed from: d */
        Bundle f5201d;

        C0911a(Context context, boolean z, String str, Bundle bundle) {
            this.f5198a = context;
            this.f5199b = z;
            this.f5200c = str;
            this.f5201d = bundle;
            this.f5980h = "JCoreGlobal";
        }

        @Override // cn.jiguang.p110bp.AbstractRunnableC1142b
        /* renamed from: a */
        public void mo19294a() {
            String str;
            try {
                if (this.f5199b) {
                    if (this.f5200c.equals("a5")) {
                        C1099b.m19994a().m19991a(this.f5198a, 2001, 1, "");
                        C1193b.m19321a(this.f5198a, C1192a.m19336q().m19365a((C1192a<Boolean>) true));
                        String string = this.f5201d.getString("appkey");
                        if (TextUtils.isEmpty(string)) {
                            C1099b.m19994a().m19991a(this.f5198a, 0, 10003, "appkey is empty");
                            return;
                        }
                        String b = C1026a.m20415b(this.f5198a);
                        if (TextUtils.isEmpty(b) || b.equals(string)) {
                            C1180a.m19478h(this.f5198a);
                            JConstants.APP_KEY = string;
                            if (C1100c.m19975a(this.f5198a)) {
                                str = "tcp_a24";
                            } else {
                                String b2 = C1170a.m19591b(this.f5198a);
                                if (!TextUtils.isEmpty(b2)) {
                                    C1099b.m19994a().m19991a(this.f5198a, 2001, 0, b2);
                                }
                                str = "tcp_a1";
                            }
                            this.f5200c = str;
                        } else {
                            C1099b.m19994a().m19991a(this.f5198a, 0, 10002, "appkey not same with meta appkey");
                            return;
                        }
                    } else if (this.f5200c.equals("tcp_a23")) {
                        C1099b.m19994a().m19991a(this.f5198a, 2000, 0, "success");
                    } else if (this.f5200c.equals("a6")) {
                        C1032f.m20365a(this.f5198a);
                    }
                    if (C0909a.m20885b(this.f5198a)) {
                        C1030d.m20379a().m20375b(this.f5198a, this.f5200c, this.f5201d);
                    }
                } else if (C0909a.m20888a(this.f5198a)) {
                    C1030d.m20379a().m20377a(this.f5198a, this.f5200c, this.f5201d);
                }
            } catch (Throwable th) {
                C1037c.m20335i("JCoreGobal", "do action error:" + th.getMessage());
            }
        }
    }

    /* renamed from: a */
    public static void m20887a(Context context, String str, Bundle bundle) {
        try {
            if (TextUtils.isEmpty(C1030d.m20376b(context)) || !context.getPackageName().equals(C1180a.m19505a(context))) {
                m20884b(context, str, bundle);
            } else {
                C1146d.m19769a("SDK_INIT", new C0911a(context, false, str, bundle));
            }
        } catch (Throwable th) {
            C1037c.m20337g("JCoreGobal", "sendToServiceAction failed, " + th.getMessage());
        }
    }

    /* renamed from: a */
    public static void m20886a(Context context, boolean z, long j) {
        try {
            Bundle bundle = new Bundle();
            bundle.putBoolean("force", z);
            bundle.putLong("delay_time", j);
            m20887a(context, "tcp_a2", bundle);
        } catch (Throwable th) {
            C1037c.m20336h("JCoreGobal", "sendHeartBeat error:" + th);
        }
    }

    /* renamed from: a */
    public static boolean m20889a() {
        try {
            if (Class.forName("cn.jiguang.dy.b") != null) {
            }
        } catch (Throwable unused) {
        }
        return true;
    }

    /* renamed from: a */
    public static synchronized boolean m20888a(Context context) {
        synchronized (C0909a.class) {
            if (f5195e != null) {
                return f5195e.booleanValue();
            } else if (context == null) {
                C1037c.m20334j("JCoreGobal", "init failed,context is null");
                return false;
            } else {
                C1037c.m20338f("JCoreGobal", "action:init jcore,version:" + f5192b + ",build id:69,l:" + JConstants.SDK_VERSION_INT);
                C1037c.m20344c("JCoreGobal", "build type:release");
                JConstants.mApplicationContext = context.getApplicationContext();
                Context applicationContext = context.getApplicationContext();
                C1029c.m20392a();
                String b = C1030d.m20376b(applicationContext);
                if ((C1029c.m20392a().m20389c() || C1029c.m20392a().m20390b()) && TextUtils.isEmpty(b)) {
                    f5195e = false;
                    C1037c.m20334j("JCoreGobal", "AndroidManifest.xml missing required service:" + JCommonService.class.getCanonicalName() + ",please custom one service and extends JCommonService");
                    return false;
                }
                C1009d.m20498a().m20491b();
                m20883c(applicationContext);
                m20881e(applicationContext);
                f5195e = true;
                return f5195e.booleanValue();
            }
        }
    }

    /* renamed from: b */
    public static void m20884b(Context context, String str, Bundle bundle) {
        C1146d.m19769a("SDK_SERVICE_INIT", new C0911a(context, true, str, bundle));
    }

    /* renamed from: b */
    public static synchronized boolean m20885b(Context context) {
        synchronized (C0909a.class) {
            if (f5196f != null) {
                return f5196f.booleanValue();
            } else if (context == null) {
                C1037c.m20334j("JCoreGobal", "init failed,context is null");
                return false;
            } else {
                C1037c.m20344c("JCoreGobal", "serviceInit...");
                JConstants.mApplicationContext = context.getApplicationContext();
                Context applicationContext = context.getApplicationContext();
                if (!C1026a.m20412e(applicationContext)) {
                    return false;
                }
                if (!C1026a.m20411f(applicationContext)) {
                    f5196f = false;
                    return false;
                }
                if (m20889a()) {
                    JCoreInternalHelper.getInstance().onEvent(applicationContext, JConstants.SDK_TYPE, 65, true, "", null, 1);
                }
                C1029c.m20392a();
                try {
                    JConstants.isCallInit.set(true);
                } catch (Throwable unused) {
                }
                m20882d(applicationContext);
                f5196f = true;
                C1009d.m20498a().m20486e(applicationContext);
                C1102e.m19972a(applicationContext, "service_create", null);
                if (Build.VERSION.SDK_INT >= 28) {
                    C1115a.m19875a().m19874a(applicationContext);
                }
                return f5196f.booleanValue();
            }
        }
    }

    /* renamed from: c */
    private static void m20883c(Context context) {
        String b = C1030d.m20376b(context);
        if (TextUtils.isEmpty(b)) {
            C1037c.m20340e("JCoreGobal", "not found commonServiceClass（JCommonService）");
            return;
        }
        try {
            context.startService(new Intent(context.getApplicationContext(), Class.forName(b)));
            C1037c.m20344c("JCoreGobal", "start common service");
        } catch (Throwable unused) {
        }
    }

    /* renamed from: d */
    private static void m20882d(Context context) {
        try {
            IntentFilter intentFilter = new IntentFilter();
            PushReceiver pushReceiver = new PushReceiver();
            intentFilter.addAction("android.intent.action.USER_PRESENT");
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            if (Build.VERSION.SDK_INT < 28) {
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            }
            String str = context.getPackageName() + f5191a;
            context.registerReceiver(pushReceiver, intentFilter, str, null);
            if (!C1180a.m19502a(context, PushReceiver.class)) {
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction("android.intent.action.PACKAGE_ADDED");
                intentFilter2.addAction("android.intent.action.PACKAGE_REMOVED");
                intentFilter2.addDataScheme("package");
                context.registerReceiver(pushReceiver, intentFilter2, str, null);
            }
        } catch (Throwable th) {
            C1037c.m20335i("JCoreGobal", "registerPushReceiver fail:" + th);
        }
    }

    /* renamed from: e */
    private static void m20881e(Context context) {
        String b = C1030d.m20376b(context);
        if (TextUtils.isEmpty(b)) {
            C1037c.m20340e("JCoreGobal", "not found commonServiceClass（JCommonService）");
        } else if (DataShare.isBinding()) {
            C1037c.m20344c("JCoreGobal", "is binding service");
        } else {
            try {
                Intent intent = new Intent();
                intent.setClass(context, Class.forName(b));
                if (context.bindService(intent, f5197g, 1)) {
                    C1037c.m20348a("JCoreGobal", "Remote Service on binding...");
                    DataShare.setBinding();
                } else {
                    C1037c.m20348a("JCoreGobal", "Remote Service bind failed");
                }
            } catch (SecurityException unused) {
                C1037c.m20336h("JCoreGobal", "Remote Service bind failed caused by SecurityException!");
            } catch (Throwable th) {
                C1037c.m20336h("JCoreGobal", "Remote Service bind failed :" + th);
            }
        }
    }
}
